package com.feedertech.finance.agentExpenseType;

public class AgentExpenseTypeQueryUtil {
	
	public static final String agentExpenseList = "select agent_expense_type_id as agentExpenseTypeId, (select emp_name from employee_master where emp_id=agent_id) as agentName, agent_id as agentId, (select string_agg((select exp_type_name from disbursement_acct_exp_type where exp_code=daet.expCode), ', ') as agentExpenseName FROM (select regexp_split_to_table(expense_type_ids,',') as expCode from agent_expense_type where agent_expense_type_id=aet.agent_expense_type_id) as daet) as expenseTypeName, expense_type_ids as expenseTypeIds, (select emp_name from employee_master where emp_id=created_by) as createdBy, to_char(created_date,'dd/mm/yyyy') as createdDate from agent_expense_type aet";
	
	public static final String agentList = "select emp_id as id, emp_name as text from employee_master where login_flag='A' order by emp_name";
	
	public static final String expenseTypeList = "select exp_code as id, exp_type_name as text from disbursement_acct_exp_type order by id";
	
	public static final String saveAgentExpenseType = "insert into agent_expense_type(agent_id,expense_type_ids,created_by,created_date) values (?,?,?,now())";
	
	public static final String editAgentExpenseType = "select agent_expense_type_id as agentExpenseTypeId, agent_id as agentId, expense_type_ids as expenseTypeName from agent_expense_type where agent_expense_type_id=?";
	
	public static final String updateAgentExpenseType = "update agent_expense_type set agent_id=?, expense_type_ids=?, modified_by=?, modified_date=now() where agent_expense_type_id=?";
	
	public static final String deleteAgentExpenseType = "delete from agent_expense_type where agent_expense_type_id=?";

}
