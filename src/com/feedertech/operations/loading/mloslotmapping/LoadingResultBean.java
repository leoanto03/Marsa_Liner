package com.feedertech.operations.loading.mloslotmapping;

import java.util.List;

import com.feedertech.common.model.Mlo;
import com.feedertech.common.util.BasicResultBean;

public class LoadingResultBean extends BasicResultBean {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private List<MloSlotMapping> mloSlotMappingList;
	private List<String> portIsoCodeList;

	private List<Mlo> mloList;

	private List<Mlo> slotList;

	private String mloCode;
	private String slotCode;
	private List<MloSlotMapping> deletedList;

	public List<MloSlotMapping> getMloSlotMappingList() {
		return mloSlotMappingList;
	}

	public void setMloSlotMappingList(List<MloSlotMapping> mloSlotMappingList) {
		this.mloSlotMappingList = mloSlotMappingList;
	}

	public List<Mlo> getMloList() {
		return mloList;
	}

	public void setMloList(List<Mlo> mloList) {
		this.mloList = mloList;
	}

	public List<String> getPortIsoCodeList() {
		return portIsoCodeList;
	}

	public void setPortIsoCodeList(List<String> portIsoCodeList) {
		this.portIsoCodeList = portIsoCodeList;
	}

	public String getMloCode() {
		return mloCode;
	}

	public void setMloCode(String mloCode) {
		this.mloCode = mloCode;
	}

	public List<MloSlotMapping> getDeletedList() {
		return deletedList;
	}

	public void setDeletedList(List<MloSlotMapping> deletedList) {
		this.deletedList = deletedList;
	}

	public List<Mlo> getSlotList() {
		return slotList;
	}

	public void setSlotList(List<Mlo> slotList) {
		this.slotList = slotList;
	}

	public String getSlotCode() {
		return slotCode;
	}

	public void setSlotCode(String slotCode) {
		this.slotCode = slotCode;
	}

}
