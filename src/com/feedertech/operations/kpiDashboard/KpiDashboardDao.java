package com.feedertech.operations.kpiDashboard;

import java.util.List;

public interface KpiDashboardDao {
 
	public KpiDashboardResultBean getberthDelayChart(KpiDashboardtBean vesselPerf);
	
	public KpiDashboardResultBean getWaitingChart(KpiDashboardtBean vesselPerf);
	
	public KpiDashboardResultBean getProductivityChart(KpiDashboardtBean vesselPerf);

	public KpiDashboardResultBean getBunkerChart(KpiDashboardtBean vesselPerf);

	public KpiDashboardResultBean getCharterChart(KpiDashboardtBean vesselPerf);

	public KpiDashboardResultBean getCharterChartDrill(KpiDashboardtBean vesselPerf);
	
	public KpiDashboardResultBean getPortCostChart(KpiDashboardtBean vesselPerf);

	public KpiDashboardResultBean getPortCostChartDrill(KpiDashboardtBean vesselPerf);
	
	public KpiDashboardResultBean getMiscCostChart(KpiDashboardtBean vesselPerf);
	
	public KpiDashboardResultBean getMiscCostChartDrill(KpiDashboardtBean vesselPerf);
	
	public KpiDashboardResultBean getBunkerDrill(KpiDashboardtBean vesselPerf);
	
	public KpiDashboardResultBean getBunkerCostDrill(KpiDashboardtBean vesselPerf);

	public KpiDashboardResultBean getVoyageList(String vesselCode);

	public List<KpiDashboardtBean> getBunkerExcel(KpiDashboardtBean reffbean);
	
	public List<KpiDashboardtBean> getBunkerCostExcel(KpiDashboardtBean reffbean);

	public List<KpiDashboardtBean> getcharterExcel(KpiDashboardtBean bean);

	public List<KpiDashboardtBean> getPortExcel(KpiDashboardtBean bean);

	public List<KpiDashboardtBean> getmiscExcel(KpiDashboardtBean bean);

	public KpiDashboardResultBean getRateChart(KpiDashboardtBean bean);

	public void bunkerExcelNew(KpiDashboardtBean vesselPerf);

 

 	
}
