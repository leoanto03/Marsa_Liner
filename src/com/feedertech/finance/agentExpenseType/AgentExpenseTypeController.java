package com.feedertech.finance.agentExpenseType;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.feedertech.common.auditlog.AuditLogDAO;


@RestController
@RequestMapping(value = "app/agentExpenseType")
public class AgentExpenseTypeController {
	
	
	@Autowired
	public AgentExpenseTypeService agentExpenseTypeService;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping(value = "/agentExpenseList")
	public AgentExpenseTypeResultBean agentExpenseList() {
		AgentExpenseTypeResultBean agentExpenseTypeResultBean = new AgentExpenseTypeResultBean();
		try {
			agentExpenseTypeResultBean.setAgentExpenseList(agentExpenseTypeService.agentExpenseList());
			agentExpenseTypeResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3545","","LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return agentExpenseTypeResultBean;
	}
	
	@RequestMapping(value = "/dropDownList")
	public AgentExpenseTypeResultBean dropDownList() {
		AgentExpenseTypeResultBean agentExpenseTypeResultBean = new AgentExpenseTypeResultBean();
		try {
			agentExpenseTypeResultBean=agentExpenseTypeService.dropDownList();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return agentExpenseTypeResultBean;
	}
	
	@RequestMapping(value = "/saveAgentExpenseType")
	public AgentExpenseTypeResultBean saveAgentExpenseType(@RequestBody AgentExpenseType agentExpenseType) {
		AgentExpenseTypeResultBean agentExpenseTypeResultBean = new AgentExpenseTypeResultBean();
		try {
			agentExpenseTypeResultBean=agentExpenseTypeService.saveAgentExpenseType(agentExpenseType);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return agentExpenseTypeResultBean;
	}

	@RequestMapping(value = "/updateAgentExpenseType")
	public AgentExpenseTypeResultBean updateAgentExpenseType(@RequestBody AgentExpenseType agentExpenseType) {
		AgentExpenseTypeResultBean agentExpenseTypeResultBean = new AgentExpenseTypeResultBean();
		try {
			agentExpenseTypeResultBean=agentExpenseTypeService.updateAgentExpenseType(agentExpenseType);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return agentExpenseTypeResultBean;
	}

	@RequestMapping(value = "/deleteAgentExpenseType")
	public boolean deleteAgentExpenseType(@RequestBody Integer agentExpenseTypeId) {
		boolean isSuccess = false;
		try {
			isSuccess = agentExpenseTypeService.deleteAgentExpenseType(agentExpenseTypeId);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}

	@RequestMapping(value = "/editAgentExpenseType")
	public AgentExpenseType editAgentExpenseType(@RequestBody Integer agentExpenseTypeId) {
		AgentExpenseType agentExpenseType = new AgentExpenseType();
		try {
			agentExpenseType = agentExpenseTypeService.editAgentExpenseType(agentExpenseTypeId);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return agentExpenseType;
	}
	

}
