package com.feedertech.finance.controlscreen.tariff.agencytariff;

import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "agency_tariff", formCode = "F0201")

public class AgencyTariffBean {
	
	//Spcl
	

	private String spclexpLadenPaymentBasics;
	private String spclexpEmtyPaymentBasics;
	private String spclimpLadenPaymentBasics;
	private String spclimpEmptyPaymentBasics;
	private String spclexportLadenSSF;
	private String spclexportLadenNonSSF;
	private String spclexportEmptySSF;
	private String spclexportEmptyNonSSF;
	private String spclimportLandanSSF;
	private String spclimportLandanNonSSF;
	private String spclimportEmptySSF;
	private String spclimportEmptyNonSSF;
	private String spclcustomerCodes;
	private  List spclcustomer;
	private String filename;
	//
	private int agencyTariffId;
	private String agentCode;
	private String agentName;
	private String agentId;
	private String agentAddress;
	private String service;
	private List pols;
	private List slot;
	private List customer;
	private String lumpSumAmt;
	private String agencyLumpSum;
	private String slotCodes;
	private String customerCodes;
	private String voyage;
	private String pol;
	private String currency;
	private String currencyName;
	private String principal;
	private String agreePeriod;
	private String effectiveDate;
	private String effectiveToDate;
	private String noticePeriod;
	private String paymentTerms;
	private String attendanceFeesSSF;
	private String attendanceFeesNonSSF;
	private String agencyFeePaymentBasis;
	private String agencyFeesSSF;
	private String agencyFeesNonSSF;
	private String commissionPaymentBasis;
	private String exportLadenSSF;
	private String tbExportLadenSSF;
	private String exportLadenNonSSF;
	private String tbExportLadenNonSSF;
	private String exportEmptySSF;
	private String tbExportEmptySSF;
	private String exportEmptyNonSSF;
	private String tbExportEmptyNonSSF;
	private String importLandanSSF;
	private String tbImportLandanSSF;
	private String importLandanNonSSF;
	private String tbImportLandanNonSSF;
	private String importEmptySSF;
	private String tbImportEmptySSF;
	private String importEmptyNonSSF;
	private String tbImportEmptyNonSSF;
	private String agencyConveyanceSSF;
	private String agencyConveyanceNonSSF;
	private String agencyConveyancePaymentBasis;
	private String  expLadenPaymentBasics;
	private String  tbExpLadenPaymentBasics;
	private String  expEmtyPaymentBasics;
	private String  tbExpEmtyPaymentBasics;
	private String  impLadenPaymentBasics;
	private String  tbImpLadenPaymentBasics;
	private String  impEmptyPaymentBasics;
	private String  tbImpEmptyPaymentBasics;
	private String agencyCommunicationSSF;
	private String agencyCommunicationNonSSF;
	private String agencyCommunicationBasis;
	private String othersSSF;
	private String othersNonSSF;
	private String othersPaymentBasis;
	private String attendanceFeesSSF1;
	private String attendanceFeesNonSSF1;
	private String serviceName;
	private String noticePeriodType;
	private String fromDate;
	private String toDate;
	private boolean editFix;
	private String id;
	private String text;
	private String companyName;
	private String companyAddress;
	private String location;
	private List<AgencyTariffBean> tempPolList;
	private List<AgencyTariffBean> tempMloList;
	private List<AgencyTariffBean> tempSlotList;
	private List<AgencyTariffBean> fileList;
	private List<AgencyTariffExtraFeesBean> extraChargeOther;
	private List<AgencyTariffExtraFeesBean> extraCharges;
	private String pol1;
	private String customer1;
	private String slot1;
	
	private String exportLaden;
	private String exportEmty;
	private String importLaden;
	private String importEmty;
	private String agencyFees;
	private String managingOffice;
	
	
	public String getTbExpLadenPaymentBasics() {
		return tbExpLadenPaymentBasics;
	}

	public void setTbExpLadenPaymentBasics(String tbExpLadenPaymentBasics) {
		this.tbExpLadenPaymentBasics = tbExpLadenPaymentBasics;
	}
	
	
	public String getTbExpEmtyPaymentBasics() {
		return tbExpEmtyPaymentBasics;
	}

	public void setTbExpEmtyPaymentBasics(String tbExpEmtyPaymentBasics) {
		this.tbExpEmtyPaymentBasics = tbExpEmtyPaymentBasics;
	}

	public String getTbImpLadenPaymentBasics() {
		return tbImpLadenPaymentBasics;
	}

	public void setTbImpLadenPaymentBasics(String tbImpLadenPaymentBasics) {
		this.tbImpLadenPaymentBasics = tbImpLadenPaymentBasics;
	}

	public String getTbImpEmptyPaymentBasics() {
		return tbImpEmptyPaymentBasics;
	}

	public void setTbImpEmptyPaymentBasics(String tbImpEmptyPaymentBasics) {
		this.tbImpEmptyPaymentBasics = tbImpEmptyPaymentBasics;
	}
	
	public String getTbExportLadenSSF() {
		return tbExportLadenSSF;
	}

	public void setTbExportLadenSSF(String tbExportLadenSSF) {
		this.tbExportLadenSSF = tbExportLadenSSF;
	}

	public String getTbExportLadenNonSSF() {
		return tbExportLadenNonSSF;
	}

	public void setTbExportLadenNonSSF(String tbExportLadenNonSSF) {
		this.tbExportLadenNonSSF = tbExportLadenNonSSF;
	}

	public String getTbExportEmptySSF() {
		return tbExportEmptySSF;
	}

	public void setTbExportEmptySSF(String tbExportEmptySSF) {
		this.tbExportEmptySSF = tbExportEmptySSF;
	}

	public String getTbExportEmptyNonSSF() {
		return tbExportEmptyNonSSF;
	}

	public void setTbExportEmptyNonSSF(String tbExportEmptyNonSSF) {
		this.tbExportEmptyNonSSF = tbExportEmptyNonSSF;
	}

	public String getTbImportLandanSSF() {
		return tbImportLandanSSF;
	}

	public void setTbImportLandanSSF(String tbImportLandanSSF) {
		this.tbImportLandanSSF = tbImportLandanSSF;
	}

	public String getTbImportLandanNonSSF() {
		return tbImportLandanNonSSF;
	}

	public void setTbImportLandanNonSSF(String tbImportLandanNonSSF) {
		this.tbImportLandanNonSSF = tbImportLandanNonSSF;
	}

	public String getTbImportEmptySSF() {
		return tbImportEmptySSF;
	}

	public void setTbImportEmptySSF(String tbImportEmptySSF) {
		this.tbImportEmptySSF = tbImportEmptySSF;
	}

	public String getTbImportEmptyNonSSF() {
		return tbImportEmptyNonSSF;
	}

	public void setTbImportEmptyNonSSF(String tbImportEmptyNonSSF) {
		this.tbImportEmptyNonSSF = tbImportEmptyNonSSF;
	}
	
	

	public String getEffectiveToDate() {
		return effectiveToDate;
	}

	public void setEffectiveToDate(String effectiveToDate) {
		this.effectiveToDate = effectiveToDate;
	}

	public String getPol1() {
		return pol1;
	}

	public void setPol1(String pol1) {
		this.pol1 = pol1;
	}

	public String getCustomer1() {
		return customer1;
	}

	public void setCustomer1(String customer1) {
		this.customer1 = customer1;
	}

	public String getSlot1() {
		return slot1;
	}

	public void setSlot1(String slot1) {
		this.slot1 = slot1;
	}

	public List getSlot() {
		return slot;
	}

	public void setSlot(List slot) {
		this.slot = slot;
	}

	public List getCustomer() {
		return customer;
	}

	public void setCustomer(List customer) {
		this.customer = customer;
	}

	public String getSlotCodes() {
		return slotCodes;
	}

	public void setSlotCodes(String slotCodes) {
		this.slotCodes = slotCodes;
	}

	public String getCustomerCodes() {
		return customerCodes;
	}

	public void setCustomerCodes(String customerCodes) {
		this.customerCodes = customerCodes;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public String getCompanyAddress() {
		return companyAddress;
	}

	public void setCompanyAddress(String companyAddress) {
		this.companyAddress = companyAddress;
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

	public boolean isEditFix() {
		return editFix;
	}

	public void setEditFix(boolean editFix) {
		this.editFix = editFix;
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

	@AuditLoggable(fieldName = "notice_period_type", displayName = "Notice Period Type")
	public String getNoticePeriodType() {
		return noticePeriodType;
	}

	public void setNoticePeriodType(String noticePeriodType) {
		this.noticePeriodType = noticePeriodType;
	}

	public String getAgentId() {
		return agentId;
	}

	public void setAgentId(String agentId) {
		this.agentId = agentId;
	}

	public String getCurrencyName() {
		return currencyName;
	}

	public void setCurrencyName(String currencyName) {
		this.currencyName = currencyName;
	}

	@AuditLoggable(fieldName = "name_of_agent", displayName = "Name of Agent")
	public String getAgentCode() {
		return agentCode;
	}

	public void setAgentCode(String agentCode) {
		this.agentCode = agentCode;
	}

	public String getAgentName() {
		return agentName;
	}

	public void setAgentName(String agentName) {
		this.agentName = agentName;
	}

	@AuditLoggable(fieldName = "agent_address", displayName = "Agent Location/Address")
	public String getAgentAddress() {
		return agentAddress;
	}

	public void setAgentAddress(String agentAddress) {
		this.agentAddress = agentAddress;
	}

	public String getService() {
		return service;
	}

	public void setService(String service) {
		this.service = service;
	}

	public String getVoyage() {
		return voyage;
	}

	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}

	@AuditLoggable(fieldName = "pol", displayName = "Port")
	public String getPol() {
		return pol;
	}

	public void setPol(String pol) {
		this.pol = pol;
	}

	@AuditLoggable(fieldName = "currency_code", displayName = "Currency")
	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	@AuditLoggable(fieldName = "managing_office", displayName = "Managing Office/Principal")
	public String getPrincipal() {
		return principal;
	}

	public void setPrincipal(String principal) {
		this.principal = principal;
	}

	@AuditLoggable(fieldName = "agreement_period", displayName = "Agreement Period")
	public String getAgreePeriod() {
		return agreePeriod;
	}

	public void setAgreePeriod(String agreePeriod) {
		this.agreePeriod = agreePeriod;
	}

	@AuditLoggable(fieldName = "indefinite_date", displayName = "Effective Date")
	public String getEffectiveDate() {
		return effectiveDate;
	}

	public void setEffectiveDate(String effectiveDate) {
		this.effectiveDate = effectiveDate;
	}

	@AuditLoggable(fieldName = "notice_period", displayName = "Notice Period")
	public String getNoticePeriod() {
		return noticePeriod;
	}

	public void setNoticePeriod(String noticePeriod) {
		this.noticePeriod = noticePeriod;
	}

	@AuditLoggable(fieldName = "terms_of_payment", displayName = "Terms of Payment")
	public String getPaymentTerms() {
		return paymentTerms;
	}

	public void setPaymentTerms(String paymentTerms) {
		this.paymentTerms = paymentTerms;
	}

	@AuditLoggable(fieldName = "vessel_atten_fees_ssf", displayName = "Vessel Attendance Fees SSF")
	public String getAttendanceFeesSSF() {
		return attendanceFeesSSF;
	}

	public void setAttendanceFeesSSF(String attendanceFeesSSF) {
		this.attendanceFeesSSF = attendanceFeesSSF;
	}

	@AuditLoggable(fieldName = "vessel_atten_fees_non_ssf", displayName = "Vessel Attendance Fees Non SSF")
	public String getAttendanceFeesNonSSF() {
		return attendanceFeesNonSSF;
	}

	public void setAttendanceFeesNonSSF(String attendanceFeesNonSSF) {
		this.attendanceFeesNonSSF = attendanceFeesNonSSF;
	}

	public String getAgencyFeePaymentBasis() {
		return agencyFeePaymentBasis;
	}

	public void setAgencyFeePaymentBasis(String agencyFeePaymentBasis) {
		this.agencyFeePaymentBasis = agencyFeePaymentBasis;
	}

	public String getAgencyFeesSSF() {
		return agencyFeesSSF;
	}

	public void setAgencyFeesSSF(String agencyFeesSSF) {
		this.agencyFeesSSF = agencyFeesSSF;
	}

	public String getAgencyFeesNonSSF() {
		return agencyFeesNonSSF;
	}

	public void setAgencyFeesNonSSF(String agencyFeesNonSSF) {
		this.agencyFeesNonSSF = agencyFeesNonSSF;
	}

	@AuditLoggable(fieldName = "box_co_basics_payment", displayName = "Basics of Payment")
	public String getCommissionPaymentBasis() {
		return commissionPaymentBasis;
	}

	public void setCommissionPaymentBasis(String commissionPaymentBasis) {
		this.commissionPaymentBasis = commissionPaymentBasis;
	}

	@AuditLoggable(fieldName = "export_laden_ssf", displayName = "Export Laden SSF")
	public String getExportLadenSSF() {
		return exportLadenSSF;
	}

	public void setExportLadenSSF(String exportLadenSSF) {
		this.exportLadenSSF = exportLadenSSF;
	}

	@AuditLoggable(fieldName = "export_laden_non_ssf", displayName = "Export Laden Non SSF")
	public String getExportLadenNonSSF() {
		return exportLadenNonSSF;
	}

	public void setExportLadenNonSSF(String exportLadenNonSSF) {
		this.exportLadenNonSSF = exportLadenNonSSF;
	}

	@AuditLoggable(fieldName = "export_empty_ssf", displayName = "Export Empty SSF")
	public String getExportEmptySSF() {
		return exportEmptySSF;
	}

	public void setExportEmptySSF(String exportEmptySSF) {
		this.exportEmptySSF = exportEmptySSF;
	}

	@AuditLoggable(fieldName = "export_empty_non_ssf", displayName = "Export Empty Non SSF")
	public String getExportEmptyNonSSF() {
		return exportEmptyNonSSF;
	}

	public void setExportEmptyNonSSF(String exportEmptyNonSSF) {
		this.exportEmptyNonSSF = exportEmptyNonSSF;
	}

	@AuditLoggable(fieldName = "import_laden_ssf", displayName = "Import Laden SSF")
	public String getImportLandanSSF() {
		return importLandanSSF;
	}

	public void setImportLandanSSF(String importLandanSSF) {
		this.importLandanSSF = importLandanSSF;
	}

	@AuditLoggable(fieldName = "import_laden_non_ssf", displayName = "Import Laden Non SSF")
	public String getImportLandanNonSSF() {
		return importLandanNonSSF;
	}

	public void setImportLandanNonSSF(String importLandanNonSSF) {
		this.importLandanNonSSF = importLandanNonSSF;
	}

	@AuditLoggable(fieldName = "import_empty_ssf", displayName = "Import Empty SSF")
	public String getImportEmptySSF() {
		return importEmptySSF;
	}

	public void setImportEmptySSF(String importEmptySSF) {
		this.importEmptySSF = importEmptySSF;
	}

	@AuditLoggable(fieldName = "import_empty_non_ssf", displayName = "Import Empty Non SSF")
	public String getImportEmptyNonSSF() {
		return importEmptyNonSSF;
	}

	public void setImportEmptyNonSSF(String importEmptyNonSSF) {
		this.importEmptyNonSSF = importEmptyNonSSF;
	}

	@AuditLoggable(fieldName = "agency_conveyance_ssf", displayName = "Agency Conveyance SSF")
	public String getAgencyConveyanceSSF() {
		return agencyConveyanceSSF;
	}

	public void setAgencyConveyanceSSF(String agencyConveyanceSSF) {
		this.agencyConveyanceSSF = agencyConveyanceSSF;
	}

	@AuditLoggable(fieldName = "agency_conveyance_non_ssf", displayName = "Agency Conveyance Non SSF")
	public String getAgencyConveyanceNonSSF() {
		return agencyConveyanceNonSSF;
	}

	public void setAgencyConveyanceNonSSF(String agencyConveyanceNonSSF) {
		this.agencyConveyanceNonSSF = agencyConveyanceNonSSF;
	}

	@AuditLoggable(fieldName = "agency_convey_basic_payment", displayName = "Agency Basis of Payment")
	public String getAgencyConveyancePaymentBasis() {
		return agencyConveyancePaymentBasis;
	}

	public void setAgencyConveyancePaymentBasis(String agencyConveyancePaymentBasis) {
		this.agencyConveyancePaymentBasis = agencyConveyancePaymentBasis;
	}

	@AuditLoggable(fieldName = "agency_comm_ssf", displayName = "Agency Communication SSF")
	public String getAgencyCommunicationSSF() {
		return agencyCommunicationSSF;
	}

	public void setAgencyCommunicationSSF(String agencyCommunicationSSF) {
		this.agencyCommunicationSSF = agencyCommunicationSSF;
	}

	@AuditLoggable(fieldName = "agency_comm_non_ssf", displayName = "Agency Communication Non SSF")
	public String getAgencyCommunicationNonSSF() {
		return agencyCommunicationNonSSF;
	}

	public void setAgencyCommunicationNonSSF(String agencyCommunicationNonSSF) {
		this.agencyCommunicationNonSSF = agencyCommunicationNonSSF;
	}

	@AuditLoggable(fieldName = "agency_comm_basic_payment", displayName = "Agency Communication Basis")
	public String getAgencyCommunicationBasis() {
		return agencyCommunicationBasis;
	}

	public void setAgencyCommunicationBasis(String agencyCommunicationBasis) {
		this.agencyCommunicationBasis = agencyCommunicationBasis;
	}

	@AuditLoggable(fieldName = "vessel_atten_fees_ssf", displayName = "SSF")
	public String getOthersSSF() {
		return othersSSF;
	}

	public void setOthersSSF(String othersSSF) {
		this.othersSSF = othersSSF;
	}

	@AuditLoggable(fieldName = "vessel_atten_fees_non__ssf", displayName = "Non SSF")
	public String getOthersNonSSF() {
		return othersNonSSF;
	}

	public void setOthersNonSSF(String othersNonSSF) {
		this.othersNonSSF = othersNonSSF;
	}

	public String getOthersPaymentBasis() {
		return othersPaymentBasis;
	}

	public void setOthersPaymentBasis(String othersPaymentBasis) {
		this.othersPaymentBasis = othersPaymentBasis;
	}

	public String getAttendanceFeesSSF1() {
		return attendanceFeesSSF1;
	}

	public void setAttendanceFeesSSF1(String attendanceFeesSSF1) {
		this.attendanceFeesSSF1 = attendanceFeesSSF1;
	}

	public String getAttendanceFeesNonSSF1() {
		return attendanceFeesNonSSF1;
	}

	public void setAttendanceFeesNonSSF1(String attendanceFeesNonSSF1) {
		this.attendanceFeesNonSSF1 = attendanceFeesNonSSF1;
	}

	public String getServiceName() {
		return serviceName;
	}

	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}

	public List<AgencyTariffBean> getTempMloList() {
		return tempMloList;
	}

	public void setTempMloList(List<AgencyTariffBean> tempMloList) {
		this.tempMloList = tempMloList;
	}

	public List<AgencyTariffBean> getTempSlotList() {
		return tempSlotList;
	}

	public void setTempSlotList(List<AgencyTariffBean> tempSlotList) {
		this.tempSlotList = tempSlotList;
	}

	public List getPols() {
		return pols;
	}

	public void setPols(List pols) {
		this.pols = pols;
	}

	public List<AgencyTariffBean> getTempPolList() {
		return tempPolList;
	}

	public void setTempPolList(List<AgencyTariffBean> tempPolList) {
		this.tempPolList = tempPolList;
	}

	public List<AgencyTariffExtraFeesBean> getExtraChargeOther() {
		return extraChargeOther;
	}

	public void setExtraChargeOther(List<AgencyTariffExtraFeesBean> extraChargeOther) {
		this.extraChargeOther = extraChargeOther;
	}

	public List<AgencyTariffExtraFeesBean> getExtraCharges() {
		return extraCharges;
	}

	public void setExtraCharges(List<AgencyTariffExtraFeesBean> extraCharges) {
		this.extraCharges = extraCharges;
	}

	public String getLumpSumAmt() {
		return lumpSumAmt;
	}

	public void setLumpSumAmt(String lumpSumAmt) {
		this.lumpSumAmt = lumpSumAmt;
	}

	public String getAgencyLumpSum() {
		return agencyLumpSum;
	}

	public void setAgencyLumpSum(String agencyLumpSum) {
		this.agencyLumpSum = agencyLumpSum;
	}

	public String getExpLadenPaymentBasics() {
		return expLadenPaymentBasics;
	}

	public void setExpLadenPaymentBasics(String expLadenPaymentBasics) {
		this.expLadenPaymentBasics = expLadenPaymentBasics;
	}

	public String getExpEmtyPaymentBasics() {
		return expEmtyPaymentBasics;
	}

	public void setExpEmtyPaymentBasics(String expEmtyPaymentBasics) {
		this.expEmtyPaymentBasics = expEmtyPaymentBasics;
	}

	public String getImpLadenPaymentBasics() {
		return impLadenPaymentBasics;
	}

	public void setImpLadenPaymentBasics(String impLadenPaymentBasics) {
		this.impLadenPaymentBasics = impLadenPaymentBasics;
	}

	public String getImpEmptyPaymentBasics() {
		return impEmptyPaymentBasics;
	}

	public void setImpEmptyPaymentBasics(String impEmptyPaymentBasics) {
		this.impEmptyPaymentBasics = impEmptyPaymentBasics;
	}
	@AuditLoggable(fieldName = "agencyTariffId", displayName = "Agency Tariff Id")
	public int getAgencyTariffId() {
		return agencyTariffId;
	}

	public void setAgencyTariffId(int agencyTariffId) {
		this.agencyTariffId = agencyTariffId;
	}

	public String getSpclexpLadenPaymentBasics() {
		return spclexpLadenPaymentBasics;
	}

	public void setSpclexpLadenPaymentBasics(String spclexpLadenPaymentBasics) {
		this.spclexpLadenPaymentBasics = spclexpLadenPaymentBasics;
	}

	public String getSpclexpEmtyPaymentBasics() {
		return spclexpEmtyPaymentBasics;
	}

	public void setSpclexpEmtyPaymentBasics(String spclexpEmtyPaymentBasics) {
		this.spclexpEmtyPaymentBasics = spclexpEmtyPaymentBasics;
	}

	public String getSpclimpLadenPaymentBasics() {
		return spclimpLadenPaymentBasics;
	}

	public void setSpclimpLadenPaymentBasics(String spclimpLadenPaymentBasics) {
		this.spclimpLadenPaymentBasics = spclimpLadenPaymentBasics;
	}

	public String getSpclimpEmptyPaymentBasics() {
		return spclimpEmptyPaymentBasics;
	}

	public void setSpclimpEmptyPaymentBasics(String spclimpEmptyPaymentBasics) {
		this.spclimpEmptyPaymentBasics = spclimpEmptyPaymentBasics;
	}

	public String getSpclexportLadenSSF() {
		return spclexportLadenSSF;
	}

	public void setSpclexportLadenSSF(String spclexportLadenSSF) {
		this.spclexportLadenSSF = spclexportLadenSSF;
	}

	public String getSpclexportLadenNonSSF() {
		return spclexportLadenNonSSF;
	}

	public void setSpclexportLadenNonSSF(String spclexportLadenNonSSF) {
		this.spclexportLadenNonSSF = spclexportLadenNonSSF;
	}

	public String getSpclexportEmptySSF() {
		return spclexportEmptySSF;
	}

	public void setSpclexportEmptySSF(String spclexportEmptySSF) {
		this.spclexportEmptySSF = spclexportEmptySSF;
	}

	public String getSpclexportEmptyNonSSF() {
		return spclexportEmptyNonSSF;
	}

	public void setSpclexportEmptyNonSSF(String spclexportEmptyNonSSF) {
		this.spclexportEmptyNonSSF = spclexportEmptyNonSSF;
	}

	public String getSpclimportLandanSSF() {
		return spclimportLandanSSF;
	}

	public void setSpclimportLandanSSF(String spclimportLandanSSF) {
		this.spclimportLandanSSF = spclimportLandanSSF;
	}

	public String getSpclimportLandanNonSSF() {
		return spclimportLandanNonSSF;
	}

	public void setSpclimportLandanNonSSF(String spclimportLandanNonSSF) {
		this.spclimportLandanNonSSF = spclimportLandanNonSSF;
	}

	public String getSpclimportEmptySSF() {
		return spclimportEmptySSF;
	}

	public void setSpclimportEmptySSF(String spclimportEmptySSF) {
		this.spclimportEmptySSF = spclimportEmptySSF;
	}

	public String getSpclimportEmptyNonSSF() {
		return spclimportEmptyNonSSF;
	}

	public void setSpclimportEmptyNonSSF(String spclimportEmptyNonSSF) {
		this.spclimportEmptyNonSSF = spclimportEmptyNonSSF;
	}

	public String getSpclcustomerCodes() {
		return spclcustomerCodes;
	}

	public void setSpclcustomerCodes(String spclcustomerCodes) {
		this.spclcustomerCodes = spclcustomerCodes;
	}

	public List getSpclcustomer() {
		return spclcustomer;
	}

	public void setSpclcustomer(List spclcustomer) {
		this.spclcustomer = spclcustomer;
	}
	
	private String supervisionFeesSSF;
	private String supervisionFeesNonSSF;

	@AuditLoggable(fieldName = "supervision_fees_ssf", displayName = "Supervision Fees SSF")
	public String getSupervisionFeesSSF() {
		return supervisionFeesSSF;
	}

	public void setSupervisionFeesSSF(String supervisionFeesSSF) {
		this.supervisionFeesSSF = supervisionFeesSSF;
	}

	@AuditLoggable(fieldName = "supervision_fees_non_ssf", displayName = "Supervision Fees Non SSF")
	public String getSupervisionFeesNonSSF() {
		return supervisionFeesNonSSF;
	}

	public void setSupervisionFeesNonSSF(String supervisionFeesNonSSF) {
		this.supervisionFeesNonSSF = supervisionFeesNonSSF;
	}
	
	private String transportationSundriesSSF;
	private String transportationSundriesNonSSF;
	private String transportationSundriesBasis;

	@AuditLoggable(fieldName = "transportation_sundries_ssf", displayName = "Transportation Sundries SSF")
	public String getTransportationSundriesSSF() {
		return transportationSundriesSSF;
	}

	public void setTransportationSundriesSSF(String transportationSundriesSSF) {
		this.transportationSundriesSSF = transportationSundriesSSF;
	}

	@AuditLoggable(fieldName = "transportation_sundries_non_ssf", displayName = "Transportation Sundries Non SSF")
	public String getTransportationSundriesNonSSF() {
		return transportationSundriesNonSSF;
	}

	public void setTransportationSundriesNonSSF(String transportationSundriesNonSSF) {
		this.transportationSundriesNonSSF = transportationSundriesNonSSF;
	}

	@AuditLoggable(fieldName = "transportation_sundries_basic_payment", displayName = "Transportation Sundries Basis")
	public String getTransportationSundriesBasis() {
		return transportationSundriesBasis;
	}

	public void setTransportationSundriesBasis(String transportationSundriesBasis) {
		this.transportationSundriesBasis = transportationSundriesBasis;
	}
	
	private String gstSSF;
	private String gstNonSSF;

    public String getGstSSF() {
		return gstSSF;
	}

	public void setGstSSF(String gstSSF) {
		this.gstSSF = gstSSF;
	}

	public String getGstNonSSF() {
		return gstNonSSF;
	}

	public void setGstNonSSF(String gstNonSSF) {
		this.gstNonSSF = gstNonSSF;
	}
	
	private String dardanellesInSSF;
	private String dardanellesInNonSSF;
	private String dardanellesOutSSF;
	private String dardanellesOutNonSSF;
	private String communicationsDardanellesInSSF;
	private String communicationsDardanellesInNonSSF;
	private String communicationsDardanellesOutSSF;
	private String communicationsDardanellesOutNonSSF;

    public String getDardanellesInSSF() {
		return dardanellesInSSF;
	}

	public void setDardanellesInSSF(String dardanellesInSSF) {
		this.dardanellesInSSF = dardanellesInSSF;
	}

	public String getDardanellesInNonSSF() {
		return dardanellesInNonSSF;
	}

	public void setDardanellesInNonSSF(String dardanellesInNonSSF) {
		this.dardanellesInNonSSF = dardanellesInNonSSF;
	}

	public String getDardanellesOutSSF() {
		return dardanellesOutSSF;
	}

	public void setDardanellesOutSSF(String dardanellesOutSSF) {
		this.dardanellesOutSSF = dardanellesOutSSF;
	}

	public String getDardanellesOutNonSSF() {
		return dardanellesOutNonSSF;
	}

	public void setDardanellesOutNonSSF(String dardanellesOutNonSSF) {
		this.dardanellesOutNonSSF = dardanellesOutNonSSF;
	}

	public String getCommunicationsDardanellesInSSF() {
		return communicationsDardanellesInSSF;
	}

	public void setCommunicationsDardanellesInSSF(String communicationsDardanellesInSSF) {
		this.communicationsDardanellesInSSF = communicationsDardanellesInSSF;
	}

	public String getCommunicationsDardanellesInNonSSF() {
		return communicationsDardanellesInNonSSF;
	}

	public void setCommunicationsDardanellesInNonSSF(String communicationsDardanellesInNonSSF) {
		this.communicationsDardanellesInNonSSF = communicationsDardanellesInNonSSF;
	}

	public String getCommunicationsDardanellesOutSSF() {
		return communicationsDardanellesOutSSF;
	}

	public void setCommunicationsDardanellesOutSSF(String communicationsDardanellesOutSSF) {
		this.communicationsDardanellesOutSSF = communicationsDardanellesOutSSF;
	}

	public String getCommunicationsDardanellesOutNonSSF() {
		return communicationsDardanellesOutNonSSF;
	}

	public void setCommunicationsDardanellesOutNonSSF(String communicationsDardanellesOutNonSSF) {
		this.communicationsDardanellesOutNonSSF = communicationsDardanellesOutNonSSF;
	}
	
	private String informationServiceFeesSSF;
	private String informationServiceFeesNonSSF;

	@AuditLoggable(fieldName = "information_service_fees_ssf", displayName = "Information Service Fees SSF")
    public String getInformationServiceFeesSSF() {
		return informationServiceFeesSSF;
	}

	public void setInformationServiceFeesSSF(String informationServiceFeesSSF) {
		this.informationServiceFeesSSF = informationServiceFeesSSF;
	}

	@AuditLoggable(fieldName = "information_service_fees_non_ssf", displayName = "Information Service Fees Non SSF")
	public String getInformationServiceFeesNonSSF() {
		return informationServiceFeesNonSSF;
	}

	public void setInformationServiceFeesNonSSF(String informationServiceFeesNonSSF) {
		this.informationServiceFeesNonSSF = informationServiceFeesNonSSF;
	}
	
	private String transhipmentCurrency;

	@AuditLoggable(fieldName = "transhipement_currency_code", displayName = "Transhipment Currency")
	public String getTranshipmentCurrency() {
		return transhipmentCurrency;
	}

	public void setTranshipmentCurrency(String transhipmentCurrency) {
		this.transhipmentCurrency = transhipmentCurrency;
	}
	
	private String exportLadenTwenty;
	private String exportLadenFourty;
	private String exportEmptyTwenty;
	private String exportEmptyFourty;
	private String importLadenTwenty;
	private String importLadenFourty;
	private String importEmptyTwenty;
	private String importEmptyFourty;

	@AuditLoggable(fieldName = "export_laden_twenty", displayName = "Export Laden Twenty")
    public String getExportLadenTwenty() {
		return exportLadenTwenty;
	}

	public void setExportLadenTwenty(String exportLadenTwenty) {
		this.exportLadenTwenty = exportLadenTwenty;
	}

	@AuditLoggable(fieldName = "export_laden_fourty", displayName = "Export Laden Fourty")
	public String getExportLadenFourty() {
		return exportLadenFourty;
	}

	public void setExportLadenFourty(String exportLadenFourty) {
		this.exportLadenFourty = exportLadenFourty;
	}

	@AuditLoggable(fieldName = "export_empty_twenty", displayName = "Export Empty Twenty")
	public String getExportEmptyTwenty() {
		return exportEmptyTwenty;
	}

	public void setExportEmptyTwenty(String exportEmptyTwenty) {
		this.exportEmptyTwenty = exportEmptyTwenty;
	}

	@AuditLoggable(fieldName = "export_empty_fourty", displayName = "Export Empty Fourty")
	public String getExportEmptyFourty() {
		return exportEmptyFourty;
	}

	public void setExportEmptyFourty(String exportEmptyFourty) {
		this.exportEmptyFourty = exportEmptyFourty;
	}

	@AuditLoggable(fieldName = "import_laden_twenty", displayName = "Import Laden Twenty")
	public String getImportLadenTwenty() {
		return importLadenTwenty;
	}

	public void setImportLadenTwenty(String importLadenTwenty) {
		this.importLadenTwenty = importLadenTwenty;
	}

	@AuditLoggable(fieldName = "import_laden_fourty", displayName = "Import Laden Fourty")
	public String getImportLadenFourty() {
		return importLadenFourty;
	}

	public void setImportLadenFourty(String importLadenFourty) {
		this.importLadenFourty = importLadenFourty;
	}

	@AuditLoggable(fieldName = "import_empty_twenty", displayName = "Import Empty Twenty")
	public String getImportEmptyTwenty() {
		return importEmptyTwenty;
	}

	public void setImportEmptyTwenty(String importEmptyTwenty) {
		this.importEmptyTwenty = importEmptyTwenty;
	}

	@AuditLoggable(fieldName = "import_empty_fourty", displayName = "Import Empty Fourty")
	public String getImportEmptyFourty() {
		return importEmptyFourty;
	}

	public void setImportEmptyFourty(String importEmptyFourty) {
		this.importEmptyFourty = importEmptyFourty;
	}
	
	private String transExportLadenTwenty;
	private String transExportLadenFourty;
	private String transExportEmptyTwenty;
	private String transExportEmptyFourty;
	private String transImportLadenTwenty;
	private String transImportLadenFourty;
	private String transImportEmptyTwenty;
	private String transImportEmptyFourty;

	@AuditLoggable(fieldName = "trans_export_laden_twenty", displayName = "Trans Export Laden Twenty")
	public String getTransExportLadenTwenty() {
		return transExportLadenTwenty;
	}

	public void setTransExportLadenTwenty(String transExportLadenTwenty) {
		this.transExportLadenTwenty = transExportLadenTwenty;
	}

	@AuditLoggable(fieldName = "trans_export_laden_twenty", displayName = "Trans Export Laden Twenty")
	public String getTransExportLadenFourty() {
		return transExportLadenFourty;
	}

	public void setTransExportLadenFourty(String transExportLadenFourty) {
		this.transExportLadenFourty = transExportLadenFourty;
	}

	@AuditLoggable(fieldName = "trans_export_laden_twenty", displayName = "Trans Export Laden Twenty")
	public String getTransExportEmptyTwenty() {
		return transExportEmptyTwenty;
	}

	public void setTransExportEmptyTwenty(String transExportEmptyTwenty) {
		this.transExportEmptyTwenty = transExportEmptyTwenty;
	}

	@AuditLoggable(fieldName = "trans_export_laden_twenty", displayName = "Trans Export Laden Twenty")
	public String getTransExportEmptyFourty() {
		return transExportEmptyFourty;
	}

	public void setTransExportEmptyFourty(String transExportEmptyFourty) {
		this.transExportEmptyFourty = transExportEmptyFourty;
	}

	@AuditLoggable(fieldName = "trans_export_laden_twenty", displayName = "Trans Export Laden Twenty")
	public String getTransImportLadenTwenty() {
		return transImportLadenTwenty;
	}

	public void setTransImportLadenTwenty(String transImportLadenTwenty) {
		this.transImportLadenTwenty = transImportLadenTwenty;
	}

	@AuditLoggable(fieldName = "trans_export_laden_twenty", displayName = "Trans Export Laden Twenty")
	public String getTransImportLadenFourty() {
		return transImportLadenFourty;
	}

	public void setTransImportLadenFourty(String transImportLadenFourty) {
		this.transImportLadenFourty = transImportLadenFourty;
	}

	@AuditLoggable(fieldName = "trans_export_laden_twenty", displayName = "Trans Export Laden Twenty")
	public String getTransImportEmptyTwenty() {
		return transImportEmptyTwenty;
	}

	public void setTransImportEmptyTwenty(String transImportEmptyTwenty) {
		this.transImportEmptyTwenty = transImportEmptyTwenty;
	}

	@AuditLoggable(fieldName = "trans_export_laden_twenty", displayName = "Trans Export Laden Twenty")
	public String getTransImportEmptyFourty() {
		return transImportEmptyFourty;
	}

	public void setTransImportEmptyFourty(String transImportEmptyFourty) {
		this.transImportEmptyFourty = transImportEmptyFourty;
	}

	public List<AgencyTariffBean> getFileList() {
		return fileList;
	}

	public void setFileList(List<AgencyTariffBean> fileList) {
		this.fileList = fileList;
	}

	public String getFilename() {
		return filename;
	}

	public void setFilename(String filename) {
		this.filename = filename;
	}
	
	private boolean successFlag;

	public boolean isSuccessFlag() {
		return successFlag;
	}

	public void setSuccessFlag(boolean successFlag) {
		this.successFlag = successFlag;
	}
	
	private String startTime;
	private String endTime;
	private String diff;

	public String getStartTime() {
		return startTime;
	}

	public void setStartTime(String startTime) {
		this.startTime = startTime;
	}

	public String getEndTime() {
		return endTime;
	}

	public void setEndTime(String endTime) {
		this.endTime = endTime;
	}

	public String getDiff() {
		return diff;
	}

	public void setDiff(String diff) {
		this.diff = diff;
	}
	
	private String berthingFacilitateFeesSSF;
	private String berthingFacilitateFeesNonSSF;

	@AuditLoggable(fieldName = "berthing_facilitate_fees_ssf", displayName = "Berthing Facilitate Fees SSF")
	public String getBerthingFacilitateFeesSSF() {
		return berthingFacilitateFeesSSF;
	}

	public void setBerthingFacilitateFeesSSF(String berthingFacilitateFeesSSF) {
		this.berthingFacilitateFeesSSF = berthingFacilitateFeesSSF;
	}

	@AuditLoggable(fieldName = "berthing_facilitate_fees_non_ssf", displayName = "Berthing Facilitate Fees Non SSF")
	public String getBerthingFacilitateFeesNonSSF() {
		return berthingFacilitateFeesNonSSF;
	}

	public void setBerthingFacilitateFeesNonSSF(String berthingFacilitateFeesNonSSF) {
		this.berthingFacilitateFeesNonSSF = berthingFacilitateFeesNonSSF;
	}
	
	private String slotKillImpPaymentBasics;
	private String slotKillExpPaymentBasics;
	private String slotKillImportSSF;
	private String slotKillImportNonSSF;
	private String slotKillExportSSF;
	private String slotKillExportNonSSF;

	@AuditLoggable(fieldName = "slot_kill_import_basics_payment", displayName = "Slot Kill Imp Payment Basics")
	public String getSlotKillImpPaymentBasics() {
		return slotKillImpPaymentBasics;
	}

	public void setSlotKillImpPaymentBasics(String slotKillImpPaymentBasics) {
		this.slotKillImpPaymentBasics = slotKillImpPaymentBasics;
	}

	@AuditLoggable(fieldName = "slot_kill_export_basics_payment", displayName = "Slot Kill Exp Payment Basics")
	public String getSlotKillExpPaymentBasics() {
		return slotKillExpPaymentBasics;
	}

	public void setSlotKillExpPaymentBasics(String slotKillExpPaymentBasics) {
		this.slotKillExpPaymentBasics = slotKillExpPaymentBasics;
	}

	@AuditLoggable(fieldName = "slot_kill_import_ssf", displayName = "Slot Kill Import SSF")
	public String getSlotKillImportSSF() {
		return slotKillImportSSF;
	}

	public void setSlotKillImportSSF(String slotKillImportSSF) {
		this.slotKillImportSSF = slotKillImportSSF;
	}

	@AuditLoggable(fieldName = "slot_kill_import_non_ssf", displayName = "Slot Kill Import Non-SSF")
	public String getSlotKillImportNonSSF() {
		return slotKillImportNonSSF;
	}

	public void setSlotKillImportNonSSF(String slotKillImportNonSSF) {
		this.slotKillImportNonSSF = slotKillImportNonSSF;
	}

	@AuditLoggable(fieldName = "slot_kill_export_ssf", displayName = "Slot Kill Export SSF")
	public String getSlotKillExportSSF() {
		return slotKillExportSSF;
	}

	public void setSlotKillExportSSF(String slotKillExportSSF) {
		this.slotKillExportSSF = slotKillExportSSF;
	}

	@AuditLoggable(fieldName = "slot_kill_export_non_ssf", displayName = "Slot Kill Export Non-SSF")
	public String getSlotKillExportNonSSF() {
		return slotKillExportNonSSF;
	}

	public void setSlotKillExportNonSSF(String slotKillExportNonSSF) {
		this.slotKillExportNonSSF = slotKillExportNonSSF;
	}
	
	private String administrativeFeeSSF;
	private String administrativeFeeNonSSF;
	
	@AuditLoggable(fieldName = "administrative_fee_ssf", displayName = "Administrative Fee SSF")
	public String getAdministrativeFeeSSF() {
		return administrativeFeeSSF;
	}

	public void setAdministrativeFeeSSF(String administrativeFeeSSF) {
		this.administrativeFeeSSF = administrativeFeeSSF;
	}

	@AuditLoggable(fieldName = "administrative_fee_non_ssf", displayName = "Administrative Fee Non SSF")
	public String getAdministrativeFeeNonSSF() {
		return administrativeFeeNonSSF;
	}

	public void setAdministrativeFeeNonSSF(String administrativeFeeNonSSF) {
		this.administrativeFeeNonSSF = administrativeFeeNonSSF;
	}
	
	private String stampDutyPostStampsSSF;
	private String stampDutyPostStampsNonSSF;
	private String stampDutyPostStampsBasis;

	@AuditLoggable(fieldName = "stamp_duty_post_stamps_ssf", displayName = "Administrative Fee SSF")
	public String getStampDutyPostStampsSSF() {
		return stampDutyPostStampsSSF;
	}

	public void setStampDutyPostStampsSSF(String stampDutyPostStampsSSF) {
		this.stampDutyPostStampsSSF = stampDutyPostStampsSSF;
	}

	@AuditLoggable(fieldName = "stamp_duty_post_stamps_non_ssf", displayName = "Administrative Fee Non SSF")
	public String getStampDutyPostStampsNonSSF() {
		return stampDutyPostStampsNonSSF;
	}

	public void setStampDutyPostStampsNonSSF(String stampDutyPostStampsNonSSF) {
		this.stampDutyPostStampsNonSSF = stampDutyPostStampsNonSSF;
	}

	@AuditLoggable(fieldName = "stamp_duty_post_stamps_basic_payment", displayName = "Stamp Duty and Post Stamps")
	public String getStampDutyPostStampsBasis() {
		return stampDutyPostStampsBasis;
	}

	public void setStampDutyPostStampsBasis(String stampDutyPostStampsBasis) {
		this.stampDutyPostStampsBasis = stampDutyPostStampsBasis;
	}
	
	private String correspondenceSSF;
	private String correspondenceNonSSF;
	private String correspondenceBasis;
	
	private String customsClearanceSSF;
	private String customsClearanceNonSSF;
	private String customsClearanceBasis;
	
	private String carHireSSF;
	private String carHireNonSSF;
	private String carHireBasis;


	public String getCorrespondenceSSF() {
		return correspondenceSSF;
	}

	public void setCorrespondenceSSF(String correspondenceSSF) {
		this.correspondenceSSF = correspondenceSSF;
	}

	public String getCorrespondenceNonSSF() {
		return correspondenceNonSSF;
	}

	public void setCorrespondenceNonSSF(String correspondenceNonSSF) {
		this.correspondenceNonSSF = correspondenceNonSSF;
	}

	public String getCorrespondenceBasis() {
		return correspondenceBasis;
	}

	public void setCorrespondenceBasis(String correspondenceBasis) {
		this.correspondenceBasis = correspondenceBasis;
	}

	public String getCustomsClearanceSSF() {
		return customsClearanceSSF;
	}

	public void setCustomsClearanceSSF(String customsClearanceSSF) {
		this.customsClearanceSSF = customsClearanceSSF;
	}

	public String getCustomsClearanceNonSSF() {
		return customsClearanceNonSSF;
	}

	public void setCustomsClearanceNonSSF(String customsClearanceNonSSF) {
		this.customsClearanceNonSSF = customsClearanceNonSSF;
	}

	public String getCustomsClearanceBasis() {
		return customsClearanceBasis;
	}

	public void setCustomsClearanceBasis(String customsClearanceBasis) {
		this.customsClearanceBasis = customsClearanceBasis;
	}

	public String getCarHireSSF() {
		return carHireSSF;
	}

	public void setCarHireSSF(String carHireSSF) {
		this.carHireSSF = carHireSSF;
	}

	public String getCarHireNonSSF() {
		return carHireNonSSF;
	}

	public void setCarHireNonSSF(String carHireNonSSF) {
		this.carHireNonSSF = carHireNonSSF;
	}

	public String getCarHireBasis() {
		return carHireBasis;
	}

	public void setCarHireBasis(String carHireBasis) {
		this.carHireBasis = carHireBasis;
	}

	public String getExportLaden() {
		return exportLaden;
	}

	public void setExportLaden(String exportLaden) {
		this.exportLaden = exportLaden;
	}

	public String getExportEmty() {
		return exportEmty;
	}

	public void setExportEmty(String exportEmty) {
		this.exportEmty = exportEmty;
	}

	public String getImportLaden() {
		return importLaden;
	}

	public void setImportLaden(String importLaden) {
		this.importLaden = importLaden;
	}

	public String getImportEmty() {
		return importEmty;
	}

	public void setImportEmty(String importEmty) {
		this.importEmty = importEmty;
	}

	public String getAgencyFees() {
		return agencyFees;
	}

	public void setAgencyFees(String agencyFees) {
		this.agencyFees = agencyFees;
	}

	public String getManagingOffice() {
		return managingOffice;
	}

	public void setManagingOffice(String managingOffice) {
		this.managingOffice = managingOffice;
	}

}
