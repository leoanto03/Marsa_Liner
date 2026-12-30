package com.feedertech.mis.salesreportWithAvg;

import java.util.Date;
import java.util.List;
import java.util.Map;

import com.feedertech.common.model.SelectivityBean;

public interface salesRptWithAvgDAO {

	List<SelectivityBean> getVoyageService(String service);

	List<SelectivityBean> getService();

	List<SelectivityBean> getVoyage();

	List<Map<String, Object>> excessExport(String service, String voyage, String slot, String subslot, String fromDate, String toDate);

	List<Map<String, Object>> getVesselAllocation(String service, String voyage, String slot);

	String getShortName(String slot);

	String getSectorRotation(String service);

}
