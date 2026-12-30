package com.feedertech.operations.documentation;

import java.util.List;

public class BillOfLaddingBean {

	private String billNo;
	private String billDate;
	private String mloName;
	private String valueReceipt;
	private String loading;
	private String mloCode;
	private String placeOfdelivery;
	private String mlo;
	private String tempControl;
	private boolean isEdit;
	private boolean chkvoyage;
	private String customer_code;

	// for view
	private String blNo;
	public boolean isChkvoyage() {
		return chkvoyage;
	}

	public void setChkvoyage(boolean chkvoyage) {
		this.chkvoyage = chkvoyage;
	}

	private String consignee;
	private String voyage;
	private String voyageNo ;
	private String pod;
	private String fright;
	private String blDate;
	private String shipper;
	private String shipperCode;
	private String notify;
	private String service;
	private String place;
	private String nobillofladding;
	private String marksandnumbers;
	private String noofpackers;
	private String descofgoods;
	private String grossweight;
	private String mesurement;
	private String sailDate;
	private String vessel;
	private String pol;
	private String carriage;
	private String agent;
	private String recept;
	private String shipper1;
	private String fpod;
	private String id;
	private String text;
	private String consigneeMloAddr;
	private String consigneeMloAddr1;
	private String consigneeMloCountry;
	private String consigneeMloArea;
	private String consigneeMloTelex;
	private String consigneeMloAddrsDtl;
	private String vesselId;
	private String company;
	private String shipment;
	private String creditDays;
	
	private String shipperAdd1;
	private String shipperAdd2;
	private String shipperTeleNo;
	private String invoiceno;
	

	private String customerCode;
	private List<BillOfLaddingBean> billList;
	
	
	
	public String getCustomerCode() {
		return customerCode;
	}

	public void setCustomerCode(String customerCode) {
		this.customerCode = customerCode;
	}

	public List<BillOfLaddingBean> getBillList() {
		return billList;
	}

	public void setBillList(List<BillOfLaddingBean> billList) {
		this.billList = billList;
	}

	public String getInvoiceno() {
		return invoiceno;
	}

	public void setInvoiceno(String invoiceno) {
		this.invoiceno = invoiceno;
	}

	public String getBillNo() {
		return billNo;
	}

	public void setBillNo(String billNo) {
		this.billNo = billNo;
	}

	public String getMloCode() {
		return mloCode;
	}

	public void setMloCode(String mloCode) {
		this.mloCode = mloCode;
	}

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

	public void setMlo(String mlo) {
		this.mlo = mlo;
	}

	public String getMlo() {
		return mlo;
	}

	public void setLoading(String loading) {
		this.loading = loading;
	}

	public String getLoading() {
		return loading;
	}

	public String getShipper1() {
		return shipper1;
	}

	public void setShipper1(String shipper1) {
		this.shipper1 = shipper1;
	}

	public String getMarksandnumbers() {
		return marksandnumbers;
	}

	public void setMarksandnumbers(String marksandnumbers) {
		this.marksandnumbers = marksandnumbers;
	}

	public String getNoofpackers() {
		return noofpackers;
	}

	public void setNoofpackers(String noofpackers) {
		this.noofpackers = noofpackers;
	}

	public String getDescofgoods() {
		return descofgoods;
	}

	public void setDescofgoods(String descofgoods) {
		this.descofgoods = descofgoods;
	}

	public String getGrossweight() {
		return grossweight;
	}

	public void setGrossweight(String grossweight) {
		this.grossweight = grossweight;
	}

	public String getMesurement() {
		return mesurement;
	}

	public void setMesurement(String mesurement) {
		this.mesurement = mesurement;
	}

	public String getRecept() {
		return recept;
	}

	public void setRecept(String recept) {
		this.recept = recept;
	}

	public String getAgent() {
		return agent;
	}

	public void setAgent(String agent) {
		this.agent = agent;
	}

	public String getBlNo() {
		return blNo;
	}

	public void setBlNo(String blNo) {
		this.blNo = blNo;
	}

	public String getConsignee() {
		return consignee;
	}

	public void setConsignee(String consignee) {
		this.consignee = consignee;
	}

	public String getVoyage() {
		return voyage;
	}

	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}

	public String getPod() {
		return pod;
	}

	public void setPod(String pod) {
		this.pod = pod;
	}

	public String getFright() {
		return fright;
	}

	public void setFright(String fright) {
		this.fright = fright;
	}

	public String getBlDate() {
		return blDate;
	}

	public void setBlDate(String blDate) {
		this.blDate = blDate;
	}

	public String getShipper() {
		return shipper;
	}

	public void setShipper(String shipper) {
		this.shipper = shipper;
	}

	public String getNotify() {
		return notify;
	}

	public void setNotify(String notify) {
		this.notify = notify;
	}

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

	public String getNobillofladding() {
		return nobillofladding;
	}

	public void setNobillofladding(String nobillofladding) {
		this.nobillofladding = nobillofladding;
	}

	public String getSailDate() {
		return sailDate;
	}

	public void setSailDate(String sailDate) {
		this.sailDate = sailDate;
	}

	public String getVessel() {
		return vessel;
	}

	public void setVessel(String vessel) {
		this.vessel = vessel;
	}

	public String getPol() {
		return pol;
	}

	public void setPol(String pol) {
		this.pol = pol;
	}

	public String getCarriage() {
		return carriage;
	}

	public void setCarriage(String carriage) {
		this.carriage = carriage;
	}

	public String getPlaceOfdelivery() {
		return placeOfdelivery;
	}

	public void setPlaceOfdelivery(String placeOfdelivery) {
		this.placeOfdelivery = placeOfdelivery;
	}

	public String getTempControl() {
		return tempControl;
	}

	public void setTempControl(String tempControl) {
		this.tempControl = tempControl;
	}

	public boolean getisEdit() {
		return isEdit;
	}

	public void setisEdit(boolean isEdit) {
		this.isEdit = isEdit;
	}

	public void setSuccess(boolean b) {
		// TODO Auto-generated method stub

	}

	public String getValueReceipt() {
		return valueReceipt;
	}

	public void setValueReceipt(String valueReceipt) {
		this.valueReceipt = valueReceipt;
	}

	public String getFpod() {
		return fpod;
	}

	public void setFpod(String fpod) {
		this.fpod = fpod;
	}

	public String getShipperCode() {
		return shipperCode;
	}

	public void setShipperCode(String shipperCode) {
		this.shipperCode = shipperCode;
	}

	public String getVoyageNo() {
		return voyageNo;
	}

	public void setVoyageNo(String voyageNo) {
		this.voyageNo = voyageNo;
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

	public boolean isEdit() {
		return isEdit;
	}

	public void setEdit(boolean isEdit) {
		this.isEdit = isEdit;
	}

	public String getConsigneeMloAddr() {
		return consigneeMloAddr;
	}

	public void setConsigneeMloAddr(String consigneeMloAddr) {
		this.consigneeMloAddr = consigneeMloAddr;
	}

	public String getConsigneeMloAddr1() {
		return consigneeMloAddr1;
	}

	public void setConsigneeMloAddr1(String consigneeMloAddr1) {
		this.consigneeMloAddr1 = consigneeMloAddr1;
	}

	public String getConsigneeMloCountry() {
		return consigneeMloCountry;
	}

	public void setConsigneeMloCountry(String consigneeMloCountry) {
		this.consigneeMloCountry = consigneeMloCountry;
	}

	
	public String getConsigneeMloArea() {
		return consigneeMloArea;
	}

	public void setConsigneeMloArea(String consigneeMloArea) {
		this.consigneeMloArea = consigneeMloArea;
	}

	public String getConsigneeMloTelex() {
		return consigneeMloTelex;
	}

	public void setConsigneeMloTelex(String consigneeMloTelex) {
		this.consigneeMloTelex = consigneeMloTelex;
	}

	public String getConsigneeMloAddrsDtl() {
		return consigneeMloAddrsDtl;
	}

	public void setConsigneeMloAddrsDtl(String consigneeMloAddrsDtl) {
		this.consigneeMloAddrsDtl = consigneeMloAddrsDtl;
	}

	public String getVesselId() {
		return vesselId;
	}

	public void setVesselId(String vesselId) {
		this.vesselId = vesselId;
	}

	public String getCompany() {
		return company;
	}

	public void setCompany(String company) {
		this.company = company;
	}

	public String getShipment() {
		return shipment;
	}

	public void setShipment(String shipment) {
		this.shipment = shipment;
	}

	public String getCreditDays() {
		return creditDays;
	}

	public void setCreditDays(String creditDays) {
		this.creditDays = creditDays;
	}

	public String getShipperAdd1() {
		return shipperAdd1;
	}

	public void setShipperAdd1(String shipperAdd1) {
		this.shipperAdd1 = shipperAdd1;
	}

	public String getShipperAdd2() {
		return shipperAdd2;
	}

	public void setShipperAdd2(String shipperAdd2) {
		this.shipperAdd2 = shipperAdd2;
	}

	public String getShipperTeleNo() {
		return shipperTeleNo;
	}

	public void setShipperTeleNo(String shipperTeleNo) {
		this.shipperTeleNo = shipperTeleNo;
	}

	public String getCustomer_code() {
		return customer_code;
	}

	public void setCustomer_code(String customer_code) {
		this.customer_code = customer_code;
	}
	
	
	
}
