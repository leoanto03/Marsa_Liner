package com.feedertech.finance.transaction.jvaccounts.jvAccounting;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "JV_ACCOUNTING_HDR", formCode = "F0214")

public class JointVentureAccountingBean implements Serializable {

	private String jVAccountCode;
	private String jvAccountDate;
	private String vesselName;
	private String vesselCode;
	private String voyageCode;
	private String vendorName;
	private String partnerCode;
	private String partnerName;
	private double sharingPercentage;
	private String agreementNo;
	private String currencyCode;
	private String currencyName;
	private String vesselOperatorCode;
	private String vesselOperatorName;
	private String commencementDate;
	private String completionDate;
	private String jvType;
	private String portCode;
	private String slotCode;
	private String slotName;
	private String pol;
	private String pod;
	private String sectorCode;
	private String poolQuoteCode;
	private double revenueTotal;
	private double operatingCostTotal;
	private double finalAmount;
	private int m20;
	private int m40;
	private int d20;
	private int d40;
	private int imco;
	private List<JointVentureAccountingDetailBean> detail;
	private String id;
	private String text;
	private JointVentureOperatingCostBean operatingCostDetail;

	public String getjVAccountCode() {
		return jVAccountCode;
	}

	public void setjVAccountCode(String jVAccountCode) {
		this.jVAccountCode = jVAccountCode;
	}

	@AuditLoggable(fieldName = "jv_acct_date", displayName = "Accounting Date")
	public String getJvAccountDate() {
		return jvAccountDate;
	}

	public void setJvAccountDate(String jvAccountDate) {
		this.jvAccountDate = jvAccountDate;
	}

	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	@AuditLoggable(fieldName = "vessel_code", displayName = "Vessel")
	public String getVesselCode() {
		return vesselCode;
	}

	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}

	@AuditLoggable(fieldName = "VOYAGE_ID", displayName = "Voyage")
	public String getVoyageCode() {
		return voyageCode;
	}

	public void setVoyageCode(String voyageCode) {
		this.voyageCode = voyageCode;
	}

	public String getVendorName() {
		return vendorName;
	}

	public void setVendorName(String vendorName) {
		this.vendorName = vendorName;
	}

	@AuditLoggable(fieldName = "PARTNER_ID", displayName = "JV Partner")
	public String getPartnerCode() {
		return partnerCode;
	}

	public void setPartnerCode(String partnerCode) {
		this.partnerCode = partnerCode;
	}

	public String getPartnerName() {
		return partnerName;
	}

	public void setPartnerName(String partnerName) {
		this.partnerName = partnerName;
	}

	@AuditLoggable(fieldName = "agreement_no", displayName = "Agreement No.")
	public String getAgreementNo() {
		return agreementNo;
	}

	public void setAgreementNo(String agreementNo) {
		this.agreementNo = agreementNo;
	}

	@AuditLoggable(fieldName = "currency", displayName = "Currency")
	public String getCurrencyCode() {
		return currencyCode;
	}

	public void setCurrencyCode(String currencyCode) {
		this.currencyCode = currencyCode;
	}

	public String getCurrencyName() {
		return currencyName;
	}

	public void setCurrencyName(String currencyName) {
		this.currencyName = currencyName;
	}

	@AuditLoggable(fieldName = "vsl_operator", displayName = "Vessel Operator")
	public String getVesselOperatorCode() {
		return vesselOperatorCode;
	}

	public void setVesselOperatorCode(String vesselOperatorCode) {
		this.vesselOperatorCode = vesselOperatorCode;
	}

	public String getVesselOperatorName() {
		return vesselOperatorName;
	}

	public void setVesselOperatorName(String vesselOperatorName) {
		this.vesselOperatorName = vesselOperatorName;
	}

	@AuditLoggable(fieldName = "commence_date", displayName = "Commencement Date")
	public String getCommencementDate() {
		return commencementDate;
	}

	public void setCommencementDate(String commencementDate) {
		this.commencementDate = commencementDate;
	}

	@AuditLoggable(fieldName = "completion_date", displayName = "Completion Date")
	public String getCompletionDate() {
		return completionDate;
	}

	public void setCompletionDate(String completionDate) {
		this.completionDate = completionDate;
	}

	@AuditLoggable(fieldName = "jv_type", displayName = "Type Of JV")
	public String getJvType() {
		return jvType;
	}

	public void setJvType(String jvType) {
		this.jvType = jvType;
	}

	public String getPortCode() {
		return portCode;
	}

	public void setPortCode(String portCode) {
		this.portCode = portCode;
	}

	public String getSlotCode() {
		return slotCode;
	}

	public void setSlotCode(String slotCode) {
		this.slotCode = slotCode;
	}

	public String getSlotName() {
		return slotName;
	}

	public void setSlotName(String slotName) {
		this.slotName = slotName;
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

	public String getSectorCode() {
		return sectorCode;
	}

	public void setSectorCode(String sectorCode) {
		this.sectorCode = sectorCode;
	}

	public String getPoolQuoteCode() {
		return poolQuoteCode;
	}

	public void setPoolQuoteCode(String poolQuoteCode) {
		this.poolQuoteCode = poolQuoteCode;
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

	public int getImco() {
		return imco;
	}

	public void setImco(int imco) {
		this.imco = imco;
	}

	public JointVentureOperatingCostBean getOperatingCostDetail() {
		return operatingCostDetail;
	}

	public void setOperatingCostDetail(JointVentureOperatingCostBean operatingCostDetail) {
		this.operatingCostDetail = operatingCostDetail;
	}

	@AuditLoggable(fieldName = "jv_share", displayName = "Percentage of Sharing")
	public double getRevenueTotal() {
		return revenueTotal;
	}

	public double getSharingPercentage() {
		return sharingPercentage;
	}

	public void setSharingPercentage(double sharingPercentage) {
		this.sharingPercentage = sharingPercentage;
	}

	public void setRevenueTotal(double revenueTotal) {
		this.revenueTotal = revenueTotal;
	}

	public double getOperatingCostTotal() {
		return operatingCostTotal;
	}

	public void setOperatingCostTotal(double operatingCostTotal) {
		this.operatingCostTotal = operatingCostTotal;
	}

	public double getFinalAmount() {
		return finalAmount;
	}

	public void setFinalAmount(double finalAmount) {
		this.finalAmount = finalAmount;
	}

	public List<JointVentureAccountingDetailBean> getDetail() {
		return detail;
	}

	public void setDetail(List<JointVentureAccountingDetailBean> detail) {
		this.detail = detail;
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

}
