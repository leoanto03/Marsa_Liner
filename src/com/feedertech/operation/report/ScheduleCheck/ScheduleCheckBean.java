package com.feedertech.operation.report.ScheduleCheck;

import java.util.List;

public class ScheduleCheckBean {
	
	
	private String fromDate;
	private String toDate;
	private String userId;

	private  String vessel;
	private  String vesselIMO;
	private String sector;
	private String voyage;
	private String startPort;
	private String rotationNo;
	private String endPort;
	private String eta;
	private String etb;
	private String ets;
	private String portSequence;
	private String remark;
	private String operator;
	private String loadingsAva;
	private Integer loadingsCount;
	private String loadingsApprv;
	private Integer loadingsApprvCount;
	private String portName;
	
	private String pol;
	private String pod;

	private String id;
	private String text;
	private String portSeqid;
	private List<String> polList;
	private List<String> podList;
	private List<String> sectorList;
	
	
	public Integer getLoadingsCount() {
		return loadingsCount;
	}
	public void setLoadingsCount(Integer loadingsCount) {
		this.loadingsCount = loadingsCount;
	}
	public Integer getLoadingsApprvCount() {
		return loadingsApprvCount;
	}
	public void setLoadingsApprvCount(Integer loadingsApprvCount) {
		this.loadingsApprvCount = loadingsApprvCount;
	}
	public String getVesselIMO() {
		return vesselIMO;
	}
	public void setVesselIMO(String vesselIMO) {
		this.vesselIMO = vesselIMO;
	}
	public String getStartPort() {
		return startPort;
	}
	public void setStartPort(String startPort) {
		this.startPort = startPort;
	}
	public String getRotationNo() {
		return rotationNo;
	}
	public void setRotationNo(String rotationNo) {
		this.rotationNo = rotationNo;
	}
	public String getEndPort() {
		return endPort;
	}
	public void setEndPort(String endPort) {
		this.endPort = endPort;
	}
	public String getEta() {
		return eta;
	}
	public void setEta(String eta) {
		this.eta = eta;
	}
	public String getEtb() {
		return etb;
	}
	public void setEtb(String etb) {
		this.etb = etb;
	}
	public String getEts() {
		return ets;
	}
	public void setEts(String ets) {
		this.ets = ets;
	}
	public String getPortSequence() {
		return portSequence;
	}
	public void setPortSequence(String portSequence) {
		this.portSequence = portSequence;
	}
	public String getRemark() {
		return remark;
	}
	public void setRemark(String remark) {
		this.remark = remark;
	}
	public String getOperator() {
		return operator;
	}
	public void setOperator(String operator) {
		this.operator = operator;
	}
	public String getLoadingsAva() {
		return loadingsAva;
	}
	public void setLoadingsAva(String loadingsAva) {
		this.loadingsAva = loadingsAva;
	}
	public String getLoadingsApprv() {
		return loadingsApprv;
	}
	public void setLoadingsApprv(String loadingsApprv) {
		this.loadingsApprv = loadingsApprv;
	}
	public String getPortName() {
		return portName;
	}
	public void setPortName(String portName) {
		this.portName = portName;
	}
	public String getFromDate() {
		return fromDate;
	}
	public void setFromDate(String fromDate) {
		this.fromDate = fromDate;
	}
	public String getToDate() {
		return toDate;
	}
	public void setToDate(String toDate) {
		this.toDate = toDate;
	}
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	public String getSector() {
		return sector;
	}
	public void setSector(String sector) {
		this.sector = sector;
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
	public String getPortSeqid() {
		return portSeqid;
	}
	public void setPortSeqid(String portSeqid) {
		this.portSeqid = portSeqid;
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
	public List<String> getSectorList() {
		return sectorList;
	}
	public void setSectorList(List<String> sectorList) {
		this.sectorList = sectorList;
	}
	
}
