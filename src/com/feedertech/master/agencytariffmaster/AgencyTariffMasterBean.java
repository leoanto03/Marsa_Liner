package com.feedertech.master.agencytariffmaster;

import java.util.List;

public class AgencyTariffMasterBean {
	
	private List<AgencyTariffMasterResultBean> agencytariffDataDet;
	private boolean success;
	private String message;
	private String agentId;
	private String port;
	private String todate;
	private String fromdate;
	private String atmidcode;
	private Integer siNo;
	private String userId;
	private List<AgencyTariffMasterBean> lratecontrol;
	
	private String agencychargetype;
	private String marsa;
	private String nongfs;
	private String type;
	
	
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public boolean isSuccess() {
		return success;
	}
	public void setSuccess(boolean success) {
		this.success = success;
	}
	public String getFromdate() {
		return fromdate;
	}
	public void setFromdate(String fromdate) {
		this.fromdate = fromdate;
	}
	public String getTodate() {
		return todate;
	}
	public void setTodate(String todate) {
		this.todate = todate;
	}
	public String getPort() {
		return port;
	}
	public void setPort(String port) {
		this.port = port;
	}
	public String getAgentId() {
		return agentId;
	}
	public void setAgentId(String agentId) {
		this.agentId = agentId;
	}
	public List<AgencyTariffMasterResultBean> getAgencytariffDataDet() {
		return agencytariffDataDet;
	}
	public void setAgencytariffDataDet(List<AgencyTariffMasterResultBean> agencytariffDataDet) {
		this.agencytariffDataDet = agencytariffDataDet;
	}
	public String getAtmidcode() {
		return atmidcode;
	}
	public void setAtmidcode(String atmidcode) {
		this.atmidcode = atmidcode;
	}
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	public List<AgencyTariffMasterBean> getLratecontrol() {
		return lratecontrol;
	}
	public void setLratecontrol(List<AgencyTariffMasterBean> lratecontrol) {
		this.lratecontrol = lratecontrol;
	}
	public Integer getSiNo() {
		return siNo;
	}
	public void setSiNo(Integer siNo) {
		this.siNo = siNo;
	}
	public String getAgencychargetype() {
		return agencychargetype;
	}
	public void setAgencychargetype(String agencychargetype) {
		this.agencychargetype = agencychargetype;
	}
	public String getGfs() {
		return marsa;
	}
	public void setGfs(String marsa) {
		this.marsa = marsa;
	}
	public String getNongfs() {
		return nongfs;
	}
	public void setNongfs(String nongfs) {
		this.nongfs = nongfs;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	
	

}
