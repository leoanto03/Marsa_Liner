package com.feedertech.operations.transhipment.aqabatariff;

import java.util.List;

public class AqabaTariffBean {
	private String pol;
	private String pod;
	private String fromdate;
	private String todate;
	private String currency;
	private String type;
	private String userId;
	private boolean success;
	private String rateControlCode;
	private String containertypeId;
	private float rate;
	private float rateaed;
	private String containertype;
	private String containertypew;
	private String cusCategory;
	
	
	private Double d20 ;	
	private Double d40;
	private Double d45;
	
	private Double m20;										
	private Double m40;	
	private Double m45;	
	
	private Double r20;			
	private Double r40;
	
	private Double oogr20;			
	private Double oogr40;
	
	private Double imco_20;	
	private Double imco_40;	
	
	private Double flexi_20;	
	private Double flexi_40;	
	
	private Double DI20;	
	private Double DI40;
	
	private Double MI20;	
	private Double MI40;
	
	private Double DG20;	
	private Double DG40;
	
	
	
	
	public Double getDI20() {
		return DI20;
	}
	public void setDI20(Double dI20) {
		DI20 = dI20;
	}
	public Double getDI40() {
		return DI40;
	}
	public void setDI40(Double dI40) {
		DI40 = dI40;
	}
	public Double getMI20() {
		return MI20;
	}
	public void setMI20(Double mI20) {
		MI20 = mI20;
	}
	public Double getMI40() {
		return MI40;
	}
	public void setMI40(Double mI40) {
		MI40 = mI40;
	}
	public Double getD20() {
		return d20;
	}
	public void setD20(Double d20) {
		this.d20 = d20;
	}
	public Double getD40() {
		return d40;
	}
	public void setD40(Double d40) {
		this.d40 = d40;
	}
	public Double getD45() {
		return d45;
	}
	public void setD45(Double d45) {
		this.d45 = d45;
	}
	public Double getM20() {
		return m20;
	}
	public void setM20(Double m20) {
		this.m20 = m20;
	}
	public Double getM40() {
		return m40;
	}
	public void setM40(Double m40) {
		this.m40 = m40;
	}
	public Double getM45() {
		return m45;
	}
	public void setM45(Double m45) {
		this.m45 = m45;
	}
	public Double getR20() {
		return r20;
	}
	public void setR20(Double r20) {
		this.r20 = r20;
	}
	public Double getR40() {
		return r40;
	}
	public void setR40(Double r40) {
		this.r40 = r40;
	}
	public Double getOogr20() {
		return oogr20;
	}
	public void setOogr20(Double oogr20) {
		this.oogr20 = oogr20;
	}
	public Double getOogr40() {
		return oogr40;
	}
	public void setOogr40(Double oogr40) {
		this.oogr40 = oogr40;
	}
	public Double getImco_20() {
		return imco_20;
	}
	public void setImco_20(Double imco_20) {
		this.imco_20 = imco_20;
	}
	public Double getImco_40() {
		return imco_40;
	}
	public void setImco_40(Double imco_40) {
		this.imco_40 = imco_40;
	}
	public Double getFlexi_20() {
		return flexi_20;
	}
	public void setFlexi_20(Double flexi_20) {
		this.flexi_20 = flexi_20;
	}
	public Double getFlexi_40() {
		return flexi_40;
	}
	public void setFlexi_40(Double flexi_40) {
		this.flexi_40 = flexi_40;
	}
	
	private List<AqabaTariffBean> lratecontrol;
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
	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	public boolean isSuccess() {
		return success;
	}
	public void setSuccess(boolean success) {
		this.success = success;
	}
	public String getRateControlCode() {
		return rateControlCode;
	}
	public void setRateControlCode(String rateControlCode) {
		this.rateControlCode = rateControlCode;
	}
	public List<AqabaTariffBean> getLratecontrol() {
		return lratecontrol;
	}
	public void setLratecontrol(List<AqabaTariffBean> lratecontrol) {
		this.lratecontrol = lratecontrol;
	}
	public String getContainertypeId() {
		return containertypeId;
	}
	public void setContainertypeId(String containertypeId) {
		this.containertypeId = containertypeId;
	}
	public float getRate() {
		return rate;
	}
	public void setRate(float rate) {
		this.rate = rate;
	}
	public float getRateaed() {
		return rateaed;
	}
	public void setRateaed(float rateaed) {
		this.rateaed = rateaed;
	}
	public String getContainertype() {
		return containertype;
	}
	public void setContainertype(String containertype) {
		this.containertype = containertype;
	}
	public String getContainertypew() {
		return containertypew;
	}
	public void setContainertypew(String containertypew) {
		this.containertypew = containertypew;
	}
	public Double getDG20() {
		return DG20;
	}
	public void setDG20(Double dG20) {
		DG20 = dG20;
	}
	public Double getDG40() {
		return DG40;
	}
	public void setDG40(Double dG40) {
		DG40 = dG40;
	}
	public String getCusCategory() {
		return cusCategory;
	}
	public void setCusCategory(String cusCategory) {
		this.cusCategory = cusCategory;
	}

}
