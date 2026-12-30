package com.feedertech.master.utilizationReport;

import java.util.List;
import java.util.Map;

public interface UtilizationReportDao {
 
    public UtilizationReportResultBean searchForRef(UtilizationReportBean vesselPerf);
	
	public UtilizationReportResultBean searchForRef1(UtilizationReportBean vesselPerf);

	public UtilizationReportResultBean getchartSearch(UtilizationReportBean vesselPerf);

	 

	public UtilizationReportResultBean getdynamicPortvalues(UtilizationReportBean bean);

	public UtilizationReportResultBean getdynamicPortvalues1(UtilizationReportBean bean);

	public UtilizationReportResultBean getdynamicPortvalues2(UtilizationReportBean bean);

	public UtilizationReportResultBean proformaVsActualSearch(UtilizationReportBean vesselPerf);
	
	public List<UtilizationReportBean> generateSpeedExcel(String sector, String vessel, String voyage, String fromDate, String toDate, String portPair);

	public List<Map<String, Object>> getdynamicPortvaluesIMSWBPods(UtilizationReportBean bean);

	public List<Map<String, Object>> getdynamicPortvaluesIMSWBPols(UtilizationReportBean bean, String pod);

	public List<Map<String, Object>> getdynamicPortvaluesIMSWB(UtilizationReportBean bean, String string);

	public List<Map<String, Object>> getdynamicPortvaluesIMSEBPods(UtilizationReportBean bean);

	public List<Map<String, Object>> getdynamicPortvaluesIMSEBPols(UtilizationReportBean bean, String string);

	public List<Map<String, Object>> getdynamicPortvaluesIMSEB(UtilizationReportBean bean, String string);

	public List<Map<String, Object>> getdynamicPortvaluesJJS(UtilizationReportBean bean);

	public List<Map<String, Object>> getPortListJJS(UtilizationReportBean bean);
	
}
