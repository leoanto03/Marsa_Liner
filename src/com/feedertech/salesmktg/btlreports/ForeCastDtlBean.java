package com.feedertech.salesmktg.btlreports;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "salesforecast_report", formCode = "F3849")
public class ForeCastDtlBean {

    private Integer forecast_id;
    
	private String id;   
	private String text;   

	
	private String vslVoy;   
	private String vessel;
	
	@AuditLoggable(fieldName = "vessel", displayName = "Vessel")
	public String getVessel() {
		return vessel;
	}

	public void setVessel(String vessel) {
		this.vessel = vessel;
	}

	@AuditLoggable(fieldName = "service", displayName = "Service")
	public String getService() {
		return service;
	}

	public void setService(String service) {
		this.service = service;
	}

	private String service;
	private String tons;
    private String pol;         
    private String pod;     
    private String fpod;
    private String eta;          
    private Integer portSequence; 

	private Double f20;
    private Double f40;
    private Double f20rf;
    private Double f40rf;
    private String customer;
    private String custCode;
    private String cargoType;
    private String remarks;
    
	private String createdBy;
    private String createdDate;
  
	private String modifiedBy;
	private String modifiedDate;
    
    private String countryCode;
    private String countryName;
    
    @AuditLoggable(fieldName = "created_by", displayName = "Created By")
    public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	@AuditLoggable(fieldName = "created_date", displayName = "Created Date")
	public String getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(String createdDate) {
		this.createdDate = createdDate;
	}
    
	@AuditLoggable(fieldName = "f20", displayName = "F20")
    public Double getF20() {
		return f20;
	}

	public void setF20(Double f20) {
		this.f20 = f20;
	}

	@AuditLoggable(fieldName = "f40", displayName = "F40")
	public Double getF40() {
		return f40;
	}

	public void setF40(Double f40) {
		this.f40 = f40;
	}

	@AuditLoggable(fieldName = "f20rf", displayName = "F20 RF")
	public Double getF20rf() {
		return f20rf;
	}

	public void setF20rf(Double f20rf) {
		this.f20rf = f20rf;
	}

	@AuditLoggable(fieldName = "f40rf", displayName = "F40 RF")
	public Double getF40rf() {
		return f40rf;
	}

	public void setF40rf(Double f40rf) {
		this.f40rf = f40rf;
	}

	@AuditLoggable(fieldName = "customer_name", displayName = "Customer")
	public String getCustomer() {
		return customer;
	}

	public void setCustomer(String customer) {
		this.customer = customer;
	}

	@AuditLoggable(fieldName = "customer_code", displayName = "Customer Code")
	public String getCustCode() {
		return custCode;
	}

	public void setCustCode(String custCode) {
		this.custCode = custCode;
	}


	@AuditLoggable(fieldName = "vsl_voy", displayName = "Voyage")
	public String getVslVoy() {
		return vslVoy;
	}

	public void setVslVoy(String vslVoy) {
		this.vslVoy = vslVoy;
	}

	@AuditLoggable(fieldName = "pol", displayName = "POL")
	public String getPol() {
		return pol;
	}

	public void setPol(String pol) {
		this.pol = pol;
	}

	@AuditLoggable(fieldName = "pod", displayName = "POD")
	public String getPod() {
		return pod;
	}

	public void setPod(String pod) {
		this.pod = pod;
	}

	@AuditLoggable(fieldName = "eta", displayName = "ETA")
	public String getEta() {
		return eta;
	}

	public void setEta(String eta) {
		this.eta = eta;
	}

	@AuditLoggable(fieldName = "portSequence", displayName = "Port Sequence")
	public Integer getPortSequence() {
		return portSequence;
	}

	public void setPortSequence(Integer portSequence) {
		this.portSequence = portSequence;
	}

	@AuditLoggable(fieldName = "country_code", displayName = "Country Code")
	public String getCountryCode() {
		return countryCode;
	}

	public void setCountryCode(String countryCode) {
		this.countryCode = countryCode;
	}

	public Integer getForecast_id() {
		return forecast_id;
	}

	public void setForecast_id(Integer forecast_id) {
		this.forecast_id = forecast_id;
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

	@AuditLoggable(fieldName = "countryName", displayName = "Country Name")
	public String getCountryName() {
		return countryName;
	}

	public void setCountryName(String countryName) {
		this.countryName = countryName;
	}

	@AuditLoggable(fieldName = "tons", displayName = "Tons")
	public String getTons() {
		return tons;
	}

	public void setTons(String tons) {
		this.tons = tons;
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

	@AuditLoggable(fieldName = "cargotype", displayName = "Cargo Type")
	public String getCargoType() {
		return cargoType;
	}

	public void setCargoType(String cargoType) {
		this.cargoType = cargoType;
	}

	@AuditLoggable(fieldName = "remarks", displayName = "Remarks")
	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	@AuditLoggable(fieldName = "fpod", displayName = "FPOD")
	public String getFpod() {
		return fpod;
	}

	public void setFpod(String fpod) {
		this.fpod = fpod;
	}

	// TRADE SERVICE BSA + ACTUAL BTL, carried per (vslVoy, pol) group.
	// These live in performance_tracker, not salesforecast_report, so they are
	// deliberately NOT @AuditLoggable -- this bean's audit mapping is against
	// salesforecast_report and these are not columns of it. Types mirror
	// BtLReportsBean so both screens bind the same way.
	private String bsa;
	private String tonnage;
	private Integer btlTeu;
	private String btlTonnage;

	public String getBsa() {
		return bsa;
	}

	public void setBsa(String bsa) {
		this.bsa = bsa;
	}

	public String getTonnage() {
		return tonnage;
	}

	public void setTonnage(String tonnage) {
		this.tonnage = tonnage;
	}

	public Integer getBtlTeu() {
		return btlTeu;
	}

	public void setBtlTeu(Integer btlTeu) {
		this.btlTeu = btlTeu;
	}

	public String getBtlTonnage() {
		return btlTonnage;
	}

	public void setBtlTonnage(String btlTonnage) {
		this.btlTonnage = btlTonnage;
	}
	
	private boolean isSubTotal;
	private Double teus;

	public boolean isSubTotal() {
		return isSubTotal;
	}

	public void setSubTotal(boolean isSubTotal) {
		this.isSubTotal = isSubTotal;
	}

	public Double getTeus() {
		return teus;
	}

	public void setTeus(Double teus) {
		this.teus = teus;
	}

	// List-screen rollups, populated only by getAgentForecastList(). Not columns of
	// salesforecast_report, so deliberately not @AuditLoggable.
	private Integer custCount;
	private Integer totalTeus;
	private Double totalTons;

	public Integer getCustCount() {
		return custCount;
	}

	public void setCustCount(Integer custCount) {
		this.custCount = custCount;
	}

	public Integer getTotalTeus() {
		return totalTeus;
	}

	public void setTotalTeus(Integer totalTeus) {
		this.totalTeus = totalTeus;
	}

	public Double getTotalTons() {
		return totalTons;
	}

	public void setTotalTons(Double totalTons) {
		this.totalTons = totalTons;
	}

}
