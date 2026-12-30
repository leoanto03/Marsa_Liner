package com.feedertech.operations.loading.finalloadingsummary;

import java.util.List;

public class FinalLoadingSummaryDTO {
	private String vessel;
	private String vesselName;
	private String voyage;
	private String pol;
	private String pod;
	private String fpod;
	private String mloshtname;
	private String subslot;
	private String slot;
	private String stack;
	private String methodName;
	private String sid;
	private List<String> polList;
	private List<String> podList;
	private int methodId;
	private List<LoadingSummaryContainerBean> loadingsummCont;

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
	 * @return the slot
	 */
	public String getSlot() {
		return slot;
	}

	/**
	 * @param slot
	 *            the slot to set
	 */
	public void setSlot(String slot) {
		this.slot = slot;
	}

	/**
	 * @return the methodName
	 */
	public String getMethodName() {
		return methodName;
	}

	/**
	 * @param methodName
	 *            the methodName to set
	 */
	public void setMethodName(String methodName) {
		this.methodName = methodName;
	}

	/**
	 * @return the loadingsummCont
	 */
	public List<LoadingSummaryContainerBean> getLoadingsummCont() {
		return loadingsummCont;
	}

	/**
	 * @param loadingsummCont
	 *            the loadingsummCont to set
	 */
	public void setLoadingsummCont(List<LoadingSummaryContainerBean> loadingsummCont) {
		this.loadingsummCont = loadingsummCont;
	}

	public String getStack() {
		return stack;
	}

	public void setStack(String stack) {
		this.stack = stack;
	}

	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	public String getSid() {
		return sid;
	}

	public void setSid(String sid) {
		this.sid = sid;
	}

	public List<String> getPolList() {
		return polList;
	}

	public void setPolList(List<String> polList) {
		this.polList = polList;
	}

	public List<String> getPodList() {
		return podList;
	}

	public void setPodList(List<String> podList) {
		this.podList = podList;
	}

	public int getMethodId() {
		return methodId;
	}

	public void setMethodId(int methodId) {
		this.methodId = methodId;
	}

	public String getFpod() {
		return fpod;
	}

	public void setFpod(String fpod) {
		this.fpod = fpod;
	}

	public String getMloshtname() {
		return mloshtname;
	}

	public void setMloshtname(String mloshtname) {
		this.mloshtname = mloshtname;
	}

	public String getSubslot() {
		return subslot;
	}

	public void setSubslot(String subslot) {
		this.subslot = subslot;
	}
	
	
	

}
