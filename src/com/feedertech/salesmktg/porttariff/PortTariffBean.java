package com.feedertech.salesmktg.porttariff;

import java.util.ArrayList;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;
@AuditLoggableType(tableName = "Port Tariff", formCode = "F0149")
public class PortTariffBean {
	private String id;
	private String porttariffId;
	private String port;
	private String validFrom;
	private String validTo;
	private String chargeType;
	private String currency;
	private String slabOn;
	private String chargeOn;
	private String directCalc = "0";
	private String displayOrder = "0";
	private String chargescode;
	private String chargesname;
	private String copyPort;
	private String slabCode;
	private String slabDesc;
	private String calcutetype;
	private String voyage;
	public String getVoyage() {
		return voyage;
	}

	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}

	private String serviceTax;
	private ArrayList detailData;
	private ArrayList slabhandson;
	private Integer portSeq;
	
	public Integer getPortSeq() {
		return portSeq;
	}

	public void setPortSeq(Integer portSeq) {
		this.portSeq = portSeq;
	}

	private String chargetype1;
    private double portTypeAmt;
    private double portTypeAmtTc;
    private double exchange;
    public double getExchange() {
		return exchange;
	}

	public void setExchange(double exchange) {
		this.exchange = exchange;
	}

	private double tax;
	


	public double getTax() {
		return tax;
	}

	public void setTax(double tax) {
		this.tax = tax;
	}

	public double getPortTypeAmtTc() {
		return portTypeAmtTc;
	}

	public void setPortTypeAmtTc(double portTypeAmtTc) {
		this.portTypeAmtTc = portTypeAmtTc;
	}

	public String getChargetype1() {
		return chargetype1;
	}

	public void setChargetype1(String chargetype1) {
		this.chargetype1 = chargetype1;
	}

	public double getPortTypeAmt() {
		return portTypeAmt;
	}

	public void setPortTypeAmt(double portTypeAmt) {
		this.portTypeAmt = portTypeAmt;
	}

	private double from;
	private double to;
	private double chargeunit;
	private String isActive;
	private double minimum;
	private String increamental;

	private String chargetypenew;
	private String remarks;
	private boolean active;
	private String rebate;
	private String text;
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@AuditLoggable(fieldName = "port", displayName = "Port")
	public String getPort() {
		return port;
	}

	public void setPort(String port) {
		this.port = port;
	}
	@AuditLoggable(fieldName = "valid_from", displayName = "Valid From")
	public String getValidFrom() {
		return validFrom;
	}

	public void setValidFrom(String validFrom) {
		this.validFrom = validFrom;
	}
	public String getValidTo() {
		return validTo;
	}

	public void setValidTo(String validTo) {
		this.validTo = validTo;
	}
	@AuditLoggable(fieldName = "PORT_CHARGE_TYPE", displayName = "PORT Charge Type")
	public String getChargeType() {
		return chargeType;
	}

	public void setChargeType(String chargeType) {
		this.chargeType = chargeType;
	}
	@AuditLoggable(fieldName = "currency_code", displayName = "Currency")
	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}
	@AuditLoggable(fieldName = "slab_on", displayName = "Slab On")
	public String getSlabOn() {
		return slabOn;
	}

	public void setSlabOn(String slabOn) {
		this.slabOn = slabOn;
	}
	@AuditLoggable(fieldName = "charge_on", displayName = "Charge On")
	public String getChargeOn() {
		return chargeOn;
	}

	public void setChargeOn(String chargeOn) {
		this.chargeOn = chargeOn;
	}
	@AuditLoggable(fieldName = "direct_calculation", displayName = "Direct Calculation")
	public String getDirectCalc() {
		return directCalc;
	}

	public void setDirectCalc(String directCalc) {
		this.directCalc = directCalc;
	}
	@AuditLoggable(fieldName = "display_order", displayName = "Display Order")
	public String getDisplayOrder() {
		return displayOrder;
	}

	public void setDisplayOrder(String displayOrder) {
		this.displayOrder = displayOrder;
	}
	@AuditLoggable(fieldName = "CHARGE_CODE", displayName = "Charges Code")
	public String getChargescode() {
		return chargescode;
	}

	public void setChargescode(String chargescode) {
		this.chargescode = chargescode;
	}
	@AuditLoggable(fieldName = "CHARGE_NAME", displayName = "Charge name")
	public String getChargesname() {
		return chargesname;
	}

	public void setChargesname(String chargesname) {
		this.chargesname = chargesname;
	}
	
	
	public String getCopyPort() {
		return copyPort;
	}

	public void setCopyPort(String copyPort) {
		this.copyPort = copyPort;
	}

	public String getSlabCode() {
		return slabCode;
	}

	public void setSlabCode(String slabCode) {
		this.slabCode = slabCode;
	}

	public String getSlabDesc() {
		return slabDesc;
	}

	public void setSlabDesc(String slabDesc) {
		this.slabDesc = slabDesc;
	}

	public ArrayList getDetailData() {
		return detailData;
	}

	public void setDetailData(ArrayList detailData) {
		this.detailData = detailData;
	}

	public ArrayList getSlabhandson() {
		return slabhandson;
	}

	public void setSlabhandson(ArrayList slabhandson) {
		this.slabhandson = slabhandson;
	}
	@AuditLoggable(fieldName = "range_from", displayName = "From")
	public double getFrom() {
		return from;
	}

	public void setFrom(double from) {
		this.from = from;
	}
	@AuditLoggable(fieldName = "FINANCE_ATTN", displayName = "To")
	public double getTo() {
		return to;
	}

	public void setTo(double to) {
		this.to = to;
	}


	public double getChargeunit() {
		return chargeunit;
	}

	public void setChargeunit(double chargeunit) {
		this.chargeunit = chargeunit;
	}

	public String getIsActive() {
		return isActive;
	}

	public void setIsActive(String isActive) {
		this.isActive = isActive;
	}


	public double getMinimum() {
		return minimum;
	}

	public void setMinimum(double minimum) {
		this.minimum = minimum;
	}

	@AuditLoggable(fieldName = "is_increamental", displayName = "Increamental")
	public String getIncreamental() {
		return increamental;
	}

	public void setIncreamental(String increamental) {
		this.increamental = increamental;
	}

	public String getCalcutetype() {
		return calcutetype;
	}

	public void setCalcutetype(String calcutetype) {
		this.calcutetype = calcutetype;
	}

	public String getChargetypenew() {
		return chargetypenew;
	}

	public void setChargetypenew(String chargetypenew) {
		this.chargetypenew = chargetypenew;
	}

	
	@AuditLoggable(fieldName = "CHARGE_DESC", displayName = "Remarks")
	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public boolean isActive() {
		return active;
	}

	public void setActive(boolean active) {
		this.active = active;
	}

	@AuditLoggable(fieldName = "service_tax_Calc", displayName = "Service Tax")
	public String getServiceTax() {
		return serviceTax;
	}

	public void setServiceTax(String serviceTax) {
		this.serviceTax = serviceTax;
	}

	public String getRebate() {
		return rebate;
	}

	public void setRebate(String rebate) {
		this.rebate = rebate;
	}

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}
	
	private double portTypeAmtBc;
	
	public double getPortTypeAmtBc() {
		return portTypeAmtBc;
	}

	public void setPortTypeAmtBc(double portTypeAmtBc) {
		this.portTypeAmtBc = portTypeAmtBc;
	}

	public String getPorttariffId() {
		return porttariffId;
	}

	public void setPorttariffId(String porttariffId) {
		this.porttariffId = porttariffId;
	}

}
