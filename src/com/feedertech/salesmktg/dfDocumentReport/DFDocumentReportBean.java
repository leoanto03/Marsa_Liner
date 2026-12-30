package com.feedertech.salesmktg.dfDocumentReport;

import java.util.List;

import com.feedertech.common.model.PayerCustomMasterBean;

public class DFDocumentReportBean {

	private String sector;
	private String customer;
	private String contractType;
	private String port;
	private double bsateu;
	private double bsawgt;
	private double bsarate;
	private String shippment;
	private String effectivefrom;
	private String endon;
	private String durationMonth;
	private String durationDays;
	private String remarks;
	private String filename;
	private String dfid;
	private String active;
	private String verifyflag;
	private String verifyName;
	private String createdby;
	private List<DFDocumentReportBean> fileList;
	private List<DFDocumentReportBean> files;
	private String fileAttachment;
	private String attachedfile;
	private String dftype;

	public List<DFDocumentReportBean> getFileList() {
		return fileList;
	}

	public void setFileList(List<DFDocumentReportBean> fileList) {
		this.fileList = fileList;
	}

	public List<DFDocumentReportBean> getFiles() {
		return files;
	}

	public void setFiles(List<DFDocumentReportBean> files) {
		this.files = files;
	}

	public String getFileAttachment() {
		return fileAttachment;
	}

	public void setFileAttachment(String fileAttachment) {
		this.fileAttachment = fileAttachment;
	}

	public String getSector() {
		return sector;
	}

	public void setSector(String sector) {
		this.sector = sector;
	}

	public String getCustomer() {
		return customer;
	}

	public void setCustomer(String customer) {
		this.customer = customer;
	}

	public String getContractType() {
		return contractType;
	}

	public void setContractType(String contractType) {
		this.contractType = contractType;
	}

	public String getPort() {
		return port;
	}

	public void setPort(String port) {
		this.port = port;
	}

	public double getBsateu() {
		return bsateu;
	}

	public void setBsateu(double bsateu) {
		this.bsateu = bsateu;
	}

	public double getBsawgt() {
		return bsawgt;
	}

	public void setBsawgt(double bsawgt) {
		this.bsawgt = bsawgt;
	}

	public double getBsarate() {
		return bsarate;
	}

	public void setBsarate(double bsarate) {
		this.bsarate = bsarate;
	}

	public String getShippment() {
		return shippment;
	}

	public void setShippment(String shippment) {
		this.shippment = shippment;
	}

	public String getEffectivefrom() {
		return effectivefrom;
	}

	public void setEffectivefrom(String effectivefrom) {
		this.effectivefrom = effectivefrom;
	}

	public String getEndon() {
		return endon;
	}

	public void setEndon(String endon) {
		this.endon = endon;
	}

	public String getDurationMonth() {
		return durationMonth;
	}

	public void setDurationMonth(String durationMonth) {
		this.durationMonth = durationMonth;
	}

	public String getDurationDays() {
		return durationDays;
	}

	public void setDurationDays(String durationDays) {
		this.durationDays = durationDays;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getFilename() {
		return filename;
	}

	public void setFilename(String filename) {
		this.filename = filename;
	}

	public String getDfid() {
		return dfid;
	}

	public void setDfid(String dfid) {
		this.dfid = dfid;
	}

	public String getAttachedfile() {
		return attachedfile;
	}

	public void setAttachedfile(String attachedfile) {
		this.attachedfile = attachedfile;
	}

	public String getVerifyflag() {
		return verifyflag;
	}

	public void setVerifyflag(String verifyflag) {
		this.verifyflag = verifyflag;
	}

	public String getVerifyName() {
		return verifyName;
	}

	public void setVerifyName(String verifyName) {
		this.verifyName = verifyName;
	}

	public String getCreatedby() {
		return createdby;
	}

	public void setCreatedby(String createdby) {
		this.createdby = createdby;
	}

	public String getActive() {
		return active;
	}

	public void setActive(String active) {
		this.active = active;
	}

	public String getDftype() {
		return dftype;
	}

	public void setDftype(String dftype) {
		this.dftype = dftype;
	}

}
