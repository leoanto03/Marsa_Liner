package com.feedertech.salesmktg.purchaseQuote;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;
import com.feedertech.salesmktg.quotation.QuotationFileBean;
@AuditLoggableType(tableName = "Purchase Quote", formCode = "F0221")
public class PurchaseQuoteBean implements Serializable {

	String quotationNo;
	String quotatondt;
	String mloName;
	String createDate;
	String remarks;
	String validFrom;
	String validTill;
	String sector;
	String portCode;
	String mloshtname;
	String pod;
	String pol;
	String mlo;
	String validTo;
	String surCode;
	String surName;
	String containerTypeId;
	String containerTypeName;
	String address;
	String mloCode;
	String payerCode;
	String payername;
	String sectorCode;
	String sectorName;
	String dataOfIssue;
	String dataOfIssues;
	String currencyCode;
	String paymentTerms;
	String paymentMode;
	String currency;
	String payerName;
	String exchangeRate;
	String vendor;
	ArrayList charges;
	ArrayList chargesDetails;
	ArrayList potList;
	Object mloObj;
	int qpp_id;
	String active;
	String pot;
	String transhipPort;
	String pot1;
	String pot2;
	boolean oneOff;
	String termsofshipment;
	List quotationList;
	List polList;
	List podList;
	List payerList;

	List mloList;
	private String editQuotationApproval;

	private String id;
	private String text;
	private String updationhistory;
	private String validRemarks;
	private String filename;
	private String customer;
	private String customerName;
	private String approved;
	private boolean veresk;
	private String createdby;
	private String createddt;
	private String modifiedby;
	private String modifieddt;
	private boolean isactive;
	private String voyage;
	private String vessel;
	private String quotationType;
	private String containerType;
	private List<QuotationFileBean> files;
	
	private Integer portSequence;
	private String companyCode;

private String approveby;
private String sailingDt;
private boolean prmoc;
private Boolean isEditable;
private boolean isGfs;
private String indiaPort;
private String message;
	private String approvedCharges;

	private String poliso;
	private String podiso;
	
	

	public String getContainerType() {
		return containerType;
	}

	public void setContainerType(String containerType) {
		this.containerType = containerType;
	}

	public String getPoliso() {
		return poliso;
	}

	public void setPoliso(String poliso) {
		this.poliso = poliso;
	}
	
	
	public boolean isGfs() {
	return isGfs;
}

public void setGfs(boolean isGfs) {
	this.isGfs = isGfs;
}

	@AuditLoggable(fieldName = "POT", displayName = "POT")
	public String getPot() {
		return pot;
	}

	public void setPot(String pot) {
		this.pot = pot;
	}
	@AuditLoggable(fieldName = "ACTIVE", displayName = "ACTIVE")
	public String getActive() {
		return active;
	}

	public void setActive(String active) {
		this.active = active;
	}

	public Object getMloObj() {
		return mloObj;
	}

	public void setMloObj(Object mloObj) {
		this.mloObj = mloObj;
	}

	ArrayList handson;

	public ArrayList getCharges() {
		return charges;
	}

	public void setCharges(ArrayList charges) {
		this.charges = charges;
	}

	public ArrayList getChargesDetails() {
		return chargesDetails;
	}

	public void setChargesDetails(ArrayList chargesDetails) {
		this.chargesDetails = chargesDetails;
	}

	public ArrayList getHandson() {
		return handson;
	}

	public void setHandson(ArrayList handson) {
		this.handson = handson;
	}
	@AuditLoggable(fieldName = "Currency", displayName = "Currency")
	public String getCurrencyCode() {
		return currencyCode;
	}

	public void setCurrencyCode(String currencyCode) {
		this.currencyCode = currencyCode;
	}
	@AuditLoggable(fieldName = "payment_terms", displayName = "Payement Terms")
	public String getPaymentTerms() {
		return paymentTerms;
	}

	public void setPaymentTerms(String paymentTerms) {
		this.paymentTerms = paymentTerms;
	}
	@AuditLoggable(fieldName = "PaymentMode", displayName = "PaymentMode")
	public String getPaymentMode() {
		return paymentMode;
	}

	public void setPaymentMode(String paymentMode) {
		this.paymentMode = paymentMode;
	}
	@AuditLoggable(fieldName = "PayerName", displayName = "PayerName")
	public String getPayerName() {
		return payerName;
	}

	public void setPayerName(String payerName) {
		this.payerName = payerName;
	}
	@AuditLoggable(fieldName = "rate", displayName = "Exchange Rate")

	public String getExchangeRate() {
		return exchangeRate;
	}

	public void setExchangeRate(String exchangeRate) {
		this.exchangeRate = exchangeRate;
	}

	@AuditLoggable(fieldName = "quotation_dt", displayName = "Date of issue")
	public String getDataOfIssue() {
		return dataOfIssue;
	}

	public void setDataOfIssue(String dataOfIssue) {
		this.dataOfIssue = dataOfIssue;
	}
	@AuditLoggable(fieldName = "QuotationNo", displayName = "QuotationNo")
	public String getQuotationNo() {
		return quotationNo;
	}

	public void setQuotationNo(String quotationNo) {
		this.quotationNo = quotationNo;
	}

	public String getQuotatondt() {
		return quotatondt;
	}

	public void setQuotatondt(String quotatondt) {
		this.quotatondt = quotatondt;
	}
	@AuditLoggable(fieldName = "mloName", displayName = "mloName")
	public String getMloName() {
		return mloName;
	}

	public void setMloName(String mloName) {
		this.mloName = mloName;
	}

	public String getCreateDate() {
		return createDate;
	}

	public void setCreateDate(String createDate) {
		this.createDate = createDate;
	}


	@AuditLoggable(fieldName = "remarks", displayName = "Remarks")

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	@AuditLoggable(fieldName = "valid_from", displayName = "Valid From")
	public String getValidFrom() {
		return validFrom;
	}

	public void setValidFrom(String validFrom) {
		this.validFrom = validFrom;
	}
	@AuditLoggable(fieldName = "ValidTill", displayName = "ValidTill")
	public String getValidTill() {
		return validTill;
	}

	public void setValidTill(String validTill) {
		this.validTill = validTill;
	}
	@AuditLoggable(fieldName = "sector", displayName = "sector")
	public String getSector() {
		return sector;
	}

	public void setSector(String sector) {
		this.sector = sector;
	}
	@AuditLoggable(fieldName = "portCode", displayName = "portCode")
	public String getPortCode() {
		return portCode;
	}

	public void setPortCode(String portCode) {
		this.portCode = portCode;
	}
	@AuditLoggable(fieldName = "mloshtname", displayName = "mloshtname")
	public String getMloshtname() {
		return mloshtname;
	}

	public void setMloshtname(String mloshtname) {
		this.mloshtname = mloshtname;
	}
	@AuditLoggable(fieldName = "pod", displayName = "Pod")
	public String getPod() {
		return pod;
	}

	public void setPod(String pod) {
		this.pod = pod;
	}
	@AuditLoggable(fieldName = "pol", displayName = "Pol")
	public String getPol() {
		return pol;
	}

	public void setPol(String pol) {
		this.pol = pol;
	}
	@AuditLoggable(fieldName = "mlo", displayName = "mlo")
	public String getMlo() {
		return mlo;
	}

	public void setMlo(String mlo) {
		this.mlo = mlo;
	}
	@AuditLoggable(fieldName = "valid_till", displayName = "Valid Till")
	public String getValidTo() {
		return validTo;
	}

	public void setValidTo(String validTo) {
		this.validTo = validTo;
	}
	@AuditLoggable(fieldName = "surCode", displayName = "surCode")
	public String getSurCode() {
		return surCode;
	}

	public void setSurCode(String surCode) {
		this.surCode = surCode;
	}
	@AuditLoggable(fieldName = "surName", displayName = "surName")
	public String getSurName() {
		return surName;
	}

	public void setSurName(String surName) {
		this.surName = surName;
	}

	public String getContainerTypeId() {
		return containerTypeId;
	}

	public void setContainerTypeId(String containerTypeId) {
		this.containerTypeId = containerTypeId;
	}

	public String getContainerTypeName() {
		return containerTypeName;
	}

	public void setContainerTypeName(String containerTypeName) {
		this.containerTypeName = containerTypeName;
	}
	@AuditLoggable(fieldName = "mloCode", displayName = "mloCode")
	public String getMloCode() {
		return mloCode;
	}

	public void setMloCode(String mloCode) {
		this.mloCode = mloCode;
	}
	@AuditLoggable(fieldName = "payerCode", displayName = "payerCode")
	public String getPayerCode() {
		return payerCode;
	}

	public void setPayerCode(String payerCode) {
		this.payerCode = payerCode;
	}
	@AuditLoggable(fieldName = "payername", displayName = "payername")
	public String getPayername() {
		return payername;
	}

	public void setPayername(String payername) {
		this.payername = payername;
	}
	@AuditLoggable(fieldName = "sectorCode", displayName = "sectorCode")
	public String getSectorCode() {
		return sectorCode;
	}

	public void setSectorCode(String sectorCode) {
		this.sectorCode = sectorCode;
	}
	@AuditLoggable(fieldName = "sector", displayName = "Service name")
	public String getSectorName() {
		return sectorName;
	}

	public void setSectorName(String sectorName) {
		this.sectorName = sectorName;
	}

	public int getQpp_id() {
		return qpp_id;
	}

	public void setQpp_id(int qpp_id) {
		this.qpp_id = qpp_id;
	}

	public String getTranshipPort() {
		return transhipPort;
	}

	public void setTranshipPort(String transhipPort) {
		this.transhipPort = transhipPort;
	}

	public String getPot1() {
		return pot1;
	}

	public void setPot1(String pot1) {
		this.pot1 = pot1;
	}

	public String getPot2() {
		return pot2;
	}

	public void setPot2(String pot2) {
		this.pot2 = pot2;
	}

	public String getDataOfIssues() {
		return dataOfIssues;
	}

	public void setDataOfIssues(String dataOfIssues) {
		this.dataOfIssues = dataOfIssues;
	}

	public boolean isOneOff() {
		return oneOff;
	}

	public void setOneOff(boolean oneOff) {
		this.oneOff = oneOff;
	}

	@AuditLoggable(fieldName = "terms_of_shipment", displayName = "Terms of Shipment")
	public String getTermsofshipment() {
		return termsofshipment;
	}

	public void setTermsofshipment(String termsofshipment) {
		this.termsofshipment = termsofshipment;
	}

	public ArrayList getPotList() {
		return potList;
	}

	public void setPotList(ArrayList potList) {
		this.potList = potList;
	}

	public List getQuotationList() {
		return quotationList;
	}

	public void setQuotationList(List quotationList) {
		this.quotationList = quotationList;
	}

	public List getPolList() {
		return polList;
	}

	public void setPolList(List polList) {
		this.polList = polList;
	}

	public List getPodList() {
		return podList;
	}

	public void setPodList(List podList) {
		this.podList = podList;
	}

	public List getPayerList() {
		return payerList;
	}

	public void setPayerList(List payerList) {
		this.payerList = payerList;
	}

	public List getMloList() {
		return mloList;
	}

	public void setMloList(List mloList) {
		this.mloList = mloList;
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
		@AuditLoggable(fieldName = "vendor_id", displayName = "Vendor")
	public String getVendor() {
		return vendor;
	}

	public void setVendor(String vendor) {
		this.vendor = vendor;
	}

	@AuditLoggable(fieldName = "currency", displayName = "Currency")

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	/**
	 * @return the updationhistory
	 */
	public String getUpdationhistory() {
		return updationhistory;
	}

	/**
	 * @param updationhistory
	 *            the updationhistory to set
	 */
	public void setUpdationhistory(String updationhistory) {
		this.updationhistory = updationhistory;
	}

	/**
	 * @return the validRemarks
	 */
	public String getValidRemarks() {
		return validRemarks;
	}

	/**
	 * @param validRemarks
	 *            the validRemarks to set
	 */
	public void setValidRemarks(String validRemarks) {
		this.validRemarks = validRemarks;
	}

	public String getFilename() {
		return filename;
	}

	public void setFilename(String filename) {
		this.filename = filename;
	}
	@AuditLoggable(fieldName = "Customer", displayName = "Customer")
	public String getCustomer() {
		return customer;
	}

	public void setCustomer(String customer) {
		this.customer = customer;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getApproved() {
		return approved;
	}

	public void setApproved(String approved) {
		this.approved = approved;
	}
	@AuditLoggable(fieldName = "veresk", displayName = "veresk")
	public boolean isVeresk() {
		return veresk;
	}

	public void setVeresk(boolean veresk) {
		this.veresk = veresk;
	}

	public String getCreatedby() {
		return createdby;
	}

	public void setCreatedby(String createdby) {
		this.createdby = createdby;
	}

	public String getCreateddt() {
		return createddt;
	}

	public void setCreateddt(String createddt) {
		this.createddt = createddt;
	}

	public String getModifiedby() {
		return modifiedby;
	}

	public void setModifiedby(String modifiedby) {
		this.modifiedby = modifiedby;
	}

	public String getModifieddt() {
		return modifieddt;
	}

	public void setModifieddt(String modifieddt) {
		this.modifieddt = modifieddt;
	}

	public boolean isIsactive() {
		return isactive;
	}

	public void setIsactive(boolean isactive) {
		this.isactive = isactive;
	}
	@AuditLoggable(fieldName = "VOYAGE", displayName = "VOYAGE")
	public String getVoyage() {
		return voyage;
	}

	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}
	@AuditLoggable(fieldName = "VESSEL", displayName = "VESSEL")
	public String getVessel() {
		return vessel;
	}

	public void setVessel(String vessel) {
		this.vessel = vessel;
	}
	@AuditLoggable(fieldName = "Quotation Type", displayName = "Quotation Type")
	public String getQuotationType() {
		return quotationType;
	}

	public void setQuotationType(String quotationType) {
		this.quotationType = quotationType;
	}

	public List<QuotationFileBean> getFiles() {
		return files;
	}

	public void setFiles(List<QuotationFileBean> files) {
		this.files = files;
	}

	public String getEditQuotationApproval() {
		return editQuotationApproval;
	}

	public void setEditQuotationApproval(String editQuotationApproval) {
		this.editQuotationApproval = editQuotationApproval;
	}

	public Integer getPortSequence() {
		return portSequence;
	}

	public void setPortSequence(Integer portSequence) {
		this.portSequence = portSequence;
	}

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public String getApproveby() {
		return approveby;
	}

	public void setApproveby(String approveby) {
		this.approveby = approveby;
	}

	public String getSailingDt() {
		return sailingDt;
	}

	public void setSailingDt(String sailingDt) {
		this.sailingDt = sailingDt;
	}
	@AuditLoggable(fieldName = "prmoc", displayName = "prmoc")

	public boolean isPrmoc() {
		return prmoc;
	}

	public void setPrmoc(boolean prmoc) {
		this.prmoc = prmoc;
	}

	public Boolean getIsEditable() {
		return isEditable;
	}

	public void setIsEditable(Boolean isEditable) {
		this.isEditable = isEditable;
	}

	public String getIndiaPort() {
		return indiaPort;
	}

	public void setIndiaPort(String indiaPort) {
		this.indiaPort = indiaPort;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String getApprovedCharges() {
		return approvedCharges;
	}

	public void setApprovedCharges(String approvedCharges) {
		this.approvedCharges = approvedCharges;
	}

	public String getPodiso() {
		return podiso;
	}

	public void setPodiso(String podiso) {
		this.podiso = podiso;
	}

	

}
