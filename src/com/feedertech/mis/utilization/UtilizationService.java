package com.feedertech.mis.utilization;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.dashboardscreen.AdministratorBean;
import com.feedertech.dashboardscreen.ChartBean;

public interface UtilizationService {

	public List<SelectivityBean> getLoadingVesselList();

	public ChartBean getVesselPerformance(String vesselId,String slotId);
	
	public ChartBean getVoyageList(String vesselId, String serviceId);


	public ChartBean getPortWiseReportDetails(String voyageId, String port, int portSeq);

	public boolean exportExcel(String filePath, List<AdministratorBean> utilizedReportlist,String vessel);

	public List<SelectivityBean> getslotList();

	public boolean utilizationExportExcel(String exportFilesPath, String vesselId,String voyageId,String slotId,String filename);

	public boolean performaExportExcel(String exportFilesPath,String serviceId, String vesselId, String voyageId, String slotId, String filename);

	public List<SelectivityBean> getServiceVoyageList(String serviceId);
}
