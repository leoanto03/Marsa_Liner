package com.feedertech.operations.vesselreport.departurereport;

import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "departure_des_detail", formCode = "F0122")
public class MiscellaneousBean {

	private String description;
	private String costType;
	private double cost;
	private String currency;
	private double exChange;
	private double  amount;
	private String departureId;
	private String remarks;
	public List<MiscellaneousBean> files;
	private String filename;
	private String departureDetailId;
	private String filePath;

	

	@AuditLoggable(fieldName = "departure_id", displayName = "Departure Report Id")
	public String getDepartureId() {
		return departureId;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public double getCost() {
		return cost;
	}

	public void setCost(double cost) {
		this.cost = cost;
	}

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public double getExChange() {
		return exChange;
	}

	public void setExChange(double exChange) {
		this.exChange = exChange;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	public void setDepartureId(String departureId) {
		this.departureId = departureId;
	}

	public String getCostType() {
		return costType;
	}

	public void setCostType(String costType) {
		this.costType = costType;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public List<MiscellaneousBean> getFiles() {
		return files;
	}

	public void setFiles(List<MiscellaneousBean> files) {
		this.files = files;
	}

	public String getFilename() {
		return filename;
	}

	public void setFilename(String filename) {
		this.filename = filename;
	}

	public String getDepartureDetailId() {
		return departureDetailId;
	}

	public void setDepartureDetailId(String departureDetailId) {
		this.departureDetailId = departureDetailId;
	}

	public String getFilePath() {
		return filePath;
	}

	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}

}
