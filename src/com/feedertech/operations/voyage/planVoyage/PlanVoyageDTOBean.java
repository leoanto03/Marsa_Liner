package com.feedertech.operations.voyage.planVoyage;

public class PlanVoyageDTOBean {

	private boolean samePolPodCheck;
	private boolean prePODandCrrPOLCheck;
	
	private String messge;

	public boolean isSamePolPodCheck() {
		return samePolPodCheck;
	}

	public void setSamePolPodCheck(boolean samePolPodCheck) {
		this.samePolPodCheck = samePolPodCheck;
	}

	public boolean isPrePODandCrrPOLCheck() {
		return prePODandCrrPOLCheck;
	}

	public void setPrePODandCrrPOLCheck(boolean prePODandCrrPOLCheck) {
		this.prePODandCrrPOLCheck = prePODandCrrPOLCheck;
	}

	public String getMessge() {
		return messge;
	}

	public void setMessge(String messge) {
		this.messge = messge;
	}
	
	
}
