package com.feedertech.mis.salesreportWithAvg;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;

public interface salesRptWithAvgService {

	List<SelectivityBean> getVoyageService(String service);

	List<SelectivityBean> getService();

	List<SelectivityBean> getVoyage();

	String excessExport(String service, String voyage, String exportFilesPath, String number, String slot, String subslot, String fromDate, String toDate);

}
