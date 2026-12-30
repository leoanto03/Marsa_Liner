package com.feedertech.master.ITSupport;

public class WorklogBean {
    
    private Integer srNo;
    private String workDate;
    private Integer developer;
    private String developerName;
    private String taskDescription;
    private Integer workDays;
    private Double workHours;

    public Integer getSrNo() {
        return srNo;
    }
    public void setSrNo(Integer srNo) {
        this.srNo = srNo;
    }
    public String getWorkDate() {
        return workDate;
    }
    public void setWorkDate(String workDate) {
        this.workDate = workDate;
    }
    public Integer getDeveloper() {
        return developer;
    }
    public void setDeveloper(Integer developer) {
        this.developer = developer;
    }
    public String getDeveloperName() {
        return developerName;
    }
    public void setDeveloperName(String developerName) {
        this.developerName = developerName;
    }
    public String getTaskDescription() {
        return taskDescription;
    }
    public void setTaskDescription(String taskDescription) {
        this.taskDescription = taskDescription;
    }
    public Integer getWorkDays() {
        return workDays;
    }
    public void setWorkDays(Integer workDays) {
        this.workDays = workDays;
    }
    public Double getWorkHours() {
        return workHours;
    }
    public void setWorkHours(Double workHours) {
        this.workHours = workHours;
    }
}