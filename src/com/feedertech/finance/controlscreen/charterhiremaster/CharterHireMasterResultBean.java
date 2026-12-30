package com.feedertech.finance.controlscreen.charterhiremaster;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;
import com.feedertech.operations.vesselapproval.VACharterHireHDRBean;

/**
 * 
 * @author paragon
 *
 */

public class CharterHireMasterResultBean extends BasicResultBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private String ownerName;

	private List<VACharterHireHDRBean> lvaCharterHireHDRBeans;
	private List listCurrencyList;
	private List listCharterlist;
	private List listVesselList;
	private List<Integer> sMonths;
	private List<Integer> sDays;
	private List<SelectivityBean> periodTypes;

	/**
	 * @return the ownerName
	 */
	public String getOwnerName() {
		return ownerName;
	}

	/**
	 * @param ownerName
	 *            the ownerName to set
	 */
	public void setOwnerName(String ownerName) {
		this.ownerName = ownerName;
	}

	public List<VACharterHireHDRBean> getLvaCharterHireHDRBeans() {
		return lvaCharterHireHDRBeans;
	}

	public void setLvaCharterHireHDRBeans(List<VACharterHireHDRBean> lvaCharterHireHDRBeans) {
		this.lvaCharterHireHDRBeans = lvaCharterHireHDRBeans;
	}

	/**
	 * @return the listCurrencyList
	 */
	public List getListCurrencyList() {
		return listCurrencyList;
	}

	/**
	 * @param listCurrencyList
	 *            the listCurrencyList to set
	 */
	public void setListCurrencyList(List listCurrencyList) {
		this.listCurrencyList = listCurrencyList;
	}

	/**
	 * @return the listCharterlist
	 */
	public List getListCharterlist() {
		return listCharterlist;
	}

	/**
	 * @param listCharterlist
	 *            the listCharterlist to set
	 */
	public void setListCharterlist(List listCharterlist) {
		this.listCharterlist = listCharterlist;
	}

	/**
	 * @return the listVesselList
	 */
	public List getListVesselList() {
		return listVesselList;
	}

	/**
	 * @param listVesselList
	 *            the listVesselList to set
	 */
	public void setListVesselList(List listVesselList) {
		this.listVesselList = listVesselList;
	}

	public List<Integer> getsMonths() {
		return sMonths;
	}

	public void setsMonths(List<Integer> sMonths) {
		this.sMonths = sMonths;
	}

	public List<Integer> getsDays() {
		return sDays;
	}

	public void setsDays(List<Integer> sDays) {
		this.sDays = sDays;
	}

	public List<SelectivityBean> getPeriodTypes() {
		return periodTypes;
	}

	public void setPeriodTypes(List<SelectivityBean> periodTypes) {
		this.periodTypes = periodTypes;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

}
