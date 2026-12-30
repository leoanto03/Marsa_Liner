package com.feedertech.operations.transhipment.misccharges;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class MiscChargesResultBean  extends BasicResultBean {
	private List<MiscChargesBean> dataList;
	public List<MiscChargesBean> getDataList() {
		return dataList;
	}
	public void setDataList(List<MiscChargesBean> dataList) {
		this.dataList = dataList;
	}
	public MiscChargesBean getMiscChargesBean() {
		return MiscChargesBean;
	}
	public void setMiscChargesBean(MiscChargesBean miscChargesBean) {
		MiscChargesBean = miscChargesBean;
	}
	private MiscChargesBean MiscChargesBean;
}
