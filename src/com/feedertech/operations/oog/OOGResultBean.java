package com.feedertech.operations.oog;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class OOGResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;

	private List<OOGBean> lBillOfLaddingResultBean;
	private List<OOGBean> shipperList;
	private List<OOGBean> blnoList;

	private String dgNo;
	
	public OOGBean setEditData;

	

	public String getDgNo() {
		return dgNo;
	}

	public void setDgNo(String dgNo) {
		this.dgNo = dgNo;
	}

	public OOGBean getSetEditData() {
		return setEditData;
	}

	public void setSetEditData(OOGBean setEditData) {
		this.setEditData = setEditData;
	}

	public void setlBillOfLaddingResultBean(List<OOGBean> lBillOfLaddingResultBean) {
		this.lBillOfLaddingResultBean = lBillOfLaddingResultBean;
	}

	public List<OOGBean> getlBillOfLaddingResultBean() {
		return lBillOfLaddingResultBean;
	}

	public List<OOGBean> getShipperList() {
		return shipperList;
	}

	public void setShipperList(List<OOGBean> shipperList) {
		this.shipperList = shipperList;
	}

	public List<OOGBean> getBlnoList() {
		return blnoList;
	}

	public void setBlnoList(List<OOGBean> blnoList) {
		this.blnoList = blnoList;
	}

}
