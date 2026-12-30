package com.feedertech.finance.controlscreen.vendormaster;

import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;
import com.feedertech.common.model.CustomMasterBean;



@AuditLoggableType(tableName = "VENDOR_MASTER", formCode = "F0165")
public class VendorMasterDTOBean {

	private String vendorCode;
	private String vendorName;
	private String vendorShortName;
	private String vendorAddress;
	private String vendorAddress1;
	private String countryId;
	private String vendorOfficTelephno;
	private String vendorFaxNumber;
	private String telexNo;
	private String vendorEmail;
	private String vendorCreditLimit;
	private String currencyCode;
	private String exchangeRate;
	private String bunkerSupplier;
	private String vendorContactPerson;
	private String vendorContactEmail;
	private String vendorContactTelephno;
	private String vendorContactFaxNumber;
	private String vendorActive;
	private String vatNo;

	/**
	 * vendor type
	 */
	private String vendorType;
	private String slotOperator;
	private String vesselOperator;
	private String jvPartner;
	private String subSlot;
	private String servicePartner;
	private String agent;
	private String jvTypeShareRVC;
	private String jvTypeSlotSwap;
	private String jvTypeCost;
	private String jvTypeDeadFreight;

	/**
	 * Credit terms
	 */
	private String vendorCreditPeriod;
	private String vendorCreditPeriodType;
	private String vendorCreditAmount;
	private String vendorCreditAmtType;

	/**
	 * Remiatance Details
	 */
	private String beneBankAcctNumber;
	private String beneBankAcctName;
	private String beneAddress;
	private String beneSwiftCode;
	private String corressBankAccountNumber;
	private String corressBankAccountName;
	private String corressBankAccountAddr;
	private String corressBankSwiftCode;
	
	private String relatedParty;
	
	private String tinNumber;
	private String idType;
	private String typeID;
	private String stateCode;
	private String postalCode;
	private String countryCode;
	private String cityName;
	
	private List<VendorMasterDTOBean> fileList;
	private List<VendorMasterDTOBean> files;
	private String filename;

	public List<VendorMasterDTOBean> getFileList() {
		return fileList;
	}

	public void setFileList(List<VendorMasterDTOBean> fileList) {
		this.fileList = fileList;
	}

	public List<VendorMasterDTOBean> getFiles() {
		return files;
	}

	public void setFiles(List<VendorMasterDTOBean> files) {
		this.files = files;
	}

	public String getFilename() {
		return filename;
	}

	public void setFilename(String filename) {
		this.filename = filename;
	}

	/**
	 * @return the vendorCode
	 */

	@AuditLoggable(fieldName = "VENDOR_CODE", displayName = "Vendor Code")
	public String getVendorCode() {
		return vendorCode;
	}

	/**
	 * @param vendorCode
	 *            the vendorCode to set
	 */
	public void setVendorCode(String vendorCode) {
		this.vendorCode = vendorCode;
	}

	/**
	 * @return the vendorName
	 */
	@AuditLoggable(fieldName = "VENDOR_NAME", displayName = "Vendor Name")
	public String getVendorName() {
		return vendorName;
	}

	/**
	 * @param vendorName
	 *            the vendorName to set
	 */
	public void setVendorName(String vendorName) {
		this.vendorName = vendorName;
	}

	/**
	 * @return the vendorShortName
	 */

	@AuditLoggable(fieldName = "VENDOR_SHORT_NAME", displayName = "Vendor Short Name")
	public String getVendorShortName() {
		return vendorShortName;
	}

	/**
	 * @param vendorShortName
	 *            the vendorShortName to set
	 */
	public void setVendorShortName(String vendorShortName) {
		this.vendorShortName = vendorShortName;
	}

	/**
	 * @return the vendorAddress
	 */
	@AuditLoggable(fieldName = "VENDOR_ADDRESS", displayName = "Vendor Address")
	public String getVendorAddress() {
		return vendorAddress;
	}

	/**
	 * @param vendorAddress
	 *            the vendorAddress to set
	 */
	public void setVendorAddress(String vendorAddress) {
		this.vendorAddress = vendorAddress;
	}

	/**
	 * @return the vendorAddress1
	 */
	@AuditLoggable(fieldName = "VENDOR_ADDRESS1", displayName = "Vendor Address1")
	public String getVendorAddress1() {
		return vendorAddress1;
	}

	/**
	 * @param vendorAddress1
	 *            the vendorAddress1 to set
	 */
	public void setVendorAddress1(String vendorAddress1) {
		this.vendorAddress1 = vendorAddress1;
	}

	/**
	 * @return the countryId
	 */
	@AuditLoggable(fieldName = "VENDOR_COUNTRY_ID", displayName = "Country Name")
	public String getCountryId() {
		return countryId;
	}

	/**
	 * @param countryId
	 *            the countryId to set
	 */
	public void setCountryId(String countryId) {
		this.countryId = countryId;
	}

	/**
	 * @return the vendorOfficTelephno
	 */
	@AuditLoggable(fieldName = "VENDOR_OFF_TEL_NUM", displayName = "Office Telephone Number")
	public String getVendorOfficTelephno() {
		return vendorOfficTelephno;
	}

	/**
	 * @param vendorOfficTelephno
	 *            the vendorOfficTelephno to set
	 */
	public void setVendorOfficTelephno(String vendorOfficTelephno) {
		this.vendorOfficTelephno = vendorOfficTelephno;
	}

	/**
	 * @return the vendorFaxNumber
	 */

	@AuditLoggable(fieldName = "VENDOR_FAX_NUM", displayName = "Vendor Fax Number")
	public String getVendorFaxNumber() {
		return vendorFaxNumber;
	}

	/**
	 * @param vendorFaxNumber
	 *            the vendorFaxNumber to set
	 */
	public void setVendorFaxNumber(String vendorFaxNumber) {
		this.vendorFaxNumber = vendorFaxNumber;
	}

	/**
	 * @return the telexNo
	 */
	@AuditLoggable(fieldName = "VENDOR_TELEX_NUM", displayName = "Vendor Telex No")
	public String getTelexNo() {
		return telexNo;
	}

	/**
	 * @param telexNo
	 *            the telexNo to set
	 */
	public void setTelexNo(String telexNo) {
		this.telexNo = telexNo;
	}

	/**
	 * @return the vendorEmail
	 */
	@AuditLoggable(fieldName = "VENDOR_EMAIL", displayName = "Vendor Email")
	public String getVendorEmail() {
		return vendorEmail;
	}

	/**
	 * @param vendorEmail
	 *            the vendorEmail to set
	 */
	public void setVendorEmail(String vendorEmail) {
		this.vendorEmail = vendorEmail;
	}

	/**
	 * @return the vendorCreditLimit
	 */
	@AuditLoggable(fieldName = "VENDOR_CREDIT_LIMIT", displayName = "Credit Limit")
	public String getVendorCreditLimit() {
		return vendorCreditLimit;
	}

	/**
	 * @param vendorCreditLimit
	 *            the vendorCreditLimit to set
	 */
	public void setVendorCreditLimit(String vendorCreditLimit) {
		this.vendorCreditLimit = vendorCreditLimit;
	}

	/**
	 * @return the currencyCode
	 */

	@AuditLoggable(fieldName = "VENDOR_CURR_CODE", displayName = "Currency Code")
	public String getCurrencyCode() {
		return currencyCode;
	}

	/**
	 * @param currencyCode
	 *            the currencyCode to set
	 */
	public void setCurrencyCode(String currencyCode) {
		this.currencyCode = currencyCode;
	}

	/**
	 * @return the bunkerSupplier
	 */
	
	@AuditLoggable(fieldName = "BUNKER_SUPPLIER", displayName = "Bunk Supplier")
	public String getBunkerSupplier() {
		return bunkerSupplier;
	}

	/**
	 * @param bunkerSupplier
	 *            the bunkerSupplier to set
	 */
	public void setBunkerSupplier(String bunkerSupplier) {
		this.bunkerSupplier = bunkerSupplier;
	}

	/**
	 * @return the vendorContactPerson
	 */
	@AuditLoggable(fieldName = "VENDOR_CONTACT_PERSON", displayName = "Vendor Contact Person")
	public String getVendorContactPerson() {
		return vendorContactPerson;
	}

	/**
	 * @param vendorContactPerson
	 *            the vendorContactPerson to set
	 */
	public void setVendorContactPerson(String vendorContactPerson) {
		this.vendorContactPerson = vendorContactPerson;
	}

	/**
	 * @return the vendorContactEmail
	 */
	@AuditLoggable(fieldName = "VENDOR_CONTACT_EMAIL", displayName = "Vendor Contact Email")
	public String getVendorContactEmail() {
		return vendorContactEmail;
	}

	/**
	 * @param vendorContactEmail
	 *            the vendorContactEmail to set
	 */
	public void setVendorContactEmail(String vendorContactEmail) {
		this.vendorContactEmail = vendorContactEmail;
	}

	/**
	 * @return the vendorContactFaxNumber
	 */
	@AuditLoggable(fieldName = "VENDOR_CONTACT_FAX_NUM", displayName = " Contact Fax Number")
	public String getVendorContactFaxNumber() {
		return vendorContactFaxNumber;
	}

	/**
	 * @param vendorContactFaxNumber
	 *            the vendorContactFaxNumber to set
	 */

	public void setVendorContactFaxNumber(String vendorContactFaxNumber) {
		this.vendorContactFaxNumber = vendorContactFaxNumber;
	}

	/**
	 * @return the vendorActive
	 */

	@AuditLoggable(fieldName = "VENDOR_ACTIVE", displayName = "Vendor Active")
	public String getVendorActive() {
		return vendorActive;
	}

	/**
	 * @param vendorActive
	 *            the vendorActive to set
	 */
	public void setVendorActive(String vendorActive) {
		this.vendorActive = vendorActive;
	}

	/**
	 * @return the vendorType
	 */
	@AuditLoggable(fieldName = "VENDOR_TYPE", displayName = "Vendor Type")
	public String getVendorType() {
		return vendorType;
	}

	/**
	 * @param vendorType
	 *            the vendorType to set
	 */
	public void setVendorType(String vendorType) {
		this.vendorType = vendorType;
	}

	/**
	 * @return the slotOperator
	 */
	public String getSlotOperator() {
		return slotOperator;
	}

	/**
	 * @param slotOperator
	 *            the slotOperator to set
	 */
	public void setSlotOperator(String slotOperator) {
		this.slotOperator = slotOperator;
	}

	/**
	 * @return the vesselOperator
	 */
	public String getVesselOperator() {
		return vesselOperator;
	}

	/**
	 * @param vesselOperator
	 *            the vesselOperator to set
	 */
	public void setVesselOperator(String vesselOperator) {
		this.vesselOperator = vesselOperator;
	}

	/**
	 * @return the jvPartner
	 */
	public String getJvPartner() {
		return jvPartner;
	}

	/**
	 * @param jvPartner
	 *            the jvPartner to set
	 */
	public void setJvPartner(String jvPartner) {
		this.jvPartner = jvPartner;
	}

	/**
	 * @return the servicePartner
	 */
	public String getServicePartner() {
		return servicePartner;
	}

	/**
	 * @param servicePartner
	 *            the servicePartner to set
	 */
	public void setServicePartner(String servicePartner) {
		this.servicePartner = servicePartner;
	}

	/**
	 * @return the agent
	 */
	public String getAgent() {
		return agent;
	}

	/**
	 * @param agent
	 *            the agent to set
	 */
	public void setAgent(String agent) {
		this.agent = agent;
	}

	/**
	 * @return the jvTypeShareRVC
	 */
	public String getJvTypeShareRVC() {
		return jvTypeShareRVC;
	}

	/**
	 * @param jvTypeShareRVC
	 *            the jvTypeShareRVC to set
	 */
	public void setJvTypeShareRVC(String jvTypeShareRVC) {
		this.jvTypeShareRVC = jvTypeShareRVC;
	}

	/**
	 * @return the jvTypeSlotSwap
	 */
	public String getJvTypeSlotSwap() {
		return jvTypeSlotSwap;
	}

	/**
	 * @param jvTypeSlotSwap
	 *            the jvTypeSlotSwap to set
	 */
	public void setJvTypeSlotSwap(String jvTypeSlotSwap) {
		this.jvTypeSlotSwap = jvTypeSlotSwap;
	}

	/**
	 * @return the jvTypeCost
	 */
	public String getJvTypeCost() {
		return jvTypeCost;
	}

	/**
	 * @param jvTypeCost
	 *            the jvTypeCost to set
	 */
	public void setJvTypeCost(String jvTypeCost) {
		this.jvTypeCost = jvTypeCost;
	}

	/**
	 * @return the jvTypeDeadFreight
	 */
	public String getJvTypeDeadFreight() {
		return jvTypeDeadFreight;
	}

	/**
	 * @param jvTypeDeadFreight
	 *            the jvTypeDeadFreight to set
	 */
	public void setJvTypeDeadFreight(String jvTypeDeadFreight) {
		this.jvTypeDeadFreight = jvTypeDeadFreight;
	}

	/**
	 * @return the vendorCreditPeriod
	 */

	@AuditLoggable(fieldName = "VENDOR_CREDIT_PERIOD", displayName = "Vendor Credit Period")
	public String getVendorCreditPeriod() {
		return vendorCreditPeriod;
	}

	/**
	 * @param vendorCreditPeriod
	 *            the vendorCreditPeriod to set
	 */
	public void setVendorCreditPeriod(String vendorCreditPeriod) {
		this.vendorCreditPeriod = vendorCreditPeriod;
	}

	/**
	 * @return the vendorCreditPeriodType
	 */
	@AuditLoggable(fieldName = "VENDOR_CREDIT_PERIOD_TYPE", displayName = "Credit Period Type")
	public String getVendorCreditPeriodType() {
		return vendorCreditPeriodType;
	}

	/**
	 * @param vendorCreditPeriodType
	 *            the vendorCreditPeriodType to set
	 */
	public void setVendorCreditPeriodType(String vendorCreditPeriodType) {
		this.vendorCreditPeriodType = vendorCreditPeriodType;
	}

	/**
	 * @return the vendorCreditAmount
	 */
	@AuditLoggable(fieldName = "VENDOR_CREDIT_AMT", displayName = "Vendor Credit Amount")
	public String getVendorCreditAmount() {
		return vendorCreditAmount;
	}

	/**
	 * @param vendorCreditAmount
	 *            the vendorCreditAmount to set
	 */
	public void setVendorCreditAmount(String vendorCreditAmount) {
		this.vendorCreditAmount = vendorCreditAmount;
	}

	/**
	 * @return the vendorCreditAmtType
	 */

	@AuditLoggable(fieldName = "VENDOR_CREDIT_AMT_TYPE", displayName = "Vendor Credit Amt")
	public String getVendorCreditAmtType() {
		return vendorCreditAmtType;
	}

	/**
	 * @param vendorCreditAmtType
	 *            the vendorCreditAmtType to set
	 */
	public void setVendorCreditAmtType(String vendorCreditAmtType) {
		this.vendorCreditAmtType = vendorCreditAmtType;
	}

	/**
	 * @return the beneBankAcctNumber
	 */
	@AuditLoggable(fieldName = "BENE_BANK_ACCT_NUM", displayName = " Bene Bank A/C Number")
	public String getBeneBankAcctNumber() {
		return beneBankAcctNumber;
	}

	/**
	 * @param beneBankAcctNumber
	 *            the beneBankAcctNumber to set
	 */
	public void setBeneBankAcctNumber(String beneBankAcctNumber) {
		this.beneBankAcctNumber = beneBankAcctNumber;
	}

	/**
	 * @return the beneBankAcctName
	 */
	@AuditLoggable(fieldName = "BENE_BANK_ACCT_NAME", displayName = "Bank A/C  ")
	public String getBeneBankAcctName() {
		return beneBankAcctName;
	}

	/**
	 * @param beneBankAcctName
	 *            the beneBankAcctName to set
	 */
	public void setBeneBankAcctName(String beneBankAcctName) {
		this.beneBankAcctName = beneBankAcctName;
	}

	/**
	 * @return the beneAddress
	 */

	@AuditLoggable(fieldName = "BENE_ADDRESS", displayName = "Benificiary's Address")
	public String getBeneAddress() {
		return beneAddress;
	}

	/**
	 * @param beneAddress
	 *            the beneAddress to set
	 */
	public void setBeneAddress(String beneAddress) {
		this.beneAddress = beneAddress;
	}

	/**
	 * @return the beneSwiftCode
	 */

	@AuditLoggable(fieldName = "BENE_SWIFT_CODE", displayName = "Benificiary's Swift Code")
	public String getBeneSwiftCode() {
		return beneSwiftCode;
	}

	/**
	 * @param beneSwiftCode
	 *            the beneSwiftCode to set
	 */
	public void setBeneSwiftCode(String beneSwiftCode) {
		this.beneSwiftCode = beneSwiftCode;
	}

	/**
	 * @return the corressBankAccountName
	 */
	@AuditLoggable(fieldName = "CORRES_BANK_ACCT_NAME", displayName = "Bank Account Name")
//	@AuditLoggable(fieldName = "CORRES_BANK_ACCT_NUM", displayName = "Bank Account Number")
	public String getCorressBankAccountName() {
		return corressBankAccountName;
	}

	/**
	 * @param corressBankAccountName
	 *            the corressBankAccountName to set
	 */
	public void setCorressBankAccountName(String corressBankAccountName) {
		this.corressBankAccountName = corressBankAccountName;
	}

	/**
	 * @return the corressBankAccountAddr
	 */
	@AuditLoggable(fieldName = "CORRES_BANK_ACCT_ADDR", displayName = "Bank Account Addr")
	public String getCorressBankAccountAddr() {
		return corressBankAccountAddr;
	}

	/**
	 * @param corressBankAccountAddr
	 *            the corressBankAccountAddr to set
	 */
	public void setCorressBankAccountAddr(String corressBankAccountAddr) {
		this.corressBankAccountAddr = corressBankAccountAddr;
	}

	/**
	 * @return the corressBankSwiftCode
	 */
	@AuditLoggable(fieldName = "CORRES_BANK_SWIFT_CODE", displayName = "Bank Swift Code")
	public String getCorressBankSwiftCode() {
		return corressBankSwiftCode;
	}

	/**
	 * @param corressBankSwiftCode
	 *            the corressBankSwiftCode to set
	 */
	public void setCorressBankSwiftCode(String corressBankSwiftCode) {
		this.corressBankSwiftCode = corressBankSwiftCode;
	}

	/**
	 * @return the exchangeRate
	 */
	public String getExchangeRate() {
		return exchangeRate;
	}

	/**
	 * @param exchangeRate
	 *            the exchangeRate to set
	 */
	public void setExchangeRate(String exchangeRate) {
		this.exchangeRate = exchangeRate;
	}

	/**
	 * @return the corressBankAccountNumber
	 */
	public String getCorressBankAccountNumber() {
		return corressBankAccountNumber;
	}

	/**
	 * @param corressBankAccountNumber
	 *            the corressBankAccountNumber to set
	 */
	public void setCorressBankAccountNumber(String corressBankAccountNumber) {
		this.corressBankAccountNumber = corressBankAccountNumber;
	}

	/**
	 * @return the vendorContactTelephno
	 */
	public String getVendorContactTelephno() {
		return vendorContactTelephno;
	}

	/**
	 * @param vendorContactTelephno
	 *            the vendorContactTelephno to set
	 */
	public void setVendorContactTelephno(String vendorContactTelephno) {
		this.vendorContactTelephno = vendorContactTelephno;
	}

	public String getSubSlot() {
		return subSlot;
	}

	public void setSubSlot(String subSlot) {
		this.subSlot = subSlot;
	}

	public String getVatNo() {
		return vatNo;
	}

	public void setVatNo(String vatNo) {
		this.vatNo = vatNo;
	}

	public String getRelatedParty() {
		return relatedParty;
	}

	public void setRelatedParty(String relatedParty) {
		this.relatedParty = relatedParty;
	}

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
	
	
	

}
