package com.feedertech.finance.controlscreen.disbursementInvoice;

import java.util.ArrayList;
import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;
import com.feedertech.common.model.CommonUtilityBean;

@AuditLoggableType(tableName = "VOYAGE_PROVI_ALLOC_DTL", formCode = "F0403")
public class DisbursementInvoiceDtlBean {

	private int siNo;
	private String accountHeadCode;
	private String shortDetail;
	private String currency;
	private String vesselName;
	private String sectorName;
	private String subGrpCode;
	private String subAccountCode;
	private String id;
	private String text;
	private double exchangeRate;
	public String getNarration() {
		return narration;
	}
	public void setNarration(String narration) {
		this.narration = narration;
	}
	private double bcAmount;
	private double tcAmount;
	private String agentCode;
	private String narration;
	private String remarks;

	private String accountHeadName;
	private String subGroupName;
	private String subAccountName;
	private String companyCode;
	private double estAmount;
	private String voyageCode;
	private String vesselCode;
	private String portCode;
	
	private String companyName;
	private String companyShortName;
	private String isApproved;
	private List portList;
	private String status;
	private String message;
	
	private String sector_wise_rate;
	
	private String pol;
	private String pod;
	private String loading_id;
	private String twenty_s;
	private String forty_s;
	private String no_of_teus;
	private String rate;
	private double totalteus;
	private double invoiceAmtDouble;
	private double freightTaxAmt;
	private double totalAmount;
	
	private double localAmt;
	
	private double disbAmount;
	private double balanceAmount;
	
	public List<ProvisionalAllocationDtlBean> getAgencyChargeList() {
		return agencyChargeList;
	}
	public void setAgencyChargeList(List<ProvisionalAllocationDtlBean> agencyChargeList) {
		this.agencyChargeList = agencyChargeList;
	}
	private double actualEstAmt;
	private double balanceToKeptAmount;
	private String invoiceNo;
	
	private String action;
	private String refreshBy;
	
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
	public List<ProvisionalAllocationDtlBean> getOtherChargeList() {
		return otherChargeList;
	}
	public void setOtherChargeList(List<ProvisionalAllocationDtlBean> otherChargeList) {
		this.otherChargeList = otherChargeList;
	}
	public List<ProvisionalAllocationDtlBean> getPortChargeList() {
		return portChargeList;
	}
	public void setPortChargeList(List<ProvisionalAllocationDtlBean> portChargeList) {
		this.portChargeList = portChargeList;
	}
	private List<CommonUtilityBean> subAcctList = new ArrayList<>();
	private boolean subAcctDisable;
	private String loadingid;
	
	@AuditLoggable(fieldName = "action", displayName = "Action")
	public String getAction() {
		return action;
	}
	public void setAction(String action) {
		this.action = action;
	}
	public int getSiNo() {
		return siNo;
	}
	public void setSiNo(int siNo) {
		this.siNo = siNo;
	}
	
	@AuditLoggable(fieldName = "acct_code", displayName = "Account Name")
	public String getAccountHeadCode() {
		return accountHeadCode;
	}
	public void setAccountHeadCode(String accountHeadCode) {
		this.accountHeadCode = accountHeadCode;
	}
	public String getShortDetail() {
		return shortDetail;
	}
	public void setShortDetail(String shortDetail) {
		this.shortDetail = shortDetail;
	}
	
	@AuditLoggable(fieldName = "currency", displayName = "Currency")
	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}
	public String getVesselName() {
		return vesselName;
	}
	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}
	public String getSectorName() {
		return sectorName;
	}
	public void setSectorName(String sectorName) {
		this.sectorName = sectorName;
	}
	public String getSubGrpCode() {
		return subGrpCode;
	}
	public void setSubGrpCode(String subGrpCode) {
		this.subGrpCode = subGrpCode;
	}
	public String getSubAccountCode() {
		return subAccountCode;
	}
	public void setSubAccountCode(String subAccountCode) {
		this.subAccountCode = subAccountCode;
	}
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getText() {
		return text;
	}
	public void setText(String text) {
		this.text = text;
	}
	public double getExchangeRate() {
		return exchangeRate;
	}
	public void setExchangeRate(double exchangeRate) {
		this.exchangeRate = exchangeRate;
	}
	
	@AuditLoggable(fieldName = "bc_amount", displayName = "BC Amount")
	public double getBcAmount() {
		return bcAmount;
	}
	public void setBcAmount(double bcAmount) {
		this.bcAmount = bcAmount;
	}
	
	@AuditLoggable(fieldName = "tc_amount", displayName = "TC Amount")
	public double getTcAmount() {
		return tcAmount;
	}
	public void setTcAmount(double tcAmount) {
		this.tcAmount = tcAmount;
	}
	public String getAccountHeadName() {
		return accountHeadName;
	}
	public void setAccountHeadName(String accountHeadName) {
		this.accountHeadName = accountHeadName;
	}
	public String getSubGroupName() {
		return subGroupName;
	}
	public void setSubGroupName(String subGroupName) {
		this.subGroupName = subGroupName;
	}
	public String getSubAccountName() {
		return subAccountName;
	}
	public void setSubAccountName(String subAccountName) {
		this.subAccountName = subAccountName;
	}
	public String getVoyageCode() {
		return voyageCode;
	}
	public void setVoyageCode(String voyageCode) {
		this.voyageCode = voyageCode;
	}
	
	@AuditLoggable(fieldName = "voyage", displayName = "Voyage")
	public String getVesselCode() {
		return vesselCode;
	}
	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}
	
	@AuditLoggable(fieldName = "port", displayName = "Port")
	public String getPortCode() {
		return portCode;
	}
	public void setPortCode(String portCode) {
		this.portCode = portCode;
	}
	public String getCompanyName() {
		return companyName;
	}
	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}
	public String getCompanyShortName() {
		return companyShortName;
	}
	public void setCompanyShortName(String companyShortName) {
		this.companyShortName = companyShortName;
	}
	
	@AuditLoggable(fieldName = "company", displayName = "Company")
	public String getCompanyCode() {
		return companyCode;
	}
	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}
	
	@AuditLoggable(fieldName = "est_amt", displayName = "Estimate Amount")
	public double getEstAmount() {
		return estAmount;
	}
	public void setEstAmount(double estAmount) {
		this.estAmount = estAmount;
	}
	public String getIsApproved() {
		return isApproved;
	}
	public void setIsApproved(String isApproved) {
		this.isApproved = isApproved;
	}
	public List getPortList() {
		return portList;
	}
	public void setPortList(List portList) {
		this.portList = portList;
	}
	public String getAgentCode() {
		return agentCode;
	}
	public void setAgentCode(String agentCode) {
		this.agentCode = agentCode;
	}
	
	@AuditLoggable(fieldName = "status", displayName = "Status")
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public double getDisbAmount() {
		return disbAmount;
	}
	public void setDisbAmount(double disbAmount) {
		this.disbAmount = disbAmount;
	}
	
	public double getBalanceAmount() {
		return balanceAmount;
	}
	public void setBalanceAmount(double balanceAmount) {
		this.balanceAmount = balanceAmount;
	}
	public double getActualEstAmt() {
		return actualEstAmt;
	}
	public void setActualEstAmt(double actualEstAmt) {
		this.actualEstAmt = actualEstAmt;
	}
	public double getBalanceToKeptAmount() {
		return balanceToKeptAmount;
	}
	public void setBalanceToKeptAmount(double balanceToKeptAmount) {
		this.balanceToKeptAmount = balanceToKeptAmount;
	}
	public String getInvoiceNo() {
		return invoiceNo;
	}
	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public List<CommonUtilityBean> getSubAcctList() {
		return subAcctList;
	}
	public void setSubAcctList(List<CommonUtilityBean> subAcctList) {
		this.subAcctList = subAcctList;
	}
	public boolean isSubAcctDisable() {
		return subAcctDisable;
	}
	public void setSubAcctDisable(boolean subAcctDisable) {
		this.subAcctDisable = subAcctDisable;
	}
	public String getLoadingid() {
		return loadingid;
	}
	public void setLoadingid(String loadingid) {
		this.loadingid = loadingid;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	
	private double sysBcAmount;
	private boolean portChargeStatus;

	public boolean isPortChargeStatus() {
		return portChargeStatus;
	}
	public void setPortChargeStatus(boolean portChargeStatus) {
		this.portChargeStatus = portChargeStatus;
	}
	public double getSysBcAmount() {
		return sysBcAmount;
	}
	public void setSysBcAmount(double sysBcAmount) {
		this.sysBcAmount = sysBcAmount;
	}
	public String getSector_wise_rate() {
		return sector_wise_rate;
	}
	public void setSector_wise_rate(String sector_wise_rate) {
		this.sector_wise_rate = sector_wise_rate;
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
	public String getLoading_id() {
		return loading_id;
	}
	public void setLoading_id(String loading_id) {
		this.loading_id = loading_id;
	}
	public String getTwenty_s() {
		return twenty_s;
	}
	public void setTwenty_s(String twenty_s) {
		this.twenty_s = twenty_s;
	}
	public String getForty_s() {
		return forty_s;
	}
	public void setForty_s(String forty_s) {
		this.forty_s = forty_s;
	}
	public String getNo_of_teus() {
		return no_of_teus;
	}
	public void setNo_of_teus(String no_of_teus) {
		this.no_of_teus = no_of_teus;
	}
	public String getRate() {
		return rate;
	}
	public void setRate(String rate) {
		this.rate = rate;
	}
	public double getTotalteus() {
		return totalteus;
	}
	public void setTotalteus(double totalteus) {
		this.totalteus = totalteus;
	}
	public double getInvoiceAmtDouble() {
		return invoiceAmtDouble;
	}
	public void setInvoiceAmtDouble(double invoiceAmtDouble) {
		this.invoiceAmtDouble = invoiceAmtDouble;
	}
	public double getFreightTaxAmt() {
		return freightTaxAmt;
	}
	public void setFreightTaxAmt(double freightTaxAmt) {
		this.freightTaxAmt = freightTaxAmt;
	}
	public double getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}
	
	private String isJVPRFlag;
	
	public String getIsJVPRFlag() {
		return isJVPRFlag;
	}
	public void setIsJVPRFlag(String isJVPRFlag) {
		this.isJVPRFlag = isJVPRFlag;
	}
	
	private double corrEstAmount;
	private double amountDifference;
	private String accountHeadCodeDr;
	private String accountHeadNameDr;
	
	public double getCorrEstAmount() {
		return corrEstAmount;
	}
	public void setCorrEstAmount(double corrEstAmount) {
		this.corrEstAmount = corrEstAmount;
	}
	public double getAmountDifference() {
		return amountDifference;
	}
	public void setAmountDifference(double amountDifference) {
		this.amountDifference = amountDifference;
	}
	
	private int portSequence;
	
	public int getPortSequence() {
		return portSequence;
	}
	public void setPortSequence(int portSequence) {
		this.portSequence = portSequence;
	}
	public String getAccountHeadCodeDr() {
		return accountHeadCodeDr;
	}
	public void setAccountHeadCodeDr(String accountHeadCodeDr) {
		this.accountHeadCodeDr = accountHeadCodeDr;
	}
	public String getAccountHeadNameDr() {
		return accountHeadNameDr;
	}
	public void setAccountHeadNameDr(String accountHeadNameDr) {
		this.accountHeadNameDr = accountHeadNameDr;
	}
	public String getRefreshBy() {
		return refreshBy;
	}
	public void setRefreshBy(String refreshBy) {
		this.refreshBy = refreshBy;
	}
	public double getLocalAmt() {
		return localAmt;
	}
	public void setLocalAmt(double localAmt) {
		this.localAmt = localAmt;
	}
	
}
