package com.feedertech.commercial.bunkerType;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class BunkerTypeResultBean extends BasicResultBean {

	private static final long serialVersionUID = 1L;

	private List<BunkerTypeBean> lBunkerRequest;

	private BunkerTypeBean objBunkerBean;

	public List<BunkerTypeBean> getlBunkerRequest() {
		return lBunkerRequest;
	}

	public void setlBunkerRequest(List<BunkerTypeBean> lBunkerRequest) {
		this.lBunkerRequest = lBunkerRequest;
	}

	public BunkerTypeBean getObjBunkerBean() {
		return objBunkerBean;
	}

	public void setObjBunkerBean(BunkerTypeBean objBunkerBean) {
		this.objBunkerBean = objBunkerBean;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}
}
