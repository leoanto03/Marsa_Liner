package com.feedertech.operations.transhipment.jakartaPortCost;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class JakartaTSPortCostBean {
	
	private String rateControlCode;
	private String pol;
	private String pod;
	private String rateType;
	
	private String customerCategory;
	private String customer;
	private String emailid;
	private String emailBankID;
	private String customercode;
	private String customerShortName;
	private List<JakartaTSPortCostBean> serviceallocation;
	private List<JakartaTSPortCostBean> files;
	private String containertype;
	private String containertypeId;
	private String containercode;
	private BigDecimal floorrate;
	private BigDecimal ceilrate;
	private String fromdate;
	private String todate;
	private double exchangeRate;
	private String stack;
	private String shipment;
	
	private Double d20 ;	
	private Double d40;
	private Double d45;
	
	private Double m20;										
	private Double m40;	
	private Double m45;	
	
	private Double r20;			
	private Double r40;
	
	private Double oogr20;			
	private Double oogr40;
	
	private Double imco_20;	
	private Double imco_40;	
	
	private Double flexi_20;	
	private Double flexi_40;
	
	private Double di20;	
	private Double di40;
	
	private Double d20_aed;	
	private Double d40_aed;
	private Double d45_aed;
	
	private Double m20_aed;										
	private Double m40_aed;	
	private Double m45_aed;	
	
	private Double r20_aed;			
	private Double r40_aed;
	
	private Double oogr20_aed;			
	private Double oogr40_aed;
	
	private Double imco_20_aed;	
	private Double imco_40_aed;	
	
	private Double flexi_20_aed;	
	private Double flexi_40_aed;
	
	private Double di20_aed;	
	private Double di40_aed;
	
	private String portCode;
	private String portName;
	
	private float rate;
	private float rateaed;
	private String currency;
	private String userId;
	
	private List<JakartaTSPortCostBean> lratecontrol;
	private Double mi20;	
	private Double mi40;
	private Double mi20_aed;	
	private Double mi40_aed;
	private String portType;
	private String mlo;
	private String payer;
	ArrayList handson;
	private String createdBy;
	private String createdDt;
	private String filename;
	private String filepath;
	private boolean checkFlag;
	
	private String mloName;
	private String payerName;
	
	
	
	public String getMloName() {
		return mloName;
	}
	public void setMloName(String mloName) {
		this.mloName = mloName;
	}
	public String getPayerName() {
		return payerName;
	}
	public void setPayerName(String payerName) {
		this.payerName = payerName;
	}
	public boolean isCheckFlag() {
		return checkFlag;
	}
	public void setCheckFlag(boolean checkFlag) {
		this.checkFlag = checkFlag;
	}
	public List<JakartaTSPortCostBean> getFiles() {
		return files;
	}
	public void setFiles(List<JakartaTSPortCostBean> files) {
		this.files = files;
	}
	public String getFilename() {
		return filename;
	}
	public void setFilename(String filename) {
		this.filename = filename;
	}
	public String getFilepath() {
		return filepath;
	}
	public void setFilepath(String filepath) {
		this.filepath = filepath;
	}
	public String getCreatedBy() {
		return createdBy;
	}
	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}
	public String getCreatedDt() {
		return createdDt;
	}
	public void setCreatedDt(String createdDt) {
		this.createdDt = createdDt;
	}
	public ArrayList getHandson() {
		return handson;
	}
	public void setHandson(ArrayList handson) {
		this.handson = handson;
	}
	public String getMlo() {
		return mlo;
	}
	public void setMlo(String mlo) {
		this.mlo = mlo;
	}
	public String getPayer() {
		return payer;
	}
	public void setPayer(String payer) {
		this.payer = payer;
	}
	public String getRateControlCode() {
		return rateControlCode;
	}
	public void setRateControlCode(String rateControlCode) {
		this.rateControlCode = rateControlCode;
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
	public String getRateType() {
		return rateType;
	}
	public void setRateType(String rateType) {
		this.rateType = rateType;
	}
	public String getCustomerCategory() {
		return customerCategory;
	}
	public void setCustomerCategory(String customerCategory) {
		this.customerCategory = customerCategory;
	}
	public String getCustomer() {
		return customer;
	}
	public void setCustomer(String customer) {
		this.customer = customer;
	}
	public String getEmailid() {
		return emailid;
	}
	public void setEmailid(String emailid) {
		this.emailid = emailid;
	}
	public String getEmailBankID() {
		return emailBankID;
	}
	public void setEmailBankID(String emailBankID) {
		this.emailBankID = emailBankID;
	}
	public String getCustomercode() {
		return customercode;
	}
	public void setCustomercode(String customercode) {
		this.customercode = customercode;
	}
	public String getCustomerShortName() {
		return customerShortName;
	}
	public void setCustomerShortName(String customerShortName) {
		this.customerShortName = customerShortName;
	}
	public List<JakartaTSPortCostBean> getServiceallocation() {
		return serviceallocation;
	}
	public void setServiceallocation(List<JakartaTSPortCostBean> serviceallocation) {
		this.serviceallocation = serviceallocation;
	}
	public String getContainertype() {
		return containertype;
	}
	public void setContainertype(String containertype) {
		this.containertype = containertype;
	}
	public String getContainertypeId() {
		return containertypeId;
	}
	public void setContainertypeId(String containertypeId) {
		this.containertypeId = containertypeId;
	}
	public String getContainercode() {
		return containercode;
	}
	public void setContainercode(String containercode) {
		this.containercode = containercode;
	}
	public BigDecimal getFloorrate() {
		return floorrate;
	}
	public void setFloorrate(BigDecimal floorrate) {
		this.floorrate = floorrate;
	}
	public BigDecimal getCeilrate() {
		return ceilrate;
	}
	public void setCeilrate(BigDecimal ceilrate) {
		this.ceilrate = ceilrate;
	}
	public String getFromdate() {
		return fromdate;
	}
	public void setFromdate(String fromdate) {
		this.fromdate = fromdate;
	}
	public String getTodate() {
		return todate;
	}
	public void setTodate(String todate) {
		this.todate = todate;
	}
	public double getExchangeRate() {
		return exchangeRate;
	}
	public void setExchangeRate(double exchangeRate) {
		this.exchangeRate = exchangeRate;
	}
	public String getStack() {
		return stack;
	}
	public void setStack(String stack) {
		this.stack = stack;
	}
	public String getShipment() {
		return shipment;
	}
	public void setShipment(String shipment) {
		this.shipment = shipment;
	}
	public Double getD20() {
		return d20;
	}
	public void setD20(Double d20) {
		this.d20 = d20;
	}
	public Double getD40() {
		return d40;
	}
	public void setD40(Double d40) {
		this.d40 = d40;
	}
	public Double getD45() {
		return d45;
	}
	public void setD45(Double d45) {
		this.d45 = d45;
	}
	public Double getM20() {
		return m20;
	}
	public void setM20(Double m20) {
		this.m20 = m20;
	}
	public Double getM40() {
		return m40;
	}
	public void setM40(Double m40) {
		this.m40 = m40;
	}
	public Double getM45() {
		return m45;
	}
	public void setM45(Double m45) {
		this.m45 = m45;
	}
	public Double getR20() {
		return r20;
	}
	public void setR20(Double r20) {
		this.r20 = r20;
	}
	public Double getR40() {
		return r40;
	}
	public void setR40(Double r40) {
		this.r40 = r40;
	}
	public Double getOogr20() {
		return oogr20;
	}
	public void setOogr20(Double oogr20) {
		this.oogr20 = oogr20;
	}
	public Double getOogr40() {
		return oogr40;
	}
	public void setOogr40(Double oogr40) {
		this.oogr40 = oogr40;
	}
	public Double getImco_20() {
		return imco_20;
	}
	public void setImco_20(Double imco_20) {
		this.imco_20 = imco_20;
	}
	public Double getImco_40() {
		return imco_40;
	}
	public void setImco_40(Double imco_40) {
		this.imco_40 = imco_40;
	}
	public Double getFlexi_20() {
		return flexi_20;
	}
	public void setFlexi_20(Double flexi_20) {
		this.flexi_20 = flexi_20;
	}
	public Double getFlexi_40() {
		return flexi_40;
	}
	public void setFlexi_40(Double flexi_40) {
		this.flexi_40 = flexi_40;
	}
	public Double getDi20() {
		return di20;
	}
	public void setDi20(Double di20) {
		this.di20 = di20;
	}
	public Double getDi40() {
		return di40;
	}
	public void setDi40(Double di40) {
		this.di40 = di40;
	}
	public Double getD20_aed() {
		return d20_aed;
	}
	public void setD20_aed(Double d20_aed) {
		this.d20_aed = d20_aed;
	}
	public Double getD40_aed() {
		return d40_aed;
	}
	public void setD40_aed(Double d40_aed) {
		this.d40_aed = d40_aed;
	}
	public Double getD45_aed() {
		return d45_aed;
	}
	public void setD45_aed(Double d45_aed) {
		this.d45_aed = d45_aed;
	}
	public Double getM20_aed() {
		return m20_aed;
	}
	public void setM20_aed(Double m20_aed) {
		this.m20_aed = m20_aed;
	}
	public Double getM40_aed() {
		return m40_aed;
	}
	public void setM40_aed(Double m40_aed) {
		this.m40_aed = m40_aed;
	}
	public Double getM45_aed() {
		return m45_aed;
	}
	public void setM45_aed(Double m45_aed) {
		this.m45_aed = m45_aed;
	}
	public Double getR20_aed() {
		return r20_aed;
	}
	public void setR20_aed(Double r20_aed) {
		this.r20_aed = r20_aed;
	}
	public Double getR40_aed() {
		return r40_aed;
	}
	public void setR40_aed(Double r40_aed) {
		this.r40_aed = r40_aed;
	}
	public Double getOogr20_aed() {
		return oogr20_aed;
	}
	public void setOogr20_aed(Double oogr20_aed) {
		this.oogr20_aed = oogr20_aed;
	}
	public Double getOogr40_aed() {
		return oogr40_aed;
	}
	public void setOogr40_aed(Double oogr40_aed) {
		this.oogr40_aed = oogr40_aed;
	}
	public Double getImco_20_aed() {
		return imco_20_aed;
	}
	public void setImco_20_aed(Double imco_20_aed) {
		this.imco_20_aed = imco_20_aed;
	}
	public Double getImco_40_aed() {
		return imco_40_aed;
	}
	public void setImco_40_aed(Double imco_40_aed) {
		this.imco_40_aed = imco_40_aed;
	}
	public Double getFlexi_20_aed() {
		return flexi_20_aed;
	}
	public void setFlexi_20_aed(Double flexi_20_aed) {
		this.flexi_20_aed = flexi_20_aed;
	}
	public Double getFlexi_40_aed() {
		return flexi_40_aed;
	}
	public void setFlexi_40_aed(Double flexi_40_aed) {
		this.flexi_40_aed = flexi_40_aed;
	}
	public Double getDi20_aed() {
		return di20_aed;
	}
	public void setDi20_aed(Double di20_aed) {
		this.di20_aed = di20_aed;
	}
	public Double getDi40_aed() {
		return di40_aed;
	}
	public void setDi40_aed(Double di40_aed) {
		this.di40_aed = di40_aed;
	}
	public String getPortCode() {
		return portCode;
	}
	public void setPortCode(String portCode) {
		this.portCode = portCode;
	}
	public String getPortName() {
		return portName;
	}
	public void setPortName(String portName) {
		this.portName = portName;
	}
	public float getRate() {
		return rate;
	}
	public void setRate(float rate) {
		this.rate = rate;
	}
	public float getRateaed() {
		return rateaed;
	}
	public void setRateaed(float rateaed) {
		this.rateaed = rateaed;
	}
	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	public List<JakartaTSPortCostBean> getLratecontrol() {
		return lratecontrol;
	}
	public void setLratecontrol(List<JakartaTSPortCostBean> lratecontrol) {
		this.lratecontrol = lratecontrol;
	}
	public Double getMi20() {
		return mi20;
	}
	public void setMi20(Double mi20) {
		this.mi20 = mi20;
	}
	public Double getMi40() {
		return mi40;
	}
	public void setMi40(Double mi40) {
		this.mi40 = mi40;
	}
	public Double getMi20_aed() {
		return mi20_aed;
	}
	public void setMi20_aed(Double mi20_aed) {
		this.mi20_aed = mi20_aed;
	}
	public Double getMi40_aed() {
		return mi40_aed;
	}
	public void setMi40_aed(Double mi40_aed) {
		this.mi40_aed = mi40_aed;
	}
	public String getPortType() {
		return portType;
	}
	public void setPortType(String portType) {
		this.portType = portType;
	}
	
}
