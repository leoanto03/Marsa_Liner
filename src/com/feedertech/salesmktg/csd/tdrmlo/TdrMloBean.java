package com.feedertech.salesmktg.csd.tdrmlo;

import java.util.List;

public class TdrMloBean {

	private String vesselCode;
	private String voyageId;
	private String port;
	private String portSeq;

	private String portIsoCode;
	private String pol;
	private String vessel;
	private String voyage;
	private String saildate;
	private String subSlot;
	private String etaPort;
	private String rotationNo;
	private String voyageWithDir;
	private String nextVoyage;
	private String sectorCompanyCode;
	private String mloCode;
	private String polSeq;
	private String pod;
	private String eta;
	private String blno;
	
	
	private String containerType;

	private String slotsize;
	private String weight;
	private String imco;
	private String refer;
	private String remarks;
	private String containerNO;
	

	private String arrivaldate;
	private String berthdate;
	private String saildatewithtime;
	
	
	public String getSaildatewithtime() {
		return saildatewithtime;
	}

	public void setSaildatewithtime(String saildatewithtime) {
		this.saildatewithtime = saildatewithtime;
	}

	public String getArrivaldate() {
		return arrivaldate;
	}

	public void setArrivaldate(String arrivaldate) {
		this.arrivaldate = arrivaldate;
	}

	public String getBerthdate() {
		return berthdate;
	}

	public void setBerthdate(String berthdate) {
		this.berthdate = berthdate;
	}

	public String getContainerType() {
		return containerType;
	}

	public void setContainerType(String containerType) {
		this.containerType = containerType;
	}

	public String getSlotsize() {
		return slotsize;
	}

	public void setSlotsize(String slotsize) {
		this.slotsize = slotsize;
	}

	public String getWeight() {
		return weight;
	}

	public void setWeight(String weight) {
		this.weight = weight;
	}

	public String getImco() {
		return imco;
	}

	public void setImco(String imco) {
		this.imco = imco;
	}

	public String getRefer() {
		return refer;
	}

	public void setRefer(String refer) {
		this.refer = refer;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public List<TdrDetails> getiTdrDetails() {
		return iTdrDetails;
	}

	public void setiTdrDetails(List<TdrDetails> iTdrDetails) {
		this.iTdrDetails = iTdrDetails;
	}

	private List<TdrDetails> iTdrDetails;
	public String getPort() {
		return port;
	}

	public void setPort(String port) {
		this.port = port;
	}

	public String getPortSeq() {
		return portSeq;
	}

	public void setPortSeq(String portSeq) {
		this.portSeq = portSeq;
	}

	public String getPortIsoCode() {
		return portIsoCode;
	}

	public void setPortIsoCode(String portIsoCode) {
		this.portIsoCode = portIsoCode;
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

	public String getPol() {
		return pol;
	}

	public void setPol(String pol) {
		this.pol = pol;
	}

	public String getMloCode() {
		return mloCode;
	}

	public void setMloCode(String mloCode) {
		this.mloCode = mloCode;
	}

	public String getPolSeq() {
		return polSeq;
	}

	public void setPolSeq(String polSeq) {
		this.polSeq = polSeq;
	}

	public String getPod() {
		return pod;
	}

	public void setPod(String pod) {
		this.pod = pod;
	}

	public String getContainerNO() {
		return containerNO;
	}

	public void setContainerNO(String containerNO) {
		this.containerNO = containerNO;
	}

	public String getSaildate() {
		return saildate;
	}

	public void setSaildate(String saildate) {
		this.saildate = saildate;
	}
	
	private String id;

	private String text;

	private String serviceCode;

	private String emailId;

	private String flag;
	private String typeofMails;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}

	public String getServiceCode() {
		return serviceCode;
	}

	public void setServiceCode(String serviceCode) {
		this.serviceCode = serviceCode;
	}

	public String getEmailId() {
		return emailId;
	}

	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}

	public String getFlag() {
		return flag;
	}

	public void setFlag(String flag) {
		this.flag = flag;
	}

	public String getTypeofMails() {
		return typeofMails;
	}

	public void setTypeofMails(String typeofMails) {
		this.typeofMails = typeofMails;
	}

	public String getBlno() {
		return blno;
	}

	public void setBlno(String blno) {
		this.blno = blno;
	}

}
