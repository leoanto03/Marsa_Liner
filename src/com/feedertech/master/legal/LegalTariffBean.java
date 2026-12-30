package com.feedertech.master.legal;

import java.util.List;

public class LegalTariffBean {

	private String lctcCode;
	private String agent;
	private String agentName;
	private String terminal;
	private String terminalName;
	private String validFrom;
	private String validTill;
	private String claimType;
	private String documentType;
	private Boolean isMandatory;
	private String mandatory;
	private  String claimTypeName;
	private String createdBy;
	private String createdDate;
	private String modifiedBy;
	private String modifiedDate;

	private String containerType;
	private String currency;
	private Integer freeDays;
	private Double rate;
	
	private Integer id;
	private Boolean success;
	private String message;
	
	private List<LegalTariffBean> detailList;
	private List<Integer> deletedList;

	
	public String getLctcCode() {
		return lctcCode;
	}
	public void setLctcCode(String lctcCode) {
		this.lctcCode = lctcCode;
	}
	public String getAgent() {
		return agent;
	}
	public void setAgent(String agent) {
		this.agent = agent;
	}
	public String getAgentName() {
		return agentName;
	}
	public void setAgentName(String agentName) {
		this.agentName = agentName;
	}
	public String getTerminalName() {
		return terminalName;
	}
	public void setTerminalName(String terminalName) {
		this.terminalName = terminalName;
	}
	public String getTerminal() {
		return terminal;
	}
	public void setTerminal(String terminal) {
		this.terminal = terminal;
	}
	public String getValidFrom() {
		return validFrom;
	}
	public void setValidFrom(String validFrom) {
		this.validFrom = validFrom;
	}
	public String getValidTill() {
		return validTill;
	}
	public void setValidTill(String validTill) {
		this.validTill = validTill;
	}
	public String getClaimType() {
		return claimType;
	}
	public void setClaimType(String claimType) {
		this.claimType = claimType;
	}
	public String getDocumentType() {
		return documentType;
	}
	public void setDocumentType(String documentType) {
		this.documentType = documentType;
	}
	public Boolean getIsMandatory() {
		return isMandatory;
	}
	public void setIsMandatory(Boolean isMandatory) {
		this.isMandatory = isMandatory;
	}
	public String getClaimTypeName() {
		return claimTypeName;
	}
	public void setClaimTypeName(String claimTypeName) {
		this.claimTypeName = claimTypeName;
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
	public String getMandatory() {
		return mandatory;
	}
	public void setMandatory(String mandatory) {
		this.mandatory = mandatory;
	}
	public String getContainerType() {
		return containerType;
	}
	public void setContainerType(String containerType) {
		this.containerType = containerType;
	}
	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}
	public Integer getFreeDays() {
		return freeDays;
	}
	public void setFreeDays(Integer freeDays) {
		this.freeDays = freeDays;
	}
	public Double getRate() {
		return rate;
	}
	public void setRate(Double rate) {
		this.rate = rate;
	}
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public Boolean getSuccess() {
		return success;
	}
	public void setSuccess(Boolean success) {
		this.success = success;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public List<LegalTariffBean> getDetailList() {
		return detailList;
	}
	public void setDetailList(List<LegalTariffBean> detailList) {
		this.detailList = detailList;
	}
	public List<Integer> getDeletedList() {
		return deletedList;
	}
	public void setDeletedList(List<Integer> deletedList) {
		this.deletedList = deletedList;
	}
	
	
	


}
