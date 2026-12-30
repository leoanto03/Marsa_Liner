package com.feedertech.finance.transaction.accountpayable.consolidatedMsaSummary;

public class ConsolidatedMsaSummaryDtlBean {

	private String type;
	private double bcAmount;
	private double tcAmount;
	private String description;
	private String month;
	private double year;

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

	public String getMonth() {
		return month;
	}

	public void setMonth(String month) {
		this.month = month;
	}

	public double getYear() {
		return year;
	}

	public void setYear(double year) {
		this.year = year;
	}

	private String disbursementAccountingDescription;
	private double disbursementAccountingTCAmount;
	private double disbursementAccountingBCAmount;
	private String disbursementAccountingMonth;
	private double disbursementAccountingYear;
	
	private String disbursementAccountingDacode;
	private String dacode;
	private String disbursementAccountingInvoiceno;

	public String getDisbursementAccountingDescription() {
		return disbursementAccountingDescription;
	}

	public void setDisbursementAccountingDescription(String disbursementAccountingDescription) {
		this.disbursementAccountingDescription = disbursementAccountingDescription;
	}

	public double getDisbursementAccountingTCAmount() {
		return disbursementAccountingTCAmount;
	}

	public void setDisbursementAccountingTCAmount(double disbursementAccountingTCAmount) {
		this.disbursementAccountingTCAmount = disbursementAccountingTCAmount;
	}

	public double getDisbursementAccountingBCAmount() {
		return disbursementAccountingBCAmount;
	}

	public void setDisbursementAccountingBCAmount(double disbursementAccountingBCAmount) {
		this.disbursementAccountingBCAmount = disbursementAccountingBCAmount;
	}

	public String getDisbursementAccountingMonth() {
		return disbursementAccountingMonth;
	}

	public void setDisbursementAccountingMonth(String disbursementAccountingMonth) {
		this.disbursementAccountingMonth = disbursementAccountingMonth;
	}
	
	public double getDisbursementAccountingYear() {
		return disbursementAccountingYear;
	}

	public void setDisbursementAccountingYear(double disbursementAccountingYear) {
		this.disbursementAccountingYear = disbursementAccountingYear;
	}
	
	private String rejectedDisbursementAccountingDescription;
	private double rejectedDisbursementAccountingTCAmount;
	private double rejectedDisbursementAccountingBCAmount;
	private String rejectedDisbursementAccountingMonth;
	private double rejectedDisbursementAccountingYear;

	public String getRejectedDisbursementAccountingDescription() {
		return rejectedDisbursementAccountingDescription;
	}

	public void setRejectedDisbursementAccountingDescription(String rejectedDisbursementAccountingDescription) {
		this.rejectedDisbursementAccountingDescription = rejectedDisbursementAccountingDescription;
	}

	public double getRejectedDisbursementAccountingTCAmount() {
		return rejectedDisbursementAccountingTCAmount;
	}

	public void setRejectedDisbursementAccountingTCAmount(double rejectedDisbursementAccountingTCAmount) {
		this.rejectedDisbursementAccountingTCAmount = rejectedDisbursementAccountingTCAmount;
	}

	public double getRejectedDisbursementAccountingBCAmount() {
		return rejectedDisbursementAccountingBCAmount;
	}

	public void setRejectedDisbursementAccountingBCAmount(double rejectedDisbursementAccountingBCAmount) {
		this.rejectedDisbursementAccountingBCAmount = rejectedDisbursementAccountingBCAmount;
	}

	public String getRejectedDisbursementAccountingMonth() {
		return rejectedDisbursementAccountingMonth;
	}

	public void setRejectedDisbursementAccountingMonth(String rejectedDisbursementAccountingMonth) {
		this.rejectedDisbursementAccountingMonth = rejectedDisbursementAccountingMonth;
	}
	
	public double getRejectedDisbursementAccountingYear() {
		return rejectedDisbursementAccountingYear;
	}

	public void setRejectedDisbursementAccountingYear(double rejectedDisbursementAccountingYear) {
		this.rejectedDisbursementAccountingYear = rejectedDisbursementAccountingYear;
	}
	
	private String postponedDisbursementAccountingDescription;
	private double postponedDisbursementAccountingTCAmount;
	private double postponedDisbursementAccountingBCAmount;
	private String postponedDisbursementAccountingMonth;
	private double postponedDisbursementAccountingYear;

	public String getPostponedDisbursementAccountingDescription() {
		return postponedDisbursementAccountingDescription;
	}

	public void setPostponedDisbursementAccountingDescription(String postponedDisbursementAccountingDescription) {
		this.postponedDisbursementAccountingDescription = postponedDisbursementAccountingDescription;
	}

	public double getPostponedDisbursementAccountingTCAmount() {
		return postponedDisbursementAccountingTCAmount;
	}

	public void setPostponedDisbursementAccountingTCAmount(double postponedDisbursementAccountingTCAmount) {
		this.postponedDisbursementAccountingTCAmount = postponedDisbursementAccountingTCAmount;
	}

	public double getPostponedDisbursementAccountingBCAmount() {
		return postponedDisbursementAccountingBCAmount;
	}

	public void setPostponedDisbursementAccountingBCAmount(double postponedDisbursementAccountingBCAmount) {
		this.postponedDisbursementAccountingBCAmount = postponedDisbursementAccountingBCAmount;
	}

	public String getPostponedDisbursementAccountingMonth() {
		return postponedDisbursementAccountingMonth;
	}

	public void setPostponedDisbursementAccountingMonth(String postponedDisbursementAccountingMonth) {
		this.postponedDisbursementAccountingMonth = postponedDisbursementAccountingMonth;
	}

	public double getPostponedDisbursementAccountingYear() {
		return postponedDisbursementAccountingYear;
	}

	public void setPostponedDisbursementAccountingYear(double postponedDisbursementAccountingYear) {
		this.postponedDisbursementAccountingYear = postponedDisbursementAccountingYear;
	}
	

	private String otherDescription;
    private double otherTCAmount;
    private double otherBCAmount;
    private String otherMonth;
    private double otherYear;

	public String getOtherDescription() {
		return otherDescription;
	}

	public void setOtherDescription(String otherDescription) {
		this.otherDescription = otherDescription;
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

	public String getOtherMonth() {
		return otherMonth;
	}

	public void setOtherMonth(String otherMonth) {
		this.otherMonth = otherMonth;
	}

	public double getOtherYear() {
		return otherYear;
	}

	public void setOtherYear(double otherYear) {
		this.otherYear = otherYear;
	}
	
	private String otherDebitsDescription;
    private double otherDebitsTCAmount;
    private double otherDebitsBCAmount;
    private String otherDebitsMonth;
    private double otherDebitsYear;

	public String getOtherDebitsDescription() {
		return otherDebitsDescription;
	}

	public void setOtherDebitsDescription(String otherDebitsDescription) {
		this.otherDebitsDescription = otherDebitsDescription;
	}

	public double getOtherDebitsTCAmount() {
		return otherDebitsTCAmount;
	}

	public void setOtherDebitsTCAmount(double otherDebitsTCAmount) {
		this.otherDebitsTCAmount = otherDebitsTCAmount;
	}

	public double getOtherDebitsBCAmount() {
		return otherDebitsBCAmount;
	}

	public void setOtherDebitsBCAmount(double otherDebitsBCAmount) {
		this.otherDebitsBCAmount = otherDebitsBCAmount;
	}

	public String getOtherDebitsMonth() {
		return otherDebitsMonth;
	}

	public void setOtherDebitsMonth(String otherDebitsMonth) {
		this.otherDebitsMonth = otherDebitsMonth;
	}

	public double getOtherDebitsYear() {
		return otherDebitsYear;
	}

	public void setOtherDebitsYear(double otherDebitsYear) {
		this.otherDebitsYear = otherDebitsYear;
	}
	
	private String remittancePaidDescription;
    private double remittancePaidTCAmount;
    private double remittancePaidBCAmount;
    private String remittancePaidMonth;
    private double remittancePaidYear;

	public String getRemittancePaidDescription() {
		return remittancePaidDescription;
	}

	public void setRemittancePaidDescription(String remittancePaidDescription) {
		this.remittancePaidDescription = remittancePaidDescription;
	}

	public double getRemittancePaidTCAmount() {
		return remittancePaidTCAmount;
	}

	public void setRemittancePaidTCAmount(double remittancePaidTCAmount) {
		this.remittancePaidTCAmount = remittancePaidTCAmount;
	}

	public double getRemittancePaidBCAmount() {
		return remittancePaidBCAmount;
	}

	public void setRemittancePaidBCAmount(double remittancePaidBCAmount) {
		this.remittancePaidBCAmount = remittancePaidBCAmount;
	}

	public String getRemittancePaidMonth() {
		return remittancePaidMonth;
	}

	public void setRemittancePaidMonth(String remittancePaidMonth) {
		this.remittancePaidMonth = remittancePaidMonth;
	}

	public double getRemittancePaidYear() {
		return remittancePaidYear;
	}

	public void setRemittancePaidYear(double remittancePaidYear) {
		this.remittancePaidYear = remittancePaidYear;
	}
	
	private String remittanceReceivedDescription;
    private double remittanceReceivedTCAmount;
    private double remittanceReceivedBCAmount;
    private String remittanceReceivedMonth;
    private double remittanceReceivedYear;

	public String getRemittanceReceivedDescription() {
		return remittanceReceivedDescription;
	}

	public void setRemittanceReceivedDescription(String remittanceReceivedDescription) {
		this.remittanceReceivedDescription = remittanceReceivedDescription;
	}

	public double getRemittanceReceivedTCAmount() {
		return remittanceReceivedTCAmount;
	}

	public void setRemittanceReceivedTCAmount(double remittanceReceivedTCAmount) {
		this.remittanceReceivedTCAmount = remittanceReceivedTCAmount;
	}

	public double getRemittanceReceivedBCAmount() {
		return remittanceReceivedBCAmount;
	}

	public void setRemittanceReceivedBCAmount(double remittanceReceivedBCAmount) {
		this.remittanceReceivedBCAmount = remittanceReceivedBCAmount;
	}

	public String getRemittanceReceivedMonth() {
		return remittanceReceivedMonth;
	}

	public void setRemittanceReceivedMonth(String remittanceReceivedMonth) {
		this.remittanceReceivedMonth = remittanceReceivedMonth;
	}

	public double getRemittanceReceivedYear() {
		return remittanceReceivedYear;
	}

	public void setRemittanceReceivedYear(double remittanceReceivedYear) {
		this.remittanceReceivedYear = remittanceReceivedYear;
	}
	
	private String agentCollectionDescription;
    private double agentCollectionTCAmount;
    private double agentCollectionBCAmount;
    private String agentCollectionMonth;
    private double agentCollectionYear;

	public String getAgentCollectionDescription() {
		return agentCollectionDescription;
	}

	public void setAgentCollectionDescription(String agentCollectionDescription) {
		this.agentCollectionDescription = agentCollectionDescription;
	}

	public double getAgentCollectionTCAmount() {
		return agentCollectionTCAmount;
	}

	public void setAgentCollectionTCAmount(double agentCollectionTCAmount) {
		this.agentCollectionTCAmount = agentCollectionTCAmount;
	}

	public double getAgentCollectionBCAmount() {
		return agentCollectionBCAmount;
	}

	public void setAgentCollectionBCAmount(double agentCollectionBCAmount) {
		this.agentCollectionBCAmount = agentCollectionBCAmount;
	}

	public String getAgentCollectionMonth() {
		return agentCollectionMonth;
	}

	public void setAgentCollectionMonth(String agentCollectionMonth) {
		this.agentCollectionMonth = agentCollectionMonth;
	}

	public double getAgentCollectionYear() {
		return agentCollectionYear;
	}

	public void setAgentCollectionYear(double agentCollectionYear) {
		this.agentCollectionYear = agentCollectionYear;
	}
	
	private String otherCreditDescription;
    private double otherCreditTCAmount;
    private double otherCreditBCAmount;
    private String otherCreditMonth;
    private double otherCreditYear;

	public String getOtherCreditDescription() {
		return otherCreditDescription;
	}

	public void setOtherCreditDescription(String otherCreditDescription) {
		this.otherCreditDescription = otherCreditDescription;
	}

	public double getOtherCreditTCAmount() {
		return otherCreditTCAmount;
	}

	public void setOtherCreditTCAmount(double otherCreditTCAmount) {
		this.otherCreditTCAmount = otherCreditTCAmount;
	}

	public double getOtherCreditBCAmount() {
		return otherCreditBCAmount;
	}

	public void setOtherCreditBCAmount(double otherCreditBCAmount) {
		this.otherCreditBCAmount = otherCreditBCAmount;
	}

	public String getOtherCreditMonth() {
		return otherCreditMonth;
	}

	public void setOtherCreditMonth(String otherCreditMonth) {
		this.otherCreditMonth = otherCreditMonth;
	}

	public double getOtherCreditYear() {
		return otherCreditYear;
	}

	public void setOtherCreditYear(double otherCreditYear) {
		this.otherCreditYear = otherCreditYear;
	}
	
	private String freightCollectionDescription;
    private double freightCollectionTCAmount;
    private double freightCollectionBCAmount;
    private String freightCollectionMonth;
    private double freightCollectionYear;

	public String getFreightCollectionDescription() {
		return freightCollectionDescription;
	}

	public void setFreightCollectionDescription(String freightCollectionDescription) {
		this.freightCollectionDescription = freightCollectionDescription;
	}

	public double getFreightCollectionTCAmount() {
		return freightCollectionTCAmount;
	}

	public void setFreightCollectionTCAmount(double freightCollectionTCAmount) {
		this.freightCollectionTCAmount = freightCollectionTCAmount;
	}

	public double getFreightCollectionBCAmount() {
		return freightCollectionBCAmount;
	}

	public void setFreightCollectionBCAmount(double freightCollectionBCAmount) {
		this.freightCollectionBCAmount = freightCollectionBCAmount;
	}

	public String getFreightCollectionMonth() {
		return freightCollectionMonth;
	}

	public void setFreightCollectionMonth(String freightCollectionMonth) {
		this.freightCollectionMonth = freightCollectionMonth;
	}

	public double getFreightCollectionYear() {
		return freightCollectionYear;
	}

	public void setFreightCollectionYear(double freightCollectionYear) {
		this.freightCollectionYear = freightCollectionYear;
	}
	
	private String setOffDescription;
    private double setOffTCAmount;
    private double setOffBCAmount;
    private String setOffMonth;
    private double setOffYear;

	public String getSetOffDescription() {
		return setOffDescription;
	}

	public void setSetOffDescription(String setOffDescription) {
		this.setOffDescription = setOffDescription;
	}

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

	public String getSetOffMonth() {
		return setOffMonth;
	}

	public void setSetOffMonth(String setOffMonth) {
		this.setOffMonth = setOffMonth;
	}

	public double getSetOffYear() {
		return setOffYear;
	}

	public void setSetOffYear(double setOffYear) {
		this.setOffYear = setOffYear;
	}
	
	private String agencyMonitoringDescription;
    private double agencyMonitoringTCAmount;
    private double agencyMonitoringBCAmount;
    private String agencyMonitoringMonth;
    private double agencyMonitoringYear;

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

	public String getAgencyMonitoringMonth() {
		return agencyMonitoringMonth;
	}

	public void setAgencyMonitoringMonth(String agencyMonitoringMonth) {
		this.agencyMonitoringMonth = agencyMonitoringMonth;
	}

	public double getAgencyMonitoringYear() {
		return agencyMonitoringYear;
	}

	public void setAgencyMonitoringYear(double agencyMonitoringYear) {
		this.agencyMonitoringYear = agencyMonitoringYear;
	}
	
	private String exchangeRateDescription;
    private double exchangeRateTCAmount;
    private double exchangeRateBCAmount;
    private String exchangeRateMonth;
    private double exchangeRateYear;

	public String getExchangeRateDescription() {
		return exchangeRateDescription;
	}

	public void setExchangeRateDescription(String exchangeRateDescription) {
		this.exchangeRateDescription = exchangeRateDescription;
	}

	public double getExchangeRateTCAmount() {
		return exchangeRateTCAmount;
	}

	public void setExchangeRateTCAmount(double exchangeRateTCAmount) {
		this.exchangeRateTCAmount = exchangeRateTCAmount;
	}

	public double getExchangeRateBCAmount() {
		return exchangeRateBCAmount;
	}

	public void setExchangeRateBCAmount(double exchangeRateBCAmount) {
		this.exchangeRateBCAmount = exchangeRateBCAmount;
	}

	public String getExchangeRateMonth() {
		return exchangeRateMonth;
	}

	public void setExchangeRateMonth(String exchangeRateMonth) {
		this.exchangeRateMonth = exchangeRateMonth;
	}

	public double getExchangeRateYear() {
		return exchangeRateYear;
	}

	public void setExchangeRateYear(double exchangeRateYear) {
		this.exchangeRateYear = exchangeRateYear;
	}

	public String getDisbursementAccountingDacode() {
		return disbursementAccountingDacode;
	}

	public void setDisbursementAccountingDacode(String disbursementAccountingDacode) {
		this.disbursementAccountingDacode = disbursementAccountingDacode;
	}

	public String getDisbursementAccountingInvoiceno() {
		return disbursementAccountingInvoiceno;
	}

	public void setDisbursementAccountingInvoiceno(String disbursementAccountingInvoiceno) {
		this.disbursementAccountingInvoiceno = disbursementAccountingInvoiceno;
	}

	public String getAgentNewId() {
		return agentNewId;
	}

	public void setAgentNewId(String agentNewId) {
		this.agentNewId = agentNewId;
	}

	public String getPino() {
		return pino;
	}

	public void setPino(String pino) {
		this.pino = pino;
	}

	public String getInvoiceno() {
		return invoiceno;
	}

	public void setInvoiceno(String invoiceno) {
		this.invoiceno = invoiceno;
	}

	public String getPcn() {
		return pcn;
	}

	public void setPcn(String pcn) {
		this.pcn = pcn;
	}

	public String getOcrPcn() {
		return ocrPcn;
	}

	public void setOcrPcn(String ocrPcn) {
		this.ocrPcn = ocrPcn;
	}

	public String getJvNo() {
		return jvNo;
	}

	public void setJvNo(String jvNo) {
		this.jvNo = jvNo;
	}

	public String getDacode() {
		return dacode;
	}

	public void setDacode(String dacode) {
		this.dacode = dacode;
	}

	private String agentNewId;
	private String pino;
	private String invoiceno;
	private String pcn;
	
	private String ocrPcn;
	private String jvNo;
}
