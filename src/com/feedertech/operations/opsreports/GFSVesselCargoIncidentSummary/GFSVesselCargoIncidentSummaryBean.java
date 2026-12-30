package com.feedertech.operations.opsreports.GFSVesselCargoIncidentSummary;

import java.util.List;

import com.feedertech.salesmktg.quotation.QuotationFileBean;

public class GFSVesselCargoIncidentSummaryBean {

	private String sector;
	private String incidentDate;
	private String pol;
	private String customer;
	private double claimAmount;
	private String commodity;
	private String remark;
	private String portStatus;
	private Integer slno;
	private String vesselId;
	private String voyageNo;
	private String claimee;
	private String isAmountRec;
	private double amountRec;
	private String filename;
	private String filepath;
	private List<GFSVesselCargoIncidentSummaryBean> files;
	
	

	public List<GFSVesselCargoIncidentSummaryBean> getFiles() {
		return files;
	}

	public void setFiles(List<GFSVesselCargoIncidentSummaryBean> files) {
		this.files = files;
	}

	public String getFilename() {
		return filename;
	}

	public void setFilename(String filename) {
		this.filename = filename;
	}

	public String getFilepath() {
		return filepath;
	}

	public void setFilepath(String filepath) {
		this.filepath = filepath;
	}

	public String getClaimee() {
		return claimee;
	}

	public void setClaimee(String claimee) {
		this.claimee = claimee;
	}

	public String getIsAmountRec() {
		return isAmountRec;
	}

	public void setIsAmountRec(String isAmountRec) {
		this.isAmountRec = isAmountRec;
	}

	public double getAmountRec() {
		return amountRec;
	}

	public void setAmountRec(double amountRec) {
		this.amountRec = amountRec;
	}

	public String getSector() {
		return sector;
	}

	public void setSector(String sector) {
		this.sector = sector;
	}

	public String getIncidentDate() {
		return incidentDate;
	}

	public void setIncidentDate(String incidentDate) {
		this.incidentDate = incidentDate;
	}

	public String getPol() {
		return pol;
	}

	public void setPol(String pol) {
		this.pol = pol;
	}

	public String getCustomer() {
		return customer;
	}

	public void setCustomer(String customer) {
		this.customer = customer;
	}

	public double getClaimAmount() {
		return claimAmount;
	}

	public void setClaimAmount(double claimAmount) {
		this.claimAmount = claimAmount;
	}

	public String getCommodity() {
		return commodity;
	}

	public void setCommodity(String commodity) {
		this.commodity = commodity;
	}

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	public String getPortStatus() {
		return portStatus;
	}

	public void setPortStatus(String portStatus) {
		this.portStatus = portStatus;
	}

	public Integer getSlno() {
		return slno;
	}

	public void setSlno(Integer slno) {
		this.slno = slno;
	}

	public String getVesselId() {
		return vesselId;
	}

	public void setVesselId(String vesselId) {
		this.vesselId = vesselId;
	}

	public String getVoyageNo() {
		return voyageNo;
	}

	public void setVoyageNo(String voyageNo) {
		this.voyageNo = voyageNo;
	}

}
