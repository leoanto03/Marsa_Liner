package com.feedertech.operations.documentation;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;

public class FreshBillOfLaddingResultBean extends BasicResultBean implements Serializable {
	private static final long serialVersionUID = 1L;

	private List<FreshBillOfLaddingBean> lFreshBillOfLaddingResultBean;

	public void setlFreshBillOfLaddingResultBean(List<FreshBillOfLaddingBean> lFreshBillOfLaddingResultBean) {
		this.lFreshBillOfLaddingResultBean = lFreshBillOfLaddingResultBean;
	}

	public List<FreshBillOfLaddingBean> getlFreshBillOfLaddingResultBean() {
		return lFreshBillOfLaddingResultBean;
	}

	private List mloList;
	private List payerList;
	private List polList;
	private List podList;
	private List vesselList;

	private List voyageList;

	private List serviceList;

	public List<SelectivityBean> getVesselList() {
		return vesselList;
	}

	public void setVesselList(List<SelectivityBean> vesselList) {
		this.vesselList = vesselList;
	}

	public List getPolList() {
		return polList;
	}

	public void setPolList(List polList) {
		this.polList = polList;
	}

	public List getPodList() {
		return podList;
	}

	public void setPodList(List podList) {
		this.podList = podList;
	}

	public List getPayerList() {
		return payerList;
	}

	public void setPayerList(List payerList) {
		this.payerList = payerList;
	}

	public List getMloList() {
		return mloList;
	}

	public void setMloList(List mloList) {
		this.mloList = mloList;
	}

	public List getVoyageList() {
		return voyageList;
	}

	public void setVoyageList(List voyageList) {
		this.voyageList = voyageList;
	}

	public List getServiceList() {
		return serviceList;
	}

	public void setServiceList(List serviceList) {
		this.serviceList = serviceList;
	}

}
