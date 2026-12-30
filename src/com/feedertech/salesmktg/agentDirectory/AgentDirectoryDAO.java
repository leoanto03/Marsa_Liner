package com.feedertech.salesmktg.agentDirectory;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.model.CustomMasterBean;
import com.feedertech.common.util.CustomException;
import com.feedertech.operations.loading.slotMessage.SlotMessageFileUploadBean;
import com.feedertech.salesmktg.customerEmails.CustomerEmailResultBean;

public interface AgentDirectoryDAO {

    List<AgentDirectoryBean> findAgentsWithPagination(int limit, int offset) throws Exception;
    
    public void saveAgents(List<AgentDirectoryBean> agentList) throws CustomException;
    
    public AgentDirectoryBean editAgent(String agentCode) throws Exception;
    
    public AgentDirectoryResultBean updateAgent(AgentDirectoryBean agentDirectoryBean);
    
    public void SaveuploadFile(MultipartFile file, String Path);
    
    public List<Map<String, Object>> generateExcelExport();

    public String getAgentExists(List<AgentDirectoryBean> agentList) throws Exception;

	public String UpdateAgents(List<AgentDirectoryBean> agentList) throws Exception;
}
