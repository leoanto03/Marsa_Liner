package com.feedertech.commercial.bunkerRequest;

import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;
@AuditLoggableType(tableName = "bunker_request", formCode = "F0128")
public class BunkerRequestBean {
	

	private boolean saveSuccess;
	
	public boolean isSaveSuccess() {
		return saveSuccess;
	}

	public void setSaveSuccess(boolean saveSuccess) {
		this.saveSuccess = saveSuccess;
	}

	private String number;
	private String fromDate;
	private String toDate;
	private String requestNo;
	private String requestDate;
	private String requestDateforSorting;

	private String requiredDate;
	private String placeofSupply;
	private String vesselPosition;
	private String bunkerQuo;
	private String vesselId;
	private String vessel;

	private String vesselType;
	private String portofSupply;
	private String requisitionDate;

	private String currentVesselPosition;
	private String remarks;
	private String requiredDateTo;
	private String portofSupply1;
	private int noofSailingDaysPriorSupply;
	private String vesselCode;
	private String voyage;
	private String bunkerApp;
	private String id;
	private String text;

	private String aproveMail;
	private String approveMailDate;
	
	private String company;
	private String year;
	private String month;
	
	private	String supplier;
	private	Double vendor_credit_period;
	private	String invno;
	private	String supplydt;
	private String voyage_id;
	private String supplied_port;
	private String duedt;
	private Double fo_oil;
	private Double fo_rate;
	private	Double fo_total;
	private	Double go_oil;
	private	Double go_rate;
	private	Double go_total;
	private	String purchase_inv_no;
	private	String paid_stat;
	private	String pono;
	private	String bcno;
	private	String request_no;
	private	String location_code;
	private Double syear;
	private	Double smonth;
	
	
	//bunker ROB entrybean
 	private String voyageCode;
	private Double lsfo;
	private Double lsgo;
	private Double vsfo;
	private Double vsgo;
	private String lastPort;
	private String date;
	
	private String ToEmail;
	
	

	 

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public Double getVsfo() {
		return vsfo;
	}

	public void setVsfo(Double vsfo) {
		this.vsfo = vsfo;
	}

	public Double getVsgo() {
		return vsgo;
	}

	public void setVsgo(Double vsgo) {
		this.vsgo = vsgo;
	}

	public String getVoyageCode() {
		return voyageCode;
	}

	public void setVoyageCode(String voyageCode) {
		this.voyageCode = voyageCode;
	}

	 

	public Double getLsfo() {
		return lsfo;
	}

	public void setLsfo(Double lsfo) {
		this.lsfo = lsfo;
	}

	public Double getLsgo() {
		return lsgo;
	}

	public void setLsgo(Double lsgo) {
		this.lsgo = lsgo;
	}

	public String getLastPort() {
		return lastPort;
	}

	public void setLastPort(String lastPort) {
		this.lastPort = lastPort;
	}

	private List<BunkerRequestDetailBean> breqtables;
	
	

	public String getRequestDateforSorting() {
		return requestDateforSorting;
	}

	public void setRequestDateforSorting(String requestDateforSorting) {
		this.requestDateforSorting = requestDateforSorting;
	}

	public String getCompany() {
		return company;
	}

	public void setCompany(String company) {
		this.company = company;
	}

	public String getYear() {
		return year;
	}

	public void setYear(String year) {
		this.year = year;
	}

	public String getMonth() {
		return month;
	}

	public void setMonth(String month) {
		this.month = month;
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
	public String getBunkerApp() {
		return bunkerApp;
	}

	public void setBunkerApp(String bunkerApp) {
		this.bunkerApp = bunkerApp;
	}
	public String getRequisitionDate() {
		return requisitionDate;
	}

	public void setRequisitionDate(String requisitionDate) {
		this.requisitionDate = requisitionDate;
	}
	@AuditLoggable(fieldName = "vessel_id", displayName = "Vessel Code")
	public String getVesselCode() {
		return vesselCode;
	}

	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}
	@AuditLoggable(fieldName = "no_of_sail_days", displayName = "No of sailing days Prior Supply")
	public int getNoofSailingDaysPriorSupply() {
		return noofSailingDaysPriorSupply;
	}

	public void setNoofSailingDaysPriorSupply(int noofSailingDaysPriorSupply) {
		this.noofSailingDaysPriorSupply = noofSailingDaysPriorSupply;
	}
	@AuditLoggable(fieldName = "ct_vessel_position", displayName = "Current Vessel Position")
	public String getCurrentVesselPosition() {
		return currentVesselPosition;
	}

	public void setCurrentVesselPosition(String currentVesselPosition) {
		this.currentVesselPosition = currentVesselPosition;
	}
	@AuditLoggable(fieldName = "remarks", displayName = "Remarks")
	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	@AuditLoggable(fieldName = "requiredatetwo", displayName = "Required To")
	public String getRequiredDateTo() {
		return requiredDateTo;
	}

	public void setRequiredDateTo(String requiredDateTo) {
		this.requiredDateTo = requiredDateTo;
	}
	@AuditLoggable(fieldName = "place_of_supply", displayName = "Port Of Supply1")
	public String getPortofSupply1() {
		return portofSupply1;
	}

	public void setPortofSupply1(String portofSupply1) {
		this.portofSupply1 = portofSupply1;
	}
	@AuditLoggable(fieldName = "place_of_supplytwo", displayName = "Port of Supply")
	public String getPortofSupply() {
		return portofSupply;
	}

	public void setPortofSupply(String portofSupply) {
		this.portofSupply = portofSupply;
	}

	public String getVesselType() {
		return vesselType;
	}

	public void setVesselType(String vesselType) {
		this.vesselType = vesselType;
	}
	public String getVesselId() {
		return vesselId;
	}

	public void setVesselId(String vesselId) {
		this.vesselId = vesselId;
	}

	public String getVessel() {
		return vessel;
	}

	public void setVessel(String vessel) {
		this.vessel = vessel;
	}

	public String getBunkerQuo() {
		return bunkerQuo;
	}

	public void setBunkerQuo(String bunkerQuo) {
		this.bunkerQuo = bunkerQuo;
	}
	@AuditLoggable(fieldName = "request_id", displayName = "Request No")
	public String getRequestNo() {
		return requestNo;
	}

	public void setRequestNo(String requestNo) {
		this.requestNo = requestNo;
	}
	@AuditLoggable(fieldName = "request_date", displayName = "Request Date")
	public String getRequestDate() {
		return requestDate;
	}

	public void setRequestDate(String requestDate) {
		this.requestDate = requestDate;
	}
	@AuditLoggable(fieldName = "voyage_id", displayName = "Voyage")
	public String getVoyage() {
		return voyage;
	}

	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}
	@AuditLoggable(fieldName = "reqd_dt", displayName = "Required Date")
	public String getRequiredDate() {
		return requiredDate;
	}

	public void setRequiredDate(String requiredDate) {
		this.requiredDate = requiredDate;
	}
	public String getPlaceofSupply() {
		return placeofSupply;
	}

	public void setPlaceofSupply(String placeofSupply) {
		this.placeofSupply = placeofSupply;
	}
	public String getVesselPosition() {
		return vesselPosition;
	}

	public void setVesselPosition(String vesselPosition) {
		this.vesselPosition = vesselPosition;
	}

	public List<BunkerRequestDetailBean> getBreqtables() {
		return breqtables;
	}

	public void setBreqtables(List<BunkerRequestDetailBean> breqtables) {
		this.breqtables = breqtables;
	}

	public String getNumber() {
		return number;
	}

	public void setNumber(String number) {
		this.number = number;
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

	public String getAproveMail() {
		return aproveMail;
	}
	public void setAproveMail(String aproveMail) {
		this.aproveMail = aproveMail;
	}
	public String getApproveMailDate() {
		return approveMailDate;
	}

	public void setApproveMailDate(String approveMailDate) {
		this.approveMailDate = approveMailDate;
	}

	public String getSupplier() {
		return supplier;
	}

	public void setSupplier(String supplier) {
		this.supplier = supplier;
	}

	
	public String getInvno() {
		return invno;
	}

	public void setInvno(String invno) {
		this.invno = invno;
	}

	public String getSupplydt() {
		return supplydt;
	}

	public void setSupplydt(String supplydt) {
		this.supplydt = supplydt;
	}

	public String getVoyage_id() {
		return voyage_id;
	}

	public void setVoyage_id(String voyage_id) {
		this.voyage_id = voyage_id;
	}

	public String getSupplied_port() {
		return supplied_port;
	}

	public void setSupplied_port(String supplied_port) {
		this.supplied_port = supplied_port;
	}

	public String getDuedt() {
		return duedt;
	}

	public void setDuedt(String duedt) {
		this.duedt = duedt;
	}

	public Double getFo_oil() {
		return fo_oil;
	}

	public void setFo_oil(Double fo_oil) {
		this.fo_oil = fo_oil;
	}

	public Double getFo_rate() {
		return fo_rate;
	}

	public void setFo_rate(Double fo_rate) {
		this.fo_rate = fo_rate;
	}

	public Double getFo_total() {
		return fo_total;
	}

	public void setFo_total(Double fo_total) {
		this.fo_total = fo_total;
	}

	public Double getGo_oil() {
		return go_oil;
	}

	public void setGo_oil(Double go_oil) {
		this.go_oil = go_oil;
	}

	public Double getGo_rate() {
		return go_rate;
	}

	public void setGo_rate(Double go_rate) {
		this.go_rate = go_rate;
	}

	public Double getGo_total() {
		return go_total;
	}

	public void setGo_total(Double go_total) {
		this.go_total = go_total;
	}

	public String getPurchase_inv_no() {
		return purchase_inv_no;
	}

	public void setPurchase_inv_no(String purchase_inv_no) {
		this.purchase_inv_no = purchase_inv_no;
	}

	public String getPaid_stat() {
		return paid_stat;
	}

	public void setPaid_stat(String paid_stat) {
		this.paid_stat = paid_stat;
	}

	public String getPono() {
		return pono;
	}

	public void setPono(String pono) {
		this.pono = pono;
	}

	public String getBcno() {
		return bcno;
	}

	public void setBcno(String bcno) {
		this.bcno = bcno;
	}

	public String getRequest_no() {
		return request_no;
	}

	public void setRequest_no(String request_no) {
		this.request_no = request_no;
	}

	public String getLocation_code() {
		return location_code;
	}

	public void setLocation_code(String location_code) {
		this.location_code = location_code;
	}

	public Double getSyear() {
		return syear;
	}

	public void setSyear(Double syear) {
		this.syear = syear;
	}

	public Double getSmonth() {
		return smonth;
	}

	public void setSmonth(Double smonth) {
		this.smonth = smonth;
	}

	public Double getVendor_credit_period() {
		return vendor_credit_period;
	}

	public void setVendor_credit_period(Double vendor_credit_period) {
		this.vendor_credit_period = vendor_credit_period;
	}

	public String getToEmail() {
		return ToEmail;
	}

	public void setToEmail(String toEmail) {
		ToEmail = toEmail;
	}
}
