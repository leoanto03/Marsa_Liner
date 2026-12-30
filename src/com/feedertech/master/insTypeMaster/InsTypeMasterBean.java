package com.feedertech.master.insTypeMaster;

import java.util.Date;

public class InsTypeMasterBean {
	private String insTypeCode;
    private String insTypeShortName;
    private String insTypeName;
    private String insCategory;
    private boolean active;
    private String description;
    private String createdBy;
    private Date createdDate;
    private String updatedBy;
    private Date updatedDate;
    private boolean success;
    private String message;

    //Getter and Setters
	public String getInsTypeCode() {
		return insTypeCode;
	}
	public void setInsTypeCode(String insTypeCode) {
		this.insTypeCode = insTypeCode;
	}
	public String getInsTypeShortName() {
		return insTypeShortName;
	}
	public void setInsTypeShortName(String insTypeShortName) {
		this.insTypeShortName = insTypeShortName;
	}
	public String getInsTypeName() {
		return insTypeName;
	}
	public void setInsTypeName(String insTypeName) {
		this.insTypeName = insTypeName;
	}
	public String getInsCategory() {
		return insCategory;
	}
	public void setInsCategory(String insCategory) {
		this.insCategory = insCategory;
	}
	
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getCreatedBy() {
		return createdBy;
	}
	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}
	public Date getCreatedDate() {
		return createdDate;
	}
	public void setCreatedDate(Date createdDate) {
		this.createdDate = createdDate;
	}
	public String getUpdatedBy() {
		return updatedBy;
	}
	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}
	public Date getUpdatedDate() {
		return updatedDate;
	}
	public void setUpdatedDate(Date updatedDate) {
		this.updatedDate = updatedDate;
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
	public boolean isActive() {
		return active;
	}
	public void setActive(boolean active) {
		this.active = active;
	}
	
	
    private String otherCategory;

	public String getOtherCategory() {
		return otherCategory;
	}
	public void setOtherCategory(String otherCategory) {
		this.otherCategory = otherCategory;
	}

    



}
