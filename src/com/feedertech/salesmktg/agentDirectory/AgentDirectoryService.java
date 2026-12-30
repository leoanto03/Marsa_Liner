package com.feedertech.salesmktg.agentDirectory;

import java.io.IOException;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.model.CustomMasterBean;
import com.feedertech.common.util.CustomException;
import com.feedertech.salesmktg.customerEmails.CustomerEmailResultBean;

public interface AgentDirectoryService {

	public List<AgentDirectoryBean> getAgentList(int limit, int offset) throws Exception;
    
    public String uploadFile(MultipartFile file,String actionFlag) throws CustomException, IOException, Exception;
    
    public AgentDirectoryBean editAgent(String agentCode) throws Exception;
    
    public AgentDirectoryResultBean updateAgent(AgentDirectoryBean agentDirectoryBean);

    public void SaveuploadFile(MultipartFile file, String path);
    
    public void excellexport( String filepath, String fileNme);
}
