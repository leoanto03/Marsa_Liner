package com.feedertech.master.sector;

import java.math.BigDecimal;
import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "vessel_service_master", formCode = "F0047")

public class VesselSectorBean {

	private BigDecimal vesselCapacity;
	private String sector;
	private String vesselCode;
	private String vesselName;
	private String serviceId;
	private BigDecimal totalReferCapacity;
	private BigDecimal totalImcoCapacity;
	private BigDecimal oogCapacity;
	private BigDecimal totalCapacity;
	private String priFromDate;
	private String priToDate;
	private String vesFromDate;
	private String vesToDate;
	private String totalWeight;
	private String id;
	private String text;
	private boolean isEdit; // Button Change While Adding and Updating
	private List<VesselSectorAllocationBean> vesselTab;
	private List<VesselSectorPriorityBean> priorityTab;
	private String mloCode;
	private String timestamp;
	private double ebAllocation;
	private double wbAllocation;
	private double nbAllocation;
	private double sbAllocation;
	private double ebAllocationWeight;
	private double wbAllocationWeight;
	private double nbAllocationWeight;
	private double sbAllocationWeight;
	
	
	
	
	
	
	/**
	 * @return the ebAllocationWeight
	 */
	public double getEbAllocationWeight() {
		return ebAllocationWeight;
	}

	/**
	 * @param ebAllocationWeight the ebAllocationWeight to set
	 */
	public void setEbAllocationWeight(double ebAllocationWeight) {
		this.ebAllocationWeight = ebAllocationWeight;
	}

	/**
	 * @return the wbAllocationWeight
	 */
	public double getWbAllocationWeight() {
		return wbAllocationWeight;
	}

	/**
	 * @param wbAllocationWeight the wbAllocationWeight to set
	 */
	public void setWbAllocationWeight(double wbAllocationWeight) {
		this.wbAllocationWeight = wbAllocationWeight;
	}

	/**
	 * @return the nbAllocationWeight
	 */
	public double getNbAllocationWeight() {
		return nbAllocationWeight;
	}

	/**
	 * @param nbAllocationWeight the nbAllocationWeight to set
	 */
	public void setNbAllocationWeight(double nbAllocationWeight) {
		this.nbAllocationWeight = nbAllocationWeight;
	}

	/**
	 * @return the sbAllocationWeight
	 */
	public double getSbAllocationWeight() {
		return sbAllocationWeight;
	}

	/**
	 * @param sbAllocationWeight the sbAllocationWeight to set
	 */
	public void setSbAllocationWeight(double sbAllocationWeight) {
		this.sbAllocationWeight = sbAllocationWeight;
	}

	public String getId() {
		return id;
	}

	public List<VesselSectorAllocationBean> getVesselTab() {
		return vesselTab;
	}

	public void setVesselTab(List<VesselSectorAllocationBean> vesselTab) {
		this.vesselTab = vesselTab;
	}

	public List<VesselSectorPriorityBean> getPriorityTab() {
		return priorityTab;
	}

	public void setPriorityTab(List<VesselSectorPriorityBean> priorityTab) {
		this.priorityTab = priorityTab;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}

	public String getPriFromDate() {
		return priFromDate;
	}

	public void setPriFromDate(String priFromDate) {
		this.priFromDate = priFromDate;
	}

	public String getPriToDate() {
		return priToDate;
	}

	public void setPriToDate(String priToDate) {
		this.priToDate = priToDate;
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

	private boolean success;

	@AuditLoggable(fieldName = "imco_capacity", displayName = "Total IMCO Capacity")
	public BigDecimal getTotalImcoCapacity() {
		return totalImcoCapacity;
	}

	public void setTotalImcoCapacity(BigDecimal totalImcoCapacity) {
		this.totalImcoCapacity = totalImcoCapacity;
	}

	@AuditLoggable(fieldName = "oog_capacity", displayName = "OOG Capacity")
	public BigDecimal getOogCapacity() {
		return oogCapacity;
	}

	public void setOogCapacity(BigDecimal oogCapacity) {
		this.oogCapacity = oogCapacity;
	}

	public BigDecimal getTotalCapacity() {
		return totalCapacity;
	}

	public void setTotalCapacity(BigDecimal totalCapacity) {
		this.totalCapacity = totalCapacity;
	}

	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	@AuditLoggable(fieldName = "sector_code", displayName = "Service")
	public String getSector() {
		return sector;
	}

	public void setSector(String sector) {
		this.sector = sector;
	}

	@AuditLoggable(fieldName = "vessel_code", displayName = "Vessel")
	public String getVesselCode() {
		return vesselCode;
	}

	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}

	public boolean isSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

	@AuditLoggable(fieldName = "refer_capacity", displayName = "Total Refer Capacity")
	public BigDecimal getTotalReferCapacity() {
		return totalReferCapacity;
	}

	public void setTotalReferCapacity(BigDecimal totalReferCapacity) {
		this.totalReferCapacity = totalReferCapacity;
	}

	public BigDecimal getVesselCapacity() {
		return vesselCapacity;
	}

	public void setVesselCapacity(BigDecimal vesselCapacity) {
		this.vesselCapacity = vesselCapacity;
	}

	@AuditLoggable(fieldName = "total_weight", displayName = "Weight")
	public String getTotalWeight() {
		return totalWeight;
	}

	public void setTotalWeight(String totalWeight) {
		this.totalWeight = totalWeight;
	}

	public String getServiceId() {
		return serviceId;
	}

	public void setServiceId(String serviceId) {
		this.serviceId = serviceId;
	}

	public boolean getIsEdit() {
		return isEdit;
	}

	public void setIsEdit(boolean isEdit) {
		this.isEdit = isEdit;
	}

	public String getMloCode() {
		return mloCode;
	}

	public void setMloCode(String mloCode) {
		this.mloCode = mloCode;
	}

	public String getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(String timestamp) {
		this.timestamp = timestamp;
	}

	public double getEbAllocation() {
		return ebAllocation;
	}

	public void setEbAllocation(double ebAllocation) {
		this.ebAllocation = ebAllocation;
	}

	public double getWbAllocation() {
		return wbAllocation;
	}

	public void setWbAllocation(double wbAllocation) {
		this.wbAllocation = wbAllocation;
	}

	public double getNbAllocation() {
		return nbAllocation;
	}

	public void setNbAllocation(double nbAllocation) {
		this.nbAllocation = nbAllocation;
	}

	public double getSbAllocation() {
		return sbAllocation;
	}

	public void setSbAllocation(double sbAllocation) {
		this.sbAllocation = sbAllocation;
	}

}
