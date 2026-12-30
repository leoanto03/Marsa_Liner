package com.feedertech.operations.vesselreport.dischargeSummary;

public class DischargeSummaryBean {

	private String vesselId;
	private String vesselName;
	private String voyage;
	private String service;
	private String activity;
	private String vesselOperator;
	private String companyLocation;

	private String pod;
	private Integer totTeus;
	private Integer totContainers;

	/**
	 * @return the vesselId
	 */
	public String getVesselId() {
		return vesselId;
	}

	/**
	 * @param vesselId
	 *            the vesselId to set
	 */
	public void setVesselId(String vesselId) {
		this.vesselId = vesselId;
	}

	/**
	 * @return the vesselName
	 */
	public String getVesselName() {
		return vesselName;
	}

	/**
	 * @param vesselName
	 *            the vesselName to set
	 */
	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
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
	 * @return the service
	 */
	public String getService() {
		return service;
	}

	/**
	 * @param service
	 *            the service to set
	 */
	public void setService(String service) {
		this.service = service;
	}

	/**
	 * @return the activity
	 */
	public String getActivity() {
		return activity;
	}

	/**
	 * @param activity
	 *            the activity to set
	 */
	public void setActivity(String activity) {
		this.activity = activity;
	}

	/**
	 * @return the vesselOperator
	 */
	public String getVesselOperator() {
		return vesselOperator;
	}

	/**
	 * @param vesselOperator
	 *            the vesselOperator to set
	 */
	public void setVesselOperator(String vesselOperator) {
		this.vesselOperator = vesselOperator;
	}

	/**
	 * @return the companyLocation
	 */
	public String getCompanyLocation() {
		return companyLocation;
	}

	/**
	 * @param companyLocation
	 *            the companyLocation to set
	 */
	public void setCompanyLocation(String companyLocation) {
		this.companyLocation = companyLocation;
	}

	public String getPod() {
		return pod;
	}

	public void setPod(String pod) {
		this.pod = pod;
	}

	public Integer getTotTeus() {
		return totTeus;
	}

	public void setTotTeus(Integer totTeus) {
		this.totTeus = totTeus;
	}

	public Integer getTotContainers() {
		return totContainers;
	}

	public void setTotContainers(Integer totContainers) {
		this.totContainers = totContainers;
	}

}
