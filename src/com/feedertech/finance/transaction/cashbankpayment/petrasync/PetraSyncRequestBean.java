package com.feedertech.finance.transaction.cashbankpayment.petrasync;

import java.io.Serializable;
import java.util.List;

/** Body of POST /sync: the Marsa voucher numbers ticked on the Petra Sync list. */
@SuppressWarnings("serial")
public class PetraSyncRequestBean implements Serializable {

	private List<String> voucherNos;

	public List<String> getVoucherNos() { return voucherNos; }
	public void setVoucherNos(List<String> voucherNos) { this.voucherNos = voucherNos; }
}
