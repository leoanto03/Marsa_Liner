package com.feedertech.mis.utilization;

import java.util.List;
import java.util.Map;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.dashboardscreen.ChartBean;
import com.feedertech.operations.vesselreport.arrivalreport.VesselArrivalReportBean;
import com.feedertech.operations.voyage.planVoyage.VoyageBean;

public interface UtilizationDao {

	public List<SelectivityBean> getLoadingVesselList();

	public ChartBean getVesselPerformance(String vesselId, String slotId);

	public ChartBean getVoyageList_new(String vesselId, String serviceId);

	public ChartBean getPortWiseReportDetails(String voyageId, String port, int portSeq);

	public List<SelectivityBean> getslotList();

	public List<Map<String, Object>> getVoyagePortList(VesselArrivalReportBean vesselPerf);

	public List<Map<String, Object>> getVoyageList(String vesselId, String voyageId);

	public Map<String, Object> getLoadingDetails(String vesselId, String voyageId, String slotId, List<Map<String, Object>> voyagePortList);

	public Map<String, String> getBookingDetails(String vesselId, String voyageId, String slotId);

	public List<Map<String, Object>> getSlotDetails(String vesselId, String voyageId, String slotId);

	public Map<String, String> getTotalLoadingDetails(String vesselId, String voyageId, String slotId);

	public Map<String, String> getROBDetails(String vesselId, String voyageId, String slotId);

	public List<Map<String, Object>> getVesselAllocationDetails(String voyageId, String slotId);

	public int getPODSEQ(VesselArrivalReportBean vesselPerf);

	public List<Map<String, Object>> getLoadingSlot(String voyageId);

	public List<Map<String, Object>> getLoadingPorts(String voyageId, String port);

	public Map<String, Object> getLoadingTeus(String voyageId, String port);

	public List<Map<String, Object>> getVoyageDesc(String voyageId);

	public Map<String, Object> getVesselAllocationSlotWiseDetails(String voyageId);

	public Map<String, Object> getNhsLoadingTeus(String voyageId, String port);

	public Map<String, Object> getServiceAllocationSlotWiseDetails(String voyageId);

	public List<SelectivityBean> getServiceVoyageList(String serviceId);

	public List<VoyageBean> getAllVoyageList(String serviceId, String vesselId, String voyageId);

	public Map<String, Object> getJEASOHLoadingTeus(String voyageId);

	public List<VoyageBean> getJeaSohVoyageList(String serviceId, String vesselId, String voyageId);

	public List<Map<String, Object>> getEWAverage(String serviceId, String vesselId, String voyageId, String Port);

	public List<Map<String, Object>> getServiceAllocationDetails(String voyageId);
	
	public Map<String, Object> getNhsLoadingWithoutTeus(String voyageId,String port);

	public String getSlotShortName(String slotId);
}

