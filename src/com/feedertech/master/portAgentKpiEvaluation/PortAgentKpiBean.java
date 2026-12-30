package com.feedertech.master.portAgentKpiEvaluation;

import java.util.List;

public class PortAgentKpiBean {
	
	
	private String text;
	private String agentCode;

	private String id;
	private String kpicategories;

	private String weight;
	private String score;
	private String remark;
	private String kpiCategoryName;
	private Boolean isSuccess;
	private String schemeCode;
	
	private String created_by;
	private String created_date;
	private String modified_by;
	private String modified_date;
	private String evalFreq;
	private String frequency;
	private String portcode;
	private String message;
	private String agentName;
	
	private String modifiedByName;
	private String kpiCategoryId;
	private Double finalScore;
	  public Double getFinalScore() {
		return finalScore;
	}
	public void setFinalScore(Double finalScore) {
		this.finalScore = finalScore;
	}


	private String interpretation;
	    public String getInterpretation() {
		return interpretation;
	}
	public void setInterpretation(String interpretation) {
		this.interpretation = interpretation;
	}
	public String getActionRequired() {
		return actionRequired;
	}
	public void setActionRequired(String actionRequired) {
		this.actionRequired = actionRequired;
	}


		private String actionRequired;
	
	


	private String detailId;
	public String getDetailId() {
		return detailId;
	}
	public void setDetailId(String detailId) {
		this.detailId = detailId;
	}
	public String getKpiCategoryId() {
		return kpiCategoryId;
	}
	public void setKpiCategoryId(String kpiCategoryId) {
		this.kpiCategoryId = kpiCategoryId;
	}
	public String getModifiedByName() {
		return modifiedByName;
	}
	public void setModifiedByName(String modifiedByName) {
		this.modifiedByName = modifiedByName;
	}
	public String getAgentName() {
		return agentName;
	}
	public void setAgentName(String agentName) {
		this.agentName = agentName;
	}
	public String getSchemeName() {
		return schemeName;
	}
	public void setSchemeName(String schemeName) {
		this.schemeName = schemeName;
	}


	private String schemeName;
	
	private String createdByName;
	
	public String getCreatedByName() {
		return createdByName;
	}
	public void setCreatedByName(String createdByName) {
		this.createdByName = createdByName;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public String getPortcode() {
		return portcode;
	}
	public void setPortcode(String portcode) {
		this.portcode = portcode;
	}
	public String getFrequency() {
		return frequency;
	}
	public void setFrequency(String frequency) {
		this.frequency = frequency;
	}
	public String getEvalFreq() {
		return evalFreq;
	}
	public void setEvalFreq(String evalFreq) {
		this.evalFreq = evalFreq;
	}
	public String getCreated_by() {
		return created_by;
	}
	public void setCreated_by(String created_by) {
		this.created_by = created_by;
	}
	public String getCreated_date() {
		return created_date;
	}
	public void setCreated_date(String created_date) {
		this.created_date = created_date;
	}
	public String getModified_by() {
		return modified_by;
	}
	public void setModified_by(String modified_by) {
		this.modified_by = modified_by;
	}
	public String getModified_date() {
		return modified_date;
	}
	public void setModified_date(String modified_date) {
		this.modified_date = modified_date;
	}
	
	
	private List<PortAgentKpiBean> kpiRows;
	
	
	public List<PortAgentKpiBean> getKpiRows() {
		return kpiRows;
	}
	public void setKpiRows(List<PortAgentKpiBean> kpiRows) {
		this.kpiRows = kpiRows;
	}
	public Boolean getIsSuccess() {
		return isSuccess;
	}
	public void setIsSuccess(Boolean isSuccess) {
		this.isSuccess = isSuccess;
	}
	public String getKpicategories() {
		return kpicategories;
	}
	public void setKpicategories(String kpicategories) {
		this.kpicategories = kpicategories;
	}
	public String getWeight() {
		return weight;
	}
	public void setWeight(String weight) {
		this.weight = weight;
	}
	public String getScore() {
		return score;
	}
	public void setScore(String score) {
		this.score = score;
	}
	public String getRemark() {
		return remark;
	}
	public void setRemark(String remark) {
		this.remark = remark;
	}
	public String getKpiCategoryName() {
		return kpiCategoryName;
	}
	public void setKpiCategoryName(String kpiCategoryName) {
		this.kpiCategoryName = kpiCategoryName;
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
	
	public String getAgentCode() {
		return agentCode;
	}
	public void setAgentCode(String agentCode) {
		this.agentCode = agentCode;
	}
	public String getSchemeCode() {
		return schemeCode;
	}
	public void setSchemeCode(String schemeCode) {
		this.schemeCode = schemeCode;
	}
	

	



}
