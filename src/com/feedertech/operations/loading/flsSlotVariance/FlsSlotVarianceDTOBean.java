package com.feedertech.operations.loading.flsSlotVariance;

import java.util.List;

public class FlsSlotVarianceDTOBean {

	private String voyage;
	private String pol;
	private String pod;
	private String slot;
	private String mlo;
	private List<String> polList;
	private List<String> podList;
	
	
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

	public String getSlot() {
		return slot;
	}

	public void setSlot(String slot) {
		this.slot = slot;
	}

	public String getMlo() {
		return mlo;
	}

	public void setMlo(String mlo) {
		this.mlo = mlo;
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
	

}
