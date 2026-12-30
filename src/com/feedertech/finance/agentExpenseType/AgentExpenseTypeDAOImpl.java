package com.feedertech.finance.agentExpenseType;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.master.user.UserDetail;
import com.google.common.base.Joiner;

@Repository
public class AgentExpenseTypeDAOImpl implements AgentExpenseTypeDAO {
	
	//private final static Logger LOGGER = LoggerFactory.getLogger(AgentExpenseTypeDAOImpl.class);
	
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public List<AgentExpenseType> agentExpenseList() {
		List<AgentExpenseType> agentExpenseList = new ArrayList<AgentExpenseType>();
		try{
			agentExpenseList=jdbcTemplate.query(AgentExpenseTypeQueryUtil.agentExpenseList, new BeanPropertyRowMapper<AgentExpenseType>(AgentExpenseType.class));
		} catch(Exception e){
			//LOGGER.error("Error in agentExpenseList", e);
		}
		return agentExpenseList;
	}

	@Override
	public AgentExpenseTypeResultBean dropDownList() {
		AgentExpenseTypeResultBean agentExpenseTypeResultBean = new AgentExpenseTypeResultBean();
		List<SelectivityBean> agentList = new ArrayList<SelectivityBean>();
		List<SelectivityBean> expenseTypeList = new ArrayList<SelectivityBean>();
		try{
			agentList=jdbcTemplate.query(AgentExpenseTypeQueryUtil.agentList, new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));
			expenseTypeList=jdbcTemplate.query(AgentExpenseTypeQueryUtil.expenseTypeList, new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));
			agentExpenseTypeResultBean.setAgentList(agentList);
			agentExpenseTypeResultBean.setExpenseTypeList(expenseTypeList);
		} catch(Exception e){
			//LOGGER.error("Error in dropDownList", e);
		}
		return agentExpenseTypeResultBean;
	}

	@Override
	public AgentExpenseTypeResultBean saveAgentExpenseType(AgentExpenseType agentExpenseType) {
		AgentExpenseTypeResultBean agentExpenseTypeResultBean = new AgentExpenseTypeResultBean();
		String expenseTypeIds = Joiner.on(",").join(agentExpenseType.getExpenseTypeIds());
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try{
			jdbcTemplate.update(AgentExpenseTypeQueryUtil.saveAgentExpenseType, agentExpenseType.getAgentId(), expenseTypeIds,userDetails.getUserId());
			agentExpenseTypeResultBean.setSuccess(true);
		} catch(Exception e){
			//LOGGER.error("Error in saveAgentExpenseType", e);
		}
		return agentExpenseTypeResultBean;
	}

	@Override
	public AgentExpenseTypeResultBean updateAgentExpenseType(AgentExpenseType agentExpenseType) {
		AgentExpenseTypeResultBean agentExpenseTypeResultBean = new AgentExpenseTypeResultBean();
		String expenseTypeIds = Joiner.on(",").join(agentExpenseType.getExpenseTypeIds());
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try{
			jdbcTemplate.update(AgentExpenseTypeQueryUtil.updateAgentExpenseType, agentExpenseType.getAgentId(), expenseTypeIds, userDetails.getUserId(), agentExpenseType.getAgentExpenseTypeId());
			agentExpenseTypeResultBean.setSuccess(true);
		} catch(Exception e){
			//LOGGER.error("Error in updateAgentExpenseType", e);
		}
		return agentExpenseTypeResultBean;
	}

	@Override
	public boolean deleteAgentExpenseType(Integer agentExpenseTypeId) {
		boolean isSuccess = false;
		try{
			int i = jdbcTemplate.update(AgentExpenseTypeQueryUtil.deleteAgentExpenseType, agentExpenseTypeId);
			if(i > 0)
				isSuccess = true;
		} catch(Exception e){
			//LOGGER.error("Error in deleteAgentExpenseType", e);
		}
		return isSuccess;
	}

	@Override
	public AgentExpenseType editAgentExpenseType(Integer agentExpenseTypeId) {
		AgentExpenseType agentExpenseType = new AgentExpenseType();
		try {
			agentExpenseType = jdbcTemplate.queryForObject(AgentExpenseTypeQueryUtil.editAgentExpenseType, new BeanPropertyRowMapper<AgentExpenseType>(AgentExpenseType.class), agentExpenseTypeId);
			if (agentExpenseType.getExpenseTypeIds() != null) {
				String expenseTypeList = agentExpenseType.getExpenseTypeName();
				if (StringUtils.isNotBlank(expenseTypeList)) {
					String arr[] = expenseTypeList.split(",");
					List expenseTypeIds = new ArrayList();
					for (int i = 0; i < arr.length; i++) {
						expenseTypeIds.add(arr[i]);
					}
					agentExpenseType.setExpenseTypeIds(expenseTypeIds);
				}
			}
		} catch(Exception e) {
			//LOGGER.error("Error in editAgentExpenseType", e);
		}
		return agentExpenseType;
	}
	
}
