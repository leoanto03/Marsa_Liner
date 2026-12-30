package com.feedertech.operations.loading.transhipmentloading;

import java.io.Serializable;

public class TransLoadingHeaderBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 3504663641822781143L;
	private String vesselId;
	private String voyageId;
	private String polSequence;
	private String podSequence;
	private String slot;;
	private String pol;
	private String pod;
	private String oldpod;

	public String getVesselId() {
		return vesselId;
	}

	public String getVoyageId() {
		return voyageId;
	}

	public void setVesselId(String vesselId) {
		this.vesselId = vesselId;
	}

	public void setVoyageId(String voyageId) {
		this.voyageId = voyageId;
	}

	public String getPolSequence() {
		return polSequence;
	}

	public void setPolSequence(String polSequence) {
		this.polSequence = polSequence;
	}

	public String getPodSequence() {
		return podSequence;
	}

	public void setPodSequence(String podSequence) {
		this.podSequence = podSequence;
	}

	public String getSlot() {
		return slot;
	}

	public void setSlot(String slot) {
		this.slot = slot;
	}

	public String getPol() {
		return pol;
	}

	public void setPol(String pol) {
		this.pol = pol;
	}

	public String getPod() {
		return pod;
	}

	public void setPod(String pod) {
		this.pod = pod;
	}

	public String getOldpod() {
		return oldpod;
	}

	public void setOldpod(String oldpod) {
		this.oldpod = oldpod;
	}

}