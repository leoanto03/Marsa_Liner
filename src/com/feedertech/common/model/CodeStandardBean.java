package com.feedertech.common.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document
public class CodeStandardBean {

	@Id
	private int codeStandardId;
	private String codeName;
	private String name;
	private String description;
	private int returnVal;
	private String mappedCodes;
	private boolean isSelected;
	private boolean isCompany;

	public CodeStandardBean(String codeName, String description) {
		this.codeName = codeName;
		this.description = description;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public boolean isCompany() {
		return isCompany;
	}

	public void setCompany(boolean isCompany) {
		this.isCompany = isCompany;
	}

	public boolean isSelected() {
		return isSelected;
	}

	public void setSelected(boolean isSelected) {
		this.isSelected = isSelected;
	}

	public String getMappedCodes() {
		return mappedCodes;
	}

	public void setMappedCodes(String mappedCodes) {
		this.mappedCodes = mappedCodes;
	}

	public String getCodeName() {
		return codeName;
	}

	public String getDescription() {
		return description;
	}

	public int getCodeStandardId() {
		return codeStandardId;
	}

	public int getReturnval() {
		return returnVal;
	}

	public void setCodeName(String codeName) {
		this.codeName = codeName;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public void setCodeStandardId(int codeStandardId) {
		this.codeStandardId = codeStandardId;
	}

	public void setReturnval(int returnVal) {
		this.returnVal = returnVal;
	}

}
