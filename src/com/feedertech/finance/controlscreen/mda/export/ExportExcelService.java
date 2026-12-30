package com.feedertech.finance.controlscreen.mda.export;

import java.util.List;

import com.feedertech.finance.controlscreen.mda.MDAAccountingDtlBean;

public interface ExportExcelService {

	boolean exportAMF(List<MDAAccountingDtlBean> lAgencyMonitoringList, String amfFilesPath);

}
