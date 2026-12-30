package com.feedertech.salesmktg.btlreports;

import java.util.List;
import java.util.Map;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.master.prePlanCalen.PrePlanBean;
import com.feedertech.master.prePlanCalen.PrePlanResultBean;
import com.feedertech.operations.voyage.scheduleVoyage.EmployeeBean;
import com.feedertech.operations.voyage.scheduleVoyage.VesselScheduleBean;
import com.feedertech.operations.voyage.scheduleVoyage.VoyageScheduleDtlBean;
import com.feedertech.salesmktg.bkgrequest.BookingRequestHeader;
import com.feedertech.salesmktg.bkgrequest.BookingRequestResultBean;

public interface BtlReportsDAO {

	public List<BtLReportsBean> getVoyagePortList(String vesselId, String sectorId) throws Exception;

	public List<BtLReportsBean> editBTL(String vesselId, String sectorId) throws Exception;

	public List<BtLReportsBean> editPTR(String vesselId, String sectorId,String voyageId) throws Exception;

	public List<BtLReportsBean> searchBTL(String vesselId, String sectorId, String port) throws Exception;

	public List<BtLReportsBean> viewBTL(String vesselId, String sectorId) throws Exception;

	public List<BtLReportsBean> getVoyageScheduleDtlList(String vesselCode, String serviceCode,
			List<BtLReportsBean> portList, String speed, int actualVoyageLength, String lastActualVoyageId,
			String lastActualEts, String flag, String actulaVoyageIds, String voyageIds) throws Exception;

	public List<BtLReportsBean> getPortList(String sectorId) throws Exception;

	public List<EmployeeBean> getAgentList(List<BtLReportsBean> portList, String vesselCode, String serviceCode);

	public BtlReportsResultBean save(BtlReportsResultBean btlreportsresultbean) throws Exception;

	public BtlReportsResultBean saveperfomancetraker(BtlReportsResultBean btlreportsresultbean) throws Exception;

	public BtlReportsResultBean update(BtlReportsResultBean btlreportsresultbean) throws Exception;

	public BtlReportsResultBean updatePTR(BtlReportsResultBean btlreportsresultbean) throws Exception;

	public boolean checkRecordExist(BtlReportsResultBean btlreportsresultbean) throws Exception;

	BtlReportsResultBean getList(BtlReportsResultBean bean);

	BtlReportsResultBean trackerlist(BtlReportsResultBean bean);
	NoonReportEntryResultBean  getNoonList(NoonReportEntryResultBean  bean, String fromDate, String toDate, String vesselCode);

	List<NoonReportEntryBean> getNoonVesselList();

	NoonExportDataBean getNoonExportData(String fromDate, String toDate, String vesselCode);

	NoonReportEntryBean getNoonReportKey(String entryId);


	public List<VesselDetailsBean> getVoyageListByVesselService(String vesselCode, String serviceCode) throws Exception;

	public BtlReportsResultBean searchInvoiceDtl(BtLReportsBean objQuotationsummaryBean) throws Exception;

	public List<BtLReportsBean> getActualVoyageDtlList(String vessel_code, String service_code, String flag,
			String voyageIds) throws Exception;

	public List<String> getExistingVoyageIds(String vesselCode, String serviceCode, String voyageIds) throws Exception;

	public List<BtLReportsBean> getBtlReportData(String vesselCode, String serviceCode, String voyageIds)
			throws Exception;

	public List<BtLReportsBean> getPerfomancetraker(String vesselCode, String serviceCode, String voyageIds)
			throws Exception;

	public boolean voyageExists(String voyage);

	List<SelectivityBean> getCustomerTypeList() throws Exception;

	List<SelectivityBean> getcountrybasedport(String port) throws Exception;

	public BtlReportsResultBean saveAgentPerformance(BtlReportsResultBean btlreportsresultbean) throws Exception;

	BtlReportsResultBean getAgentForecastList(BtlReportsResultBean bean);

	public BtlReportsResultBean getAgentPerformanceForEdit(BtLReportsBean searchBean);
	
	public BtlReportsResultBean getAgentPerformanceByHyperlink(BtLReportsBean searchBean);


	public BtlReportsResultBean updateAgentPerformance(BtlReportsResultBean btlreportsresultbean) throws Exception;

	public BtlReportsResultBean getForecast(BtLReportsBean objQuotationsummaryBean) throws Exception;
	public BtlReportsResultBean getsearchdata(BtLReportsBean objQuotationsummaryBean) throws Exception;

	public boolean isVoyageAlreadyReported(String vesselCode, String voyage);
	
	public List<VesselScheduleBean> getVessel( String userId,String sectorId) throws Exception;

	
	public BtlReportsResultBean getForecastByVoyageList(BtLReportsBean searchBean);
	
	public NoonReportEntryResultBean Noonreportedit(String id);
	
	 public BookingRequestHeader  getBookingId(String vessel,String voyage,String pol,String pod);

	 public BookingRequestResultBean getSpecificBookingDetails(String bookReqId,String pol,String pod);
	 
	 public Map<Integer, String> getPortSequences(String voyageId);
	 
}
