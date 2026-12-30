package com.feedertech.finance.transaction.pendingproforma;

import java.math.BigDecimal;

public class PendingPreoformaSummaryDto {

	public PendingPreoformaSummaryDto() {
		super();
	}

	public PendingPreoformaSummaryDto(String pol, String pod, String slotshortName) {
		super();
		this.pol = pol;
		this.pod = pod;
		this.slotshortName = slotshortName;
	}

	private static final long serialVersionUID = 1L;

	private String pol;
	private String pod;
	private BigDecimal totaltues = BigDecimal.ZERO;
	private String slotshortName;
	private String slot;
	private BigDecimal sum20 = new BigDecimal(0);
	private BigDecimal sum40 = new BigDecimal(0);
	private BigDecimal totlWeight = new BigDecimal(0);

	public BigDecimal getTotlWeight() {
		return totlWeight;
	}

	public void setTotlWeight(BigDecimal totlWeight) {
		this.totlWeight = totlWeight;
	}

	public String getPol() {
		return pol;
	}

	public String getPod() {
		return pod;
	}

	public String getSlot() {
		return slot;
	}

	public void setPol(String pol) {
		this.pol = pol;
	}

	public void setPod(String pod) {
		this.pod = pod;
	}

	public void setSlot(String slot) {
		this.slot = slot;
	}

	public BigDecimal getSum40() {
		return sum40;
	}

	public void setSum40(BigDecimal sum40) {
		this.sum40 = sum40;
	}

	public BigDecimal getSum20() {
		return sum20;
	}

	public void setSum20(BigDecimal sum20) {
		this.sum20 = sum20;
	}

	public String getSlotshortName() {
		return slotshortName;
	}

	public void setSlotshortName(String slotshortName) {
		this.slotshortName = slotshortName;
	}

	public BigDecimal getTotaltues() {
		return totaltues;
	}

	public void setTotaltues(BigDecimal totaltues) {
		this.totaltues = totaltues;
	}

}