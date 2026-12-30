package com.feedertech.finance.agentExpenseType;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AgentExpenseTypeServiceImpl implements AgentExpenseTypeService {
	
	@Autowired
	AgentExpenseTypeDAO agentExpenseTypeDAO; 

	@Override
	public List<AgentExpenseType> agentExpenseList() {
		return agentExpenseTypeDAO.agentExpenseList();
	}

	@Override
	public AgentExpenseTypeResultBean dropDownList() {
		return agentExpenseTypeDAO.dropDownList();
	}

	@Override
	public AgentExpenseTypeResultBean saveAgentExpenseType(AgentExpenseType agentExpenseType) {
		return agentExpenseTypeDAO.saveAgentExpenseType(agentExpenseType);
	}

	@Override
	public AgentExpenseTypeResultBean updateAgentExpenseType(AgentExpenseType agentExpenseType) {
		return agentExpenseTypeDAO.updateAgentExpenseType(agentExpenseType);
	}

	@Override
	public boolean deleteAgentExpenseType(Integer agentExpenseTypeId) {
		return agentExpenseTypeDAO.deleteAgentExpenseType(agentExpenseTypeId);
	}

	@Override
	public AgentExpenseType editAgentExpenseType(Integer agentExpenseTypeId) {
		return agentExpenseTypeDAO.editAgentExpenseType(agentExpenseTypeId);
	}

}
