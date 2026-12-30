package com.feedertech.salesmktg.serviceallocation;

import java.util.List;

public class ServiceallocationBean {

	private String allocId;
	private String service;
	private String serviceCode;
	private String vesselCode;
	private String vaoCode;
	private String capacity;
	private String tonnage;
	private String select;
	private List rowheader;
	private String id;
	private String text;

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}

	private List<ServiceallocationDtlBean> slottable;
	private List<ServiceallocationBean> lserviceallocation;

	private List slotdetails;
	private List subrow;

	public String getServiceCode() {
		return serviceCode;
	}

	public void setServiceCode(String serviceCode) {
		this.serviceCode = serviceCode;
	}

	public String getVesselCode() {
		return vesselCode;
	}

	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}

	public String getVaoCode() {
		return vaoCode;
	}

	public void setVaoCode(String vaoCode) {
		this.vaoCode = vaoCode;
	}

	public String getCapacity() {
		return capacity;
	}

	public void setCapacity(String capacity) {
		this.capacity = capacity;
	}

	public String getTonnage() {
		return tonnage;
	}

	public void setTonnage(String tonnage) {
		this.tonnage = tonnage;
	}

	// For Service Drop Down

	private String sectorCode;
	private String sectorName;

	// For Vessel Drop Down

	private String vesselId;
	private String vesselName;

	// For VAO Drop Down

	private String mloCode;
	private String mloName;

	public String getSectorCode() {
		return sectorCode;
	}

	public void setSectorCode(String sectorCode) {
		this.sectorCode = sectorCode;
	}

	public String getSectorName() {
		return sectorName;
	}

	public void setSectorName(String sectorName) {
		this.sectorName = sectorName;
	}

	public String getVesselId() {
		return vesselId;
	}

	public void setVesselId(String vesselId) {
		this.vesselId = vesselId;
	}

	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	public String getMloCode() {
		return mloCode;
	}

	public void setMloCode(String mloCode) {
		this.mloCode = mloCode;
	}

	public String getMloName() {
		return mloName;
	}

	public void setMloName(String mloName) {
		this.mloName = mloName;
	}

	public String getSelect() {
		return select;
	}

	public void setSelect(String select) {
		this.select = select;
	}

	// For Sub List

	private String slot;
	private int tons;
	private int tues;

	public String getSlot() {
		return slot;
	}

	public void setSlot(String slot) {
		this.slot = slot;
	}

	public int getTons() {
		return tons;
	}

	public void setTons(int tons) {
		this.tons = tons;
	}

	public int getTues() {
		return tues;
	}

	public void setTues(int tues) {
		this.tues = tues;
	}

	public String getVessel() {
		return vessel;
	}

	public void setVessel(String vessel) {
		this.vessel = vessel;
	}

	public String getVao() {
		return vao;
	}

	public void setVao(String vao) {
		this.vao = vao;
	}

	public List getRowheader() {
		return rowheader;
	}

	public void setRowheader(List rowheader) {
		this.rowheader = rowheader;
	}

	// For Detail

	public int getCpty() {
		return cpty;
	}

	public void setCpty(int cpty) {
		this.cpty = cpty;
	}

	public int getTon() {
		return ton;
	}

	public void setTon(int ton) {
		this.ton = ton;
	}

	public List getSlotdetails() {
		return slotdetails;
	}

	public void setSlotdetails(List slotdetails) {
		this.slotdetails = slotdetails;
	}

	public String getAllocId() {
		return allocId;
	}

	public void setAllocId(String allocId) {
		this.allocId = allocId;
	}

	private String vessel;
	private String vao;
	private int cpty;
	private int ton;

	public void setSuccess(boolean b) {
		// TODO Auto-generated method stub

	}

	public List getSubrow() {
		return subrow;
	}

	public void setSubrow(List subrow) {
		this.subrow = subrow;
	}

	public void setisEdit(boolean b) {
		// TODO Auto-generated method stub

	}

	public List<ServiceallocationDtlBean> getSlottable() {
		return slottable;
	}

	public void setSlottable(List<ServiceallocationDtlBean> slottable) {
		this.slottable = slottable;
	}

	public List<ServiceallocationBean> getLserviceallocation() {
		return lserviceallocation;
	}

	public void setLserviceallocation(List<ServiceallocationBean> lserviceallocation) {
		this.lserviceallocation = lserviceallocation;
	}

	public String getService() {
		return service;
	}

	public void setService(String service) {
		this.service = service;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}
}