package com.feedertech.finance.controlscreen.vendormaster;

import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;


/*F0165*/

public class VendorMasterBean {

	/**
	 * new DropDown
	 */
	private String id;
	private String text;

	private String vendorCode;
	private String vendorName;
	private String vendorShortName;
	private String vendorAddress;
	private String vendorAddress1;
	private String countryId;
	private String countryName;
	private String vendorOfficTelephno;
	private String vendorFaxNumber;
	private String telexNo;
	private String vendorEmail;
	private String vendorCreditLimit;
	private String currencyCode;
	private String currencyName;
	private String exchangrRate;
	private String accountHeadCode;
	private String accountHeadName;
	private String bunkerSupplier;
	private String vendorContactPerson;
	private String vendorContactEmail;
	private String vendorContatcTelephno;
	private String vendorContactFaxNumber;
	private String vendorActive;

	/**
	 * vendor type
	 */
	private String vendorType;
	private String slotOperator;
	private String vesselOperator;
	private String subSlot;
	private String jvPartner;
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
	private String corressBankAccountNumner;
	private String corressBankAccountName;
	private String corressBankAccountAddr;
	private String corressBankSwiftCode;
	private String vatNo;
	
	private String tinNumber;
	private String idType;
	private String typeID;
	private String stateCode;
	private String postalCode;
	private String countryCode;
	private String cityName;

	private String createdBy;
	private String createdDate;
	private String modifiedBy;
	private String modifiedDate;
	private List<VendorMasterBean> files;
	private String Filename;
	private String Filepath;
	private boolean edit;

	public List<VendorMasterBean> getFiles() {
		return files;
	}

	public void setFiles(List<VendorMasterBean> files) {
		this.files = files;
	}

	public String getFilename() {
		return Filename;
	}

	public void setFilename(String filename) {
		Filename = filename;
	}

	public String getFilepath() {
		return Filepath;
	}

	public void setFilepath(String filepath) {
		Filepath = filepath;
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

	public String getVatNo() {
		return vatNo;
	}

	public void setVatNo(String vatNo) {
		this.vatNo = vatNo;
	}

	/**
	 * @return the vendorCode
	 */

	public String getVendorCode() {
		return vendorCode;
	}

	/**
	 * @return the id
	 */
	public String getId() {
		return id;
	}

	/**
	 * @param id
	 *            the id to set
	 */
	public void setId(String id) {
		this.id = id;
	}

	/**
	 * @return the text
	 */
	public String getText() {
		return text;
	}

	/**
	 * @param text
	 *            the text to set
	 */
	public void setText(String text) {
		this.text = text;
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
	 * @return the countryName
	 */


	public String getCountryName() {
		return countryName;
	}

	/**
	 * @param countryName
	 *            the countryName to set
	 */
	public void setCountryName(String countryName) {
		this.countryName = countryName;
	}

	/**
	 * @return the vendorOfficTelephno
	 */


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
	 * @return the currencyName
	 */

	@AuditLoggable(fieldName = "VENDOR_CURR_CODE", displayName = "Currency Name")
	public String getCurrencyName() {
		return currencyName;
	}

	/**
	 * @param currencyName
	 *            the currencyName to set
	 */
	public void setCurrencyName(String currencyName) {
		this.currencyName = currencyName;
	}

	/**
	 * @return the exchangrRate
	 */

	@AuditLoggable(fieldName = "VENDOR_EXG_RATE", displayName = "Exchange Rate")
	public String getExchangrRate() {
		return exchangrRate;
	}

	/**
	 * @param exchangrRate
	 *            the exchangrRate to set
	 */
	public void setExchangrRate(String exchangrRate) {
		this.exchangrRate = exchangrRate;
	}

	/**
	 * @return the accountHeadCode
	 */

	public String getAccountHeadCode() {
		return accountHeadCode;
	}

	/**
	 * @param accountHeadCode
	 *            the accountHeadCode to set
	 */
	public void setAccountHeadCode(String accountHeadCode) {
		this.accountHeadCode = accountHeadCode;
	}

	/**
	 * @return the accountHeadName
	 */

	
	public String getAccountHeadName() {
		return accountHeadName;
	}

	/**
	 * @param accountHeadName
	 *            the accountHeadName to set
	 */
	public void setAccountHeadName(String accountHeadName) {
		this.accountHeadName = accountHeadName;
	}

	/**
	 * @return the bunkerSupplier
	 */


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
	 * @return the vendorContatcTelephno
	 */

	@AuditLoggable(fieldName = "VENDOR_CONTACT_TEL_NUM", displayName = "Contact Phone number")
	public String getVendorContatcTelephno() {
		return vendorContatcTelephno;
	}

	/**
	 * @param vendorContatcTelephno
	 *            the vendorContatcTelephno to set
	 */
	public void setVendorContatcTelephno(String vendorContatcTelephno) {
		this.vendorContatcTelephno = vendorContatcTelephno;
	}

	/**
	 * @return the vendorContactFaxNumber
	 */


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
	 * @return the corressBankAccountNumner
	 */


	public String getCorressBankAccountNumner() {
		return corressBankAccountNumner;
	}

	/**
	 * @param corressBankAccountNumner
	 *            the corressBankAccountNumner to set
	 */
	public void setCorressBankAccountNumner(String corressBankAccountNumner) {
		this.corressBankAccountNumner = corressBankAccountNumner;
	}

	/**
	 * @return the corressBankAccountName
	 */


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


	public String getSubSlot() {
		return subSlot;
	}

	public void setSubSlot(String subSlot) {
		this.subSlot = subSlot;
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

	public boolean isEdit() {
		return edit;
	}

	public void setEdit(boolean edit) {
		this.edit = edit;
	}
	
	

}
