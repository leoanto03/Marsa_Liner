package com.feedertech.finance.controlscreen.mda.export;

import java.util.List;

import com.feedertech.finance.controlscreen.mda.MDAAccountingDtlBean;

public interface ExportExcelDAO {

	boolean exportAMF(List<MDAAccountingDtlBean> lAgencyMonitoringList, String amfFilesPath);

}
