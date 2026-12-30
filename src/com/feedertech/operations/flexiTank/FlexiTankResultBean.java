package com.feedertech.operations.flexiTank;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class FlexiTankResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;

	private List<FlexiTankBean> lBillOfLaddingResultBean;
	private List<FlexiTankBean> shipperList;
	private List<FlexiTankBean> blnoList;

	private String dgNo;
	
	public FlexiTankBean setEditData;

	

	public String getDgNo() {
		return dgNo;
	}

	public void setDgNo(String dgNo) {
		this.dgNo = dgNo;
	}

	public FlexiTankBean getSetEditData() {
		return setEditData;
	}

	public void setSetEditData(FlexiTankBean setEditData) {
		this.setEditData = setEditData;
	}

	public void setlBillOfLaddingResultBean(List<FlexiTankBean> lBillOfLaddingResultBean) {
		this.lBillOfLaddingResultBean = lBillOfLaddingResultBean;
	}

	public List<FlexiTankBean> getlBillOfLaddingResultBean() {
		return lBillOfLaddingResultBean;
	}

	public List<FlexiTankBean> getShipperList() {
		return shipperList;
	}

	public void setShipperList(List<FlexiTankBean> shipperList) {
		this.shipperList = shipperList;
	}

	public List<FlexiTankBean> getBlnoList() {
		return blnoList;
	}

	public void setBlnoList(List<FlexiTankBean> blnoList) {
		this.blnoList = blnoList;
	}

}
