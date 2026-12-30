package com.feedertech.finance.transaction.pendingBL;

import java.util.List;
import java.util.Map;

import com.feedertech.finance.phcinvoice.PHCInvoiceBeanNew;
import com.feedertech.operations.loading.slotMessage.ReportHeaderBean;

public class PendingBlResultBean {

	private List<PendingBLBean> objPendingBLBean;
	private List<PendingBLBeanDtl> objPendingBLBeanDtl;
	private List<PendingBLBean> listbl;

	public List<PendingBLBean> getListbl() {
		return listbl;
	}

	public void setListbl(List<PendingBLBean> listbl) {
		this.listbl = listbl;
	}

	private boolean success;
	private String fileName;

	private List companylist;
	private List vesselList;
	private List voyageList;
	private List slotList;
	private List polList;
	private List podList;
	private List portList;
	private List serviceList;
	private List pendingBlList;

	private String company;
	private String vessel;
	private String voyage;
	private String pol;
	private String pod;
	private String service;
	private String slot;
	private String fromDate;
	private String toDate;
	private String service_code;
	private String service_name;
	private String companyCode;
	private String companyName;
	private String mloCode;
	private String mloShortName;
	private String vesselCode;
	private String vesselName;
	private String voyageCode;
	private String voyageName;
	private List voyagebasedportList;

	private List<String> slotDyanamicHeadrList;
	private List<PendingBLBeanDtl> slotHeaderList;
	private List<PendingBLBean> headerDataList;
	private List<PendingBLBeanDtl> DetailDataSlotValList;
	private List<PendingBLBeanDtl> totalValList;
	private List<Map<String, Object>> dynamicSlotrows;
	private List<ReportHeaderBean> headerList;
	private List<PHCInvoiceBeanNew> pendingPhcList;
	
	
	
	
	public List getVoyagebasedportList() {
		return voyagebasedportList;
	}

	public void setVoyagebasedportList(List voyagebasedportList) {
		this.voyagebasedportList = voyagebasedportList;
	}

	public List<Map<String, Object>> getDynamicSlotrows() {
		return dynamicSlotrows;
	}

	public void setDynamicSlotrows(List<Map<String, Object>> dynamicSlotrows) {
		this.dynamicSlotrows = dynamicSlotrows;
	}

	public List<String> getSlotDyanamicHeadrList() {
		return slotDyanamicHeadrList;
	}

	public void setSlotDyanamicHeadrList(List<String> slotDyanamicHeadrList) {
		this.slotDyanamicHeadrList = slotDyanamicHeadrList;
	}

	public List<ReportHeaderBean> getHeaderList() {
		return headerList;
	}

	public void setHeaderList(List<ReportHeaderBean> headerList) {
		this.headerList = headerList;
	}

	public List<PendingBLBeanDtl> getSlotHeaderList() {
		return slotHeaderList;
	}

	public void setSlotHeaderList(List<PendingBLBeanDtl> slotHeaderList) {
		this.slotHeaderList = slotHeaderList;
	}

	public List getCompanylist() {
		return companylist;
	}

	public void setCompanylist(List companylist) {
		this.companylist = companylist;
	}

	public List getVesselList() {
		return vesselList;
	}

	public void setVesselList(List vesselList) {
		this.vesselList = vesselList;
	}

	public List getVoyageList() {
		return voyageList;
	}

	public void setVoyageList(List voyageList) {
		this.voyageList = voyageList;
	}

	public List getSlotList() {
		return slotList;
	}

	public void setSlotList(List slotList) {
		this.slotList = slotList;
	}

	public List getPolList() {
		return polList;
	}

	public void setPolList(List polList) {
		this.polList = polList;
	}

	public String getService_code() {
		return service_code;
	}

	public List getPortList() {
		return portList;
	}

	public void setPortList(List portList) {
		this.portList = portList;
	}

	public void setService_code(String service_code) {
		this.service_code = service_code;
	}

	public String getService_name() {
		return service_name;
	}

	public void setService_name(String service_name) {
		this.service_name = service_name;
	}

	public List getPodList() {
		return podList;
	}

	public void setPodList(List podList) {
		this.podList = podList;
	}

	public List getServiceList() {
		return serviceList;
	}

	public void setServiceList(List serviceList) {
		this.serviceList = serviceList;
	}

	public String getCompany() {
		return company;
	}

	public void setCompany(String company) {
		this.company = company;
	}

	public String getVessel() {
		return vessel;
	}

	public void setVessel(String vessel) {
		this.vessel = vessel;
	}

	public String getVoyage() {
		return voyage;
	}

	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}

	public String getPol() {
		return pol;
	}

	public void setPol(String pol) {
		this.pol = pol;
	}

	public String getPod() {
		return pod;
	}

	public void setPod(String pod) {
		this.pod = pod;
	}

	public String getService() {
		return service;
	}

	public void setService(String service) {
		this.service = service;
	}

	public String getSlot() {
		return slot;
	}

	public void setSlot(String slot) {
		this.slot = slot;
	}

	public String getFromDate() {
		return fromDate;
	}

	public void setFromDate(String fromDate) {
		this.fromDate = fromDate;
	}

	public String getToDate() {
		return toDate;
	}

	public void setToDate(String toDate) {
		this.toDate = toDate;
	}

	public List getPendingBlList() {
		return pendingBlList;
	}

	public void setPendingBlList(List pendingBlList) {
		this.pendingBlList = pendingBlList;
	}

	public List<PendingBLBean> getObjPendingBLBean() {
		return objPendingBLBean;
	}

	public void setObjPendingBLBean(List<PendingBLBean> objPendingBLBean) {
		this.objPendingBLBean = objPendingBLBean;
	}

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public String getMloCode() {
		return mloCode;
	}

	public void setMloCode(String mloCode) {
		this.mloCode = mloCode;
	}

	public String getMloShortName() {
		return mloShortName;
	}

	public void setMloShortName(String mloShortName) {
		this.mloShortName = mloShortName;
	}

	public String getVesselCode() {
		return vesselCode;
	}

	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}

	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	public String getVoyageCode() {
		return voyageCode;
	}

	public void setVoyageCode(String voyageCode) {
		this.voyageCode = voyageCode;
	}

	public String getVoyageName() {
		return voyageName;
	}

	public void setVoyageName(String voyageName) {
		this.voyageName = voyageName;
	}

	public List<PendingBLBeanDtl> getObjPendingBLBeanDtl() {
		return objPendingBLBeanDtl;
	}

	public void setObjPendingBLBeanDtl(List<PendingBLBeanDtl> objPendingBLBeanDtl) {
		this.objPendingBLBeanDtl = objPendingBLBeanDtl;
	}

	public List<PendingBLBeanDtl> getTotalValList() {
		return totalValList;
	}

	public void setTotalValList(List<PendingBLBeanDtl> totalValList) {
		this.totalValList = totalValList;
	}

	public List<PendingBLBeanDtl> getDetailDataSlotValList() {
		return DetailDataSlotValList;
	}

	public void setDetailDataSlotValList(List<PendingBLBeanDtl> detailDataSlotValList) {
		DetailDataSlotValList = detailDataSlotValList;
	}

	public List<PendingBLBean> getHeaderDataList() {
		return headerDataList;
	}

	public void setHeaderDataList(List<PendingBLBean> headerDataList) {
		this.headerDataList = headerDataList;
	}

	public boolean isSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public List<PHCInvoiceBeanNew> getPendingPhcList() {
		return pendingPhcList;
	}

	public void setPendingPhcList(List<PHCInvoiceBeanNew> pendingPhcList) {
		this.pendingPhcList = pendingPhcList;
	}

}
