package com.feedertech.salesmktg.reports.voyagepl;

import java.util.List;
import java.util.Map;

public interface VoyagePLDao {

	public VoyagePLResultBean getvessel();

	public VoyagePLResultBean getvoyage(String vesselId);

	public List<Map<String, Object>> getVoyagePLVal(String voyage);

	public List<Map<String, Object>> getFromPort(String voyage);

	public List<Map<String, Object>> getPortExpenses(String voyage);

	public List<Map<String, Object>> getPolPodTeus(String voyage);

	public List<Map<String, Object>> getRemarks(String voyage);

	public List<Map<String, Object>> getTotalSales(String voyage);
}
