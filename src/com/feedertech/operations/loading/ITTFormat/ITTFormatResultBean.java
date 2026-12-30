package com.feedertech.operations.loading.ITTFormat;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;
import com.feedertech.operations.loading.slotMessage.ReportHeaderBean;

public class ITTFormatResultBean extends BasicResultBean implements Serializable {
	private static final long serialVersionUID = 1L;
 
	private List<ITTFormatBean> littformatBean;
	
	private ITTFormatBean ittformatBean;
	private List<ReportHeaderBean> headerList;
	public List<ITTFormatBean> getLittformatBean() {
		return littformatBean;
	}
	public void setLittformatBean(List<ITTFormatBean> littformatBean) {
		this.littformatBean = littformatBean;
	}
	public ITTFormatBean getIttformatBean() {
		return ittformatBean;
	}
	public void setIttformatBean(ITTFormatBean ittformatBean) {
		this.ittformatBean = ittformatBean;
	}
	public List<ReportHeaderBean> getHeaderList() {
		return headerList;
	}
	public void setHeaderList(List<ReportHeaderBean> headerList) {
		this.headerList = headerList;
	}
 

}