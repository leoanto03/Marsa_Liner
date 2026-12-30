package com.feedertech.finance.controlscreen.estimates;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.model.SelectivityBean;
/*import com.feedertech.core.util.BasicResultBean;*/
import com.feedertech.common.util.BasicResultBean;

public class EstimatesResultBean extends BasicResultBean implements Serializable {
	private static final long serialVersionUID = 1L;

	private List<SelectivityBean> vesselList;
	
	public String getEstimateCode() {
		return estimateCode;
	}


	public void setEstimateCode(String estimateCode) {
		this.estimateCode = estimateCode;
	}

	private String estimateCode;

	private List<SelectivityBean> voyageList;

	private List<SelectivityBean> currencyList;

	private List<SelectivityBean> companyList;
	private List<SelectivityBean> jvNoList;
	private List<Estimates> estimatesList;

	private Estimates estimates;
	private double  amount;

	public double getAmount() {
		return amount;
	}




	public void setAmount(double amount) {
		this.amount = amount;
	}

	List<EstimatesDtlBean> portCostList;
	List<EstimatesDtlBean> agencyCostList;
	List<EstimatesDtlBean> monitoringCostList;
	List<EstimatesDtlBean> insuranceCostList;
	List<EstimatesDtlBean> slotCostList;
	List<EstimatesSlotDtl> slotCostDtlList;
	List<EstimatesDtlBean> thcCostList;
	List<EstimatesDtlBean> ipastevedoringCostList;
	List<EstimatesDtlBean> audiCalCost;
	List<EstimatesDtlBean> termCostList;
	List<EstimatesDtlBean> tallyCostList;
	List<EstimatesDtlBean> agencycrcCostList;
	List<EstimatesDtlBean> lashCostList;
	List<EstimatesDtlBean> overtimeCostList;
	List<EstimatesDtlBean> tallyEdiCostList;
	List<EstimatesDtlBean> ittChargesCostList;
	private String errorMsg;
	private String journalNo;
	
	
	public List<EstimatesDtlBean> getIttChargesCostList() {
		return ittChargesCostList;
	}


	public void setIttChargesCostList(List<EstimatesDtlBean> ittChargesCostList) {
		this.ittChargesCostList = ittChargesCostList;
	}


	public List<EstimatesDtlBean> getMonitoringCostList() {
		return monitoringCostList;
	}


	public void setMonitoringCostList(List<EstimatesDtlBean> monitoringCostList) {
		this.monitoringCostList = monitoringCostList;
	}
	
	public List<EstimatesDtlBean> getTallyEdiCostList() {
		return tallyEdiCostList;
	}


	public void setTallyEdiCostList(List<EstimatesDtlBean> tallyEdiCostList) {
		this.tallyEdiCostList = tallyEdiCostList;
	}


	public List<EstimatesDtlBean> getIpastevedoringCostList() {
		return ipastevedoringCostList;
	}


	public void setIpastevedoringCostList(List<EstimatesDtlBean> ipastevedoringCostList) {
		this.ipastevedoringCostList = ipastevedoringCostList;
	}


	public List<EstimatesDtlBean> getOvertimeCostList() {
		return overtimeCostList;
	}




	public void setOvertimeCostList(List<EstimatesDtlBean> overtimeCostList) {
		this.overtimeCostList = overtimeCostList;
	}




	public List<EstimatesDtlBean> getLashCostList() {
		return lashCostList;
	}

	
	
	
	public void setLashCostList(List<EstimatesDtlBean> lashCostList) {
		this.lashCostList = lashCostList;
	}

	public List<EstimatesDtlBean> getAgencycrcCostList() {
		return agencycrcCostList;
	}

	public void setAgencycrcCostList(List<EstimatesDtlBean> agencycrcCostList) {
		this.agencycrcCostList = agencycrcCostList;
	}

	public List<EstimatesDtlBean> getTallyCostList() {
		return tallyCostList;
	}

	public void setTallyCostList(List<EstimatesDtlBean> tallyCostList) {
		this.tallyCostList = tallyCostList;
	}

	public List<EstimatesDtlBean> getTermCostList() {
		return termCostList;
	}

	public void setTermCostList(List<EstimatesDtlBean> termCostList) {
		this.termCostList = termCostList;
	}

	public List<EstimatesDtlBean> getAudiCalCost() {
		return audiCalCost;
	}

	public void setAudiCalCost(List<EstimatesDtlBean> audiCalCost) {
		this.audiCalCost = audiCalCost;
	}

	List<EstimatesDtlBean> miscCostList;
	
	private List<Estimates>  getestimateapproveVoyage;
	
	private List<Estimates>  getloginscheduler;
	
	

	public List<Estimates> getGetloginscheduler() {
		return getloginscheduler;
	}




	public void setGetloginscheduler(List<Estimates> getloginscheduler) {
		this.getloginscheduler = getloginscheduler;
	}




	public List<Estimates> getGetestimateapproveVoyage() {
		return getestimateapproveVoyage;
	}

	public void setGetestimateapproveVoyage(List<Estimates> getestimateapproveVoyage) {
		this.getestimateapproveVoyage = getestimateapproveVoyage;
	}

	public List<EstimatesDtlBean> getMiscCostList() {
		return miscCostList;
	}

	public void setMiscCostList(List<EstimatesDtlBean> miscCostList) {
		this.miscCostList = miscCostList;
	}

	EstimatesSlotDtl slotCostDtl;
	
	public List<EstimatesDtlBean> getThcCostList() {
		return thcCostList;
	}

	public void setThcCostList(List<EstimatesDtlBean> thcCostList) {
		this.thcCostList = thcCostList;
	}

	String filename;
	
	public List<Estimates> getEstimatesList() {
		return estimatesList;
	}

	public void setEstimatesList(List<Estimates> estimatesList) {
		this.estimatesList = estimatesList;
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

	public List<EstimatesDtlBean> getPortCostList() {
		return portCostList;
	}

	public void setPortCostList(List<EstimatesDtlBean> portCostList) {
		this.portCostList = portCostList;
	}

	public List<EstimatesDtlBean> getAgencyCostList() {
		return agencyCostList;
	}

	public void setAgencyCostList(List<EstimatesDtlBean> agencyCostList) {
		this.agencyCostList = agencyCostList;
	}

	public List<EstimatesDtlBean> getInsuranceCostList() {
		return insuranceCostList;
	}

	public void setInsuranceCostList(List<EstimatesDtlBean> insuranceCostList) {
		this.insuranceCostList = insuranceCostList;
	}

	public List<EstimatesDtlBean> getSlotCostList() {
		return slotCostList;
	}

	public void setSlotCostList(List<EstimatesDtlBean> slotCostList) {
		this.slotCostList = slotCostList;
	}

	public List<SelectivityBean> getJvNoList() {
		return jvNoList;
	}

	public void setJvNoList(List<SelectivityBean> jvNoList) {
		this.jvNoList = jvNoList;
	}

	public List<EstimatesSlotDtl> getSlotCostDtlList() {
		return slotCostDtlList;
	}

	public void setSlotCostDtlList(List<EstimatesSlotDtl> slotCostDtlList) {
		this.slotCostDtlList = slotCostDtlList;
	}

	public EstimatesSlotDtl getSlotCostDtl() {
		return slotCostDtl;
	}

	public void setSlotCostDtl(EstimatesSlotDtl slotCostDtl) {
		this.slotCostDtl = slotCostDtl;
	}

	public String getFilename() {
		return filename;
	}

	public void setFilename(String filename) {
		this.filename = filename;
	}

	List<EstimatesDtlBean> lashingUnlashingList;

	public List<EstimatesDtlBean> getLashingUnlashingList() {
		return lashingUnlashingList;
	}

    public void setLashingUnlashingList(List<EstimatesDtlBean> lashingUnlashingList) {
		this.lashingUnlashingList = lashingUnlashingList;
	}

    List<EstimatesDtlBean> dardanellesList;

	public List<EstimatesDtlBean> getDardanellesList() {
		return dardanellesList;
	}

	public void setDardanellesList(List<EstimatesDtlBean> dardanellesList) {
		this.dardanellesList = dardanellesList;
	}
	

	List<EstimatesDtlBean> miscCostListNew;

	public List<EstimatesDtlBean> getMiscCostListNew() {
		return miscCostListNew;
	}


	public void setMiscCostListNew(List<EstimatesDtlBean> miscCostListNew) {
		this.miscCostListNew = miscCostListNew;
	}
	
	List<EstimatesDtlBean> portChangeChargeList;

	public List<EstimatesDtlBean> getPortChangeChargeList() {
		return portChangeChargeList;
	}


	public void setPortChangeChargeList(List<EstimatesDtlBean> portChangeChargeList) {
		this.portChangeChargeList = portChangeChargeList;
	}
	
	
	List<EstimatesDtlBean> AQABAPortListChargeList;
	
	List<EstimatesDtlBean> freightTaxListChargeList;

	public List<EstimatesDtlBean> getTsCostPrivateVendorList() {
		return tsCostPrivateVendorList;
	}


	public void setTsCostPrivateVendorList(List<EstimatesDtlBean> tsCostPrivateVendorList) {
		this.tsCostPrivateVendorList = tsCostPrivateVendorList;
	}

	List<EstimatesDtlBean> tsCostPrivateVendorList;
	
	public List<EstimatesDtlBean> getAQABAPortListChargeList() {
		return AQABAPortListChargeList;
	}


	public void setAQABAPortListChargeList(List<EstimatesDtlBean> aQABAPortListChargeList) {
		AQABAPortListChargeList = aQABAPortListChargeList;
	}


	public List<EstimatesDtlBean> getFreightTaxListChargeList() {
		return freightTaxListChargeList;
	}


	public void setFreightTaxListChargeList(List<EstimatesDtlBean> freightTaxListChargeList) {
		this.freightTaxListChargeList = freightTaxListChargeList;
	}

	List<EstimatesDtlBean> suezCanalTransitChargesList;

	public List<EstimatesDtlBean> getSuezCanalTransitChargesList() {
		return suezCanalTransitChargesList;
	}

    public void setSuezCanalTransitChargesList(List<EstimatesDtlBean> suezCanalTransitChargesList) {
		this.suezCanalTransitChargesList = suezCanalTransitChargesList;
	}
    
    List<EstimatesDtlBean> reStowCostBudgetedList;
    List<EstimatesDtlBean> ittCostBudgetedList;

	public List<EstimatesDtlBean> getReStowCostBudgetedList() {
		return reStowCostBudgetedList;
	}


	public void setReStowCostBudgetedList(List<EstimatesDtlBean> reStowCostBudgetedList) {
		this.reStowCostBudgetedList = reStowCostBudgetedList;
	}


	public List<EstimatesDtlBean> getIttCostBudgetedList() {
		return ittCostBudgetedList;
	}


	public void setIttCostBudgetedList(List<EstimatesDtlBean> ittCostBudgetedList) {
		this.ittCostBudgetedList = ittCostBudgetedList;
	}
	
	List<EstimatesDtlBean> stateAgentEmptyMonitoringList;

	public List<EstimatesDtlBean> getStateAgentEmptyMonitoringList() {
		return stateAgentEmptyMonitoringList;
	}

	public void setStateAgentEmptyMonitoringList(List<EstimatesDtlBean> stateAgentEmptyMonitoringList) {
		this.stateAgentEmptyMonitoringList = stateAgentEmptyMonitoringList;
	}


	public String getErrorMsg() {
		return errorMsg;
	}
	
	public void setErrorMsg(String errorMsg) {
		this.errorMsg = errorMsg;
	}


	public String getJournalNo() {
		return journalNo;
	}


	public void setJournalNo(String journalNo) {
		this.journalNo = journalNo;
	}
	

    List<EstimatesDtlBean> portWiseBunkerConsumptionVSLFO;
    List<EstimatesDtlBean> portWiseBunkerConsumptionLSMGO;
    List<EstimatesDtlBean> portWiseCharterHireCost; 

	public List<EstimatesDtlBean> getPortWiseBunkerConsumptionVSLFO() {
		return portWiseBunkerConsumptionVSLFO;
	}


	public void setPortWiseBunkerConsumptionVSLFO(List<EstimatesDtlBean> portWiseBunkerConsumptionVSLFO) {
		this.portWiseBunkerConsumptionVSLFO = portWiseBunkerConsumptionVSLFO;
	}


	public List<EstimatesDtlBean> getPortWiseBunkerConsumptionLSMGO() {
		return portWiseBunkerConsumptionLSMGO;
	}


	public void setPortWiseBunkerConsumptionLSMGO(List<EstimatesDtlBean> portWiseBunkerConsumptionLSMGO) {
		this.portWiseBunkerConsumptionLSMGO = portWiseBunkerConsumptionLSMGO;
	}


	public List<EstimatesDtlBean> getPortWiseCharterHireCost() {
		return portWiseCharterHireCost;
	}


	public void setPortWiseCharterHireCost(List<EstimatesDtlBean> portWiseCharterHireCost) {
		this.portWiseCharterHireCost = portWiseCharterHireCost;
	}

}