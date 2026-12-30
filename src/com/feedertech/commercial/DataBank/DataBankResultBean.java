package com.feedertech.commercial.DataBank;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class DataBankResultBean  extends BasicResultBean implements Serializable {
	private List<DataBankBean> dataList;
	private List<DataBankBean> files;
	public List<DataBankBean> getFiles() {
		return files;
	}
	public void setFiles(List<DataBankBean> files) {
		this.files = files;
	}
	public List<DataBankBean> getDataList() {
		return dataList;
	}
	public void setDataList(List<DataBankBean> dataList) {
		this.dataList = dataList;
	}
	public DataBankBean getDataBankBean() {
		return DataBankBean;
	}
	public void setDataBankBean(DataBankBean dataBankBean) {
		DataBankBean = dataBankBean;
	}
	private DataBankBean DataBankBean;
}
