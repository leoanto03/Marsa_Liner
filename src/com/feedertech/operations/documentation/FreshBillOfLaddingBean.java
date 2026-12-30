package com.feedertech.operations.documentation;

import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;



@AuditLoggableType(tableName = "Fresh Bill Of Ladding", formCode = "F0073")
public class FreshBillOfLaddingBean {

	
	private String billNo;
	private String mloName1;
	private String agent;
	private String vesselName;
	private String polName;
	private String carriage;

	private String marksandnumbers;
	private String grossweight;
	private String frightdetail;
	private String payer;
	private String consignee;
	private String voyage2;
	private String podName;
	private String fright;
	private String noofpackers;
	private String mesurement;
	private String payerref;
	private String notify;
	private String service;
	public String getDescofgoods() {
		return descofgoods;
	}

	private String place;
	private String recept;
	private String temp;
	private String descofgoods;
	private String billDate;
	private String mloName;
	private String voyage;
	private String mloCode;
	private String mlo;
	private String vesselId;
	private String polId;
	private String podId;
	private String voyageId;
	private String shipper;
	private String shipperName;
	private String voyageNo;
	private String serviceId;
	private String serviceName;
	private String vessel;
	private String pol;

	private String pod;
	private String voyage1;

	private String id;
	private String text;
	private String shipperAddress;
	private List<FreshBlContainerBean> containerDetails;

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
	@AuditLoggable(fieldName = "mlo", displayName = "Mlo Name")
	public String getMloName1() {
		return mloName1;
	}

	public void setMloName1(String mloName1) {
		this.mloName1 = mloName1;
	}

	@AuditLoggable(fieldName = "PORT_CODE", displayName = "Vessel")
	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}
	@AuditLoggable(fieldName = "PORT_CODE", displayName = "Pol Code")
	public String getPolName() {
		return polName;
	}

	public void setPolName(String polName) {
		this.polName = polName;
	}

	public String getVoyage2() {
		return voyage2;
	}

	public void setVoyage2(String voyage2) {
		this.voyage2 = voyage2;
	}

	public String getPodName() {
		return podName;
	}

	public void setPodName(String podName) {
		this.podName = podName;
	}

	public String getServiceId() {
		return serviceId;
	}

	public void setServiceId(String serviceId) {
		this.serviceId = serviceId;
	}

	public String getServiceName() {
		return serviceName;
	}

	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}
	@AuditLoggable(fieldName = "shipper", displayName = "Shipper")
	public String getShipper() {
		return shipper;
	}

	public void setShipper(String shipper) {
		this.shipper = shipper;
	}

	public String getShipperName() {
		return shipperName;
	}

	public void setShipperName(String shipperName) {
		this.shipperName = shipperName;
	}

	public String getVoyageId() {
		return voyageId;
	}

	public void setVoyageId(String voyageId) {
		this.voyageId = voyageId;
	}

	public String getPodId() {
		return podId;
	}

	public void setPodId(String podId) {
		this.podId = podId;
	}

	public String getAgent() {
		return agent;
	}

	public String getVesselId() {
		return vesselId;
	}

	public void setVesselId(String vesselId) {
		this.vesselId = vesselId;
	}

	public String getPolId() {
		return polId;
	}

	public void setPolId(String polId) {
		this.polId = polId;
	}
	@AuditLoggable(fieldName = "PORT_CODE", displayName = "Agent")
	public void setAgent(String agent) {
		this.agent = agent;
	}
	@AuditLoggable(fieldName = "PORT_CODE", displayName = "Vessel")
	public String getVessel() {
		return vessel;
	}

	public void setVessel(String vessel) {
		this.vessel = vessel;
	}
	@AuditLoggable(fieldName = "PORT_CODE", displayName = "Pol ")
	public String getPol() {
		return pol;
	}

	public void setPol(String pol) {
		this.pol = pol;
	}
	@AuditLoggable(fieldName = "PORT_CODE", displayName = "Carriage")
	public String getCarriage() {
		return carriage;
	}

	public void setCarriage(String carriage) {
		this.carriage = carriage;
	}
	@AuditLoggable(fieldName = "PORT_CODE", displayName = "Marks and Numbers")
	public String getMarksandnumbers() {
		return marksandnumbers;
	}

	public void setMarksandnumbers(String marksandnumbers) {
		this.marksandnumbers = marksandnumbers;
	}
	@AuditLoggable(fieldName = "gross_weight", displayName = "Gross Weight")
	public String getGrossweight() {
		return grossweight;
	}

	public void setGrossweight(String grossweight) {
		this.grossweight = grossweight;
	}
	@AuditLoggable(fieldName = "PORT_CODE", displayName = "Fright Detail")
	public String getFrightdetail() {
		return frightdetail;
	}

	public void setFrightdetail(String frightdetail) {
		this.frightdetail = frightdetail;
	}
	@AuditLoggable(fieldName = "PORT_CODE", displayName = "Payer")
	public String getPayer() {
		return payer;
	}

	public void setPayer(String payer) {
		this.payer = payer;
	}
	@AuditLoggable(fieldName = "consignee", displayName = "Consignee")
	public String getConsignee() {
		return consignee;
	}

	public void setConsignee(String consignee) {
		this.consignee = consignee;
	}
	@AuditLoggable(fieldName = "pod", displayName = "Pod")
	public String getPod() {
		return pod;
	}

	public void setPod(String pod) {
		this.pod = pod;
	}
	@AuditLoggable(fieldName = "bl_tmpvoyage", displayName = "Voyage")
	public String getVoyage1() {
		return voyage1;
	}

	public void setVoyage1(String voyage1) {
		this.voyage1 = voyage1;
	}
	@AuditLoggable(fieldName = "fr_paid_at", displayName = "Fright")
	public String getFright() {
		return fright;
	}

	public void setFright(String fright) {
		this.fright = fright;
	}
	@AuditLoggable(fieldName = "no_of_pkgs", displayName = "No of Packers")
	public String getNoofpackers() {
		return noofpackers;
	}

	public void setNoofpackers(String noofpackers) {
		this.noofpackers = noofpackers;
	}
	@AuditLoggable(fieldName = "measurement", displayName = "Measurement")
	public String getMesurement() {
		return mesurement;
	}

	public void setMesurement(String mesurement) {
		this.mesurement = mesurement;
	}

	public String getPayerref() {
		return payerref;
	}

	public void setPayerref(String payerref) {
		this.payerref = payerref;
	}
	@AuditLoggable(fieldName = "notify_party", displayName = "Notify")
	public String getNotify() {
		return notify;
	}

	public void setNotify(String notify) {
		this.notify = notify;
	}
	@AuditLoggable(fieldName = "service_bl_no", displayName = "Service")
	public String getService() {
		return service;
	}

	public void setService(String service) {
		this.service = service;
	}

	public String getPlace() {
		return place;
	}

	public void setPlace(String place) {
		this.place = place;
	}

	public String getRecept() {
		return recept;
	}

	public void setRecept(String recept) {
		this.recept = recept;
	}
	@AuditLoggable(fieldName = "description_of_goods", displayName = "Description of goods")
	public String getDescofgoods(String descofgoods) {
		return descofgoods;
	}

	public void setDescofgoods(String descofgoods) {
	}
	@AuditLoggable(fieldName = "BLNO", displayName = "Bill No")
	public String getBillNo() {
		return billNo;
	}
	@AuditLoggable(fieldName = "voyage", displayName = "Voyage")
	public String getVoyage() {
		return voyage;
	}

	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}

	public void setBillNo(String billNo) {
		this.billNo = billNo;
	}
	@AuditLoggable(fieldName = "bl_date", displayName = "Bill Date")
	public String getBillDate() {
		return billDate;
	}

	public void setBillDate(String billDate) {
		this.billDate = billDate;
	}

	public String getMloName() {
		return mloName;
	}

	public void setMloName(String mloName) {
		this.mloName = mloName;
	}
	@AuditLoggable(fieldName = "mlo", displayName = "Mlo Code")
	public String getMloCode() {
		return mloCode;
	}

	public void setMloCode(String mloCode) {
		this.mloCode = mloCode;
	}

	public String getMlo() {
		return mlo;
	}

	public void setMlo(String mlo) {
		this.mlo = mlo;
	}

	public void setTemp(String temp) {
		this.temp = temp;
	}

	public String getTemp() {
		return temp;
	}
	@AuditLoggable(fieldName = "voyage", displayName = "Voyage No")
	public String getVoyageNo() {
		return voyageNo;
	}

	public void setVoyageNo(String voyageNo) {
		this.voyageNo = voyageNo;
	}
	@AuditLoggable(fieldName = "Shipper Address", displayName = "Shipper Address")

	public String getShipperAddress() {
		return shipperAddress;
	}

	public void setShipperAddress(String shipperAddress) {
		this.shipperAddress = shipperAddress;
	}

	public List<FreshBlContainerBean> getContainerDetails() {
		return containerDetails;
	}

	public void setContainerDetails(List<FreshBlContainerBean> containerDetails) {
		this.containerDetails = containerDetails;
	}



}
