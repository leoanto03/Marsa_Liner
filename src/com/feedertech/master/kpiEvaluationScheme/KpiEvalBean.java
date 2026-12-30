package com.feedertech.master.kpiEvaluationScheme;

import java.util.List;

public class KpiEvalBean {
	private String esCode;
	private String entity;
	private String efreq;
	private String schemeName;
	private String validFrom;
	private String validTill;
	private String kpiDtlCode;
	private String kpiCatCode;
	private String percentage;
	private String createdBy;
	private String createdDate;
	private String modifiedBy;
	private Boolean select;
	private String modifiedDate;
	private Boolean isSuccess;
	private String message;
	private String kpiCategories;
	private List<KpiEvalBean> KpiCategoriesList;
	private List<KpiEvalBean> kpiCatDtl;
	public String getEsCode() {
		return esCode;
	}
	public void setEsCode(String esCode) {
		this.esCode = esCode;
	}
	public String getEntity() {
		return entity;
	}
	public void setEntity(String entity) {
		this.entity = entity;
	}
	public String getEfreq() {
		return efreq;
	}
	public void setEfreq(String efreq) {
		this.efreq = efreq;
	}
	public String getSchemeName() {
		return schemeName;
	}
	public void setSchemeName(String schemeName) {
		this.schemeName = schemeName;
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
	public String getKpiDtlCode() {
		return kpiDtlCode;
	}
	public void setKpiDtlCode(String kpiDtlCode) {
		this.kpiDtlCode = kpiDtlCode;
	}
	public String getKpiCatCode() {
		return kpiCatCode;
	}
	public void setKpiCatCode(String kpiCatCode) {
		this.kpiCatCode = kpiCatCode;
	}
	public String getPercentage() {
		return percentage;
	}
	public void setPercentage(String percentage) {
		this.percentage = percentage;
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
	
	public List<KpiEvalBean> getKpiCategoriesList() {
		return KpiCategoriesList;
	}
	public void setKpiCategoriesList(List<KpiEvalBean> kpiCategoriesList) {
		this.KpiCategoriesList = kpiCategoriesList;
	}
	public Boolean getIsSuccess() {
		return isSuccess;
	}
	public Boolean setIsSuccess(boolean b) {
		return isSuccess = b;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public List<KpiEvalBean> getKpiCatDtl() {
		return kpiCatDtl;
	}
	public void setKpiCatDtl(List<KpiEvalBean> kpiCatDtl) {
		this.kpiCatDtl = kpiCatDtl;
	}
	public String getKpiCategories() {
		return kpiCategories;
	}
	public void setKpiCategories(String kpiCategories) {
		this.kpiCategories = kpiCategories;
	}
	public Boolean getSelect() {
		return select;
	}
	public void setSelect(Boolean select) {
		this.select = select;
	}


}
