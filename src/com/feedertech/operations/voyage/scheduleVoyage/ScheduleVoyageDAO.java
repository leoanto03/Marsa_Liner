package com.feedertech.operations.voyage.scheduleVoyage;

import java.util.HashMap;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.mis.balanceToLoadReport.BalanceToLoadReportResultBean;

public interface ScheduleVoyageDAO {

	public List<VoyageScheduleDtlBean> getScheduleVoyageList(String voyageId, String formCode, String userId) throws Exception;

	public List<VoyageScheduleDtlBean> getScheduleVoyageSearch(ScheduleVoyageResultBean scheduleVoyageResultBean, String userId) throws Exception;

	public List<VesselScheduleBean> getVesselList(String formCode, String userId) throws Exception;
	
	public List<VesselScheduleBean> getVesselListforIMR(String cycleCode, String userId) throws Exception;

	
	public List<VesselScheduleBean> getVessel(String formCode, String userId,String sectorId) throws Exception;


	public List<SelectivityBean> getSectorList(String vesselCode, String companyCode) throws Exception;

	public List<VoyageScheduleDtlBean> getPortList(String sectorId) throws Exception;
	public List<VoyageScheduleDtlBean> getPortList1(List<String> serviceCodes) throws Exception;


	public VoyageScheduleDtlBean getDistance(String fromPort, String toPort,String serviceCode) throws Exception;
	
	public VoyageScheduleDtlBean getDistance1(String fromPort, String toPort, List<String> serviceCodes) throws Exception;


	public ScheduleVoyageResultBean saveScheduleVoyage(ScheduleVoyageResultBean scheduleVoyageResultBean) throws Exception;

	public List<VoyageScheduleDtlBean> getVoyageScheduleDtlList(String vessel_code, String serviceCode, List<VoyageScheduleDtlBean> portList,
			String speed, int actualVoyageLength, String lastActualVoyageId, String lastActualEts,String flag,String actulaVoyageIds) throws Exception;

	public List<VoyageScheduleDtlBean> getVoyageScheduleDtlList1(List<String> vesselCodes,List<String> serviceCodes , List<VoyageScheduleDtlBean> portList,
			String speed, int actualVoyageLength, String lastActualVoyageId, String lastActualEts,String flag,String actulaVoyageIds) throws Exception;
	
	public List<VoyageScheduleDtlBean> getVoyageScheduleDtlListNonImr(List<String> vesselCodes,List<String> serviceCodes , List<VoyageScheduleDtlBean> portList,
			String speed, int actualVoyageLength, String lastActualVoyageId, String lastActualEts,String flag,String actulaVoyageIds) throws Exception;
	
	public List<VoyageScheduleDtlBean> getIMRbasedSchedule(List<String> vesselCodes,List<String> serviceCodes , List<String> cycleList, List<VoyageScheduleDtlBean> portList,
			String speed, int actualVoyageLength, String lastActualVoyageId, String lastActualEts,String flag,String actulaVoyageIds) throws Exception;
	
	public boolean deleteVoyage(VoyageScheduleDtlBean voyageScheduleDtlBean, String userId);

	public List<VoyageScheduleDtlBean> getActualVoyageDtlList(String vessel_code, String service_code,String flag) throws Exception;

	public List<VoyageScheduleDtlBean> getActualVoyageDtlList1(List<String> vesselCodes,List<String> serviceCodes,String flag) throws Exception;

	public List<String> getAllNonIMRServices();
	public List<String> getVesselsByService(String serviceCode);
	  
	public boolean approve(String vesselCode, String serviceCode, String userId) throws Exception;

	public int getVoyageLength(String vesselCode) throws Exception;

	public List<EmployeeBean> getAgentList(List<VoyageScheduleDtlBean> portList, String vesselCode, String serviceCode);
	
	public List<EmployeeBean> getAgentList2(List<VoyageScheduleDtlBean> portList, String serviceCode);
	public List<EmployeeBean> getEmail( String serviceCode);

	public List<EmployeeBean> getAgentList1(List<VoyageScheduleDtlBean> portList,  List<String> vesselCodes,List<String> serviceCodes );


	public void insertAgentDtl(List<EmployeeBean> employeeList, String userId);

	public int getVoyageDtlLength(String vesselCode, String serviceCode);
	
	public int getVoyageDtlLength1(List<String> vesselCodes,List<String> serviceCodes );


	public List<VoyageScheduleDtlBean> getTerminalList() throws Exception;

	public String getVesselName(String vesselCode) throws Exception;

	public boolean deleteWholeVoyage(VoyageScheduleDtlBean voyageScheduleDtlBean, String userId);
	
	public boolean checkServiceExist(VesselScheduleBean scheduleBean,String companyCode);
	
	public String getLocationOfService(String serviceId);
	
	public List<VesselScheduleBean> getVesselVoyageList(String vesselCode, String serviceCode) throws Exception ;

	public int chkVesselServiceCount(String vesselCode, String sectorCode);

	public HashMap<String, String> getPortsOfSector(String sectorId) throws Exception;

	public boolean checkVesselCode(String string);
	
	public List<VesselScheduleBean> getYMLVesselVoyageList(String vesselCode, String serviceCode) throws Exception ;

	public VesselScheduleBean getTRANSMAREDIList(String voyageNo ) throws Exception ;
	
	public String getSectorCompany(String sector);
	
	public List<VoyageScheduleDtlBean> getVoyagePortList(String vesselId, String sectorId) throws Exception ;
	
	public List<VoyageScheduleDtlBean> getVoyagePortList1(List<String> sevesselCodesrviceCodes, List<String> serviceCodes) throws Exception ;

	
	public boolean deleteVoyageByVoyageId(String voyageIds,String service,String userId) ;

	public boolean checkglvoyage(VoyageScheduleDtlBean voyageScheduleDtlBean, String userId);
	
	public 	List<VoyageScheduleDtlBean> viewReport(String vessel,String service);
	public 	List<SelectivityBean> getServiceList(String vessel);
	
	public 	List<SelectivityBean> getService();

	public List<VoyageScheduleDtlBean> schedulemail(ScheduleVoyageResultBean scheduleVoyageResultBean,HttpServletRequest request);

	List<SelectivityBean> getCycleList( String serviceList) throws Exception;

}
