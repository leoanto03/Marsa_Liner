package com.feedertech.salesmktg.ratecontrol;

import java.math.BigDecimal;
import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "Rate Control", formCode = "F0157")
public class RateControlBean {

	private String rateControlCode;
	private String pol;
	private String pod;
	private String containertype;
	private String containertypeId;
	private String containercode;
	private BigDecimal floorrate;
	private BigDecimal ceilrate;
	private String fromdate;
	private String todate;
	private String payerCode;
	

	private String portCode;
	private String portName;
	private String category;
	private String d20ceil;
	private String d20floor;
	private String m20ceil;
	private String m20floor;
	private String d40ceil;
	private String d40floor;
	private String m40ceil;
	private String m40floor;
	private String d45ceil;
	private String d45floor;
	private String m45ceil;
	private String m45floor;
	
	 

	private List<RateControlBean> lratecontrol;

	@AuditLoggable(fieldName = "rate_ctrl_id", displayName = "Rate Control ")
	public String getRateControlCode() {
		return rateControlCode;
	}

	public void setRateControlCode(String rateControlCode) {
		this.rateControlCode = rateControlCode;
	}
	@AuditLoggable(fieldName = "pol", displayName = "Pol")
	public String getPol() {
		return pol;
	}

	public void setPol(String pol) {
		this.pol = pol;
	}
	@AuditLoggable(fieldName = "pod", displayName = "Pod")
	public String getPod() {
		return pod;
	}

	public void setPod(String pod) {
		this.pod = pod;
	}
	@AuditLoggable(fieldName = "container_type", displayName = "Container Type")
	public String getContainertype() {
		return containertype;
	}

	public void setContainertype(String containertype) {
		this.containertype = containertype;
	}

	public String getContainercode() {
		return containercode;
	}

	public void setContainercode(String containercode) {
		this.containercode = containercode;
	}

	public List<RateControlBean> getLratecontrol() {
		return lratecontrol;
	}

	public void setLratecontrol(List<RateControlBean> lratecontrol) {
		this.lratecontrol = lratecontrol;
	}
	@AuditLoggable(fieldName = "floor_rate", displayName = "Floor Rate")
	public BigDecimal getFloorrate() {
		return floorrate;
	}

	public void setFloorrate(BigDecimal floorrate) {
		this.floorrate = floorrate;
	}
	@AuditLoggable(fieldName = "ceil_rate", displayName = "Ceil Rate")
	public BigDecimal getCeilrate() {
		return ceilrate;
	}

	public void setCeilrate(BigDecimal ceilrate) {
		this.ceilrate = ceilrate;
	}
	@AuditLoggable(fieldName = "container_type", displayName = "Contaimer Type")
	public String getContainertypeId() {
		return containertypeId;
	}

	public void setContainertypeId(String containertypeId) {
		this.containertypeId = containertypeId;
	}
	@AuditLoggable(fieldName = "from_dt", displayName = "From Date")
	public String getFromdate() {
		return fromdate;
	}

	public void setFromdate(String fromdate) {
		this.fromdate = fromdate;
	}
	@AuditLoggable(fieldName = "to_dt", displayName = "To Date")
	public String getTodate() {
		return todate;
	}

	public void setTodate(String todate) {
		this.todate = todate;
	}

	public String getPortName() {
		return portName;
	}

	public void setPortName(String portName) {
		this.portName = portName;
	}

	public String getPortCode() {
		return portCode;
	}

	public void setPortCode(String portCode) {
		this.portCode = portCode;
	}
	@AuditLoggable(fieldName = "category", displayName = "Category")
	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public String getD20ceil() {
		return d20ceil;
	}

	public void setD20ceil(String d20ceil) {
		this.d20ceil = d20ceil;
	}

	public String getD20floor() {
		return d20floor;
	}

	public void setD20floor(String d20floor) {
		this.d20floor = d20floor;
	}

	public String getM20ceil() {
		return m20ceil;
	}

	public void setM20ceil(String m20ceil) {
		this.m20ceil = m20ceil;
	}

	public String getM20floor() {
		return m20floor;
	}

	public void setM20floor(String m20floor) {
		this.m20floor = m20floor;
	}

	public String getD40ceil() {
		return d40ceil;
	}

	public void setD40ceil(String d40ceil) {
		this.d40ceil = d40ceil;
	}

	public String getD40floor() {
		return d40floor;
	}

	public void setD40floor(String d40floor) {
		this.d40floor = d40floor;
	}

	public String getM40ceil() {
		return m40ceil;
	}

	public void setM40ceil(String m40ceil) {
		this.m40ceil = m40ceil;
	}

	public String getM40floor() {
		return m40floor;
	}

	public void setM40floor(String m40floor) {
		this.m40floor = m40floor;
	}

	public String getD45ceil() {
		return d45ceil;
	}

	public void setD45ceil(String d45ceil) {
		this.d45ceil = d45ceil;
	}

	public String getD45floor() {
		return d45floor;
	}

	public void setD45floor(String d45floor) {
		this.d45floor = d45floor;
	}

	public String getM45ceil() {
		return m45ceil;
	}

	public void setM45ceil(String m45ceil) {
		this.m45ceil = m45ceil;
	}

	public String getM45floor() {
		return m45floor;
	}

	public void setM45floor(String m45floor) {
		this.m45floor = m45floor;
	}

	public String getPayerCode() {
		return payerCode;
	}

	public void setPayerCode(String payerCode) {
		this.payerCode = payerCode;
	}

}