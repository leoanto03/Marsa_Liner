package com.feedertech.report.finance.recievableondate;

import java.util.List;

import com.feedertech.common.model.Mlo;

public interface RecievableOnDateService {

	public List<Mlo> getSlotList();

	public List<String> getReceivableReport(String slotId, String mlo, String year);
}
