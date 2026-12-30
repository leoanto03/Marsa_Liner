package com.feedertech.finance.transaction.drydock;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class DryDockResultBean extends BasicResultBean implements Serializable{
	private List<DryDockBean> dataList;
	private List<DryDockBean> files;
	private DryDockBean DryDockBean;
	public List<DryDockBean> getDataList() {
		return dataList;
	}
	public void setDataList(List<DryDockBean> dataList) {
		this.dataList = dataList;
	}
	public List<DryDockBean> getFiles() {
		return files;
	}
	public void setFiles(List<DryDockBean> files) {
		this.files = files;
	}
	public DryDockBean getDryDockBean() {
		return DryDockBean;
	}
	public void setDryDockBean(DryDockBean dryDockBean) {
		DryDockBean = dryDockBean;
	}

}
