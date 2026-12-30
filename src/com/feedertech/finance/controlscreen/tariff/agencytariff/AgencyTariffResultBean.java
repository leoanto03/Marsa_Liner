package com.feedertech.finance.controlscreen.tariff.agencytariff;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;

public class AgencyTariffResultBean extends BasicResultBean implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private AgencyTariffResultBean objAgencyTariffResultBean;
	private AgencyTariffBean objAgencyTariffBean;
	List<AgencyTariffBean> lAgencyTariffBean;
	private int agencyTariffId;
	private List agentNameList;
	private List activeAgentNameList;
	private List polList;
	private List serviceList;
	private List currencyList;
	private List voyageList;
	private List principalList;
	private List mloList;
	private List slotList;
	private List<AgencyCommissionBean> agencyCommissionList;
	private List<SelectivityBean> agentList;
	
	private List avgServiceList;

	private List lineList;
	
	
	public AgencyTariffBean getObjAgencyTariffBean() {
		return objAgencyTariffBean;
	}

	public List getLineList() {
		return lineList;
	}

	public void setLineList(List lineList) {
		this.lineList = lineList;
	}

	public void setObjAgencyTariffBean(AgencyTariffBean objAgencyTariffBean) {
		this.objAgencyTariffBean = objAgencyTariffBean;
	}

	public AgencyTariffResultBean getObjAgencyTariffResultBean() {
		return objAgencyTariffResultBean;
	}

	public void setObjAgencyTariffResultBean(AgencyTariffResultBean objAgencyTariffResultBean) {
		this.objAgencyTariffResultBean = objAgencyTariffResultBean;
	}

	public List getActiveAgentNameList() {
		return activeAgentNameList;
	}

	public void setActiveAgentNameList(List activeAgentNameList) {
		this.activeAgentNameList = activeAgentNameList;
	}

	public List getPrincipalList() {
		return principalList;
	}

	public void setPrincipalList(List principalList) {
		this.principalList = principalList;
	}

	public List<AgencyTariffBean> getlAgencyTariffBean() {
		return lAgencyTariffBean;
	}

	public void setlAgencyTariffBean(List<AgencyTariffBean> lAgencyTariffBean) {
		this.lAgencyTariffBean = lAgencyTariffBean;
	}

	public List getAgentNameList() {
		return agentNameList;
	}

	public void setAgentNameList(List agentNameList) {
		this.agentNameList = agentNameList;
	}

	public List getPolList() {
		return polList;
	}

	public void setPolList(List polList) {
		this.polList = polList;
	}

	public List getServiceList() {
		return serviceList;
	}

	public void setServiceList(List serviceList) {
		this.serviceList = serviceList;
	}

	public List getCurrencyList() {
		return currencyList;
	}

	public void setCurrencyList(List currencyList) {
		this.currencyList = currencyList;
	}

	public List getVoyageList() {
		return voyageList;
	}

	public void setVoyageList(List voyageList) {
		this.voyageList = voyageList;
	}

	public List getMloList() {
		return mloList;
	}

	public void setMloList(List mloList) {
		this.mloList = mloList;
	}

	public List getSlotList() {
		return slotList;
	}

	public void setSlotList(List slotList) {
		this.slotList = slotList;
	}

	public List<AgencyCommissionBean> getAgencyCommissionList() {
		return agencyCommissionList;
	}

	public void setAgencyCommissionList(List<AgencyCommissionBean> agencyCommissionList) {
		this.agencyCommissionList = agencyCommissionList;
	}

	public List<SelectivityBean> getAgentList() {
		return agentList;
	}

	public void setAgentList(List<SelectivityBean> agentList) {
		this.agentList = agentList;
	}

	public List getAvgServiceList() {
		return avgServiceList;
	}

	public void setAvgServiceList(List avgServiceList) {
		this.avgServiceList = avgServiceList;
	}

	public int getAgencyTariffId() {
		return agencyTariffId;
	}

	public void setAgencyTariffId(int agencyTariffId) {
		this.agencyTariffId = agencyTariffId;
	}

	
	
}
