package com.feedertech.salesmktg.agentDirectory;

import java.util.List;

public class AgentDirectoryResultBean {

    private List<AgentDirectoryBean> agentList;
    private boolean success;
    private String message;

    // Getters and Setters
    public List<AgentDirectoryBean> getAgentList() {
        return agentList;
    }

    public void setAgentList(List<AgentDirectoryBean> agentList) {
        this.agentList = agentList;
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
