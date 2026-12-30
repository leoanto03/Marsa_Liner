package com.feedertech.operations.loading.mloslotmapping;

import java.util.List;

public class MloSlotMapping {
	private String mloCode;
	private String portIsoCode;
	private String mloIsoCode;
	private String createdBy;
	private List portIsoCodeList;
	private String flag = "S";
	private String tempMloIsoCode;
	private String tempportIsoCode;
	private String mloShortName;
	private String slotCode;
	private String slotShortName;

	public String getMloCode() {
		return mloCode;
	}

	public void setMloCode(String mloCode) {
		this.mloCode = mloCode;
	}

	public String getPortIsoCode() {
		return portIsoCode;
	}

	public void setPortIsoCode(String portIsoCode) {
		this.portIsoCode = portIsoCode;
	}

	public String getMloIsoCode() {
		return mloIsoCode;
	}

	public void setMloIsoCode(String mloIsoCode) {
		this.mloIsoCode = mloIsoCode;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public List getPortIsoCodeList() {
		return portIsoCodeList;
	}

	public void setPortIsoCodeList(List portIsoCodeList) {
		this.portIsoCodeList = portIsoCodeList;
	}

	public String getFlag() {
		return flag;
	}

	public void setFlag(String flag) {
		this.flag = flag;
	}

	public String getTempMloIsoCode() {
		return tempMloIsoCode;
	}

	public void setTempMloIsoCode(String tempMloIsoCode) {
		this.tempMloIsoCode = tempMloIsoCode;
	}

	public String getTempportIsoCode() {
		return tempportIsoCode;
	}

	public void setTempportIsoCode(String tempportIsoCode) {
		this.tempportIsoCode = tempportIsoCode;
	}

	public String getMloShortName() {
		return mloShortName;
	}

	public void setMloShortName(String mloShortName) {
		this.mloShortName = mloShortName;
	}

	public String getSlotShortName() {
		return slotShortName;
	}

	public void setSlotShortName(String slotShortName) {
		this.slotShortName = slotShortName;
	}

	public String getSlotCode() {
		return slotCode;
	}

	public void setSlotCode(String slotCode) {
		this.slotCode = slotCode;
	}

}