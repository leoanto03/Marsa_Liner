package com.feedertech.finance.reports.analytical.operatingExpenses;


public class OperatingExpensesBean {
	private String podSeq;
	private String polSeq;

	public String getPodSeq() {
		return podSeq;
	}

	public void setPodSeq(String podSeq) {
		this.podSeq = podSeq;
	}

	public String getPolSeq() {
		return polSeq;
	}

	public void setPolSeq(String polSeq) {
		this.polSeq = polSeq;
	}

	private String vesselCode;
	
	private String type;

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	private String voyageId;

	private String fromDate;

	private String toDate;

	private String formCode;

	private String userId;

	private String companyCode;

	private String accountName;

	private String accountCode;
	
	private String payerName;
	
	private String pol;
	
	private String pod;
	
	private String filename;
	
	private String thirdpartyvoyageId;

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

	public String getGroupCode() {
		return groupCode;
	}

	public void setGroupCode(String groupCode) {
		this.groupCode = groupCode;
	}

	private String groupCode;
	
	private String[] groupCodeArray;

	public String[] getGroupCodeArray() {
		return groupCodeArray;
	}

	public void setGroupCodeArray(String[] groupCodeArray) {
		this.groupCodeArray = groupCodeArray;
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

	private Double usdCredit;

	private Double usdDebit;
	private double creditAed;

	private double debitAed;

	private String voucherDate;

	private String voucherNo;

	private String description;

	private String serviceCode;

	private String accountNo;
	
	private Double balance;
	private double balanceAed;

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

	public String getAccountName() {
		return accountName;
	}

	public void setAccountName(String accountName) {
		this.accountName = accountName;
	}

	public String getAccountCode() {
		return accountCode;
	}

	public void setAccountCode(String accountCode) {
		this.accountCode = accountCode;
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

	public String getFormCode() {
		return formCode;
	}

	public void setFormCode(String formCode) {
		this.formCode = formCode;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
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

	public String getPayerName() {
		return payerName;
	}

	public void setPayerName(String payerName) {
		this.payerName = payerName;
	}

	public Double getBalance() {
		return balance;
	}

	public void setBalance(Double balance) {
		this.balance = balance;
	}

	public String getFilename() {
		return filename;
	}

	public void setFilename(String filename) {
		this.filename = filename;
	}

	public String getThirdpartyvoyageId() {
		return thirdpartyvoyageId;
	}

	public void setThirdpartyvoyageId(String thirdpartyvoyageId) {
		this.thirdpartyvoyageId = thirdpartyvoyageId;
	}

	public double getcreditAed() {
		return creditAed;
	}

	public void setcreditAed(double creditAed) {
		this.creditAed = creditAed;
	}

	public double getdebitAed() {
		return debitAed;
	}

	public void setdebitAed(double debitAed) {
		this.debitAed = debitAed;
	}

	public double getBalanceAed() {
		return balanceAed;
	}

	public void setBalanceAed(double balanceAed) {
		this.balanceAed = balanceAed;
	}


}
