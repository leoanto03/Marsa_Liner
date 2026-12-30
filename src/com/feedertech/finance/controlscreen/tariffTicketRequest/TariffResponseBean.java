package com.feedertech.finance.controlscreen.tariffTicketRequest;

import java.util.List;

public class TariffResponseBean {
	private String tariffTicketNo;
	private int responseBy;
	private String createdDate;
	private boolean deploymentNeed;
	private List<String> changesLevel;
	private String tableChanges;
	private String functionChanges;
	private String viewChanges;
	private String codeChanges;
	private int interimCount;	
	private boolean skypeOrCallDiscussionAvailable;
	private boolean otherModuleChangesAvailable;
	private List<String> modules;
	private String amendmentDate;
	private boolean moreThanOneCurrencyCalculation;
	private List<String> currencies;
	private String remarks;
	private String status;
	private List<TariffTicketDiscussionBean> discussions;
	private List<TariffTicketFileBean> files;
		
	public String getTariffTicketNo() {
		return tariffTicketNo;
	}
	public void setTariffTicketNo(String tariffTicketNo) {
		this.tariffTicketNo = tariffTicketNo;
	}
	public int getResponseBy() {
		return responseBy;
	}
	public void setResponseBy(int responseBy) {
		this.responseBy = responseBy;
	}
	public boolean isDeploymentNeed() {
		return deploymentNeed;
	}
	public void setDeploymentNeed(boolean deploymentNeed) {
		this.deploymentNeed = deploymentNeed;
	}
	public List<String> getChangesLevel() {
		return changesLevel;
	}
	public void setChangesLevel(List<String> changesLevel) {
		this.changesLevel = changesLevel;
	}
	public boolean isSkypeOrCallDiscussionAvailable() {
		return skypeOrCallDiscussionAvailable;
	}
	public void setSkypeOrCallDiscussionAvailable(boolean skypeOrCallDiscussionAvailable) {
		this.skypeOrCallDiscussionAvailable = skypeOrCallDiscussionAvailable;
	}
	public boolean isMoreThanOneCurrencyCalculation() {
		return moreThanOneCurrencyCalculation;
	}
	public void setMoreThanOneCurrencyCalculation(boolean moreThanOneCurrencyCalculation) {
		this.moreThanOneCurrencyCalculation = moreThanOneCurrencyCalculation;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public List<TariffTicketFileBean> getFiles() {
		return files;
	}
	public void setFiles(List<TariffTicketFileBean> files) {
		this.files = files;
	}
	public int getInterimCount() {
		return interimCount;
	}
	public void setInterimCount(int interimCount) {
		this.interimCount = interimCount;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public List<String> getCurrencies() {
		return currencies;
	}
	public void setCurrencies(List<String> currencies) {
		this.currencies = currencies;
	}
	public String getCreatedDate() {
		return createdDate;
	}
	public void setCreatedDate(String createdDate) {
		this.createdDate = createdDate;
	}
	public String getTableChanges() {
		return tableChanges;
	}
	public void setTableChanges(String tableChanges) {
		this.tableChanges = tableChanges;
	}
	public String getFunctionChanges() {
		return functionChanges;
	}
	public void setFunctionChanges(String functionChanges) {
		this.functionChanges = functionChanges;
	}
	public String getViewChanges() {
		return viewChanges;
	}
	public void setViewChanges(String viewChanges) {
		this.viewChanges = viewChanges;
	}
	public String getCodeChanges() {
		return codeChanges;
	}
	public void setCodeChanges(String codeChanges) {
		this.codeChanges = codeChanges;
	}
	public List<String> getModules() {
		return modules;
	}
	public void setModules(List<String> modules) {
		this.modules = modules;
	}
	public String getAmendmentDate() {
		return amendmentDate;
	}
	public void setAmendmentDate(String amendmentDate) {
		this.amendmentDate = amendmentDate;
	}
	public boolean isOtherModuleChangesAvailable() {
		return otherModuleChangesAvailable;
	}
	public void setOtherModuleChangesAvailable(boolean otherModuleChangesAvailable) {
		this.otherModuleChangesAvailable = otherModuleChangesAvailable;
	}
	public List<TariffTicketDiscussionBean> getDiscussions() {
		return discussions;
	}
	public void setDiscussions(List<TariffTicketDiscussionBean> discussions) {
		this.discussions = discussions;
	}
	
}
