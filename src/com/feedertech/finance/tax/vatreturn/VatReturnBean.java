package com.feedertech.finance.tax.vatreturn;

public class VatReturnBean {
	
	private int type;
	private String year;
	
	private String month;
	private String fromDate;
	private String toDate;
	
	//VAT Sales other Outputs - Amount AED
	private String stdRatedSuppilersAbuDhabiAED;
	private String stdRatedSuppilersDubaiAED;
	private String stdRatedSuppilersSharjahAED;
	private String stdRatedSuppilersAjmanAED;
	private String stdRatedSuppilersUmmAlQuwainAED;
	private String stdRatedSuppilersFujairahAED;
	private String stdReverseChargeAED;
	private String stdZeroChargeAED;
	private String stdRatedSuppilersOthresAED;
	private Double stdAEDamountTotal;
	private String stdOutAED;
	
	//VAT Sales other Outputs - VAT Amount
	private String stdRatedSuppilersAbuDhabiVatAmount;
	private String stdRatedSuppilersDubaiVatAmount;
	private String stdRatedSuppilersSharjahVatAmount;
	private String stdRatedSuppilersAjmanVatAmount;
	private String stdRatedSuppilersUmmAlQuwainVatAmount;
	private String stdRatedSuppilersFujairahVatAmount;
	private String stdRatedSuppilersOthersVatAmount;
	private String stdReverseChargeVatAmount;
	private String stdZeroChargeVatAmount;
	private String stdOutVatAmount;
	private Double stdVATamountTotal;

	
	//VAT Expenses - Amount AED
	private String stdRatedExpensesAED;
	private String supplierReverseChargeProAED;
	Double stdExpensesAEDTotal;
	
	//VAT Expenses - VAT Amount
	private String stdRatedExpensesVatAmount;
	private String supplierReverseChargeProVatAmount;
	Double stdExpensesVATTotal;
	
	
	private String transactionNo;
	private String transactionDt;
	private String customer;
	private String narration;
	private String voyage;
	private String port;
	private double amount;
	private double tax;
	
	private String vatNo;
	private String partyInvNo;
	private String company;
	private double aftax;
	
	
	
	
	
	
	
	
	public double getAftax() {
		return aftax;
	}
	public void setAftax(double aftax) {
		this.aftax = aftax;
	}
	public String getCompany() {
		return company;
	}
	public void setCompany(String company) {
		this.company = company;
	}
	public String getStdOutAED() {
		return stdOutAED;
	}
	public void setStdOutAED(String stdOutAED) {
		this.stdOutAED = stdOutAED;
	}
	public String getStdOutVatAmount() {
		return stdOutVatAmount;
	}
	public void setStdOutVatAmount(String stdOutVatAmount) {
		this.stdOutVatAmount = stdOutVatAmount;
	}
	public String getVatNo() {
		return vatNo;
	}
	public void setVatNo(String vatNo) {
		this.vatNo = vatNo;
	}
	public String getPartyInvNo() {
		return partyInvNo;
	}
	public void setPartyInvNo(String partyInvNo) {
		this.partyInvNo = partyInvNo;
	}
	public String getStdRatedSuppilersOthresAED() {
		return stdRatedSuppilersOthresAED;
	}
	public void setStdRatedSuppilersOthresAED(String stdRatedSuppilersOthresAED) {
		this.stdRatedSuppilersOthresAED = stdRatedSuppilersOthresAED;
	}
	public String getStdRatedSuppilersOthersVatAmount() {
		return stdRatedSuppilersOthersVatAmount;
	}
	public void setStdRatedSuppilersOthersVatAmount(String stdRatedSuppilersOthersVatAmount) {
		this.stdRatedSuppilersOthersVatAmount = stdRatedSuppilersOthersVatAmount;
	}
	public double getTax() {
		return tax;
	}
	public void setTax(double tax) {
		this.tax = tax;
	}
	public String getTransactionNo() {
		return transactionNo;
	}
	public void setTransactionNo(String transactionNo) {
		this.transactionNo = transactionNo;
	}
	public String getTransactionDt() {
		return transactionDt;
	}
	public void setTransactionDt(String transactionDt) {
		this.transactionDt = transactionDt;
	}
	public String getCustomer() {
		return customer;
	}
	public void setCustomer(String customer) {
		this.customer = customer;
	}
	public String getNarration() {
		return narration;
	}
	public void setNarration(String narration) {
		this.narration = narration;
	}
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
	public double getAmount() {
		return amount;
	}
	public void setAmount(double amount) {
		this.amount = amount;
	}
	public int getType() {
		return type;
	}
	public void setType(int type) {
		this.type = type;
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
	public String getStdRatedSuppilersSharjahAED() {
		return stdRatedSuppilersSharjahAED;
	}
	public void setStdRatedSuppilersSharjahAED(String stdRatedSuppilersSharjahAED) {
		this.stdRatedSuppilersSharjahAED = stdRatedSuppilersSharjahAED;
	}
	public String getStdRatedSuppilersAjmanAED() {
		return stdRatedSuppilersAjmanAED;
	}
	public void setStdRatedSuppilersAjmanAED(String stdRatedSuppilersAjmanAED) {
		this.stdRatedSuppilersAjmanAED = stdRatedSuppilersAjmanAED;
	}
	public String getStdRatedSuppilersUmmAlQuwainAED() {
		return stdRatedSuppilersUmmAlQuwainAED;
	}
	public void setStdRatedSuppilersUmmAlQuwainAED(String stdRatedSuppilersUmmAlQuwainAED) {
		this.stdRatedSuppilersUmmAlQuwainAED = stdRatedSuppilersUmmAlQuwainAED;
	}
	public String getStdRatedSuppilersFujairahAED() {
		return stdRatedSuppilersFujairahAED;
	}
	public void setStdRatedSuppilersFujairahAED(String stdRatedSuppilersFujairahAED) {
		this.stdRatedSuppilersFujairahAED = stdRatedSuppilersFujairahAED;
	}
	public String getStdRatedSuppilersSharjahVatAmount() {
		return stdRatedSuppilersSharjahVatAmount;
	}
	public void setStdRatedSuppilersSharjahVatAmount(String stdRatedSuppilersSharjahVatAmount) {
		this.stdRatedSuppilersSharjahVatAmount = stdRatedSuppilersSharjahVatAmount;
	}
	public String getStdRatedSuppilersAjmanVatAmount() {
		return stdRatedSuppilersAjmanVatAmount;
	}
	public void setStdRatedSuppilersAjmanVatAmount(String stdRatedSuppilersAjmanVatAmount) {
		this.stdRatedSuppilersAjmanVatAmount = stdRatedSuppilersAjmanVatAmount;
	}
	public String getStdRatedSuppilersUmmAlQuwainVatAmount() {
		return stdRatedSuppilersUmmAlQuwainVatAmount;
	}
	public void setStdRatedSuppilersUmmAlQuwainVatAmount(String stdRatedSuppilersUmmAlQuwainVatAmount) {
		this.stdRatedSuppilersUmmAlQuwainVatAmount = stdRatedSuppilersUmmAlQuwainVatAmount;
	}
	public String getStdRatedSuppilersFujairahVatAmount() {
		return stdRatedSuppilersFujairahVatAmount;
	}
	public void setStdRatedSuppilersFujairahVatAmount(String stdRatedSuppilersFujairahVatAmount) {
		this.stdRatedSuppilersFujairahVatAmount = stdRatedSuppilersFujairahVatAmount;
	}
	public String getStdRatedExpensesAED() {
		return stdRatedExpensesAED;
	}
	public void setStdRatedExpensesAED(String stdRatedExpensesAED) {
		this.stdRatedExpensesAED = stdRatedExpensesAED;
	}
	public String getSupplierReverseChargeProAED() {
		return supplierReverseChargeProAED;
	}
	public void setSupplierReverseChargeProAED(String supplierReverseChargeProAED) {
		this.supplierReverseChargeProAED = supplierReverseChargeProAED;
	}
	public String getStdRatedExpensesVatAmount() {
		return stdRatedExpensesVatAmount;
	}
	public void setStdRatedExpensesVatAmount(String stdRatedExpensesVatAmount) {
		this.stdRatedExpensesVatAmount = stdRatedExpensesVatAmount;
	}
	public String getSupplierReverseChargeProVatAmount() {
		return supplierReverseChargeProVatAmount;
	}
	public void setSupplierReverseChargeProVatAmount(String supplierReverseChargeProVatAmount) {
		this.supplierReverseChargeProVatAmount = supplierReverseChargeProVatAmount;
	}
	public Double getStdAEDamountTotal() {
		return stdAEDamountTotal;
	}
	public void setStdAEDamountTotal(Double stdAEDamountTotal) {
		this.stdAEDamountTotal = stdAEDamountTotal;
	}
	public Double getStdVATamountTotal() {
		return stdVATamountTotal;
	}
	public void setStdVATamountTotal(Double stdVATamountTotal) {
		this.stdVATamountTotal = stdVATamountTotal;
	}
	public Double getStdExpensesAEDTotal() {
		return stdExpensesAEDTotal;
	}
	public void setStdExpensesAEDTotal(Double stdExpensesAEDTotal) {
		this.stdExpensesAEDTotal = stdExpensesAEDTotal;
	}
	public Double getStdExpensesVATTotal() {
		return stdExpensesVATTotal;
	}
	public void setStdExpensesVATTotal(Double stdExpensesVATTotal) {
		this.stdExpensesVATTotal = stdExpensesVATTotal;
	}
	public String getStdRatedSuppilersAbuDhabiAED() {
		return stdRatedSuppilersAbuDhabiAED;
	}
	public void setStdRatedSuppilersAbuDhabiAED(String stdRatedSuppilersAbuDhabiAED) {
		this.stdRatedSuppilersAbuDhabiAED = stdRatedSuppilersAbuDhabiAED;
	}
	public String getStdRatedSuppilersDubaiAED() {
		return stdRatedSuppilersDubaiAED;
	}
	public void setStdRatedSuppilersDubaiAED(String stdRatedSuppilersDubaiAED) {
		this.stdRatedSuppilersDubaiAED = stdRatedSuppilersDubaiAED;
	}
	public String getStdRatedSuppilersAbuDhabiVatAmount() {
		return stdRatedSuppilersAbuDhabiVatAmount;
	}
	public void setStdRatedSuppilersAbuDhabiVatAmount(String stdRatedSuppilersAbuDhabiVatAmount) {
		this.stdRatedSuppilersAbuDhabiVatAmount = stdRatedSuppilersAbuDhabiVatAmount;
	}
	public String getStdRatedSuppilersDubaiVatAmount() {
		return stdRatedSuppilersDubaiVatAmount;
	}
	public void setStdRatedSuppilersDubaiVatAmount(String stdRatedSuppilersDubaiVatAmount) {
		this.stdRatedSuppilersDubaiVatAmount = stdRatedSuppilersDubaiVatAmount;
	}
	public String getStdReverseChargeAED() {
		return stdReverseChargeAED;
	}
	public void setStdReverseChargeAED(String stdReverseChargeAED) {
		this.stdReverseChargeAED = stdReverseChargeAED;
	}
	public String getStdZeroChargeAED() {
		return stdZeroChargeAED;
	}
	public void setStdZeroChargeAED(String stdZeroChargeAED) {
		this.stdZeroChargeAED = stdZeroChargeAED;
	}
	public String getStdReverseChargeVatAmount() {
		return stdReverseChargeVatAmount;
	}
	public void setStdReverseChargeVatAmount(String stdReverseChargeVatAmount) {
		this.stdReverseChargeVatAmount = stdReverseChargeVatAmount;
	}
	public String getStdZeroChargeVatAmount() {
		return stdZeroChargeVatAmount;
	}
	public void setStdZeroChargeVatAmount(String stdZeroChargeVatAmount) {
		this.stdZeroChargeVatAmount = stdZeroChargeVatAmount;
	}

	
	private String supplierZreoRateAED;
	private String supplierZreoRateVatAmount;





	public String getSupplierZreoRateAED() {
		return supplierZreoRateAED;
	}
	public void setSupplierZreoRateAED(String supplierZreoRateAED) {
		this.supplierZreoRateAED = supplierZreoRateAED;
	}
	public String getSupplierZreoRateVatAmount() {
		return supplierZreoRateVatAmount;
	}
	public void setSupplierZreoRateVatAmount(String supplierZreoRateVatAmount) {
		this.supplierZreoRateVatAmount = supplierZreoRateVatAmount;
	}
	
    private String netPayable;      
    private String finalizedBy;      

    public String getNetPayable()              { return netPayable; }
    public void   setNetPayable(String v)      { this.netPayable = v; }

    public String getFinalizedBy()             { return finalizedBy; }
    public void   setFinalizedBy(String v)     { this.finalizedBy = v; }
	
    public String getMonthYear() {
		return monthYear;
	}
	public void setMonthYear(String monthYear) {
		this.monthYear = monthYear;
	}


	public String getCompanyCode() {
		return companyCode;
	}
	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}


	private String monthYear;
    private String companyCode;
    private String section;

    public String getSection()             { return section; }
    public void   setSection(String section) { this.section = section; }

    private String docNo;
    private String outputVat;
    private String inputVat;
    private String paymentVoucher;
     private String finalizedOn;
    private String status;

    // netPayable already added in previous step

    public String getDocNo()                          { return docNo; }
    public void   setDocNo(String docNo)              { this.docNo = docNo; }

    public String getOutputVat()                      { return outputVat; }
    public void   setOutputVat(String outputVat)      { this.outputVat = outputVat; }

    public String getInputVat()                       { return inputVat; }
    public void   setInputVat(String inputVat)        { this.inputVat = inputVat; }

    public String getPaymentVoucher()                 { return paymentVoucher; }
    public void   setPaymentVoucher(String v)         { this.paymentVoucher = v; }

    public String getFinalizedOn()                    { return finalizedOn; }
    public void   setFinalizedOn(String finalizedOn)  { this.finalizedOn = finalizedOn; }

    public String getStatus()                         { return status; }
    public void   setStatus(String status)            { this.status = status; }
}
