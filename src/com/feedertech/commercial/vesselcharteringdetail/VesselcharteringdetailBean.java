package com.feedertech.commercial.vesselcharteringdetail;

import java.util.List;

public class VesselcharteringdetailBean {  

	private String fromdate ; 
	private String todate; 
	private String vesselCode; 
  
	private String charterty; 
	private String select;
	private List<VesselcharteringdetailBean> detailtab; 
	private boolean success;
	
	public String getCharterty() {
		return charterty;
	}
	public void setCharterty(String charterty) {
		this.charterty = charterty;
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
	public List<VesselcharteringdetailBean> getDetailtab() {
		return detailtab;
	}
	public void setDetailtab(List<VesselcharteringdetailBean> detailtab) {
		this.detailtab = detailtab;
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
	public String getVesselCode() {
		return vesselCode;
	}
	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}
	
	
	public String getSelect() {
		return select;
	}
	public void setSelect(String select) {
		this.select = select;
	}    
	
	
	
	

}
