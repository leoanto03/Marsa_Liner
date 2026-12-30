package com.feedertech.mis.chairmanDashboard;

import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Map;

import com.feedertech.common.util.CustomException;

public interface ChairmanDashboardDAO {

	List<Map<String, Object>> getCurrentVoyageCalls(Date asOn) throws CustomException;

	List<Map<String, Object>> getRobDetails(String voyageId) throws CustomException;

	List<Map<String, Object>> getRecentNoonReports(Collection<String> vesselCodes, Date asOn) throws CustomException;

	List<Map<String, Object>> getPorts(Collection<String> portCodes) throws CustomException;

	boolean isPortGeoReady();
}
