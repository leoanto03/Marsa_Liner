package com.feedertech.master.kpiGradeLogin;

public class KpiGradeBean {
    private String id;
    private String text;
	private String gradeId;

    private Double scoreFrom;
    public Double getScoreFrom() {
		return scoreFrom;
	}

	public void setScoreFrom(Double scoreFrom) {
		this.scoreFrom = scoreFrom;
	}

	public Double getScoreTo() {
		return scoreTo;
	}

	public void setScoreTo(Double scoreTo) {
		this.scoreTo = scoreTo;
	}
	private Double scoreTo;
    
    private int cycle;
    private String interpretation;
    private String actionRequired;
    private String createdby;
    private String createddate;
    private String modifiedby;
    private String modifieddate;
    private Boolean isSuccess;
    private String message;
    private Boolean status;
    public String liststatus;
    public String getListstatus() {
		return liststatus;
	}

	public void setListstatus(String liststatus) {
		this.liststatus = liststatus;
	}

	public Boolean getStatus() {
		return status;
	}

	public void setStatus(Boolean status) {
		this.status = status;
	}
	
   
    public Boolean getIsSuccess() {
		return isSuccess;
	}
    
    public String getText() {
		return text;
	}
	public void setText(String text) {
		this.text = text;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public void setIsSuccess(Boolean b) {
		this.isSuccess = b;
	}
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getGradeId() {
		return gradeId;
	}
	public void setGradeId(String gradeId) {
		this.gradeId = gradeId;
	}
	public int getCycle() {
		return cycle;
	}
	public void setCycle(int cycle) {
		this.cycle = cycle;
	}
	public String getInterpretation() {
		return interpretation;
	}
	public void setInterpretation(String interpretation) {
		this.interpretation = interpretation;
	}
	public String getActionRequired() {
		return actionRequired;
	}
	public void setActionRequired(String actionRequired) {
		this.actionRequired = actionRequired;
	}
	public String getCreatedby() {
		return createdby;
	}
	public void setCreatedby(String createdby) {
		this.createdby = createdby;
	}
	public String getCreateddate() {
		return createddate;
	}
	public void setCreateddate(String createddate) {
		this.createddate = createddate;
	}
	public String getModifiedby() {
		return modifiedby;
	}
	public void setModifiedby(String modifiedby) {
		this.modifiedby = modifiedby;
	}
	public String getModifieddate() {
		return modifieddate;
	}
	public void setModifieddate(String modifieddate) {
		this.modifieddate = modifieddate;
	}
	


}
