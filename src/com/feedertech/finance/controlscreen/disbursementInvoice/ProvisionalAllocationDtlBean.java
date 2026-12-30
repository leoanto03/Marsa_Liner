package com.feedertech.finance.controlscreen.disbursementInvoice;

import java.util.List;

public class ProvisionalAllocationDtlBean {
	private String expensecode;
	private String expenseName;
	private String acctHeadCode;
	private String acctHeadName;
	private String draft;
	private String portSequence;
	private String piaNo;
	public String getPiaNo() {
		return piaNo;
	}
	public void setPiaNo(String piaNo) {
		this.piaNo = piaNo;
	}
	public String getPortSequence() {
		return portSequence;
	}
	public void setPortSequence(String portSequence) {
		this.portSequence = portSequence;
	}
	public List<ProvisionalAllocationDtlBean> getOtherChargeList() {
		return otherChargeList;
	}
	public void setOtherChargeList(List<ProvisionalAllocationDtlBean> otherChargeList) {
		this.otherChargeList = otherChargeList;
	}
	public String getDraft() {
		return draft;
	}
	public void setDraft(String draft) {
		this.draft = draft;
	}
	private double disTcAmount;
	private double disBcAmount;
	private double estTcAmount;
	private double estBcAmount;
	private String remarks;
	private double disTcAmountTotal;
	private double disBcAmountTotal;
	private double estBcAmountTotal;
	private double approvedTcAmount;
	private double approvedBcAmount;
	private double balanceAmount;
	private double balanceToKeptAmount;
	private double exchangeRate;
	private double sysTcAmount;
	private double sysBcAmount;
	private boolean portChargeStatus;
	
	private boolean agencyChargeStatus;
	private boolean otherChargeStatus;
	private boolean THCChargeStatus;
	private boolean TSTHCChargeStatus;

	public boolean isTSTHCChargeStatus() {
		return TSTHCChargeStatus;
	}
	public void setTSTHCChargeStatus(boolean tSTHCChargeStatus) {
		TSTHCChargeStatus = tSTHCChargeStatus;
	}
	public boolean isAgencyChargeStatus() {
		return agencyChargeStatus;
	}
	public void setAgencyChargeStatus(boolean agencyChargeStatus) {
		this.agencyChargeStatus = agencyChargeStatus;
	}
	public boolean isOtherChargeStatus() {
		return otherChargeStatus;
	}
	public void setOtherChargeStatus(boolean otherChargeStatus) {
		this.otherChargeStatus = otherChargeStatus;
	}
	public boolean isTHCChargeStatus() {
		return THCChargeStatus;
	}
	public void setTHCChargeStatus(boolean tHCChargeStatus) {
		THCChargeStatus = tHCChargeStatus;
	}
	// for input
	private String agentCode;
	private String vessleCode;
	public boolean isPortChargeStatus() {
		return portChargeStatus;
	}
	public void setPortChargeStatus(boolean portChargeStatus) {
		this.portChargeStatus = portChargeStatus;
	}
	private String voyageCode;
	private String portCode;
	private String sectorCode;
	private String sectorName;
	private String companyCode;
	private String companyName;
	private String jvNo;
	private String agentName;
	private String approveType;
	private boolean allocType;
	private String monthOfYear;
	private boolean select;
	private String disbursementCode;
	
	
	public String getVoyage() {
		return voyage;
	}
	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}
	public String getPort() {
		return port;
	}
	public void setPort(String port) {
		this.port = port;
	}
	public String getChargeType() {
		return chargeType;
	}
	public void setChargeType(String chargeType) {
		this.chargeType = chargeType;
	}
	public Integer getPortSeq() {
		return portSeq;
	}
	public void setPortSeq(Integer portSeq) {
		this.portSeq = portSeq;
	}
	public Integer getSlno() {
		return slno;
	}
	public void setSlno(Integer slno) {
		this.slno = slno;
	}
	private String voyage;
	private String port;
	private String chargeType;
	private Integer portSeq;
	private Integer slno;
	private String newElement="";
	
	
	
	public String getNewElement() {
		return newElement;
	}
	public void setNewElement(String newElement) {
		this.newElement = newElement;
	}
	private String expenseDesc;
	
	List<ProvisionalAllocationDtlBean> portChargeList;
	
	List<ProvisionalAllocationDtlBean> agencyChargeList;
	
	List<ProvisionalAllocationDtlBean> otherChargeList;
	
	List<ProvisionalAllocationDtlBean> thcChargeList;
	
	List<ProvisionalAllocationDtlBean> tsthcChargeList;
	
    List<ProvisionalAllocationDtlBean> agencyMonFeeList;
	
	public List<ProvisionalAllocationDtlBean> getAgencyMonFeeList() {
		return agencyMonFeeList;
	}
	public void setAgencyMonFeeList(List<ProvisionalAllocationDtlBean> agencyMonFeeList) {
		this.agencyMonFeeList = agencyMonFeeList;
	}
	
	public List<ProvisionalAllocationDtlBean> getTsthcChargeList() {
		return tsthcChargeList;
	}
	public void setTsthcChargeList(List<ProvisionalAllocationDtlBean> tsthcChargeList) {
		this.tsthcChargeList = tsthcChargeList;
	}
	public List<ProvisionalAllocationDtlBean> getThcChargeList() {
		return thcChargeList;
	}
	public void setThcChargeList(List<ProvisionalAllocationDtlBean> thcChargeList) {
		this.thcChargeList = thcChargeList;
	}
	public List<ProvisionalAllocationDtlBean> getAgencyChargeList() {
		return agencyChargeList;
	}
	public void setAgencyChargeList(List<ProvisionalAllocationDtlBean> agencyChargeList) {
		this.agencyChargeList = agencyChargeList;
	}
	public List<ProvisionalAllocationDtlBean> getPortChargeList() {
		return portChargeList;
	}
	public void setPortChargeList(List<ProvisionalAllocationDtlBean> portChargeList) {
		this.portChargeList = portChargeList;
	}
	
	
	public String getExpenseDesc() {
		return expenseDesc;
	}
	public void setExpenseDesc(String expenseDesc) {
		this.expenseDesc = expenseDesc;
	}
	
	
	public String getExpensecode() {
		return expensecode;
	}
	public void setExpensecode(String expensecode) {
		this.expensecode = expensecode;
	}
	public String getExpenseName() {
		return expenseName;
	}
	public void setExpenseName(String expenseName) {
		this.expenseName = expenseName;
	}
	public String getAcctHeadCode() {
		return acctHeadCode;
	}
	public void setAcctHeadCode(String acctHeadCode) {
		this.acctHeadCode = acctHeadCode;
	}
	public String getAcctHeadName() {
		return acctHeadName;
	}
	public void setAcctHeadName(String acctHeadName) {
		this.acctHeadName = acctHeadName;
	}
	public double getDisTcAmount() {
		return disTcAmount;
	}
	public void setDisTcAmount(double disTcAmount) {
		this.disTcAmount = disTcAmount;
	}
	public double getDisBcAmount() {
		return disBcAmount;
	}
	public void setDisBcAmount(double disBcAmount) {
		this.disBcAmount = disBcAmount;
	}
	public double getEstTcAmount() {
		return estTcAmount;
	}
	public void setEstTcAmount(double estTcAmount) {
		this.estTcAmount = estTcAmount;
	}
	public double getEstBcAmount() {
		return estBcAmount;
	}
	public void setEstBcAmount(double estBcAmount) {
		this.estBcAmount = estBcAmount;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public double getDisTcAmountTotal() {
		return disTcAmountTotal;
	}
	public void setDisTcAmountTotal(double disTcAmountTotal) {
		this.disTcAmountTotal = disTcAmountTotal;
	}
	public double getDisBcAmountTotal() {
		return disBcAmountTotal;
	}
	public void setDisBcAmountTotal(double disBcAmountTotal) {
		this.disBcAmountTotal = disBcAmountTotal;
	}
	public double getEstBcAmountTotal() {
		return estBcAmountTotal;
	}
	public void setEstBcAmountTotal(double estBcAmountTotal) {
		this.estBcAmountTotal = estBcAmountTotal;
	}
	public double getApprovedTcAmount() {
		return approvedTcAmount;
	}
	public void setApprovedTcAmount(double approvedTcAmount) {
		this.approvedTcAmount = approvedTcAmount;
	}
	public double getApprovedBcAmount() {
		return approvedBcAmount;
	}
	public void setApprovedBcAmount(double approvedBcAmount) {
		this.approvedBcAmount = approvedBcAmount;
	}
	public double getBalanceAmount() {
		return balanceAmount;
	}
	public void setBalanceAmount(double balanceAmount) {
		this.balanceAmount = balanceAmount;
	}
	public String getAgentCode() {
		return agentCode;
	}
	public void setAgentCode(String agentCode) {
		this.agentCode = agentCode;
	}
	public String getVessleCode() {
		return vessleCode;
	}
	public void setVessleCode(String vessleCode) {
		this.vessleCode = vessleCode;
	}
	public String getVoyageCode() {
		return voyageCode;
	}
	public void setVoyageCode(String voyageCode) {
		this.voyageCode = voyageCode;
	}
	public String getPortCode() {
		return portCode;
	}
	public void setPortCode(String portCode) {
		this.portCode = portCode;
	}
	public String getSectorCode() {
		return sectorCode;
	}
	public void setSectorCode(String sectorCode) {
		this.sectorCode = sectorCode;
	}
	public String getSectorName() {
		return sectorName;
	}
	public void setSectorName(String sectorName) {
		this.sectorName = sectorName;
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
	public String getJvNo() {
		return jvNo;
	}
	public void setJvNo(String jvNo) {
		this.jvNo = jvNo;
	}
	public String getAgentName() {
		return agentName;
	}
	public void setAgentName(String agentName) {
		this.agentName = agentName;
	}
	public String getApproveType() {
		return approveType;
	}
	public void setApproveType(String approveType) {
		this.approveType = approveType;
	}
	public boolean isAllocType() {
		return allocType;
	}
	public void setAllocType(boolean allocType) {
		this.allocType = allocType;
	}
	public String getMonthOfYear() {
		return monthOfYear;
	}
	public void setMonthOfYear(String monthOfYear) {
		this.monthOfYear = monthOfYear;
	}
	public boolean isSelect() {
		return select;
	}
	public void setSelect(boolean select) {
		this.select = select;
	}
	public double getBalanceToKeptAmount() {
		return balanceToKeptAmount;
	}
	public void setBalanceToKeptAmount(double balanceToKeptAmount) {
		this.balanceToKeptAmount = balanceToKeptAmount;
	}
	public double getExchangeRate() {
		return exchangeRate;
	}
	public void setExchangeRate(double exchangeRate) {
		this.exchangeRate = exchangeRate;
	}
	public String getDisbursementCode() {
		return disbursementCode;
	}
	public void setDisbursementCode(String disbursementCode) {
		this.disbursementCode = disbursementCode;
	}
	public double getSysTcAmount() {
		return sysTcAmount;
	}
	public void setSysTcAmount(double sysTcAmount) {
		this.sysTcAmount = sysTcAmount;
	}
	public double getSysBcAmount() {
		return sysBcAmount;
	}
	public void setSysBcAmount(double sysBcAmount) {
		this.sysBcAmount = sysBcAmount;
	}
	
	
	
}
