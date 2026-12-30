package com.feedertech.master.porttariffmaster;

import java.util.List;


public class PortTariffMasterBean {
	
	private List<PortTariffMasterResultBean> porttariffDataDet;
	private boolean success;
	private String message;
	private String port;
	private String todate;
	private String fromdate;
	private String ptmidcode;
	private Integer siNo;
	private String userId;
	private List<PortTariffMasterBean> lratecontrol;
	
	
	
	public boolean isSuccess() {
		return success;
	}
	public void setSuccess(boolean success) {
		this.success = success;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public String getPort() {
		return port;
	}
	public void setPort(String port) {
		this.port = port;
	}
	public String getTodate() {
		return todate;
	}
	public void setTodate(String todate) {
		this.todate = todate;
	}
	public String getFromdate() {
		return fromdate;
	}
	public void setFromdate(String fromdate) {
		this.fromdate = fromdate;
	}
	public String getPtmidcode() {
		return ptmidcode;
	}
	public void setPtmidcode(String ptmidcode) {
		this.ptmidcode = ptmidcode;
	}
	public Integer getSiNo() {
		return siNo;
	}
	public void setSiNo(Integer siNo) {
		this.siNo = siNo;
	}
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	public List<PortTariffMasterResultBean> getPorttariffDataDet() {
		return porttariffDataDet;
	}
	public void setPorttariffDataDet(List<PortTariffMasterResultBean> porttariffDataDet) {
		this.porttariffDataDet = porttariffDataDet;
	}
	public List<PortTariffMasterBean> getLratecontrol() {
		return lratecontrol;
	}
	public void setLratecontrol(List<PortTariffMasterBean> lratecontrol) {
		this.lratecontrol = lratecontrol;
	}

}
