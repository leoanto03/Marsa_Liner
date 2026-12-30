package com.feedertech.commercial.bunkerRequest;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class BunkerRequestResultBean extends BasicResultBean {
	private List<BunkerRequestBean> lBunkerRequest;
	private BunkerRequestBean objBunkerBean;
	private List vesselList;
	private List voyageList;
	private boolean success;

	private String fileName;

	public List getVoyageList() {
		return voyageList;
	}

	public void setVoyageList(List voyageList) {
		this.voyageList = voyageList;
	}

	public List getVesselList() {
		return vesselList;
	}

	public void setVesselList(List vesselList) {
		this.vesselList = vesselList;
	}

	private List portofSupplyList;

	public List getPortofSupplyList() {
		return portofSupplyList;
	}

	public void setPortofSupplyList(List portofSupplyList) {
		this.portofSupplyList = portofSupplyList;
	}

	public List<BunkerRequestBean> getlBunkerRequest() {
		return lBunkerRequest;
	}

	public BunkerRequestBean getObjBunkerBean() {
		return objBunkerBean;
	}

	public void setObjBunkerBean(BunkerRequestBean objBunkerBean) {
		this.objBunkerBean = objBunkerBean;
	}

	public void setlBunkerRequest(List<BunkerRequestBean> lBunkerRequest) {
		this.lBunkerRequest = lBunkerRequest;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	@Override
	public boolean isSuccess() {
		return success;
	}

	@Override
	public void setSuccess(boolean success) {
		this.success = success;
	}

}
