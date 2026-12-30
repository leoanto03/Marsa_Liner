package com.feedertech.operations.documentation;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class BillOfLaddingResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;

	private List<BillOfLaddingBean> lBillOfLaddingResultBean;
	private List<BillOfLaddingBean> shipperList;
	private List<BillOfLaddingBean> blnoList;
	private List<BillOfLaddingBean> billList;
	public BillOfLaddingBean setEditData;
	private String fileName;
	private String filePath;
	

	
	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public String getFilePath() {
		return filePath;
	}

	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}

	public List<BillOfLaddingBean> getBillList() {
		return billList;
	}

	public void setBillList(List<BillOfLaddingBean> billList) {
		this.billList = billList;
	}

	public BillOfLaddingBean getSetEditData() {
		return setEditData;
	}

	public void setSetEditData(BillOfLaddingBean setEditData) {
		this.setEditData = setEditData;
	}

	public void setlBillOfLaddingResultBean(List<BillOfLaddingBean> lBillOfLaddingResultBean) {
		this.lBillOfLaddingResultBean = lBillOfLaddingResultBean;
	}

	public List<BillOfLaddingBean> getlBillOfLaddingResultBean() {
		return lBillOfLaddingResultBean;
	}

	public List<BillOfLaddingBean> getShipperList() {
		return shipperList;
	}

	public void setShipperList(List<BillOfLaddingBean> shipperList) {
		this.shipperList = shipperList;
	}

	public List<BillOfLaddingBean> getBlnoList() {
		return blnoList;
	}

	public void setBlnoList(List<BillOfLaddingBean> blnoList) {
		this.blnoList = blnoList;
	}
	

}
