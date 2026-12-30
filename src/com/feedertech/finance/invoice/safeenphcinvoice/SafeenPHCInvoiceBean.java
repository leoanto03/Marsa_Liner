package com.feedertech.finance.invoice.safeenphcinvoice;

import java.util.ArrayList;
import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;
import com.feedertech.common.model.UserRightsProperties;

@AuditLoggableType(tableName = "phc_invoice_hdr", formCode = "F0259")
public class SafeenPHCInvoiceBean extends UserRightsProperties {

	private String flag;
	private String PHCInvoiceCode;
	private String PHCInvoiceDate;
	private String validPHCInvoiceDate;
	private String displaySignName;
	private String acctName;
	private String acctHeadCode;
	private String payerAcctCode;
	private String accountName;
	private String currencyCode;
	private double exgRate;
	private double exchangeRate;
	private double payerExRate;
	private String currFrom;
	private String currTo;
	private String mloName;
	private String approvedSign;
	private String invoiceNo;
	private String fInvoiceNo;
	private String invoiceNumber;
	private String invoiceDate;
	private String approveStatus;
	private String location;
	private double creditAmount;
	private double creditAmountUSD;
	private String company;
	private String narration;
	private String companyCode;
	private String vesselName;
	private String bcamountWords;
	private String tcamountWords;
	private String payerAmountWords;
	private String payerPHC;
	private String senddate;

	private String companyCurrency;
	private String payerCurrency;
	private String rejectedRemarks;
	private double totaltc;
	private double totalbc;
	private double totalPayer;
	private double totalBCAmount;
	private double totalTCAmount;
	private double totalPayerAmount;
	private String status;
	private ArrayList<SafeenPHCInvoiceDetailBean> credittables;
	private ArrayList<SafeenPHCInvoiceDetailBean> doorOpenTable;
	private ArrayList<SafeenPHCInvoiceDetailBean> phcDtltables;
	private List<SafeenPHCInvoiceBean> acctHeadList;
	private List<SafeenPHCInvoiceBean> invoiceList;
	private List<SafeenPHCInvoiceBean> customerList;
	private List<SafeenPHCInvoiceBean> blList;
	private List<SafeenPHCInvoiceDetailBean> slotMsgList;
	private List<SafeenPHCInvoiceDetailBean> phcInvQtyDescList;

	private String id;
	private String text;
	private String quotationNo;
	private String customerCode;
	private String customerName;
	// code added for phc

	private double totalBCFee;
	private double totalTCFee;
	private double feeRate;
	private String noOfBill;
	private String feeType;

	private String mlo;
	private String pol;
	private String vessel;
	private String voyage;
	private String pod;
	private String pot;
	private String polISOCode;
	private String podISOCode;
	private String blNo;
	private boolean isSucess;

	private String payerAddress;
	private String payerAddress1;
	private String payerFaxNo;
	private String payerTelNo;

	private String companyAddress;
	private String companyPhoneNo;
	private String companyFaxNo;
	private String companyEmail;
	private String locationName;
	
	private String slotStatus;

	private String paymentCenter;
	private String invCreatedUser;
	private String payerForIndiaBankDetails;
	
	private int m20;
	private int m40;
	private int m45;
	private int d20;
	private int d40;
	private int d45;
	private int r20;
	private int r40;
	private int oog20;
	private int oog40;
	private int ri20;
	private int ri40;
	private int mh40;
	private int dh40;
	private int rh40;
	private int di20;
	private int di40;
	private int mi20;
	private int mi40;
	private int im20;
	private int im40;
	private int flexi20;
	private int flexi40;
	private int total20;
	private int total40;
	private String fpod;
	private String shipment;
	private String disChargeIncluded;
	private String sailingdt;
	private String polSeq;
	private String podSeq;
	private String payerAddrs;
	private String payerCountry;
	private int totContainers;
	private String sectorId;
	private String sectorCode;
	private String sectorName;
	private String sailingDate;
	private String supplierCode;
	private String cfPayer;
	private String dtlSlNo;
	
	private String isLast;
	
	@AuditLoggable(fieldName = "invoice_no", displayName = "Invoice No")
	public String getPHCInvoiceCode() {
		return PHCInvoiceCode;
	}

	public void setPHCInvoiceCode(String pHCInvoiceCode) {
		PHCInvoiceCode = pHCInvoiceCode;
	}

	@AuditLoggable(fieldName = "invoice_dt", displayName = "Invoice Date")
	public String getPHCInvoiceDate() {
		return PHCInvoiceDate;
	}

	public void setPHCInvoiceDate(String pHCInvoiceDate) {
		PHCInvoiceDate = pHCInvoiceDate;
	}

	public String getValidPHCInvoiceDate() {
		return validPHCInvoiceDate;
	}

	public void setValidPHCInvoiceDate(String validPHCInvoiceDate) {
		this.validPHCInvoiceDate = validPHCInvoiceDate;
	}

	public String getDisplaySignName() {
		return displaySignName;
	}

	public void setDisplaySignName(String displaySignName) {
		this.displaySignName = displaySignName;
	}

	public String getAcctName() {
		return acctName;
	}

	public void setAcctName(String acctName) {
		this.acctName = acctName;
	}

	public String getAcctHeadCode() {
		return acctHeadCode;
	}

	public void setAcctHeadCode(String acctHeadCode) {
		this.acctHeadCode = acctHeadCode;
	}

	@AuditLoggable(fieldName = "payer_acct_code", displayName = "Payer Acct Code")
	public String getPayerAcctCode() {
		return payerAcctCode;
	}

	public void setPayerAcctCode(String payerAcctCode) {
		this.payerAcctCode = payerAcctCode;
	}

	@AuditLoggable(fieldName = "Account Name", displayName = "Account Name")
	public String getAccountName() {
		return accountName;
	}

	public void setAccountName(String accountName) {
		this.accountName = accountName;
	}

	public String getCurrencyCode() {
		return currencyCode;
	}

	public void setCurrencyCode(String currencyCode) {
		this.currencyCode = currencyCode;
	}

	public double getExgRate() {
		return exgRate;
	}

	public void setExgRate(double exgRate) {
		this.exgRate = exgRate;
	}

	@AuditLoggable(fieldName = "exchage_rate", displayName = "Exchange Rate")
	public double getExchangeRate() {
		return exchangeRate;
	}

	public void setExchangeRate(double exchangeRate) {
		this.exchangeRate = exchangeRate;
	}

	public String getCurrFrom() {
		return currFrom;
	}

	public void setCurrFrom(String currFrom) {
		this.currFrom = currFrom;
	}

	public String getCurrTo() {
		return currTo;
	}

	public void setCurrTo(String currTo) {
		this.currTo = currTo;
	}

	public String getMloName() {
		return mloName;
	}

	public void setMloName(String mloName) {
		this.mloName = mloName;
	}

	public String getApprovedSign() {
		return approvedSign;
	}

	public void setApprovedSign(String approvedSign) {
		this.approvedSign = approvedSign;
	}

	public String getInvoiceNo() {
		return invoiceNo;
	}

	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}

	public String getInvoiceNumber() {
		return invoiceNumber;
	}

	public void setInvoiceNumber(String invoiceNumber) {
		this.invoiceNumber = invoiceNumber;
	}

	public String getInvoiceDate() {
		return invoiceDate;
	}

	public void setInvoiceDate(String invoiceDate) {
		this.invoiceDate = invoiceDate;
	}

	public String getApproveStatus() {
		return approveStatus;
	}

	public void setApproveStatus(String approveStatus) {
		this.approveStatus = approveStatus;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public double getCreditAmount() {
		return creditAmount;
	}

	public void setCreditAmount(double creditAmount) {
		this.creditAmount = creditAmount;
	}

	public double getCreditAmountUSD() {
		return creditAmountUSD;
	}

	public void setCreditAmountUSD(double creditAmountUSD) {
		this.creditAmountUSD = creditAmountUSD;
	}

	@AuditLoggable(fieldName = "company_name", displayName = "Company Name")
	public String getCompany() {
		return company;
	}

	public void setCompany(String company) {
		this.company = company;
	}

	public String getNarration() {
		return narration;
	}

	public void setNarration(String narration) {
		this.narration = narration;
	}

	@AuditLoggable(fieldName = "company_code", displayName = "Company Code")
	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	@AuditLoggable(fieldName = "vessel_name", displayName = "Vessel Name")
	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	public String getBcamountWords() {
		return bcamountWords;
	}

	public void setBcamountWords(String bcamountWords) {
		this.bcamountWords = bcamountWords;
	}

	public String getTcamountWords() {
		return tcamountWords;
	}

	public void setTcamountWords(String tcamountWords) {
		this.tcamountWords = tcamountWords;
	}

	@AuditLoggable(fieldName = "currency", displayName = "Currency")
	public String getCompanyCurrency() {
		return companyCurrency;
	}

	public void setCompanyCurrency(String companyCurrency) {
		this.companyCurrency = companyCurrency;
	}

	public String getRejectedRemarks() {
		return rejectedRemarks;
	}

	public void setRejectedRemarks(String rejectedRemarks) {
		this.rejectedRemarks = rejectedRemarks;
	}

	public double getTotaltc() {
		return totaltc;
	}

	public void setTotaltc(double totaltc) {
		this.totaltc = totaltc;
	}

	public double getTotalbc() {
		return totalbc;
	}

	public void setTotalbc(double totalbc) {
		this.totalbc = totalbc;
	}

	public double getTotalBCAmount() {
		return totalBCAmount;
	}

	public void setTotalBCAmount(double totalBCAmount) {
		this.totalBCAmount = totalBCAmount;
	}

	public double getTotalTCAmount() {
		return totalTCAmount;
	}

	public void setTotalTCAmount(double totalTCAmount) {
		this.totalTCAmount = totalTCAmount;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public ArrayList<SafeenPHCInvoiceDetailBean> getCredittables() {
		return credittables;
	}

	public void setCredittables(ArrayList<SafeenPHCInvoiceDetailBean> credittables) {
		this.credittables = credittables;
	}

	public List<SafeenPHCInvoiceBean> getAcctHeadList() {
		return acctHeadList;
	}

	public void setAcctHeadList(List<SafeenPHCInvoiceBean> acctHeadList) {
		this.acctHeadList = acctHeadList;
	}

	public List<SafeenPHCInvoiceBean> getInvoiceList() {
		return invoiceList;
	}

	public void setInvoiceList(List<SafeenPHCInvoiceBean> invoiceList) {
		this.invoiceList = invoiceList;
	}

	public List<SafeenPHCInvoiceBean> getCustomerList() {
		return customerList;
	}

	public void setCustomerList(List<SafeenPHCInvoiceBean> customerList) {
		this.customerList = customerList;
	}

	public List<SafeenPHCInvoiceBean> getBlList() {
		return blList;
	}

	public void setBlList(List<SafeenPHCInvoiceBean> blList) {
		this.blList = blList;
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

	@AuditLoggable(fieldName = "customer_code", displayName = "Customer Code")
	public String getCustomerCode() {
		return customerCode;
	}

	public void setCustomerCode(String customerCode) {
		this.customerCode = customerCode;
	}

	public double getTotalBCFee() {
		return totalBCFee;
	}

	public void setTotalBCFee(double totalBCFee) {
		this.totalBCFee = totalBCFee;
	}

	public double getTotalTCFee() {
		return totalTCFee;
	}

	public void setTotalTCFee(double totalTCFee) {
		this.totalTCFee = totalTCFee;
	}

	public double getFeeRate() {
		return feeRate;
	}

	public void setFeeRate(double feeRate) {
		this.feeRate = feeRate;
	}

	@AuditLoggable(fieldName = "no_of_bill", displayName = "No Of Bill")
	public String getNoOfBill() {
		return noOfBill;
	}

	public void setNoOfBill(String noOfBill) {
		this.noOfBill = noOfBill;
	}

	@AuditLoggable(fieldName = "fee_type", displayName = "Fee Type")
	public String getFeeType() {
		return feeType;
	}

	public void setFeeType(String feeType) {
		this.feeType = feeType;
	}

	@AuditLoggable(fieldName = "pol", displayName = "POL")
	public String getPol() {
		return pol;
	}

	public void setPol(String pol) {
		this.pol = pol;
	}

	@AuditLoggable(fieldName = "Vessel_code", displayName = "Vessel Code")
	public String getVessel() {
		return vessel;
	}

	public void setVessel(String vessel) {
		this.vessel = vessel;
	}

	@AuditLoggable(fieldName = "voyage", displayName = "Voyage")
	public String getVoyage() {
		return voyage;
	}

	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}

	@AuditLoggable(fieldName = "pod", displayName = "POD")
	public String getPod() {
		return pod;
	}

	public void setPod(String pod) {
		this.pod = pod;
	}

	public String getPot() {
		return pot;
	}

	public void setPot(String pot) {
		this.pot = pot;
	}

	public String getBlNo() {
		return blNo;
	}

	public void setBlNo(String blNo) {
		this.blNo = blNo;
	}

	public boolean isSucess() {
		return isSucess;
	}

	public void setSucess(boolean isSucess) {
		this.isSucess = isSucess;
	}

	public String getPayerAddress() {
		return payerAddress;
	}

	public String getPayerAddress1() {
		return payerAddress1;
	}

	public String getPayerFaxNo() {
		return payerFaxNo;
	}

	public String getPayerTelNo() {
		return payerTelNo;
	}

	public void setPayerAddress(String payerAddress) {
		this.payerAddress = payerAddress;
	}

	public void setPayerAddress1(String payerAddress1) {
		this.payerAddress1 = payerAddress1;
	}

	public void setPayerFaxNo(String payerFaxNo) {
		this.payerFaxNo = payerFaxNo;
	}

	public void setPayerTelNo(String payerTelNo) {
		this.payerTelNo = payerTelNo;
	}

	public String getCompanyAddress() {
		return companyAddress;
	}

	public String getCompanyPhoneNo() {
		return companyPhoneNo;
	}

	public String getCompanyFaxNo() {
		return companyFaxNo;
	}

	public String getCompanyEmail() {
		return companyEmail;
	}

	public void setCompanyAddress(String companyAddress) {
		this.companyAddress = companyAddress;
	}

	public void setCompanyPhoneNo(String companyPhoneNo) {
		this.companyPhoneNo = companyPhoneNo;
	}

	public void setCompanyFaxNo(String companyFaxNo) {
		this.companyFaxNo = companyFaxNo;
	}

	public void setCompanyEmail(String companyEmail) {
		this.companyEmail = companyEmail;
	}

	public String getMlo() {
		return mlo;
	}

	public void setMlo(String mlo) {
		this.mlo = mlo;
	}

	public List<SafeenPHCInvoiceDetailBean> getSlotMsgList() {
		return slotMsgList;
	}

	public void setSlotMsgList(List<SafeenPHCInvoiceDetailBean> slotMsgList) {
		this.slotMsgList = slotMsgList;
	}

	public String getLocationName() {
		return locationName;
	}

	public void setLocationName(String locationName) {
		this.locationName = locationName;
	}

	public List<SafeenPHCInvoiceDetailBean> getPhcInvQtyDescList() {
		return phcInvQtyDescList;
	}

	public void setPhcInvQtyDescList(List<SafeenPHCInvoiceDetailBean> phcInvQtyDescList) {
		this.phcInvQtyDescList = phcInvQtyDescList;
	}

	@AuditLoggable(fieldName = "customer_name", displayName = "Customer Name")
	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getPaymentCenter() {
		return paymentCenter;
	}

	public void setPaymentCenter(String paymentCenter) {
		this.paymentCenter = paymentCenter;
	}

	public ArrayList<SafeenPHCInvoiceDetailBean> getPhcDtltables() {
		return phcDtltables;
	}

	public void setPhcDtltables(ArrayList<SafeenPHCInvoiceDetailBean> phcDtltables) {
		this.phcDtltables = phcDtltables;
	}

	public String getPolISOCode() {
		return polISOCode;
	}

	public String getPodISOCode() {
		return podISOCode;
	}

	public void setPolISOCode(String polISOCode) {
		this.polISOCode = polISOCode;
	}

	public void setPodISOCode(String podISOCode) {
		this.podISOCode = podISOCode;
	}

	public String getSlotStatus() {
		return slotStatus;
	}

	public void setSlotStatus(String slotStatus) {
		this.slotStatus = slotStatus;
	}

	public String getInvCreatedUser() {
		return invCreatedUser;
	}

	public void setInvCreatedUser(String invCreatedUser) {
		this.invCreatedUser = invCreatedUser;
	}

	public String getFlag() {
		return flag;
	}

	public void setFlag(String flag) {
		this.flag = flag;
	}

	public String getPayerForIndiaBankDetails() {
		return payerForIndiaBankDetails;
	}

	public void setPayerForIndiaBankDetails(String payerForIndiaBankDetails) {
		this.payerForIndiaBankDetails = payerForIndiaBankDetails;
	}

	public int getM20() {
		return m20;
	}

	public void setM20(int m20) {
		this.m20 = m20;
	}

	public int getM40() {
		return m40;
	}

	public void setM40(int m40) {
		this.m40 = m40;
	}

	public int getM45() {
		return m45;
	}

	public void setM45(int m45) {
		this.m45 = m45;
	}

	public int getD20() {
		return d20;
	}

	public void setD20(int d20) {
		this.d20 = d20;
	}

	public int getD40() {
		return d40;
	}

	public void setD40(int d40) {
		this.d40 = d40;
	}

	public int getD45() {
		return d45;
	}

	public void setD45(int d45) {
		this.d45 = d45;
	}

	public int getR20() {
		return r20;
	}

	public void setR20(int r20) {
		this.r20 = r20;
	}

	public int getR40() {
		return r40;
	}

	public void setR40(int r40) {
		this.r40 = r40;
	}

	public int getOog20() {
		return oog20;
	}

	public void setOog20(int oog20) {
		this.oog20 = oog20;
	}

	public int getOog40() {
		return oog40;
	}

	public void setOog40(int oog40) {
		this.oog40 = oog40;
	}

	public int getRi20() {
		return ri20;
	}

	public void setRi20(int ri20) {
		this.ri20 = ri20;
	}

	public int getRi40() {
		return ri40;
	}

	public void setRi40(int ri40) {
		this.ri40 = ri40;
	}

	public int getMh40() {
		return mh40;
	}

	public void setMh40(int mh40) {
		this.mh40 = mh40;
	}

	public int getDh40() {
		return dh40;
	}

	public void setDh40(int dh40) {
		this.dh40 = dh40;
	}

	public int getRh40() {
		return rh40;
	}

	public void setRh40(int rh40) {
		this.rh40 = rh40;
	}

	public int getDi20() {
		return di20;
	}

	public void setDi20(int di20) {
		this.di20 = di20;
	}

	public int getDi40() {
		return di40;
	}

	public void setDi40(int di40) {
		this.di40 = di40;
	}

	public int getMi20() {
		return mi20;
	}

	public void setMi20(int mi20) {
		this.mi20 = mi20;
	}

	public int getMi40() {
		return mi40;
	}

	public void setMi40(int mi40) {
		this.mi40 = mi40;
	}

	public int getIm20() {
		return im20;
	}

	public void setIm20(int im20) {
		this.im20 = im20;
	}

	public int getIm40() {
		return im40;
	}

	public void setIm40(int im40) {
		this.im40 = im40;
	}

	public int getFlexi20() {
		return flexi20;
	}

	public void setFlexi20(int flexi20) {
		this.flexi20 = flexi20;
	}

	public int getFlexi40() {
		return flexi40;
	}

	public void setFlexi40(int flexi40) {
		this.flexi40 = flexi40;
	}

	public int getTotal20() {
		return total20;
	}

	public void setTotal20(int total20) {
		this.total20 = total20;
	}

	public int getTotal40() {
		return total40;
	}

	public void setTotal40(int total40) {
		this.total40 = total40;
	}

	public String getFpod() {
		return fpod;
	}

	public void setFpod(String fpod) {
		this.fpod = fpod;
	}

	public String getShipment() {
		return shipment;
	}

	public void setShipment(String shipment) {
		this.shipment = shipment;
	}

	public String getSailingdt() {
		return sailingdt;
	}

	public void setSailingdt(String sailingdt) {
		this.sailingdt = sailingdt;
	}

	public String getPolSeq() {
		return polSeq;
	}

	public void setPolSeq(String polSeq) {
		this.polSeq = polSeq;
	}

	public String getPodSeq() {
		return podSeq;
	}

	public void setPodSeq(String podSeq) {
		this.podSeq = podSeq;
	}

	public String getPayerAddrs() {
		return payerAddrs;
	}

	public void setPayerAddrs(String payerAddrs) {
		this.payerAddrs = payerAddrs;
	}

	public String getPayerCountry() {
		return payerCountry;
	}

	public void setPayerCountry(String payerCountry) {
		this.payerCountry = payerCountry;
	}

	public int getTotContainers() {
		return totContainers;
	}

	public void setTotContainers(int totContainers) {
		this.totContainers = totContainers;
	}

	public String getSectorId() {
		return sectorId;
	}

	public void setSectorId(String sectorId) {
		this.sectorId = sectorId;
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

	public ArrayList<SafeenPHCInvoiceDetailBean> getDoorOpenTable() {
		return doorOpenTable;
	}

	public void setDoorOpenTable(ArrayList<SafeenPHCInvoiceDetailBean> doorOpenTable) {
		this.doorOpenTable = doorOpenTable;
	}

	public String getPayerPHC() {
		return payerPHC;
	}

	public void setPayerPHC(String payerPHC) {
		this.payerPHC = payerPHC;
	}

	public String getQuotationNo() {
		return quotationNo;
	}

	public void setQuotationNo(String quotationNo) {
		this.quotationNo = quotationNo;
	}


	public String getDisChargeIncluded() {
		return disChargeIncluded;
	}

	public void setDisChargeIncluded(String disChargeIncluded) {
		this.disChargeIncluded = disChargeIncluded;
	}
	
	public String getSailingDate() {
		return sailingDate;
	}

	public void setSailingDate(String sailingDate) {
		this.sailingDate = sailingDate;
	}

	public String getSupplierCode() {
		return supplierCode;
	}

	public void setSupplierCode(String supplierCode) {
		this.supplierCode = supplierCode;
	}
	
	public String getSenddate() {
		return senddate;
	}

	public void setSenddate(String senddate) {
		this.senddate = senddate;
	}

	public String getCfPayer() {
		return cfPayer;
	}

	public void setCfPayer(String cfPayer) {
		this.cfPayer = cfPayer;
	}

	public String getPayerCurrency() {
		return payerCurrency;
	}

	public void setPayerCurrency(String payerCurrency) {
		this.payerCurrency = payerCurrency;
	}

	public double getTotalPayer() {
		return totalPayer;
	}

	public void setTotalPayer(double totalPayer) {
		this.totalPayer = totalPayer;
	}

	public double getTotalPayerAmount() {
		return totalPayerAmount;
	}

	public void setTotalPayerAmount(double totalPayerAmount) {
		this.totalPayerAmount = totalPayerAmount;
	}

	public String getPayerAmountWords() {
		return payerAmountWords;
	}

	public void setPayerAmountWords(String payerAmountWords) {
		this.payerAmountWords = payerAmountWords;
	}

	public double getPayerExRate() {
		return payerExRate;
	}

	public void setPayerExRate(double payerExRate) {
		this.payerExRate = payerExRate;
	}

	public String getfInvoiceNo() {
		return fInvoiceNo;
	}

	public void setfInvoiceNo(String fInvoiceNo) {
		this.fInvoiceNo = fInvoiceNo;
	}

	public String getDtlSlNo() {
		return dtlSlNo;
	}

	public void setDtlSlNo(String dtlSlNo) {
		this.dtlSlNo = dtlSlNo;
	}

	public String getIsLast() {
		return isLast;
	}

	public void setIsLast(String isLast) {
		this.isLast = isLast;
	}

	private String loadingNo;
	private String voyageId;
	private String customer;
	private String mloCode;
	private String leg;
	private String originalbl;
	private String bookdtlid;
	private String service;
	private String slNo;
	private String remarks;
	private String payer;
	private String payerName;
	private int totEmpty;
	private int totCount;
	private int totDg;
	private boolean isAvailable;
	private int docBl;
	private String payment;
	private String  podEta;
	private String billingTerms;
	private List<SafeenPHCInvoiceBean> quoteList;
	
	public String getPodEta() {
		return podEta;
	}
	public void setPodEta(String podEta) {
		this.podEta = podEta;
	}
	public String getLoadingNo() {
		return loadingNo;
	}
	public void setLoadingNo(String loadingNo) {
		this.loadingNo = loadingNo;
	}
	public String getVoyageId() {
		return voyageId;
	}
	public void setVoyageId(String voyageId) {
		this.voyageId = voyageId;
	}
	public String getCustomer() {
		return customer;
	}
	public void setCustomer(String customer) {
		this.customer = customer;
	}
	public String getMloCode() {
		return mloCode;
	}
	public void setMloCode(String mloCode) {
		this.mloCode = mloCode;
	}
	public String getLeg() {
		return leg;
	}
	public void setLeg(String leg) {
		this.leg = leg;
	}
	public String getOriginalbl() {
		return originalbl;
	}
	public void setOriginalbl(String originalbl) {
		this.originalbl = originalbl;
	}
	public String getBookdtlid() {
		return bookdtlid;
	}
	public void setBookdtlid(String bookdtlid) {
		this.bookdtlid = bookdtlid;
	}
	public String getService() {
		return service;
	}
	public void setService(String service) {
		this.service = service;
	}
	public String getSlNo() {
		return slNo;
	}
	public void setSlNo(String slNo) {
		this.slNo = slNo;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getPayer() {
		return payer;
	}
	public void setPayer(String payer) {
		this.payer = payer;
	}
	
	public int getTotEmpty() {
		return totEmpty;
	}
	public void setTotEmpty(int totEmpty) {
		this.totEmpty = totEmpty;
	}
	public int getTotCount() {
		return totCount;
	}
	public void setTotCount(int totCount) {
		this.totCount = totCount;
	}
	public boolean isAvailable() {
		return isAvailable;
	}
	public void setAvailable(boolean isAvailable) {
		this.isAvailable = isAvailable;
	}
	public int getDocBl() {
		return docBl;
	}
	public void setDocBl(int docBl) {
		this.docBl = docBl;
	}
	public int getTotDg() {
		return totDg;
	}
	public void setTotDg(int totDg) {
		this.totDg = totDg;
	}
	public String getPayment() {
		return payment;
	}
	public void setPayment(String payment) {
		this.payment = payment;
	}
	public List<SafeenPHCInvoiceBean> getQuoteList() {
		return quoteList;
	}
	public void setQuoteList(List<SafeenPHCInvoiceBean> quoteList) {
		this.quoteList = quoteList;
	}
	public String getPayerName() {
		return payerName;
	}
	public void setPayerName(String payerName) {
		this.payerName = payerName;
	}
	public String getBillingTerms() {
		return billingTerms;
	}
	public void setBillingTerms(String billingTerms) {
		this.billingTerms = billingTerms;
	}
	
	

	
}
