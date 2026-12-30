package com.feedertech.finance.controlscreen.tariff.agencytariffdetail;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class AgencyTariffDetailResultBean extends BasicResultBean implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private List<AgencyTariffDetailBean> lAgencyTariffDetailBean;
	private List<AgencyTariffDetailViewBean> lAgencyTariffDetailViewBean;
	private List<AgencyTariffDetailViewBean> lAgencyTariffDetailViewBeanNextVoyage;
	private AgencyTariffDetailBean agencyTariffDetailBean;

	public List<AgencyTariffDetailViewBean> getlAgencyTariffDetailViewBean() {
		return lAgencyTariffDetailViewBean;
	}

	public void setlAgencyTariffDetailViewBean(List<AgencyTariffDetailViewBean> lAgencyTariffDetailViewBean) {
		this.lAgencyTariffDetailViewBean = lAgencyTariffDetailViewBean;
	}

	public AgencyTariffDetailBean getAgencyTariffDetailBean() {
		return agencyTariffDetailBean;
	}

	public void setAgencyTariffDetailBean(AgencyTariffDetailBean agencyTariffDetailBean) {
		this.agencyTariffDetailBean = agencyTariffDetailBean;
	}

	public List<AgencyTariffDetailBean> getlAgencyTariffDetailBean() {
		return lAgencyTariffDetailBean;
	}

	public void setlAgencyTariffDetailBean(List<AgencyTariffDetailBean> lAgencyTariffDetailBean) {
		this.lAgencyTariffDetailBean = lAgencyTariffDetailBean;
	}

	public List<AgencyTariffDetailViewBean> getlAgencyTariffDetailViewBeanNextVoyage() {
		return lAgencyTariffDetailViewBeanNextVoyage;
	}

	public void setlAgencyTariffDetailViewBeanNextVoyage(List<AgencyTariffDetailViewBean> lAgencyTariffDetailViewBeanNextVoyage) {
		this.lAgencyTariffDetailViewBeanNextVoyage = lAgencyTariffDetailViewBeanNextVoyage;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

}
