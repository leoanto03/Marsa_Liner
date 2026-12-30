package com.feedertech.finance.controlscreen.tariff.agencytariff;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "EXTRA_FEES_AGENCY_TARIFF", formCode = "F0201")

public class AgencyTariffExtraFeesBean {
	private String extraChargeName;
	private String extraAmount;

	@AuditLoggable(fieldName = "extra_charge_name", displayName = "Charge Name")
	public String getExtraChargeName() {
		return extraChargeName;
	}

	public void setExtraChargeName(String extraChargeName) {
		this.extraChargeName = extraChargeName;
	}

	@AuditLoggable(fieldName = "extra_amount", displayName = "Extra Amount")
	public String getExtraAmount() {
		return extraAmount;
	}

	public void setExtraAmount(String extraAmount) {
		this.extraAmount = extraAmount;
	}

}
