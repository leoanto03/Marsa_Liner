package com.feedertech.finance.controlscreen.mda;

import java.io.Serializable;
import java.util.List;

import com.feedertech.commercial.bunkerRequest.SelectivityBean;
import com.feedertech.finance.controlscreen.estimates.EstimatesDtlBean;
public class MDAAccountingBean implements Serializable {

	private static final long serialVersionUID = 1L;
	private String value;
	private String generalInvoiceNo;
	private double exgRate;
	private String vendorCurrencyCode;
	private String multipostpone_flag;
	
	
	
	
	

	public double getExgRate() {
		return exgRate;
	}

	public void setExgRate(double exgRate) {
		this.exgRate = exgRate;
	}

	public String getVendorCurrencyCode() {
		return vendorCurrencyCode;
	}

	public void setVendorCurrencyCode(String vendorCurrencyCode) {
		this.vendorCurrencyCode = vendorCurrencyCode;
	}

	public String getGeneralInvoiceNo() {
		return generalInvoiceNo;
	}

	public void setGeneralInvoiceNo(String generalInvoiceNo) {
		this.generalInvoiceNo = generalInvoiceNo;
	}

	public String getValue() {
		return value;
	}

	public void setValue(String value) {
		this.value = value;
	}

	private String supplierCode;
	private String userID;
	public String getUserID() {
		return userID;
	}

	public void setUserID(String userID) {
		this.userID = userID;
	}

	private String supplierName;
	private String monthOfYear;
	private String invoiceNo;
	public String getInvoiceNo() {
		return invoiceNo;
	}

	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	private int month;
	private int year;
	private String monthName;
	private String vesselCode;
	private String vesselName;
	private String voyageNo;
	private String portCode;
	private String sailedDate;
	private double tcAmount;
	private double bcAmount;
	private String isAdd;
	private String mdaNo;
	private String status;
	private String companyCode;
	private String companyName;
	private double remittancesOpenBal;
	private double remittancesOpenBalbc;
	private Double exchangeRate;
	private String submitstatus;
	private String narration;
	private String narrat;
	private String port;

	private Double tcAmountOpenBal;
	private Double bcAmountOpenBal;
	
	private String yearSelectivity;
	private String monthSelectivity;
	
	private Double closingBcAmount;
	private Double closingTcAmount;
	
	private double otherExchangeRate;
	private String otherdescription;
	private String otherTCAmount;
	private String otherBCAmount;
	
	private String  disbursementCode;
	private String nilMsa;
	private String jvNo;
	
	private String userAgent;
	private String empId;
	private List<MDAAccountingBean> subList;
	private List<MDAAccountingBean> subList1;
	public List<MDAAccountingDtlBean> otherCreditVoyageList;
	public List<MDAAccountingBean> rejectedDAList;
	public List<MDAAccountingDtlBean> lSetOffList;
	private List<MDAAccountingDtlBean> approveList;
	private String jvDate;

	private List<SelectivityBean> invoicedftList;

	private List<SelectivityBean> invoiceList;
	
	
	
	
	public List<MDAAccountingDtlBean> getlSetOffList() {
		return lSetOffList;
	}

	public void setlSetOffList(List<MDAAccountingDtlBean> lSetOffList) {
		this.lSetOffList = lSetOffList;
	}

	public List<MDAAccountingBean> getRejectedDAList() {
		return rejectedDAList;
	}

	public void setRejectedDAList(List<MDAAccountingBean> rejectedDAList) {
		this.rejectedDAList = rejectedDAList;
	}

	public List<MDAAccountingDtlBean> getOtherCreditVoyageList() {
		return otherCreditVoyageList;
	}

	public void setOtherCreditVoyageList(List<MDAAccountingDtlBean> otherCreditVoyageList) {
		this.otherCreditVoyageList = otherCreditVoyageList;
	}
	
	public String getPort() {
		return port;
	}

	public void setPort(String port) {
		this.port = port;
	}

	public String getNarration() {
		return narration;
	}

	public void setNarration(String narration) {
		this.narration = narration;
	}

	
	
	public String getNarrat() {
		return narrat;
	}

	public void setNarrat(String narrat) {
		this.narrat = narrat;
	}

	public List<SelectivityBean> getInvoiceList() {
		return invoiceList;
	}

	public void setInvoiceList(List<SelectivityBean> invoiceList) {
		this.invoiceList = invoiceList;
	}

	private List<MDAAccountingBean> lMdaMonthlyList;
	private List<MDAAccountingDtlBean> lOtherCostList;
	private List<MDAAccountingDtlBean> lRemittancePaidList;
	private List<MDAAccountingDtlBean> lRemittanceReceivedList;
	private List<MDAAccountingDtlBean> lAgentsCollectionMade;
	private List<MDAAccountingDtlBean> lDAAccountingList;
	private List<MDAAccountingDtlBean> lOtherCreditlist;
	private List<MDAAccountingDtlBean>  lOtherdebitslist;
	private List<MDAAccountingDtlBean>  lOverDueFreightList;
	private List<MDAAccountingBean> postPonedList;
	private List<MDAAccountingDtlBean> lRDAAccountingList;
	private List<MDAAccountingDtlBean> lPDAAccountingList;
	
	

	private String accountHeadCode;
	private String shtDetails;
	
	private String voyage;
	private String claimNo;
	
	private String approveDate;
	private String description;
	private String subaccountHeadCode;
	
	
	
	
	
	public List<MDAAccountingDtlBean> getlPDAAccountingList() {
		return lPDAAccountingList;
	}

	public void setlPDAAccountingList(List<MDAAccountingDtlBean> lPDAAccountingList) {
		this.lPDAAccountingList = lPDAAccountingList;
	}

	public List<MDAAccountingDtlBean> getlRDAAccountingList() {
		return lRDAAccountingList;
	}

	public void setlRDAAccountingList(List<MDAAccountingDtlBean> lRDAAccountingList) {
		this.lRDAAccountingList = lRDAAccountingList;
	}

	public List<MDAAccountingBean> getPostPonedList() {
		return postPonedList;
	}

	public void setPostPonedList(List<MDAAccountingBean> postPonedList) {
		this.postPonedList = postPonedList;
	}

	public List<MDAAccountingDtlBean> getlOverDueFreightList() {
		return lOverDueFreightList;
	}

	public void setlOverDueFreightList(List<MDAAccountingDtlBean> lOverDueFreightList) {
		this.lOverDueFreightList = lOverDueFreightList;
	}

	public List<MDAAccountingDtlBean> getlOtherdebitslist() {
		return lOtherdebitslist;
	}

	public void setlOtherdebitslist(List<MDAAccountingDtlBean> lOtherdebitslist) {
		this.lOtherdebitslist = lOtherdebitslist;
	}

	public String getJvNo() {
		return jvNo;
	}

	public void setJvNo(String jvNo) {
		this.jvNo = jvNo;
	}

	public String getSubaccountHeadCode() {
		return subaccountHeadCode;
	}

	public void setSubaccountHeadCode(String subaccountHeadCode) {
		this.subaccountHeadCode = subaccountHeadCode;
	}

	public String getIsAdd() {
		return isAdd;
	}

	public void setIsAdd(String isAdd) {
		this.isAdd = isAdd;
	}

	
	public String getMdaNo() {
		return mdaNo;
	}

	public void setMdaNo(String mdaNo) {
		this.mdaNo = mdaNo;
	}

	public List<MDAAccountingDtlBean> getlDAAccountingList() {
		return lDAAccountingList;
	}

	public void setlDAAccountingList(List<MDAAccountingDtlBean> lDAAccountingList) {
		this.lDAAccountingList = lDAAccountingList;
	}

	public String getSupplierCode() {
		return supplierCode;
	}

	public void setSupplierCode(String supplierCode) {
		this.supplierCode = supplierCode;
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

	public int getMonth() {
		return month;
	}

	public void setMonth(int month) {
		this.month = month;
	}

	public int getYear() {
		return year;
	}

	public void setYear(int year) {
		this.year = year;
	}

	public String getVesselCode() {
		return vesselCode;
	}

	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}

	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	public String getVoyageNo() {
		return voyageNo;
	}

	public void setVoyageNo(String voyageNo) {
		this.voyageNo = voyageNo;
	}

	public String getPortCode() {
		return portCode;
	}

	public void setPortCode(String portCode) {
		this.portCode = portCode;
	}

	public String getSailedDate() {
		return sailedDate;
	}

	public void setSailedDate(String sailedDate) {
		this.sailedDate = sailedDate;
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

	public List<MDAAccountingBean> getlMdaMonthlyList() {
		return lMdaMonthlyList;
	}

	public void setlMdaMonthlyList(List<MDAAccountingBean> lMdaMonthlyList) {
		this.lMdaMonthlyList = lMdaMonthlyList;
	}

	public List<MDAAccountingDtlBean> getlOtherCostList() {
		return lOtherCostList;
	}

	public void setlOtherCostList(List<MDAAccountingDtlBean> lOtherCostList) {
		this.lOtherCostList = lOtherCostList;
	}

	public List<MDAAccountingDtlBean> getlRemittancePaidList() {
		return lRemittancePaidList;
	}

	public void setlRemittancePaidList(List<MDAAccountingDtlBean> lRemittancePaidList) {
		this.lRemittancePaidList = lRemittancePaidList;
	}

	public List<MDAAccountingDtlBean> getlRemittanceReceivedList() {
		return lRemittanceReceivedList;
	}

	public void setlRemittanceReceivedList(List<MDAAccountingDtlBean> lRemittanceReceivedList) {
		this.lRemittanceReceivedList = lRemittanceReceivedList;
	}

	public List<MDAAccountingDtlBean> getlAgentsCollectionMade() {
		return lAgentsCollectionMade;
	}

	public void setlAgentsCollectionMade(List<MDAAccountingDtlBean> lAgentsCollectionMade) {
		this.lAgentsCollectionMade = lAgentsCollectionMade;
	}

	public List<MDAAccountingDtlBean> getlOtherCreditlist() {
		return lOtherCreditlist;
	}

	public void setlOtherCreditlist(List<MDAAccountingDtlBean> lOtherCreditlist) {
		this.lOtherCreditlist = lOtherCreditlist;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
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

	public double getRemittancesOpenBal() {
		return remittancesOpenBal;
	}

	public void setRemittancesOpenBal(double remittancesOpenBal) {
		this.remittancesOpenBal = remittancesOpenBal;
	}

	public String getApproveDate() {
		return approveDate;
	}

	public void setApproveDate(String approveDate) {
		this.approveDate = approveDate;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getYearSelectivity() {
		return yearSelectivity;
	}

	public void setYearSelectivity(String yearSelectivity) {
		this.yearSelectivity = yearSelectivity;
	}

	public String getMonthSelectivity() {
		return monthSelectivity;
	}

	public void setMonthSelectivity(String monthSelectivity) {
		this.monthSelectivity = monthSelectivity;
	}

	
	public double getOtherExchangeRate() {
		return otherExchangeRate;
	}

	public void setOtherExchangeRate(double otherExchangeRate) {
		this.otherExchangeRate = otherExchangeRate;
	}

	public String getOtherdescription() {
		return otherdescription;
	}

	public void setOtherdescription(String otherdescription) {
		this.otherdescription = otherdescription;
	}

	public String getOtherTCAmount() {
		return otherTCAmount;
	}

	public void setOtherTCAmount(String otherTCAmount) {
		this.otherTCAmount = otherTCAmount;
	}

	public String getOtherBCAmount() {
		return otherBCAmount;
	}

	public void setOtherBCAmount(String otherBCAmount) {
		this.otherBCAmount = otherBCAmount;
	}

	public Double getExchangeRate() {
		return exchangeRate;
	}

	public void setExchangeRate(Double exchangeRate) {
		this.exchangeRate = exchangeRate;
	}

	public Double getTcAmountOpenBal() {
		return tcAmountOpenBal;
	}

	public void setTcAmountOpenBal(Double tcAmountOpenBal) {
		this.tcAmountOpenBal = tcAmountOpenBal;
	}

	public Double getBcAmountOpenBal() {
		return bcAmountOpenBal;
	}

	public void setBcAmountOpenBal(Double bcAmountOpenBal) {
		this.bcAmountOpenBal = bcAmountOpenBal;
	}

	public String getDisbursementCode() {
		return disbursementCode;
	}

	public void setDisbursementCode(String disbursementCode) {
		this.disbursementCode = disbursementCode;
	}

	public String getUserAgent() {
		return userAgent;
	}

	public void setUserAgent(String userAgent) {
		this.userAgent = userAgent;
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

	public String getEmpId() {
		return empId;
	}

	public void setEmpId(String empId) {
		this.empId = empId;
	}

	public List<SelectivityBean> getInvoicedftList() {
		return invoicedftList;
	}

	public void setInvoicedftList(List<SelectivityBean> invoicedftList) {
		this.invoicedftList = invoicedftList;
	}

	public List<MDAAccountingBean> getSubList() {
		return subList;
	}

	public void setSubList(List<MDAAccountingBean> subList) {
		this.subList = subList;
	}

	public List<MDAAccountingBean> getSubList1() {
		return subList1;
	}

	public void setSubList1(List<MDAAccountingBean> subList1) {
		this.subList1 = subList1;
	}

	public String getMonthName() {
		return monthName;
	}

	public void setMonthName(String monthName) {
		this.monthName = monthName;
	}

	public double getRemittancesOpenBalbc() {
		return remittancesOpenBalbc;
	}

	public void setRemittancesOpenBalbc(double remittancesOpenBalbc) {
		this.remittancesOpenBalbc = remittancesOpenBalbc;
	}

	public String getSubmitstatus() {
		return submitstatus;
	}

	public void setSubmitstatus(String submitstatus) {
		this.submitstatus = submitstatus;
	}

	public Double getClosingBcAmount() {
		return closingBcAmount;
	}

	public void setClosingBcAmount(Double closingBcAmount) {
		this.closingBcAmount = closingBcAmount;
	}

	public Double getClosingTcAmount() {
		return closingTcAmount;
	}

	public void setClosingTcAmount(Double closingTcAmount) {
		this.closingTcAmount = closingTcAmount;
	}
	
	private String approveClaimId;
	
	public String getApproveClaimId() {
		return approveClaimId;
	}

	public void setApproveClaimId(String approveClaimId) {
		this.approveClaimId = approveClaimId;
	}
	
	
	private String weekNo;
	public String getWeekNo() {
		return weekNo;
	}

	public void setWeekNo(String weekNo) {
		this.weekNo = weekNo;
	}

	public String getNilMsa() {
		return nilMsa;
	}

	public void setNilMsa(String nilMsa) {
		this.nilMsa = nilMsa;
	}
	
	private double exgAmount;
	private double exgAmountTC;
	
	public double getExgAmountTC() {
		return exgAmountTC;
	}

	public void setExgAmountTC(double exgAmountTC) {
		this.exgAmountTC = exgAmountTC;
	}

	
	
	public double getExgAmount() {
		return exgAmount;
	}

	public void setExgAmount(double exgAmount) {
		this.exgAmount = exgAmount;
	}
	
	private List<MDAAccountingBean> mdaAccoutingList;
	private List<MDAAccountingBean> mdaAccoutingListTerm;

    public List<MDAAccountingBean> getMdaAccoutingList() {
		return mdaAccoutingList;
	}

	public void setMdaAccoutingList(List<MDAAccountingBean> mdaAccoutingList) {
		this.mdaAccoutingList = mdaAccoutingList;
	}

	public List<MDAAccountingBean> getMdaAccoutingListTerm() {
		return mdaAccoutingListTerm;
	}

	public void setMdaAccoutingListTerm(List<MDAAccountingBean> mdaAccoutingListTerm) {
		this.mdaAccoutingListTerm = mdaAccoutingListTerm;
	}
	
	private String journalVessel;
	private String journalVoyage;
	private String portSequence;
	private double journalCredit;
	private String accountHeadName;
	private String chargeType;

    public String getJournalVessel() {
		return journalVessel;
	}

	public void setJournalVessel(String journalVessel) {
		this.journalVessel = journalVessel;
	}

	public String getJournalVoyage() {
		return journalVoyage;
	}

	public void setJournalVoyage(String journalVoyage) {
		this.journalVoyage = journalVoyage;
	}

	public String getPortSequence() {
		return portSequence;
	}

	public void setPortSequence(String portSequence) {
		this.portSequence = portSequence;
	}

	public double getJournalCredit() {
		return journalCredit;
	}

	public void setJournalCredit(double journalCredit) {
		this.journalCredit = journalCredit;
	}

	public String getAccountHeadName() {
		return accountHeadName;
	}

	public void setAccountHeadName(String accountHeadName) {
		this.accountHeadName = accountHeadName;
	}

	public String getChargeType() {
		return chargeType;
	}

	public void setChargeType(String chargeType) {
		this.chargeType = chargeType;
	}
	
	private List<MDAAccountingDtlBean> lAgencyMonitoringFeeList;

    public List<MDAAccountingDtlBean> getlAgencyMonitoringFeeList() {
		return lAgencyMonitoringFeeList;
	}

	public void setlAgencyMonitoringFeeList(List<MDAAccountingDtlBean> lAgencyMonitoringFeeList) {
		this.lAgencyMonitoringFeeList = lAgencyMonitoringFeeList;
	}
	
	private String submittedPiaNo;
	private String approvedPiaNo;

	public String getSubmittedPiaNo() {
		return submittedPiaNo;
	}

	public void setSubmittedPiaNo(String submittedPiaNo) {
		this.submittedPiaNo = submittedPiaNo;
	}

	public String getApprovedPiaNo() {
		return approvedPiaNo;
	}

	public void setApprovedPiaNo(String approvedPiaNo) {
		this.approvedPiaNo = approvedPiaNo;
	}
	
    private String msaClosingBalanceBcAmount;
	
	public String getMsaClosingBalanceBcAmount() {
		return msaClosingBalanceBcAmount;
	}

	public void setMsaClosingBalanceBcAmount(String msaClosingBalanceBcAmount) {
		this.msaClosingBalanceBcAmount = msaClosingBalanceBcAmount;
	}
	
	private List<MDAAccountingDtlBean> otherCreditDetail;

	public List<MDAAccountingDtlBean> getOtherCreditDetail() {
		return otherCreditDetail;
	}

	public void setOtherCreditDetail(List<MDAAccountingDtlBean> otherCreditDetail) {
		this.otherCreditDetail = otherCreditDetail;
	}
	
	private int slNo;
	private String lastSubmittedMonth;
	private String lastSubmittedYear;
	private String submittedDate;
	private String closingBalance;

    public int getSlNo() {
		return slNo;
	}

	public void setSlNo(int slNo) {
		this.slNo = slNo;
	}

	public String getLastSubmittedMonth() {
		return lastSubmittedMonth;
	}

	public void setLastSubmittedMonth(String lastSubmittedMonth) {
		this.lastSubmittedMonth = lastSubmittedMonth;
	}

	public String getLastSubmittedYear() {
		return lastSubmittedYear;
	}

	public void setLastSubmittedYear(String lastSubmittedYear) {
		this.lastSubmittedYear = lastSubmittedYear;
	}

	public String getSubmittedDate() {
		return submittedDate;
	}

	public void setSubmittedDate(String submittedDate) {
		this.submittedDate = submittedDate;
	}

	public String getClosingBalance() {
		return closingBalance;
	}

	public void setClosingBalance(String closingBalance) {
		this.closingBalance = closingBalance;
	}
	
	private String dueToAgentBalance;
	private String dueFromAgentBalance;

    public String getDueToAgentBalance() {
		return dueToAgentBalance;
	}

	public void setDueToAgentBalance(String dueToAgentBalance) {
		this.dueToAgentBalance = dueToAgentBalance;
	}

	public String getDueFromAgentBalance() {
		return dueFromAgentBalance;
	}

	public void setDueFromAgentBalance(String dueFromAgentBalance) {
		this.dueFromAgentBalance = dueFromAgentBalance;
	}
	
	private String dueToStatus;

    public String getDueToStatus() {
		return dueToStatus;
	}

	public void setDueToStatus(String dueToStatus) {
		this.dueToStatus = dueToStatus;
	}
	
	private String amfSubmitDate;

	public String getAmfSubmitDate() {
		return amfSubmitDate;
	}

	public void setAmfSubmitDate(String amfSubmitDate) {
		this.amfSubmitDate = amfSubmitDate;
	}

	public String getMultipostpone_flag() {
		return multipostpone_flag;
	}

	public void setMultipostpone_flag(String multipostpone_flag) {
		this.multipostpone_flag = multipostpone_flag;
	}
	
	private String mapPortCode;

	public String getMapPortCode() {
		return mapPortCode;
	}

	public void setMapPortCode(String mapPortCode) {
		this.mapPortCode = mapPortCode;
	}

	public List<MDAAccountingDtlBean> getApproveList() {
		return approveList;
	}

	public void setApproveList(List<MDAAccountingDtlBean> approveList) {
		this.approveList = approveList;
	}

	public String getJvDate() {
		return jvDate;
	}

	public void setJvDate(String jvDate) {
		this.jvDate = jvDate;
	}
}