package com.feedertech.salesmktg.stackusage;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;
import com.feedertech.operations.loading.transDischargeLoad.TransDischargeLoadDtlBean;

public class StackUsageResultBean extends BasicResultBean implements Serializable {
	private static final long serialVersionUID = 1L;

	private List<StackUsageBean> lStackUsageBean;
	private List<StackUsageBean> lcustomerlist;
	private StackUsageBean stackUsageHdr;
	private List<TransDischargeLoadDtlBean> tdlCaList;
	private String id;
	private String text;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}

	public List<StackUsageBean> getlStackUsageBean() {
		return lStackUsageBean;
	}

	public void setlStackUsageBean(List<StackUsageBean> lStackUsageBean) {
		this.lStackUsageBean = lStackUsageBean;
	}

	public List<StackUsageBean> getLcustomerlist() {
		return lcustomerlist;
	}

	public void setLcustomerlist(List<StackUsageBean> lcustomerlist) {
		this.lcustomerlist = lcustomerlist;
	}

	public StackUsageBean getStackUsageHdr() {
		return stackUsageHdr;
	}

	public void setStackUsageHdr(StackUsageBean stackUsageHdr) {
		this.stackUsageHdr = stackUsageHdr;
	}

	public List<TransDischargeLoadDtlBean> getTdlCaList() {
		return tdlCaList;
	}

	public void setTdlCaList(List<TransDischargeLoadDtlBean> tdlCaList) {
		this.tdlCaList = tdlCaList;
	}

	

}
