package com.feedertech.common.model;

import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;
import com.feedertech.finance.controlscreen.payer.PayerMasterCommDetail;


/*F0039*/

@AuditLoggableType(tableName = "PAYER_MASTER", formCode = "F0288")
public class PayerCustomMasterBean {
	private String customerName;
	private String address;
	private String area;
	private String countryName;
	private String location;
	private String salesPerson;
	private String  salesPersonName;
	private String faxNo;
	private String email;
	private String currency;
	private String bookingCntctPrsn;
	private String pricingCntctPrsn;
	private String operationsCntctPrsn;
	private String financeCntctPrsn;
	private String teleNumber;
	private boolean shipper;
	private boolean consignee;
	private boolean notifyParty;
	private boolean agreementParty;
	private boolean jVPartner;
	private String paymentCenter;
	private String active;
	private String slotOperator;
	private String emailBooking;
	private String emailPricing;
	private String emailOperations;
	private String emailFinance;
	private String blRelated;
	private String city;
	private String attachFileGroup;
	private String isVesselGrp;
	private String customerShortName;
	private String address1;
	private String typeofCustomer;
	private String telOfficeNum;
	private String telexNum;
	private Double crLimit;
	private String exchangeRate;
	private String bookingCntctPrsnEmail;
	private String pricingCntctPrsnEmail;
	private String operationsCntctPrsnEmail;
	private String financeCntctPrsnEmail;
	private String faxNum;
	private String customer_category;
	private String creditCustType;
	private String typeOfCustGrp;
	private String companyTypeGrp;
	private String controllingAgent;
	private List<CustomerDtlBean> customerVoyageList;
	private String shareOfRVC;
	private String slotSwap;
	private String costRevenueSpaceShare;
	private String deadFreight;
	private Double depositAmt;
	private String categoryWise;
	private String customerCode;
	private String payerCode;
	private String customerType;
	private String createdBy;
	private String createdDate;
	private String modifiedBy;
	private String modifiedDate;
	private String creditBlkStatus;
	private String creditBlockHidden;
	private String creditMloTypeHidden;
	private boolean edit;
	private String companyId;
	private String acctCode;
	private double outstandingLocal;
	private double outstandingUSD;
	private String paymentCountryName;
	private String customerTeus;
	private String customerTeusRank;
	private String customerAmount;
	private String customerRank;
	private String customerOutRank;
	private String customerOutAmount;
	private String creditGroupName;
	private String creditLimitAmt;
	private String creditLimitDays;
	private String creditRating;
	private String prevYear;
	private int leadId;
	private boolean leadStatus;
	private List<PayerMasterCommDetail> payerMasterCommDetails;
	private List<CustomMasterBean> connectedCustomerList;
	private String relatedParty;
	private String vatNo;
	
	private String payerType;
	private String oldremarks;
	private String remarks;
	private List<PayerCustomMasterBean> fileList;
	private List<PayerCustomMasterBean> files;
	private String filename;
	private String fileAttachment;
	private String legalapprove;
	
	private String tinNumber;
	private String idType;
	private String typeID;
	private String stateCode;
	private String postalCode;
	private String countryCode;
	private String cityName;
	
	
	public String getTinNumber() {
		return tinNumber;
	}


	public void setTinNumber(String tinNumber) {
		this.tinNumber = tinNumber;
	}


	public String getIdType() {
		return idType;
	}


	public void setIdType(String idType) {
		this.idType = idType;
	}


	public String getTypeID() {
		return typeID;
	}


	public void setTypeID(String typeID) {
		this.typeID = typeID;
	}


	public String getStateCode() {
		return stateCode;
	}


	public void setStateCode(String stateCode) {
		this.stateCode = stateCode;
	}


	public String getPostalCode() {
		return postalCode;
	}


	public void setPostalCode(String postalCode) {
		this.postalCode = postalCode;
	}


	public String getCountryCode() {
		return countryCode;
	}


	public void setCountryCode(String countryCode) {
		this.countryCode = countryCode;
	}


	public String getCityName() {
		return cityName;
	}


	public void setCityName(String cityName) {
		this.cityName = cityName;
	}


	public String getLegalapprove() {
		return legalapprove;
	}


	public void setLegalapprove(String legalapprove) {
		this.legalapprove = legalapprove;
	}


	public String getFileAttachment() {
		return fileAttachment;
	}


	public void setFileAttachment(String fileAttachment) {
		this.fileAttachment = fileAttachment;
	}


	public List<PayerCustomMasterBean> getFileList() {
		return fileList;
	}


	public void setFileList(List<PayerCustomMasterBean> fileList) {
		this.fileList = fileList;
	}


	public List<PayerCustomMasterBean> getFiles() {
		return files;
	}


	public void setFiles(List<PayerCustomMasterBean> files) {
		this.files = files;
	}


	public String getFilename() {
		return filename;
	}


	public void setFilename(String filename) {
		this.filename = filename;
	}


	public String getOldremarks() {
		return oldremarks;
	}


	public void setOldremarks(String oldremarks) {
		this.oldremarks = oldremarks;
	}


	public String getRemarks() {
		return remarks;
	}


	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}


	public String getLocation() {
		return location;
	}


	public void setLocation(String location) {
		this.location = location;
	}


	public void setCreditBlockHidden(String creditBlockHidden) {
		this.creditBlockHidden = creditBlockHidden;
	}


	//@AuditLoggable(fieldName = "CREDIT_BLOCK_STATUS", displayName = "Credit Block Status")
	public String getCreditBlockHidden() {
		return creditBlockHidden;
	}

	@AuditLoggable(fieldName = "EMAIL_BOOKING", displayName = "Email Booking")
	public String getEmailBooking() {
		return emailBooking;
	}

	public void setEmailBooking(String emailBooking) {
		this.emailBooking = emailBooking;
	}

	@AuditLoggable(fieldName = "EMAIL_PRICING_SALES", displayName = "Email Pricing")
	public String getEmailPricing() {
		return emailPricing;
	}

	public void setEmailPricing(String emailPricing) {
		this.emailPricing = emailPricing;
	}

	@AuditLoggable(fieldName = "EMAIL_OPERATIONS", displayName = "Email Pricing")
	public String getEmailOperations() {
		return emailOperations;
	}

	public void setEmailOperations(String emailOperations) {
		this.emailOperations = emailOperations;
	}

	@AuditLoggable(fieldName = "EMAIL_FINANCE", displayName = "Email Finance")
	public String getEmailFinance() {
		return emailFinance;
	}

	public void setEmailFinance(String emailFinance) {
		this.emailFinance = emailFinance;
	}

	@AuditLoggable(fieldName = "PAYER_JV_TYPE_SHARE_RVC", displayName = "Share Of RVC")
	public String getShareOfRVC() {
		return shareOfRVC;
	}

	public void setShareOfRVC(String shareOfRVC) {
		this.shareOfRVC = shareOfRVC;
	}

	@AuditLoggable(fieldName = "PAYER_JV_TYPE_SLOT_SWAP", displayName = "Slot Swap")
	public String getSlotSwap() {
		return slotSwap;
	}

	public void setSlotSwap(String slotSwap) {
		this.slotSwap = slotSwap;
	}

	@AuditLoggable(fieldName = "PAYER_JV_TYPE_COST", displayName = "Cost Revenue")
	public String getCostRevenueSpaceShare() {
		return costRevenueSpaceShare;
	}

	public void setCostRevenueSpaceShare(String costRevenueSpaceShare) {
		this.costRevenueSpaceShare = costRevenueSpaceShare;
	}

	@AuditLoggable(fieldName = "PAYER_JV_TYPE_DEAD_FREIGHT", displayName = "Dead Freight")
	public String getDeadFreight() {
		return deadFreight;
	}

	public void setDeadFreight(String deadFreight) {
		this.deadFreight = deadFreight;
	}

	@AuditLoggable(fieldName = "PAYER_NAME", displayName = "Payer Name")
	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	@AuditLoggable(fieldName = "PAYER_ADDRESS", displayName = "Payer Address")
	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	@AuditLoggable(fieldName = "MLO_AREA", displayName = "Area")
	public String getArea() {
		return area;
	}

	public void setArea(String area) {
		this.area = area;
	}

	@AuditLoggable(fieldName = "PAYER_COUNTRY_ID", displayName = "Country Name")
	public String getCountryName() {
		return countryName;
	}

	public void setCountryName(String countryName) {
		this.countryName = countryName;
	}

	@AuditLoggable(fieldName = "PAYER_FAX_NUM", displayName = "Fax No")
	public String getFaxNo() {
		return faxNo;
	}

	public void setFaxNo(String faxNo) {
		this.faxNo = faxNo;
	}

	@AuditLoggable(fieldName = "PAYER_EMAIL", displayName = "Payer Email")
	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	@AuditLoggable(fieldName = "PAYER_CURR_CODE", displayName = "Currency Code ")
	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	@AuditLoggable(fieldName = "PAYER_BOOKING_CONTACT_PERSON", displayName = "Booking Contact Person")
	public String getBookingCntctPrsn() {
		return bookingCntctPrsn;
	}

	public void setBookingCntctPrsn(String bookingCntctPrsn) {
		this.bookingCntctPrsn = bookingCntctPrsn;
	}

	@AuditLoggable(fieldName = "PAYER_PRICING_CONTACT_PERSON", displayName = "Pricing/Sales Contact Person")
	public String getPricingCntctPrsn() {
		return pricingCntctPrsn;
	}

	public void setPricingCntctPrsn(String pricingCntctPrsn) {
		this.pricingCntctPrsn = pricingCntctPrsn;
	}

	@AuditLoggable(fieldName = "PAYER_OPERATION_CONTACT_PERSON", displayName = "Operations Contact Person")
	public String getOperationsCntctPrsn() {
		return operationsCntctPrsn;
	}

	public void setOperationsCntctPrsn(String operationsCntctPrsn) {
		this.operationsCntctPrsn = operationsCntctPrsn;
	}

	@AuditLoggable(fieldName = "PAYER_FINANCE_CONTACT_PERSON", displayName = "Finance Contact Person")
	public String getFinanceCntctPrsn() {
		return financeCntctPrsn;
	}

	public void setFinanceCntctPrsn(String financeCntctPrsn) {
		this.financeCntctPrsn = financeCntctPrsn;
	}

	@AuditLoggable(fieldName = "PAYER_CONTACT_TEL_NUM", displayName = "Telephone Number")
	public String getTeleNumber() {
		return teleNumber;
	}

	public void setTeleNumber(String teleNumber) {
		this.teleNumber = teleNumber;
	}

	public boolean isShipper() {
		return shipper;
	}

	public void setShipper(boolean shipper) {
		this.shipper = shipper;
	}

	public boolean isConsignee() {
		return consignee;
	}

	public void setConsignee(boolean consignee) {
		this.consignee = consignee;
	}

	public boolean isNotifyParty() {
		return notifyParty;
	}

	public void setNotifyParty(boolean notifyParty) {
		this.notifyParty = notifyParty;
	}

	public boolean isAgreementParty() {
		return agreementParty;
	}

	public void setAgreementParty(boolean agreementParty) {
		this.agreementParty = agreementParty;
	}

	public boolean isjVPartner() {
		return jVPartner;
	}

	public void setjVPartner(boolean jVPartner) {
		this.jVPartner = jVPartner;
	}

	@AuditLoggable(fieldName = "PAYMENT_CENTER_COUNTRY", displayName = "Payement Center")
	public String getPaymentCenter() {
		return paymentCenter;
	}

	public void setPaymentCenter(String paymentCenter) {
		this.paymentCenter = paymentCenter;
	}

	@AuditLoggable(fieldName = "MLO_CITY", displayName = "City")
	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	@AuditLoggable(fieldName = "ATTACH_FILE_FORMAT", displayName = "Attach File Format")
	public String getAttachFileGroup() {
		return attachFileGroup;
	}

	public void setAttachFileGroup(String attachFileGroup) {
		this.attachFileGroup = attachFileGroup;
	}

	@AuditLoggable(fieldName = "IS_VSL_OPERATOR", displayName = "Vessel Group")
	public String getIsVesselGrp() {
		return isVesselGrp;
	}

	public void setIsVesselGrp(String isVesselGrp) {
		this.isVesselGrp = isVesselGrp;
	}

	@AuditLoggable(fieldName = "PAYER_SHORT_NAME", displayName = "Short Name")
	public String getCustomerShortName() {
		return customerShortName;
	}

	public void setCustomerShortName(String customerShortName) {
		this.customerShortName = customerShortName;
	}

	@AuditLoggable(fieldName = "PAYER_ADDRESS1", displayName = "Payer Address1")
	public String getAddress1() {
		return address1;
	}

	public void setAddress1(String address1) {
		this.address1 = address1;
	}

	//@AuditLoggable(fieldName = "TYPE_OF_CUST", displayName = "Customer Type")
	public String getTypeofCustomer() {
		return typeofCustomer;
	}

	public void setTypeofCustomer(String typeofCustomer) {
		this.typeofCustomer = typeofCustomer;
	}

	@AuditLoggable(fieldName = "PAYER_OFF_TEL_NUM", displayName = "Office Tele Number")
	public String getTelOfficeNum() {
		return telOfficeNum;
	}

	public void setTelOfficeNum(String telOfficeNum) {
		this.telOfficeNum = telOfficeNum;
	}

	@AuditLoggable(fieldName = "PAYER_TELEX_NUM", displayName = "Telex Number")
	public String getTelexNum() {
		return telexNum;
	}

	public void setTelexNum(String telexNum) {
		this.telexNum = telexNum;
	}

	@AuditLoggable(fieldName = "PAYER_CREDIT_LIMIT", displayName = "Credit Limit")
	public Double getCrLimit() {
		return crLimit;
	}

	public void setCrLimit(Double crLimit) {
		this.crLimit = crLimit;
	}



	@AuditLoggable(fieldName = "PAYER_BOOKING_EMAIL", displayName = "Booking Contact Person Email")
	public String getBookingCntctPrsnEmail() {
		return bookingCntctPrsnEmail;
	}

	public void setBookingCntctPrsnEmail(String bookingCntctPrsnEmail) {
		this.bookingCntctPrsnEmail = bookingCntctPrsnEmail;
	}

	@AuditLoggable(fieldName = "PAYER_PRICING_EMAIL", displayName = "Pricing Contact Person Email")
	public String getPricingCntctPrsnEmail() {
		return pricingCntctPrsnEmail;
	}

	public void setPricingCntctPrsnEmail(String pricingCntctPrsnEmail) {
		this.pricingCntctPrsnEmail = pricingCntctPrsnEmail;
	}

	@AuditLoggable(fieldName = "PAYER_OPERATION_EMAIL", displayName = "Operations Contact Person Email")
	public String getOperationsCntctPrsnEmail() {
		return operationsCntctPrsnEmail;
	}

	public void setOperationsCntctPrsnEmail(String operationsCntctPrsnEmail) {
		this.operationsCntctPrsnEmail = operationsCntctPrsnEmail;
	}

	@AuditLoggable(fieldName = "PAYER_FAX_NUM", displayName = "Fax 	Num")
	public String getFaxNum() {
		return faxNum;
	}

	public void setFaxNum(String faxNum) {
		this.faxNum = faxNum;
	}

	@AuditLoggable(fieldName = "CATEGORY", displayName = "Payer Category")
	public String getCustomer_category() {
		return customer_category;
	}

	public void setCustomer_category(String customer_category) {
		this.customer_category = customer_category;
	}

	@AuditLoggable(fieldName = "type_of_cust", displayName = "Type of Payer")
	public String getTypeOfCustGrp() {
		return typeOfCustGrp;
	}

	public void setTypeOfCustGrp(String typeOfCustGrp) {
		this.typeOfCustGrp = typeOfCustGrp;
	}

	@AuditLoggable(fieldName = "company_type", displayName = "Company Type")
	public String getCompanyTypeGrp() {
		return companyTypeGrp;
	}

	public void setCompanyTypeGrp(String companyTypeGrp) {
		this.companyTypeGrp = companyTypeGrp;
	}

	@AuditLoggable(fieldName = "controlling_agent", displayName = "Controlling Agent")
	public String getControllingAgent() {
		return controllingAgent;
	}

	public void setControllingAgent(String controllingAgent) {
		this.controllingAgent = controllingAgent;
	}

	@AuditLoggable(fieldName = "CATEGORY", displayName = "Company Type(NVOCC)")
	public String getCategoryWise() {
		return categoryWise;
	}

	public void setCategoryWise(String categoryWise) {
		this.categoryWise = categoryWise;
	}

	@AuditLoggable(fieldName = "payer_finance_email", displayName = "finance Contact Person Email")
	public String getFinanceCntctPrsnEmail() {
		return financeCntctPrsnEmail;
	}

	public void setFinanceCntctPrsnEmail(String financeCntctPrsnEmail) {
		this.financeCntctPrsnEmail = financeCntctPrsnEmail;
	}

	@AuditLoggable(fieldName = "bl_related", displayName = "BL related")
	public String getBlRelated() {
		return blRelated;
	}

	public void setBlRelated(String blRelated) {
		this.blRelated = blRelated;
	}

	@AuditLoggable(fieldName = "DEPOSITAMT", displayName = "Deposit Amount")
	public Double getDepositAmt() {
		return depositAmt;
	}

	public void setDepositAmt(Double depositAmt) {
		this.depositAmt = depositAmt;
	}

	@AuditLoggable(fieldName = "slot_type", displayName = "Slot Operator")
	public String getSlotOperator() {
		return slotOperator;
	}

	public void setSlotOperator(String slotOperator) {
		this.slotOperator = slotOperator;
	}

	@AuditLoggable(fieldName = "credit_mlo_type", displayName = "Credit Payer Type")
	public String getCreditCustType() {
		return creditCustType;
	}

	public void setCreditCustType(String creditCustType) {
		this.creditCustType = creditCustType;
	}

	public List<CustomerDtlBean> getCustomerVoyageList() {
		return customerVoyageList;
	}

	public void setCustomerVoyageList(List<CustomerDtlBean> customerVoyageList) {
		this.customerVoyageList = customerVoyageList;
	}

	//@AuditLoggable(fieldName = "payer_code", displayName = "Customer Code")
	public String getCustomerCode() {
		return customerCode;
	}

	public void setCustomerCode(String customerCode) {
		this.customerCode = customerCode;
	}

	//@AuditLoggable(fieldName = "payer_type", displayName = "Type Of Payer")
	public String getCustomerType() {
		return customerType;
	}

	public void setCustomerType(String customerType) {
		this.customerType = customerType;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public String getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(String createdDate) {
		this.createdDate = createdDate;
	}

	public String getModifiedBy() {
		return modifiedBy;
	}

	public void setModifiedBy(String modifiedBy) {
		this.modifiedBy = modifiedBy;
	}

	public String getModifiedDate() {
		return modifiedDate;
	}

	public void setModifiedDate(String modifiedDate) {
		this.modifiedDate = modifiedDate;
	}

	@AuditLoggable(fieldName = "PAYER_ACTIVE", displayName = "Active")
	public String getActive() {
		return active;
	}

	public void setActive(String active) {
		this.active = active;
	}

	public String getCreditBlkStatus() {
		return creditBlkStatus;
	}

	public void setCreditBlkStatus(String creditBlkStatus) {
		this.creditBlkStatus = creditBlkStatus;
	}

	public String getCreditMloTypeHidden() {
		return creditMloTypeHidden;
	}

	public void setCreditMloTypeHidden(String creditMloTypeHidden) {
		this.creditMloTypeHidden = creditMloTypeHidden;
	}

	public boolean isEdit() {
		return edit;
	}

	public void setEdit(boolean edit) {
		this.edit = edit;
	}

	public String getCompanyId() {
		return companyId;
	}

	public void setCompanyId(String companyId) {
		this.companyId = companyId;
	}

	public double getOutstandingLocal() {
		return outstandingLocal;
	}

	public void setOutstandingLocal(double outstandingLocal) {
		this.outstandingLocal = outstandingLocal;
	}

	public double getOutstandingUSD() {
		return outstandingUSD;
	}

	public void setOutstandingUSD(double outstandingUSD) {
		this.outstandingUSD = outstandingUSD;
	}

	public String getPaymentCountryName() {
		return paymentCountryName;
	}

	public void setPaymentCountryName(String paymentCountryName) {
		this.paymentCountryName = paymentCountryName;
	}

	public String getCustomerTeus() {
		return customerTeus;
	}

	public void setCustomerTeus(String customerTeus) {
		this.customerTeus = customerTeus;
	}

	public String getCustomerTeusRank() {
		return customerTeusRank;
	}

	public void setCustomerTeusRank(String customerTeusRank) {
		this.customerTeusRank = customerTeusRank;
	}

	public String getCustomerAmount() {
		return customerAmount;
	}

	public void setCustomerAmount(String customerAmount) {
		this.customerAmount = customerAmount;
	}

	public String getCustomerRank() {
		return customerRank;
	}

	public void setCustomerRank(String customerRank) {
		this.customerRank = customerRank;
	}

	public String getCustomerOutRank() {
		return customerOutRank;
	}

	public void setCustomerOutRank(String customerOutRank) {
		this.customerOutRank = customerOutRank;
	}

	public String getCustomerOutAmount() {
		return customerOutAmount;
	}

	public void setCustomerOutAmount(String customerOutAmount) {
		this.customerOutAmount = customerOutAmount;
	}

	public String getCreditGroupName() {
		return creditGroupName;
	}

	public void setCreditGroupName(String creditGroupName) {
		this.creditGroupName = creditGroupName;
	}

	@AuditLoggable(fieldName = "credit_amnt", displayName = "Credit Amount")
	public String getCreditLimitAmt() {
		return creditLimitAmt;
	}

	public void setCreditLimitAmt(String creditLimitAmt) {
		this.creditLimitAmt = creditLimitAmt;
	}

	@AuditLoggable(fieldName = "credit_days", displayName = "Credit Days")
	public String getCreditLimitDays() {
		return creditLimitDays;
	}

	public void setCreditLimitDays(String creditLimitDays) {
		this.creditLimitDays = creditLimitDays;
	}


	public String getCreditRating() {
		return creditRating;
	}

	public void setCreditRating(String creditRating) {
		this.creditRating = creditRating;
	}

	public String getPrevYear() {
		return prevYear;
	}

	public void setPrevYear(String prevYear) {
		this.prevYear = prevYear;
	}

	public int getLeadId() {
		return leadId;
	}

	public void setLeadId(int leadId) {
		this.leadId = leadId;
	}

	public boolean isLeadStatus() {
		return leadStatus;
	}

	public void setLeadStatus(boolean leadStatus) {
		this.leadStatus = leadStatus;
	}

	public List<PayerMasterCommDetail> getPayerMasterCommDetails() {
		return payerMasterCommDetails;
	}

	public void setPayerMasterCommDetails(List<PayerMasterCommDetail> payerMasterCommDetails) {
		this.payerMasterCommDetails = payerMasterCommDetails;
	}


	public List<CustomMasterBean> getConnectedCustomerList() {
		return connectedCustomerList;
	}


	public void setConnectedCustomerList(List<CustomMasterBean> connectedCustomerList) {
		this.connectedCustomerList = connectedCustomerList;
	}

	@AuditLoggable(fieldName = "sales_person", displayName = "Sales Person")
	public String getSalesPerson() {
		return salesPerson;
	}


	public void setSalesPerson(String salesPerson) {
		this.salesPerson = salesPerson;
	}

	@AuditLoggable(fieldName = "PAYER_EXG_RATE", displayName = "Exchange Rate")
	public String getExchangeRate() {
		return exchangeRate;
	}


	public void setExchangeRate(String exchangeRate) {
		this.exchangeRate = exchangeRate;
	}


	public String getSalesPersonName() {
		return salesPersonName;
	}


	public void setSalesPersonName(String salesPersonName) {
		this.salesPersonName = salesPersonName;
	}


	public String getAcctCode() {
		return acctCode;
	}


	public void setAcctCode(String acctCode) {
		this.acctCode = acctCode;
	}


	@AuditLoggable(fieldName = "PAYER_TYPE", displayName = "Payer Type")
	public String getPayerType() {
		return payerType;
	}


	public void setPayerType(String payerType) {
		this.payerType = payerType;
	}

	@AuditLoggable(fieldName = "related_Party", displayName = "Related Party")
	public String getRelatedParty() {
		return relatedParty;
	}


	public void setRelatedParty(String relatedParty) {
		this.relatedParty = relatedParty;
	}


	public String getVatNo() {
		return vatNo;
	}


	public void setVatNo(String vatNo) {
		this.vatNo = vatNo;
	}


	public String getPayerCode() {
		return payerCode;
	}


	public void setPayerCode(String payerCode) {
		this.payerCode = payerCode;
	}





}
