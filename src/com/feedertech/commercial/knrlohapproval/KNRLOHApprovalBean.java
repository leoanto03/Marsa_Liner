package com.feedertech.commercial.knrlohapproval;

import java.util.List;

import org.apache.commons.lang3.math.NumberUtils;

public class KNRLOHApprovalBean {

	private Long insuranceTypeId = NumberUtils.LONG_ZERO;
	private Long insuranceMasterId;
	private String brokerCode;
	private String insurerCode;
	private String fromDate;
	private String toDate;
	private Double premiumValue;
	private Double total;
	private int count;
	private String vesselName;
	private String vesselCode;
	private String rotation;
	private String allocType;
	private String remarks;
	private String brokerName;
	private String insurerName;
	private String vesselSolddate;
	private String amount;
	private String dueDate;
	private String invoiceNo;
	private String period;
	private String year;
	private String quarter;	
	private String selectedYear;
	private String pInvoiceNo;
    private String awrpDtlId;
    private String awrpId;
    private String status; 
    private String port; 
	boolean select;
	
	private List portList;
	
	private String id;
	private String text;
	private String voyagel;
	private String fromPortl;
	private String ToPortl;
	private String portSeql;
	private String arrivlDtl;
	private String depaDtl;
	private String filename;
	
	private List<KNRLOHApprovalBean> awrApprovalList;
	private List<KNRLOHApprovalBean> awrpDetailList;
	private List<KNRLOHApprovalBean> awrpDetailList1;
	
	public Long getInsuranceTypeId() {
		return insuranceTypeId;
	}
	public void setInsuranceTypeId(Long insuranceTypeId) {
		this.insuranceTypeId = insuranceTypeId;
	}
	public Long getInsuranceMasterId() {
		return insuranceMasterId;
	}
	public void setInsuranceMasterId(Long insuranceMasterId) {
		this.insuranceMasterId = insuranceMasterId;
	}
	public String getBrokerCode() {
		return brokerCode;
	}
	public void setBrokerCode(String brokerCode) {
		this.brokerCode = brokerCode;
	}
	public String getInsurerCode() {
		return insurerCode;
	}
	public void setInsurerCode(String insurerCode) {
		this.insurerCode = insurerCode;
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
	public Double getPremiumValue() {
		return premiumValue;
	}
	public void setPremiumValue(Double premiumValue) {
		this.premiumValue = premiumValue;
	}
	public Double getTotal() {
		return total;
	}
	public void setTotal(Double total) {
		this.total = total;
	}
	public int getCount() {
		return count;
	}
	public void setCount(int count) {
		this.count = count;
	}
	public String getVesselName() {
		return vesselName;
	}
	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}
	public String getVesselCode() {
		return vesselCode;
	}
	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}
	public String getRotation() {
		return rotation;
	}
	public void setRotation(String rotation) {
		this.rotation = rotation;
	}
	public String getAllocType() {
		return allocType;
	}
	public void setAllocType(String allocType) {
		this.allocType = allocType;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getBrokerName() {
		return brokerName;
	}
	public void setBrokerName(String brokerName) {
		this.brokerName = brokerName;
	}
	public String getInsurerName() {
		return insurerName;
	}
	public void setInsurerName(String insurerName) {
		this.insurerName = insurerName;
	}
	public String getVesselSolddate() {
		return vesselSolddate;
	}
	public void setVesselSolddate(String vesselSolddate) {
		this.vesselSolddate = vesselSolddate;
	}
	public String getAmount() {
		return amount;
	}
	public void setAmount(String amount) {
		this.amount = amount;
	}
	public List<KNRLOHApprovalBean> getAwrpDetailList() {
		return awrpDetailList;
	}
	public void setAwrpDetailList(List<KNRLOHApprovalBean> awrpDetailList) {
		this.awrpDetailList = awrpDetailList;
	}
	public boolean isSelect() {
		return select;
	}
	public void setSelect(boolean select) {
		this.select = select;
	}
	public String getDueDate() {
		return dueDate;
	}
	public void setDueDate(String dueDate) {
		this.dueDate = dueDate;
	}
	public String getInvoiceNo() {
		return invoiceNo;
	}
	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}
	public String getPeriod() {
		return period;
	}
	public void setPeriod(String period) {
		this.period = period;
	}
	public String getYear() {
		return year;
	}
	public void setYear(String year) {
		this.year = year;
	}
	public String getQuarter() {
		return quarter;
	}
	public void setQuarter(String quarter) {
		this.quarter = quarter;
	}
	public String getSelectedYear() {
		return selectedYear;
	}
	public void setSelectedYear(String selectedYear) {
		this.selectedYear = selectedYear;
	}
	public String getpInvoiceNo() {
		return pInvoiceNo;
	}
	public void setpInvoiceNo(String pInvoiceNo) {
		this.pInvoiceNo = pInvoiceNo;
	}
	public String getAwrpDtlId() {
		return awrpDtlId;
	}
	public void setAwrpDtlId(String awrpDtlId) {
		this.awrpDtlId = awrpDtlId;
	}
	public String getAwrpId() {
		return awrpId;
	}
	public void setAwrpId(String awrpId) {
		this.awrpId = awrpId;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public List<KNRLOHApprovalBean> getAwrApprovalList() {
		return awrApprovalList;
	}
	public void setAwrApprovalList(List<KNRLOHApprovalBean> awrApprovalList) {
		this.awrApprovalList = awrApprovalList;
	}
	public List<KNRLOHApprovalBean> getAwrpDetailList1() {
		return awrpDetailList1;
	}
	public void setAwrpDetailList1(List<KNRLOHApprovalBean> awrpDetailList1) {
		this.awrpDetailList1 = awrpDetailList1;
	}
	public String getPort() {
		return port;
	}
	public void setPort(String port) {
		this.port = port;
	}
	public List getPortList() {
		return portList;
	}
	public void setPortList(List portList) {
		this.portList = portList;
	}
	public String getId() {
		return id;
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
	public String getVoyagel() {
		return voyagel;
	}
	public void setVoyagel(String voyagel) {
		this.voyagel = voyagel;
	}
	public String getFromPortl() {
		return fromPortl;
	}
	public void setFromPortl(String fromPortl) {
		this.fromPortl = fromPortl;
	}
	public String getToPortl() {
		return ToPortl;
	}
	public void setToPortl(String toPortl) {
		ToPortl = toPortl;
	}
	public String getPortSeql() {
		return portSeql;
	}
	public void setPortSeql(String portSeql) {
		this.portSeql = portSeql;
	}
	public String getArrivlDtl() {
		return arrivlDtl;
	}
	public void setArrivlDtl(String arrivlDtl) {
		this.arrivlDtl = arrivlDtl;
	}
	public String getDepaDtl() {
		return depaDtl;
	}
	public void setDepaDtl(String depaDtl) {
		this.depaDtl = depaDtl;
	}
	public String getFilename() {
		return filename;
	}
	public void setFilename(String filename) {
		this.filename = filename;
	}
	
	
}
