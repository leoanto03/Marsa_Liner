package com.feedertech.finance.transaction.voyageClosing;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.model.SelectivityBean;
/*import com.feedertech.core.util.BasicResultBean;*/
import com.feedertech.common.util.BasicResultBean;
import com.feedertech.finance.controlscreen.estimates.Estimates;

public class VoyageClosingResultBean extends BasicResultBean implements Serializable {
	private static final long serialVersionUID = 1L;

	private List<VoyageClosing> checkList;
	
	
	private List<SelectivityBean> vesselList;

	public List<VoyageClosing> getCheckList() {
		return checkList;
	}

	public void setCheckList(List<VoyageClosing> checkList) {
		this.checkList = checkList;
	}

	private List<SelectivityBean> voyageList;

	private List<SelectivityBean> currencyList;

	private List<SelectivityBean> companyList;
	private List<SelectivityBean> jvNoList;
	private List<VoyageClosing> estimatesList;

	private Estimates estimates;

	List<VoyageClosingDtlBean> portCostList;
	List<VoyageClosingDtlBean> agencyCostList;
	List<VoyageClosingDtlBean> insuranceCostList;
	List<VoyageClosingDtlBean> slotCostList;
	List<VoyageClosingSlotDtl> slotCostDtlList;
	List<VoyageClosingDtlBean> thcCostList;

	VoyageClosingSlotDtl slotCostDtl;
	
	public List<VoyageClosingDtlBean> getThcCostList() {
		return thcCostList;
	}

	public void setThcCostList(List<VoyageClosingDtlBean> thcCostList) {
		this.thcCostList = thcCostList;
	}

	String filename;
	
	public List<VoyageClosing> getEstimatesList() {
		return estimatesList;
	}

	public void setEstimatesList(List<VoyageClosing> estimatesList2) {
		this.estimatesList = estimatesList2;
	}

	public Estimates getEstimates() {
		return estimates;
	}

	public void setEstimates(Estimates estimates) {
		this.estimates = estimates;
	}

	public List<SelectivityBean> getVesselList() {
		return vesselList;
	}

	public void setVesselList(List<SelectivityBean> vesselList) {
		this.vesselList = vesselList;
	}

	public List<SelectivityBean> getVoyageList() {
		return voyageList;
	}

	public void setVoyageList(List<SelectivityBean> voyageList) {
		this.voyageList = voyageList;
	}

	public List<SelectivityBean> getCurrencyList() {
		return currencyList;
	}

	public void setCurrencyList(List<SelectivityBean> currencyList) {
		this.currencyList = currencyList;
	}

	public List<SelectivityBean> getCompanyList() {
		return companyList;
	}

	public void setCompanyList(List<SelectivityBean> companyList) {
		this.companyList = companyList;
	}

	public List<VoyageClosingDtlBean> getPortCostList() {
		return portCostList;
	}

	public void setPortCostList(List<VoyageClosingDtlBean> portCostList) {
		this.portCostList = portCostList;
	}

	public List<VoyageClosingDtlBean> getAgencyCostList() {
		return agencyCostList;
	}

	public void setAgencyCostList(List<VoyageClosingDtlBean> agencyCostList) {
		this.agencyCostList = agencyCostList;
	}

	public List<VoyageClosingDtlBean> getInsuranceCostList() {
		return insuranceCostList;
	}

	public void setInsuranceCostList(List<VoyageClosingDtlBean> insuranceCostList) {
		this.insuranceCostList = insuranceCostList;
	}

	public List<VoyageClosingDtlBean> getSlotCostList() {
		return slotCostList;
	}

	public void setSlotCostList(List<VoyageClosingDtlBean> slotCostList) {
		this.slotCostList = slotCostList;
	}

	public List<SelectivityBean> getJvNoList() {
		return jvNoList;
	}

	public void setJvNoList(List<SelectivityBean> jvNoList) {
		this.jvNoList = jvNoList;
	}

	public List<VoyageClosingSlotDtl> getSlotCostDtlList() {
		return slotCostDtlList;
	}

	public void setSlotCostDtlList(List<VoyageClosingSlotDtl> slotCostDtlList) {
		this.slotCostDtlList = slotCostDtlList;
	}

	public VoyageClosingSlotDtl getSlotCostDtl() {
		return slotCostDtl;
	}

	public void setSlotCostDtl(VoyageClosingSlotDtl slotCostDtl) {
		this.slotCostDtl = slotCostDtl;
	}

	public String getFilename() {
		return filename;
	}

	public void setFilename(String filename) {
		this.filename = filename;
	}

	public void setCheckList(boolean save) {
		// TODO Auto-generated method stub
		
	}
 
	

}
