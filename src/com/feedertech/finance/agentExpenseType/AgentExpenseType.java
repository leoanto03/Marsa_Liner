package com.feedertech.finance.agentExpenseType;

import java.util.ArrayList;
import java.util.List;

public class AgentExpenseType {
	
	private Integer agentExpenseTypeId;
	
	private String agentId;
	
	private List<String> expenseTypeIds = new ArrayList<String>();
	
	private String expenseTypeName;
	
	private String createdBy;
	
	private String createdDate;
	
	private String agentName;

	public Integer getAgentExpenseTypeId() {
		return agentExpenseTypeId;
	}

	public void setAgentExpenseTypeId(Integer agentExpenseTypeId) {
		this.agentExpenseTypeId = agentExpenseTypeId;
	}

	public String getAgentId() {
		return agentId;
	}

	public void setAgentId(String agentId) {
		this.agentId = agentId;
	}

	public List<String> getExpenseTypeIds() {
		return expenseTypeIds;
	}

	public void setExpenseTypeIds(List<String> expenseTypeIds) {
		this.expenseTypeIds = expenseTypeIds;
	}

	public String getExpenseTypeName() {
		return expenseTypeName;
	}

	public void setExpenseTypeName(String expenseTypeName) {
		this.expenseTypeName = expenseTypeName;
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

	public String getAgentName() {
		return agentName;
	}

	public void setAgentName(String agentName) {
		this.agentName = agentName;
	}
	
}
