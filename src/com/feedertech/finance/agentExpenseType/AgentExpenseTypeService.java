package com.feedertech.finance.agentExpenseType;

import java.util.List;

public interface AgentExpenseTypeService {

	List<AgentExpenseType> agentExpenseList();

	AgentExpenseTypeResultBean dropDownList();

	AgentExpenseTypeResultBean saveAgentExpenseType(AgentExpenseType agentExpenseType);

	AgentExpenseTypeResultBean updateAgentExpenseType(AgentExpenseType agentExpenseType);

	boolean deleteAgentExpenseType(Integer agentExpenseTypeId);

	AgentExpenseType editAgentExpenseType(Integer agentExpenseTypeId);

}
