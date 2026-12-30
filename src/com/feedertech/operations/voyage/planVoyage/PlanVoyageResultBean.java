package com.feedertech.operations.voyage.planVoyage;

import java.io.Serializable;
import java.util.List;

import com.feedertech.commercial.bunkerRequest.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;

public class PlanVoyageResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;

	private List<VoyageBean> planVoyageList;

	private List<VoyageBean> voyageList;

	private List<VoyageBean> vesselList;

	private List<VoyageBean> serviceList;

	private List<VoyageBean> activityTypes;

	private List<VoyagePortBean> portList;

	private VoyageBean planVoyageHeader;

	private List<VoyagePortBean> voyageDtlList;

	private List<VoyageBean> editPlanVoyageHeaderList;

	private String voyageFlag;

	private List<VoyageBean> terminalList;

	private List<VoyageBean> mloShortNameList;
	
	private List<SelectivityBean> customerList;
	
	private List<SelectivityBean> polList;
	
	private List<PriorityAllocation> priorityTab;
	
	private List<SelectivityBean> jvPartnerList;
	
	private List<PriorityAllocation> vesselTab;
	
	private String allocationType;
	
	private String vesFromDate;
	
	private String vesToDate;
	
	private String ebAllocation;
	
	private String ebAllocationWeight;
	
	private String wbAllocation;
	
	private String wbAllocationWeight;
	
	private String nbAllocation;
	
	private String nbAllocationWeight;
	
	private String sbAllocation;
	
	private String sbAllocationWeight;
		
	private String portAlertMessage;
	
	private List<SelectivityBean> allServiceList;
	
	private List<SelectivityBean> allVesselList;
	
	private List<SelectivityBean> allActivityList;
	
	private String vesselType;
	
	private String costalUserId;
	
	private String costalCompanyCode;
	
	private String bookingReqId;
	
	private List<SelectivityBean> sectorList;
	
	private List<PreVoyageEstimationBean> sectorList1;
	
	private boolean voyRotCheck;
	
	
	
	
	

	/**
	 * @return the ebAllocation
	 */
	public String getEbAllocation() {
		return ebAllocation;
	}

	/**
	 * @param ebAllocation the ebAllocation to set
	 */
	public void setEbAllocation(String ebAllocation) {
		this.ebAllocation = ebAllocation;
	}

	/**
	 * @return the ebAllocationWeight
	 */
	public String getEbAllocationWeight() {
		return ebAllocationWeight;
	}

	/**
	 * @param ebAllocationWeight the ebAllocationWeight to set
	 */
	public void setEbAllocationWeight(String ebAllocationWeight) {
		this.ebAllocationWeight = ebAllocationWeight;
	}

	/**
	 * @return the wbAllocation
	 */
	public String getWbAllocation() {
		return wbAllocation;
	}

	/**
	 * @param wbAllocation the wbAllocation to set
	 */
	public void setWbAllocation(String wbAllocation) {
		this.wbAllocation = wbAllocation;
	}

	/**
	 * @return the wbAllocationWeight
	 */
	public String getWbAllocationWeight() {
		return wbAllocationWeight;
	}

	/**
	 * @param wbAllocationWeight the wbAllocationWeight to set
	 */
	public void setWbAllocationWeight(String wbAllocationWeight) {
		this.wbAllocationWeight = wbAllocationWeight;
	}

	/**
	 * @return the nbAllocation
	 */
	public String getNbAllocation() {
		return nbAllocation;
	}

	/**
	 * @param nbAllocation the nbAllocation to set
	 */
	public void setNbAllocation(String nbAllocation) {
		this.nbAllocation = nbAllocation;
	}

	/**
	 * @return the nbAllocationWeight
	 */
	public String getNbAllocationWeight() {
		return nbAllocationWeight;
	}

	/**
	 * @param nbAllocationWeight the nbAllocationWeight to set
	 */
	public void setNbAllocationWeight(String nbAllocationWeight) {
		this.nbAllocationWeight = nbAllocationWeight;
	}

	/**
	 * @return the sbAllocation
	 */
	public String getSbAllocation() {
		return sbAllocation;
	}

	/**
	 * @param sbAllocation the sbAllocation to set
	 */
	public void setSbAllocation(String sbAllocation) {
		this.sbAllocation = sbAllocation;
	}

	/**
	 * @return the sbAllocationWeight
	 */
	public String getSbAllocationWeight() {
		return sbAllocationWeight;
	}

	/**
	 * @param sbAllocationWeight the sbAllocationWeight to set
	 */
	public void setSbAllocationWeight(String sbAllocationWeight) {
		this.sbAllocationWeight = sbAllocationWeight;
	}

	public boolean isVoyRotCheck() {
		return voyRotCheck;
	}

	public void setVoyRotCheck(boolean voyRotCheck) {
		this.voyRotCheck = voyRotCheck;
	}

	public List<SelectivityBean> getSectorList() {
		return sectorList;
	}

	public void setSectorList(List<SelectivityBean> sectorList) {
		this.sectorList = sectorList;
	}

	public String getCostalUserId() {
		return costalUserId;
	}

	public void setCostalUserId(String costalUserId) {
		this.costalUserId = costalUserId;
	}

	public String getCostalCompanyCode() {
		return costalCompanyCode;
	}

	public void setCostalCompanyCode(String costalCompanyCode) {
		this.costalCompanyCode = costalCompanyCode;
	}

	public String getVesFromDate() {
		return vesFromDate;
	}

	public void setVesFromDate(String vesFromDate) {
		this.vesFromDate = vesFromDate;
	}

	public String getVesToDate() {
		return vesToDate;
	}

	public void setVesToDate(String vesToDate) {
		this.vesToDate = vesToDate;
	}

	public List<SelectivityBean> getCustomerList() {
		return customerList;
	}

	public void setCustomerList(List<SelectivityBean> customerList) {
		this.customerList = customerList;
	}

	public List<SelectivityBean> getPolList() {
		return polList;
	}

	public void setPolList(List<SelectivityBean> polList) {
		this.polList = polList;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public List<VoyageBean> getPlanVoyageList() {
		return planVoyageList;
	}

	public void setPlanVoyageList(List<VoyageBean> planVoyageList) {
		this.planVoyageList = planVoyageList;
	}

	public List<VoyageBean> getVesselList() {
		return vesselList;
	}

	public void setVesselList(List<VoyageBean> vesselList) {
		this.vesselList = vesselList;
	}

	public List<VoyageBean> getActivityTypes() {
		return activityTypes;
	}

	public void setActivityTypes(List<VoyageBean> activityTypes) {
		this.activityTypes = activityTypes;
	}

	public List<VoyageBean> getServiceList() {
		return serviceList;
	}

	public void setServiceList(List<VoyageBean> serviceList) {
		this.serviceList = serviceList;
	}

	public List<VoyagePortBean> getPortList() {
		return portList;
	}

	public void setPortList(List<VoyagePortBean> portList) {
		this.portList = portList;
	}

	public List<VoyagePortBean> getVoyageDtlList() {
		return voyageDtlList;
	}

	public void setVoyageDtlList(List<VoyagePortBean> voyageDtlList) {
		this.voyageDtlList = voyageDtlList;
	}

	public VoyageBean getPlanVoyageHeader() {
		return planVoyageHeader;
	}

	public void setPlanVoyageHeader(VoyageBean planVoyageHeader) {
		this.planVoyageHeader = planVoyageHeader;
	}

	public List<VoyageBean> getEditPlanVoyageHeaderList() {
		return editPlanVoyageHeaderList;
	}

	public void setEditPlanVoyageHeaderList(List<VoyageBean> editPlanVoyageHeaderList) {
		this.editPlanVoyageHeaderList = editPlanVoyageHeaderList;
	}

	public String getVoyageFlag() {
		return voyageFlag;
	}

	public void setVoyageFlag(String voyageFlag) {
		this.voyageFlag = voyageFlag;
	}

	public List<VoyageBean> getVoyageList() {
		return voyageList;
	}

	public void setVoyageList(List<VoyageBean> voyageList) {
		this.voyageList = voyageList;
	}

	public List<VoyageBean> getTerminalList() {
		return terminalList;
	}

	public void setTerminalList(List<VoyageBean> terminalList) {
		this.terminalList = terminalList;
	}

	public List<VoyageBean> getMloShortNameList() {
		return mloShortNameList;
	}

	public void setMloShortNameList(List<VoyageBean> mloShortNameList) {
		this.mloShortNameList = mloShortNameList;
	}

	public List<PriorityAllocation> getPriorityTab() {
		return priorityTab;
	}

	public void setPriorityTab(List<PriorityAllocation> priorityTab) {
		this.priorityTab = priorityTab;
	}

	public List<SelectivityBean> getJvPartnerList() {
		return jvPartnerList;
	}

	public void setJvPartnerList(List<SelectivityBean> jvPartnerList) {
		this.jvPartnerList = jvPartnerList;
	}

	public List<PriorityAllocation> getVesselTab() {
		return vesselTab;
	}

	public void setVesselTab(List<PriorityAllocation> vesselTab) {
		this.vesselTab = vesselTab;
	}

	public String getAllocationType() {
		return allocationType;
	}

	public void setAllocationType(String allocationType) {
		this.allocationType = allocationType;
	}

	public String getPortAlertMessage() {
		return portAlertMessage;
	}

	public void setPortAlertMessage(String portAlertMessage) {
		this.portAlertMessage = portAlertMessage;
	}

	public List<SelectivityBean> getAllServiceList() {
		return allServiceList;
	}

	public void setAllServiceList(List<SelectivityBean> allServiceList) {
		this.allServiceList = allServiceList;
	}

	public List<SelectivityBean> getAllVesselList() {
		return allVesselList;
	}

	public void setAllVesselList(List<SelectivityBean> allVesselList) {
		this.allVesselList = allVesselList;
	}

	public List<SelectivityBean> getAllActivityList() {
		return allActivityList;
	}

	public void setAllActivityList(List<SelectivityBean> allActivityList) {
		this.allActivityList = allActivityList;
	}

	public String getVesselType() {
		return vesselType;
	}

	public void setVesselType(String vesselType) {
		this.vesselType = vesselType;
	}

	public String getBookingReqId() {
		return bookingReqId;
	}

	public void setBookingReqId(String bookingReqId) {
		this.bookingReqId = bookingReqId;
	}

	private String preVoyage;

	public String getPreVoyage() {
		return preVoyage;
	}

	public void setPreVoyage(String preVoyage) {
		this.preVoyage = preVoyage;
	}

	public List<PreVoyageEstimationBean> getSectorList1() {
		return sectorList1;
	}

	public void setSectorList1(List<PreVoyageEstimationBean> sectorList1) {
		this.sectorList1 = sectorList1;
	}

}
