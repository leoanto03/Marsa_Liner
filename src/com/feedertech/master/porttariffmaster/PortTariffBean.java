package com.feedertech.master.porttariffmaster;

import java.util.ArrayList;

public class PortTariffBean {
	
	private String id;
	private String port;
	private String validFrom;
	private String validTo;
	private String chargeType;
	private String currency;
	private String slabOn;
	private String chargeOn;
	private String directCalc = "0";
	private String displayOrder = "0";
	private String discount = "0";
	private String chargescode;
	private String chargesname;
	private String copyPort;
	private String slabCode;
	private String slabDesc;
	private String calcutetype;
	private String serviceTax;
	private ArrayList detailData;
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getPort() {
		return port;
	}
	public void setPort(String port) {
		this.port = port;
	}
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
	public String getChargeType() {
		return chargeType;
	}
	public void setChargeType(String chargeType) {
		this.chargeType = chargeType;
	}
	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}
	public String getSlabOn() {
		return slabOn;
	}
	public void setSlabOn(String slabOn) {
		this.slabOn = slabOn;
	}
	public String getChargeOn() {
		return chargeOn;
	}
	public void setChargeOn(String chargeOn) {
		this.chargeOn = chargeOn;
	}
	public String getDirectCalc() {
		return directCalc;
	}
	public void setDirectCalc(String directCalc) {
		this.directCalc = directCalc;
	}
	public String getDisplayOrder() {
		return displayOrder;
	}
	public void setDisplayOrder(String displayOrder) {
		this.displayOrder = displayOrder;
	}
	public String getDiscount() {
		return discount;
	}
	public void setDiscount(String discount) {
		this.discount = discount;
	}
	public String getChargescode() {
		return chargescode;
	}
	public void setChargescode(String chargescode) {
		this.chargescode = chargescode;
	}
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
	public String getCalcutetype() {
		return calcutetype;
	}
	public void setCalcutetype(String calcutetype) {
		this.calcutetype = calcutetype;
	}
	public String getServiceTax() {
		return serviceTax;
	}
	public void setServiceTax(String serviceTax) {
		this.serviceTax = serviceTax;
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
	public double getFrom() {
		return from;
	}
	public void setFrom(double from) {
		this.from = from;
	}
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
	public String getIncreamental() {
		return increamental;
	}
	public void setIncreamental(String increamental) {
		this.increamental = increamental;
	}
	public String getChargetypenew() {
		return chargetypenew;
	}
	public void setChargetypenew(String chargetypenew) {
		this.chargetypenew = chargetypenew;
	}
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
	public String getRebate() {
		return rebate;
	}
	public void setRebate(String rebate) {
		this.rebate = rebate;
	}
	public String getPortseq() {
		return portseq;
	}
	public void setPortseq(String portseq) {
		this.portseq = portseq;
	}
	public String getVoyage() {
		return voyage;
	}
	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}
	public String getChargetype1() {
		return chargetype1;
	}
	public void setChargetype1(String chargetype1) {
		this.chargetype1 = chargetype1;
	}
	public double getExchange() {
		return exchange;
	}
	public void setExchange(double exchange) {
		this.exchange = exchange;
	}
	public double getPortTypeAmtTc() {
		return portTypeAmtTc;
	}
	public void setPortTypeAmtTc(double portTypeAmtTc) {
		this.portTypeAmtTc = portTypeAmtTc;
	}
	public double getPortTypeAmt() {
		return portTypeAmt;
	}
	public void setPortTypeAmt(double portTypeAmt) {
		this.portTypeAmt = portTypeAmt;
	}
	public double getTax() {
		return tax;
	}
	public void setTax(double tax) {
		this.tax = tax;
	}
	public Integer getPortSeq() {
		return portSeq;
	}
	public void setPortSeq(Integer portSeq) {
		this.portSeq = portSeq;
	}
	public String getSlab_slabon1() {
		return slab_slabon1;
	}
	public void setSlab_slabon1(String slab_slabon1) {
		this.slab_slabon1 = slab_slabon1;
	}
	public String getSlab_range() {
		return slab_range;
	}
	public void setSlab_range(String slab_range) {
		this.slab_range = slab_range;
	}
	public String getSlab_chargePerUnit() {
		return slab_chargePerUnit;
	}
	public void setSlab_chargePerUnit(String slab_chargePerUnit) {
		this.slab_chargePerUnit = slab_chargePerUnit;
	}
	public String getSlab_operation1() {
		return slab_operation1;
	}
	public void setSlab_operation1(String slab_operation1) {
		this.slab_operation1 = slab_operation1;
	}
	public String getSlab_slabon2() {
		return slab_slabon2;
	}
	public void setSlab_slabon2(String slab_slabon2) {
		this.slab_slabon2 = slab_slabon2;
	}
	public String getSlab_operation2() {
		return slab_operation2;
	}
	public void setSlab_operation2(String slab_operation2) {
		this.slab_operation2 = slab_operation2;
	}
	public String getSlab_minimumvalue() {
		return slab_minimumvalue;
	}
	public void setSlab_minimumvalue(String slab_minimumvalue) {
		this.slab_minimumvalue = slab_minimumvalue;
	}
	public String getIncreamental_slabon1() {
		return increamental_slabon1;
	}
	public void setIncreamental_slabon1(String increamental_slabon1) {
		this.increamental_slabon1 = increamental_slabon1;
	}
	public String getIncreamental_range() {
		return increamental_range;
	}
	public void setIncreamental_range(String increamental_range) {
		this.increamental_range = increamental_range;
	}
	public String getIncreamental_chargePerUnit() {
		return increamental_chargePerUnit;
	}
	public void setIncreamental_chargePerUnit(String increamental_chargePerUnit) {
		this.increamental_chargePerUnit = increamental_chargePerUnit;
	}
	public String getIncreamental_operation1() {
		return increamental_operation1;
	}
	public void setIncreamental_operation1(String increamental_operation1) {
		this.increamental_operation1 = increamental_operation1;
	}
	public String getIncreamental_slabon2() {
		return increamental_slabon2;
	}
	public void setIncreamental_slabon2(String increamental_slabon2) {
		this.increamental_slabon2 = increamental_slabon2;
	}
	public String getIncreamental_operation2() {
		return increamental_operation2;
	}
	public void setIncreamental_operation2(String increamental_operation2) {
		this.increamental_operation2 = increamental_operation2;
	}
	public String getIncreamental_minimumvalue() {
		return increamental_minimumvalue;
	}
	public void setIncreamental_minimumvalue(String increamental_minimumvalue) {
		this.increamental_minimumvalue = increamental_minimumvalue;
	}
	public String getSlabcalc() {
		return slabcalc;
	}
	public void setSlabcalc(String slabcalc) {
		this.slabcalc = slabcalc;
	}
	public String getFlatcalc() {
		return flatcalc;
	}
	public void setFlatcalc(String flatcalc) {
		this.flatcalc = flatcalc;
	}
	public String getIncrcalc() {
		return incrcalc;
	}
	public void setIncrcalc(String incrcalc) {
		this.incrcalc = incrcalc;
	}
	private ArrayList slabhandson;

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
	
	private String portseq;
	private String voyage;
	private String chargetype1;
	private double exchange;
	private double portTypeAmtTc;
	private double portTypeAmt;
	private double tax;
	private Integer portSeq;
	
	private String slab_slabon1;
	private String slab_range;
	private String slab_chargePerUnit;
	private String slab_operation1;
	private String slab_slabon2;
	private String slab_operation2;
	private String slab_minimumvalue;
	private String increamental_slabon1;
	private String increamental_range;
	private String increamental_chargePerUnit;
	private String increamental_operation1;
	private String increamental_slabon2;
	private String increamental_operation2;
	private String increamental_minimumvalue;
	
	private String slabcalc;
	private String flatcalc;
	private String incrcalc;

}
