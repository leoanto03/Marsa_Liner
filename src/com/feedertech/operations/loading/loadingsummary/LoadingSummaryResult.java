package com.feedertech.operations.loading.loadingsummary;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class LoadingSummaryResult extends BasicResultBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String vessel;
	private String voyage;
	private String pol;
	private String pod;
	private String polSeq;
	private String podSeq;
	private String stack;
	private String slot;
	private String error;
	private String mloName;
	private List<String> correctionIds;
	private long tdrKey;
	

	public List<String> getCorrectionIds() {
		return correctionIds;
	}

	public void setCorrectionIds(List<String> correctionIds) {
		this.correctionIds = correctionIds;
	}

	public String getMloName() {
		return mloName;
	}

	public void setMloName(String mloName) {
		this.mloName = mloName;
	}

	private String invoice;

	public String getVessel() {
		return vessel;
	}

	public void setVessel(String vessel) {
		this.vessel = vessel;
	}

	public String getVoyage() {
		return voyage;
	}

	public void setVoyage(String voyage) {
		this.voyage = voyage;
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

	public String getPolSeq() {
		return polSeq;
	}

	public void setPolSeq(String polSeq) {
		this.polSeq = polSeq;
	}

	public String getPodSeq() {
		return podSeq;
	}

	public void setPodSeq(String podSeq) {
		this.podSeq = podSeq;
	}

	public String getStack() {
		return stack;
	}

	public void setStack(String stack) {
		this.stack = stack;
	}

	public String getSlot() {
		return slot;
	}

	public void setSlot(String slot) {
		this.slot = slot;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public String getError() {
		return error;
	}

	public void setError(String error) {
		this.error = error;
	}

	public String getInvoice() {
		return invoice;
	}

	public void setInvoice(String invoice) {
		this.invoice = invoice;
	}

	public long getTdrKey() {
		return tdrKey;
	}

	public void setTdrKey(long tdrKey) {
		this.tdrKey = tdrKey;
	}

	
}