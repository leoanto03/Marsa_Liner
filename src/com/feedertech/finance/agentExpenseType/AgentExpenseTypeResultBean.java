package com.feedertech.finance.agentExpenseType;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;

public class AgentExpenseTypeResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;
	
	private List<AgentExpenseType> agentExpenseList = new ArrayList<AgentExpenseType>();
	
	private List<SelectivityBean> agentList = new ArrayList<SelectivityBean>();
	
	private List<SelectivityBean> expenseTypeList = new ArrayList<SelectivityBean>();
	
	private AgentExpenseType agentExpenseType;

	public List<AgentExpenseType> getAgentExpenseList() {
		return agentExpenseList;
	}

	public void setAgentExpenseList(List<AgentExpenseType> agentExpenseList) {
		this.agentExpenseList = agentExpenseList;
	}

	public List<SelectivityBean> getAgentList() {
		return agentList;
	}

	public void setAgentList(List<SelectivityBean> agentList) {
		this.agentList = agentList;
	}

	public List<SelectivityBean> getExpenseTypeList() {
		return expenseTypeList;
	}

	public void setExpenseTypeList(List<SelectivityBean> expenseTypeList) {
		this.expenseTypeList = expenseTypeList;
	}

	public AgentExpenseType getAgentExpenseType() {
		return agentExpenseType;
	}

	public void setAgentExpenseType(AgentExpenseType agentExpenseType) {
		this.agentExpenseType = agentExpenseType;
	}
	
}
