package com.feedertech.finance.controlscreen.tariff.pdatariff;

import java.math.BigDecimal;

/** One cost row of a PDA; also used for a cost type on its own (id, name, remarks, active). */
public class PdaTariffCostDetailBean {

	private Integer costTypeId;
	private String costTypeName;
	private String remarks;
	private String isActive;
	private BigDecimal amount;

	public Integer getCostTypeId() {
		return costTypeId;
	}

	public void setCostTypeId(Integer costTypeId) {
		this.costTypeId = costTypeId;
	}

	public String getCostTypeName() {
		return costTypeName;
	}

	public void setCostTypeName(String costTypeName) {
		this.costTypeName = costTypeName;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getIsActive() {
		return isActive;
	}

	public void setIsActive(String isActive) {
		this.isActive = isActive;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}
}
