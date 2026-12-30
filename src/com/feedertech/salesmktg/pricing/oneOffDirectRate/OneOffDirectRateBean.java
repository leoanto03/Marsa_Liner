package com.feedertech.salesmktg.pricing.oneOffDirectRate;

import java.util.List;

public class OneOffDirectRateBean {

	private String odrId;
	private String customerName;
	private String custCategory;
	private String poliso;
	private String podiso;
	private String pol;
	private String pod;
	private String conType;
	private String vessel;
	private String voyage;
	private String sailingDate;
	private String vTues;
	private String type;
	private String conSize;
	private String shipment;
	private String utilization;
	private String ladenType;
	private boolean success;
	private String message;
	private String id;
	private String text;
	private List<OneOffDirectRateBean> lOneOffDirectRateBean;
	private List<OneOffDirectRateBean> files;
	private List<OneOffDirectRateBean> files1;

	private List<OneOffDirectRateDtlBean> lOneOffBean;
	private List<OneOffDirectRateDtlBean> oneOffDetail;

	private String filename;
	private String filepath;
	
	public String  mailcontent;
	public String status;
	public String subject;
	public String remarks;
	public String statusdraft;
	public String content;
	public String senddraft;
	
	
	
	
	

	public String getSenddraft() {
		return senddraft;
	}

	public void setSenddraft(String senddraft) {
		this.senddraft = senddraft;
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}

	public String getStatusdraft() {
		return statusdraft;
	}

	public void setStatusdraft(String statusdraft) {
		this.statusdraft = statusdraft;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getMailcontent() {
		return mailcontent;
	}

	public void setMailcontent(String mailcontent) {
		this.mailcontent = mailcontent;
	}

	public String getSubject() {
		return subject;
	}

	public void setSubject(String subject) {
		this.subject = subject;
	}

	/**
	 * @return the files1
	 */
	public  List<OneOffDirectRateBean> getFiles1() {
		return files1;
	}

	/**
	 * @param files1 the files1 to set
	 */
	public void setFiles1(List<OneOffDirectRateBean> files1) {
		this.files1 = files1;
	}

	/**
	 * @return the filename
	 */
	public String getFilename() {
		return filename;
	}

	/**
	 * @param filename
	 *            the filename to set
	 */
	public void setFilename(String filename) {
		this.filename = filename;
	}

	/**
	 * @return the filepath
	 */
	public String getFilepath() {
		return filepath;
	}

	/**
	 * @param filepath
	 *            the filepath to set
	 */
	public void setFilepath(String filepath) {
		this.filepath = filepath;
	}

	/**
	 * @return the oneOffDetail
	 */
	public List<OneOffDirectRateDtlBean> getOneOffDetail() {
		return oneOffDetail;
	}

	/**
	 * @param oneOffDetail
	 *            the oneOffDetail to set
	 */
	public void setOneOffDetail(List<OneOffDirectRateDtlBean> oneOffDetail) {
		this.oneOffDetail = oneOffDetail;
	}

	/**
	 * @return the lOneOffBean
	 */
	public List<OneOffDirectRateDtlBean> getlOneOffBean() {
		return lOneOffBean;
	}

	/**
	 * @param lOneOffBean
	 *            the lOneOffBean to set
	 */
	public void setlOneOffBean(List<OneOffDirectRateDtlBean> lOneOffBean) {
		this.lOneOffBean = lOneOffBean;
	}

	/**
	 * @return the id
	 */
	public String getId() {
		return id;
	}

	/**
	 * @param id
	 *            the id to set
	 */
	public void setId(String id) {
		this.id = id;
	}

	/**
	 * @return the lOneOffDirectRateBean
	 */
	public List<OneOffDirectRateBean> getlOneOffDirectRateBean() {
		return lOneOffDirectRateBean;
	}

	/**
	 * @param lOneOffDirectRateBean
	 *            the lOneOffDirectRateBean to set
	 */
	public void setlOneOffDirectRateBean(List<OneOffDirectRateBean> lOneOffDirectRateBean) {
		this.lOneOffDirectRateBean = lOneOffDirectRateBean;
	}

	/**
	 * @return the text
	 */
	public String getText() {
		return text;
	}

	/**
	 * @param text
	 *            the text to set
	 */
	public void setText(String text) {
		this.text = text;
	}

	/**
	 * @return the odrId
	 */
	public String getOdrId() {
		return odrId;
	}

	/**
	 * @param odrId
	 *            the odrId to set
	 */
	public void setOdrId(String odrId) {
		this.odrId = odrId;
	}

	/**
	 * @return the customerName
	 */
	public String getCustomerName() {
		return customerName;
	}

	/**
	 * @param customerName
	 *            the customerName to set
	 */
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	/**
	 * @return the custCategory
	 */
	public String getCustCategory() {
		return custCategory;
	}

	/**
	 * @param custCategory
	 *            the custCategory to set
	 */
	public void setCustCategory(String custCategory) {
		this.custCategory = custCategory;
	}

	/**
	 * @return the poliso
	 */
	public String getPoliso() {
		return poliso;
	}

	/**
	 * @param poliso
	 *            the poliso to set
	 */
	public void setPoliso(String poliso) {
		this.poliso = poliso;
	}

	/**
	 * @return the podiso
	 */
	public String getPodiso() {
		return podiso;
	}

	/**
	 * @param podiso
	 *            the podiso to set
	 */
	public void setPodiso(String podiso) {
		this.podiso = podiso;
	}

	/**
	 * @return the pol
	 */
	public String getPol() {
		return pol;
	}

	/**
	 * @param pol
	 *            the pol to set
	 */
	public void setPol(String pol) {
		this.pol = pol;
	}

	/**
	 * @return the pod
	 */
	public String getPod() {
		return pod;
	}

	/**
	 * @param pod
	 *            the pod to set
	 */
	public void setPod(String pod) {
		this.pod = pod;
	}

	/**
	 * @return the conType
	 */
	public String getConType() {
		return conType;
	}

	/**
	 * @param conType
	 *            the conType to set
	 */
	public void setConType(String conType) {
		this.conType = conType;
	}

	/**
	 * @return the vessel
	 */
	public String getVessel() {
		return vessel;
	}

	/**
	 * @param vessel
	 *            the vessel to set
	 */
	public void setVessel(String vessel) {
		this.vessel = vessel;
	}

	/**
	 * @return the voyage
	 */
	public String getVoyage() {
		return voyage;
	}

	/**
	 * @param voyage
	 *            the voyage to set
	 */
	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}

	/**
	 * @return the sailingDate
	 */
	public String getSailingDate() {
		return sailingDate;
	}

	/**
	 * @param sailingDate
	 *            the sailingDate to set
	 */
	public void setSailingDate(String sailingDate) {
		this.sailingDate = sailingDate;
	}

	/**
	 * @return the vTues
	 */
	public String getvTues() {
		return vTues;
	}

	/**
	 * @param vTues
	 *            the vTues to set
	 */
	public void setvTues(String vTues) {
		this.vTues = vTues;
	}

	/**
	 * @return the type
	 */
	public String getType() {
		return type;
	}

	/**
	 * @param type
	 *            the type to set
	 */
	public void setType(String type) {
		this.type = type;
	}

	/**
	 * @return the conSize
	 */
	public String getConSize() {
		return conSize;
	}

	/**
	 * @param conSize
	 *            the conSize to set
	 */
	public void setConSize(String conSize) {
		this.conSize = conSize;
	}

	/**
	 * @return the shipment
	 */
	public String getShipment() {
		return shipment;
	}

	/**
	 * @param shipment
	 *            the shipment to set
	 */
	public void setShipment(String shipment) {
		this.shipment = shipment;
	}

	/**
	 * @return the utilization
	 */
	public String getUtilization() {
		return utilization;
	}

	/**
	 * @param utilization
	 *            the utilization to set
	 */
	public void setUtilization(String utilization) {
		this.utilization = utilization;
	}

	/**
	 * @return the ladenType
	 */
	public String getLadenType() {
		return ladenType;
	}

	/**
	 * @param ladenType
	 *            the ladenType to set
	 */
	public void setLadenType(String ladenType) {
		this.ladenType = ladenType;
	}

	/**
	 * @return the success
	 */
	public boolean isSuccess() {
		return success;
	}

	/**
	 * @param success
	 *            the success to set
	 */
	public void setSuccess(boolean success) {
		this.success = success;
	}

	/**
	 * @return the message
	 */
	public String getMessage() {
		return message;
	}

	/**
	 * @param message
	 *            the message to set
	 */
	public void setMessage(String message) {
		this.message = message;
	}

	/**
	 * @return the files
	 */
	public List<OneOffDirectRateBean> getFiles() {
		return files;
	}

	/**
	 * @param files
	 *            the files to set
	 */
	public void setFiles(List<OneOffDirectRateBean> files) {
		this.files = files;
	}

}
