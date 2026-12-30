package com.feedertech.operations.vesselreport.cargoArrival;

import java.util.List;

public class CargoArrivalReportBean {

	private String vesselCode;
	private String voyageId;
	private String port;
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
	private List<CargoArrivalPolGroupBean> polGroups;
	private List<CargoAriivalReportBeanDtl> lCargoArrivalReportDetailBean;

	public int getPortSeq() {
		return portSeq;
	}

	public void setPortSeq(int portSeq) {
		this.portSeq = portSeq;
	}

	public String getVessel() {
		return vessel;
	}

	public void setVessel(String vessel) {
		this.vessel = vessel;
	}

	public String getNextVoyage() {
		return nextVoyage;
	}

	public void setNextVoyage(String nextVoyage) {
		this.nextVoyage = nextVoyage;
	}

	public String getVoyage() {
		return voyage;
	}

	public void setVoyage(String voyage) {
		this.voyage = voyage;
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

	public String getPort() {
		return port;
	}

	public void setPort(String port) {
		this.port = port;
	}

	public String getEta() {
		return eta;
	}

	public void setEta(String eta) {
		this.eta = eta;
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

	/**
	 * @return the lCargoArrivalReportDetailBean
	 */
	public List<CargoAriivalReportBeanDtl> getlCargoArrivalReportDetailBean() {
		return lCargoArrivalReportDetailBean;
	}

	/**
	 * @param lCargoArrivalReportDetailBean
	 *            the lCargoArrivalReportDetailBean to set
	 */
	public void setlCargoArrivalReportDetailBean(List<CargoAriivalReportBeanDtl> lCargoArrivalReportDetailBean) {
		this.lCargoArrivalReportDetailBean = lCargoArrivalReportDetailBean;
	}

	public String getSectorCompanyCode() {
		return sectorCompanyCode;
	}

	public void setSectorCompanyCode(String sectorCompanyCode) {
		this.sectorCompanyCode = sectorCompanyCode;
	}

	public String getEtaPort() {
		return etaPort;
	}

	public void setEtaPort(String etaPort) {
		this.etaPort = etaPort;
	}

	public String getPol() {
		return pol;
	}

	public void setPols(String pol) {
		this.pol = pol;
	}

	public String getPortIsoCode() {
		return portIsoCode;
	}

	public void setPortIsoCode(String portIsoCode) {
		this.portIsoCode = portIsoCode;
	}

	public String getSubSlot() {
		return subSlot;
	}

	public void setSubSlot(String subSlot) {
		this.subSlot = subSlot;
	}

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

	public List<CargoArrivalPolGroupBean> getPolGroups() {
		return polGroups;
	}

	public void setPolGroups(List<CargoArrivalPolGroupBean> polGroups) {
		this.polGroups = polGroups;
	}
 

	 

}
