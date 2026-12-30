package com.feedertech.operations.vesselreport.tdrMlo;

import java.util.List;

public class TdrMlosBean {
	
	private String vesselCode;
	private String voyageId;
	private String pod;
	private int portSeq;
	
	private String portIsoCode;
	private String pol;
	private String vessel;
	private String voyage;
	private String eta;
	private String subSlot;
	private String etaPort;
	private String rotationNo;
	private String voyageWithDir;
	private String nextVoyage;
	private String sectorCompanyCode;
	private String sendMode;
	private List<TdrMloPolGroupBean> polGroups;
	private List<TdrMlosReportBeanDtl> ltdrMloReportDetailBean;

	/**
	 * "POL" sends one mail per loading port, anything else keeps the original
	 * one-mail-per-booking behaviour.
	 */
	public String getSendMode() {
		return sendMode;
	}
	public void setSendMode(String sendMode) {
		this.sendMode = sendMode;
	}
	public List<TdrMloPolGroupBean> getPolGroups() {
		return polGroups;
	}
	public void setPolGroups(List<TdrMloPolGroupBean> polGroups) {
		this.polGroups = polGroups;
	}


	public String getVesselCode() {
		return vesselCode;
	}
	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}
	public String getVoyageId() {
		return voyageId;
	}
	public void setVoyageId(String voyageId) {
		this.voyageId = voyageId;
	}
	public String getPod() {
		return pod;
	}
	public void setPod(String pod) {
		this.pod = pod;
	}
	public int getPortSeq() {
		return portSeq;
	}
	public void setPortSeq(int portSeq) {
		this.portSeq = portSeq;
	}
	public String getPortIsoCode() {
		return portIsoCode;
	}
	public void setPortIsoCode(String portIsoCode) {
		this.portIsoCode = portIsoCode;
	}
	public String getPol() {
		return pol;
	}
	public void setPol(String pol) {
		this.pol = pol;
	}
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
	public String getEta() {
		return eta;
	}
	public void setEta(String eta) {
		this.eta = eta;
	}
	public String getSubSlot() {
		return subSlot;
	}
	public void setSubSlot(String subSlot) {
		this.subSlot = subSlot;
	}
	public String getEtaPort() {
		return etaPort;
	}
	public void setEtaPort(String etaPort) {
		this.etaPort = etaPort;
	}
	public String getRotationNo() {
		return rotationNo;
	}
	public void setRotationNo(String rotationNo) {
		this.rotationNo = rotationNo;
	}
	public String getVoyageWithDir() {
		return voyageWithDir;
	}
	public void setVoyageWithDir(String voyageWithDir) {
		this.voyageWithDir = voyageWithDir;
	}
	public String getNextVoyage() {
		return nextVoyage;
	}
	public void setNextVoyage(String nextVoyage) {
		this.nextVoyage = nextVoyage;
	}
	public String getSectorCompanyCode() {
		return sectorCompanyCode;
	}
	public void setSectorCompanyCode(String sectorCompanyCode) {
		this.sectorCompanyCode = sectorCompanyCode;
	}
	public List<TdrMlosReportBeanDtl> getLtdrMloReportDetailBean() {
		return ltdrMloReportDetailBean;
	}
	public void setLtdrMloReportDetailBean(List<TdrMlosReportBeanDtl> ltdrMloReportDetailBean) {
		this.ltdrMloReportDetailBean = ltdrMloReportDetailBean;
	}
	
	
}
