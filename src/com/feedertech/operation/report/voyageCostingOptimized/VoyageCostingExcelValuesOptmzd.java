package com.feedertech.operation.report.voyageCostingOptimized;

public class VoyageCostingExcelValuesOptmzd{

	private static final long serialVersionUID = 1L;
	
	String vessel = "";
	String voyage = "";
	String vesselCode = "";
	Double totalActualVoyageDays = 0.0;
	Double totalproformaVoyDays = 0.0;
	String actualVoyDays = "";
	String commenceDate = "";
	String completionDate = "";
	String vesselReturned = "";

	double offhire_fo_rate=0.0;
	double offhire_do_rate=0.0;
	double offhire_bunkerclaim=0.0;
	double charterHireCost = 0.0;
	double opeartionalCost = 0.0;
	String charerHireCostPerDay = "";
	double JvCharterHire = 0.0;
	double clamount = 0.0;
	double awrpamount = 0.0;
	double ewriamount = 0.0;
	double kramount = 0.0;
	double lohamount = 0.0;
	double Agamount =0.0;
	double Cbamount =0.0;
	double miscamount =0.0;	
	double reeferAllowanceAmount = 0.0;
	double ewriProformaamount = 0.0;
	double clamountProforma = 0.0;
	double awrpamountProforma = 0.0;
	double kramountProforma = 0.0;
	double lohamountProforma = 0.0;
	double AgamountProforma =0.0;
	double CbamountProforma =0.0;
	double miscamountProforma =0.0;	
	double reeferAllowanceProforma = 0.0;

	double DOCON = 0.0;
	double DOLSCON = 0.0;
	double DORATE = 0.0;
	double FOCONS = 0.0;
	double FOLSCONS = 0.0;
	double FOHSCONS = 0.0;
	double FOVLSCONS = 0.0;
	double FORATE = 0.0;
	double hFo_Opening_Stock = 0.0;
	double hGo_Opening_Stock = 0.0;
	double hFo_Closing_Stock = 0.0;
	double hGo_Closing_Stock = 0.0;
	double fo_supply = 0.0;
	double go_supply = 0.0;
	double temp = 0.0;
	double temp1 = 0.0;
	double go_Closing_Stock_rate = 0.0;
	double fo_closing_Stock_rate = 0.0;
	double OnHireDays = 0.0;
	double hFoLS_Opening_Stock = 0.0;
	double hFoHS_Opening_Stock = 0.0;
	double hFoVLS_Opening_Stock = 0.0;
	double hGoLS_Opening_Stock = 0.0;
	double hFoLS_Closing_Stock = 0.0;
	double hFoHS_Closing_Stock = 0.0;
	double hFoVLS_Closing_Stock = 0.0;
	double hGoLS_Closing_Stock = 0.0;
	double foVLS_closing_Stock_rate = 0.0;
	double goLS_Closing_Stock_rate = 0.0;
	
	
	public String getVessel() {
		return vessel;
	}

	public void setVessel(String vessel) {
		this.vessel = vessel;
	}

	public String getVoyage() {
		return voyage;
	}

	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}

	public String getVesselCode() {
		return vesselCode;
	}

	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}

	public Double getTotalActualVoyageDays() {
		return totalActualVoyageDays;
	}

	public void setTotalActualVoyageDays(Double totalActualVoyageDays) {
		this.totalActualVoyageDays = totalActualVoyageDays;
	}

	public Double getTotalproformaVoyDays() {
		return totalproformaVoyDays;
	}

	public void setTotalproformaVoyDays(Double totalproformaVoyDays) {
		this.totalproformaVoyDays = totalproformaVoyDays;
	}

	public double getDOCON() {
		return DOCON;
	}

	public void setDOCON(double dOCON) {
		DOCON = dOCON;
	}

	public double getDOLSCON() {
		return DOLSCON;
	}

	public void setDOLSCON(double dOLSCON) {
		DOLSCON = dOLSCON;
	}

	public double getDORATE() {
		return DORATE;
	}

	public void setDORATE(double dORATE) {
		DORATE = dORATE;
	}

	public double getFOCONS() {
		return FOCONS;
	}

	public void setFOCONS(double fOCONS) {
		FOCONS = fOCONS;
	}

	public double getFOLSCONS() {
		return FOLSCONS;
	}

	public void setFOLSCONS(double fOLSCONS) {
		FOLSCONS = fOLSCONS;
	}

	public double getFOHSCONS() {
		return FOHSCONS;
	}

	public void setFOHSCONS(double fOHSCONS) {
		FOHSCONS = fOHSCONS;
	}

	public double getFOVLSCONS() {
		return FOVLSCONS;
	}

	public void setFOVLSCONS(double fOVLSCONS) {
		FOVLSCONS = fOVLSCONS;
	}

	public double getFORATE() {
		return FORATE;
	}

	public void setFORATE(double fORATE) {
		FORATE = fORATE;
	}

	public double gethFo_Opening_Stock() {
		return hFo_Opening_Stock;
	}

	public void sethFo_Opening_Stock(double hFo_Opening_Stock) {
		this.hFo_Opening_Stock = hFo_Opening_Stock;
	}

	public double gethGo_Opening_Stock() {
		return hGo_Opening_Stock;
	}

	public void sethGo_Opening_Stock(double hGo_Opening_Stock) {
		this.hGo_Opening_Stock = hGo_Opening_Stock;
	}

	public double gethFo_Closing_Stock() {
		return hFo_Closing_Stock;
	}

	public void sethFo_Closing_Stock(double hFo_Closing_Stock) {
		this.hFo_Closing_Stock = hFo_Closing_Stock;
	}

	public double gethGo_Closing_Stock() {
		return hGo_Closing_Stock;
	}

	public void sethGo_Closing_Stock(double hGo_Closing_Stock) {
		this.hGo_Closing_Stock = hGo_Closing_Stock;
	}

	public double getFo_supply() {
		return fo_supply;
	}

	public void setFo_supply(double fo_supply) {
		this.fo_supply = fo_supply;
	}

	public double getGo_supply() {
		return go_supply;
	}

	public void setGo_supply(double go_supply) {
		this.go_supply = go_supply;
	}

	public double getTemp() {
		return temp;
	}

	public void setTemp(double temp) {
		this.temp = temp;
	}

	public double getTemp1() {
		return temp1;
	}

	public void setTemp1(double temp1) {
		this.temp1 = temp1;
	}

	public double getGo_Closing_Stock_rate() {
		return go_Closing_Stock_rate;
	}

	public void setGo_Closing_Stock_rate(double go_Closing_Stock_rate) {
		this.go_Closing_Stock_rate = go_Closing_Stock_rate;
	}

	public double getFo_closing_Stock_rate() {
		return fo_closing_Stock_rate;
	}

	public void setFo_closing_Stock_rate(double fo_closing_Stock_rate) {
		this.fo_closing_Stock_rate = fo_closing_Stock_rate;
	}

	public double getOnHireDays() {
		return OnHireDays;
	}

	public void setOnHireDays(double onHireDays) {
		OnHireDays = onHireDays;
	}

	public double gethFoLS_Opening_Stock() {
		return hFoLS_Opening_Stock;
	}

	public void sethFoLS_Opening_Stock(double hFoLS_Opening_Stock) {
		this.hFoLS_Opening_Stock = hFoLS_Opening_Stock;
	}

	public double gethFoHS_Opening_Stock() {
		return hFoHS_Opening_Stock;
	}

	public void sethFoHS_Opening_Stock(double hFoHS_Opening_Stock) {
		this.hFoHS_Opening_Stock = hFoHS_Opening_Stock;
	}

	public double gethFoVLS_Opening_Stock() {
		return hFoVLS_Opening_Stock;
	}

	public void sethFoVLS_Opening_Stock(double hFoVLS_Opening_Stock) {
		this.hFoVLS_Opening_Stock = hFoVLS_Opening_Stock;
	}

	public double gethGoLS_Opening_Stock() {
		return hGoLS_Opening_Stock;
	}

	public void sethGoLS_Opening_Stock(double hGoLS_Opening_Stock) {
		this.hGoLS_Opening_Stock = hGoLS_Opening_Stock;
	}

	public double gethFoLS_Closing_Stock() {
		return hFoLS_Closing_Stock;
	}

	public void sethFoLS_Closing_Stock(double hFoLS_Closing_Stock) {
		this.hFoLS_Closing_Stock = hFoLS_Closing_Stock;
	}

	public double gethFoHS_Closing_Stock() {
		return hFoHS_Closing_Stock;
	}

	public void sethFoHS_Closing_Stock(double hFoHS_Closing_Stock) {
		this.hFoHS_Closing_Stock = hFoHS_Closing_Stock;
	}

	public double gethFoVLS_Closing_Stock() {
		return hFoVLS_Closing_Stock;
	}

	public void sethFoVLS_Closing_Stock(double hFoVLS_Closing_Stock) {
		this.hFoVLS_Closing_Stock = hFoVLS_Closing_Stock;
	}

	public double gethGoLS_Closing_Stock() {
		return hGoLS_Closing_Stock;
	}

	public void sethGoLS_Closing_Stock(double hGoLS_Closing_Stock) {
		this.hGoLS_Closing_Stock = hGoLS_Closing_Stock;
	}

	public double getFoVLS_closing_Stock_rate() {
		return foVLS_closing_Stock_rate;
	}

	public void setFoVLS_closing_Stock_rate(double foVLS_closing_Stock_rate) {
		this.foVLS_closing_Stock_rate = foVLS_closing_Stock_rate;
	}

	public double getGoLS_Closing_Stock_rate() {
		return goLS_Closing_Stock_rate;
	}

	public void setGoLS_Closing_Stock_rate(double goLS_Closing_Stock_rate) {
		this.goLS_Closing_Stock_rate = goLS_Closing_Stock_rate;
	}

	public String getVesselReturned() {
		return vesselReturned;
	}

	public void setVesselReturned(String vesselReturned) {
		this.vesselReturned = vesselReturned;
	}

	public double getOffhire_fo_rate() {
		return offhire_fo_rate;
	}

	public void setOffhire_fo_rate(double offhire_fo_rate) {
		this.offhire_fo_rate = offhire_fo_rate;
	}

	public double getOffhire_do_rate() {
		return offhire_do_rate;
	}

	public void setOffhire_do_rate(double offhire_do_rate) {
		this.offhire_do_rate = offhire_do_rate;
	}

	public double getOffhire_bunkerclaim() {
		return offhire_bunkerclaim;
	}

	public void setOffhire_bunkerclaim(double offhire_bunkerclaim) {
		this.offhire_bunkerclaim = offhire_bunkerclaim;
	}

	public double getCharterHireCost() {
		return charterHireCost;
	}

	public void setCharterHireCost(double charterHireCost) {
		this.charterHireCost = charterHireCost;
	}

	public double getOpeartionalCost() {
		return opeartionalCost;
	}

	public void setOpeartionalCost(double opeartionalCost) {
		this.opeartionalCost = opeartionalCost;
	}

	public String getCharerHireCostPerDay() {
		return charerHireCostPerDay;
	}

	public void setCharerHireCostPerDay(String charerHireCostPerDay) {
		this.charerHireCostPerDay = charerHireCostPerDay;
	}

	public double getJvCharterHire() {
		return JvCharterHire;
	}

	public void setJvCharterHire(double jvCharterHire) {
		JvCharterHire = jvCharterHire;
	}

	public double getClamount() {
		return clamount;
	}

	public void setClamount(double clamount) {
		this.clamount = clamount;
	}

	public double getAwrpamount() {
		return awrpamount;
	}

	public void setAwrpamount(double awrpamount) {
		this.awrpamount = awrpamount;
	}

	public double getEwriamount() {
		return ewriamount;
	}

	public void setEwriamount(double ewriamount) {
		this.ewriamount = ewriamount;
	}

	public double getKramount() {
		return kramount;
	}

	public void setKramount(double kramount) {
		this.kramount = kramount;
	}

	public double getLohamount() {
		return lohamount;
	}

	public void setLohamount(double lohamount) {
		this.lohamount = lohamount;
	}

	public double getAgamount() {
		return Agamount;
	}

	public void setAgamount(double agamount) {
		Agamount = agamount;
	}

	public double getCbamount() {
		return Cbamount;
	}

	public void setCbamount(double cbamount) {
		Cbamount = cbamount;
	}

	public double getMiscamount() {
		return miscamount;
	}

	public void setMiscamount(double miscamount) {
		this.miscamount = miscamount;
	}

	public double getEwriProformaamount() {
		return ewriProformaamount;
	}

	public void setEwriProformaamount(double ewriProformaamount) {
		this.ewriProformaamount = ewriProformaamount;
	}

	public double getClamountProforma() {
		return clamountProforma;
	}

	public void setClamountProforma(double clamountProforma) {
		this.clamountProforma = clamountProforma;
	}

	public double getAwrpamountProforma() {
		return awrpamountProforma;
	}

	public void setAwrpamountProforma(double awrpamountProforma) {
		this.awrpamountProforma = awrpamountProforma;
	}

	public double getKramountProforma() {
		return kramountProforma;
	}

	public void setKramountProforma(double kramountProforma) {
		this.kramountProforma = kramountProforma;
	}

	public double getLohamountProforma() {
		return lohamountProforma;
	}

	public void setLohamountProforma(double lohamountProforma) {
		this.lohamountProforma = lohamountProforma;
	}

	public double getAgamountProforma() {
		return AgamountProforma;
	}

	public void setAgamountProforma(double agamountProforma) {
		AgamountProforma = agamountProforma;
	}

	public double getCbamountProforma() {
		return CbamountProforma;
	}

	public void setCbamountProforma(double cbamountProforma) {
		CbamountProforma = cbamountProforma;
	}

	public double getMiscamountProforma() {
		return miscamountProforma;
	}

	public void setMiscamountProforma(double miscamountProforma) {
		this.miscamountProforma = miscamountProforma;
	}

	public String getCommenceDate() {
		return commenceDate;
	}

	public void setCommenceDate(String commenceDate) {
		this.commenceDate = commenceDate;
	}

	public String getCompletionDate() {
		return completionDate;
	}

	public void setCompletionDate(String completionDate) {
		this.completionDate = completionDate;
	}

	public String getActualVoyDays() {
		return actualVoyDays;
	}

	public void setActualVoyDays(String actualVoyDays) {
		this.actualVoyDays = actualVoyDays;
	}

	double ittTotal = 0.0;
	double bargingTotal = 0.0;
	double lashUnlashTotal = 0.0;
	double dardanellesTotal = 0.0;
	double portChangeChargeTotal = 0.0;
	double suezCanalTransitChargesTotal = 0.0;
	double reStowCostTotal = 0.0;
	double reeferCostTotal = 0.0;
	double hazardousSurchargeCostTotal = 0.0;
	double lashingUnlashingCostTotal = 0.0;
	double ittCostTotal = 0.0;
	double othersCostTotal = 0.0;

	public double getIttTotal() {
		return ittTotal;
	}

	public void setIttTotal(double ittTotal) {
		this.ittTotal = ittTotal;
	}

	public double getBargingTotal() {
		return bargingTotal;
	}

	public void setBargingTotal(double bargingTotal) {
		this.bargingTotal = bargingTotal;
	}

	public double getLashUnlashTotal() {
		return lashUnlashTotal;
	}

	public void setLashUnlashTotal(double lashUnlashTotal) {
		this.lashUnlashTotal = lashUnlashTotal;
	}

	public double getDardanellesTotal() {
		return dardanellesTotal;
	}

	public void setDardanellesTotal(double dardanellesTotal) {
		this.dardanellesTotal = dardanellesTotal;
	}

	public double getPortChangeChargeTotal() {
		return portChangeChargeTotal;
	}

	public void setPortChangeChargeTotal(double portChangeChargeTotal) {
		this.portChangeChargeTotal = portChangeChargeTotal;
	}

	public double getSuezCanalTransitChargesTotal() {
		return suezCanalTransitChargesTotal;
	}

	public void setSuezCanalTransitChargesTotal(double suezCanalTransitChargesTotal) {
		this.suezCanalTransitChargesTotal = suezCanalTransitChargesTotal;
	}

	public double getReStowCostTotal() {
		return reStowCostTotal;
	}

	public void setReStowCostTotal(double reStowCostTotal) {
		this.reStowCostTotal = reStowCostTotal;
	}

	public double getReeferCostTotal() {
		return reeferCostTotal;
	}

	public void setReeferCostTotal(double reeferCostTotal) {
		this.reeferCostTotal = reeferCostTotal;
	}

	public double getHazardousSurchargeCostTotal() {
		return hazardousSurchargeCostTotal;
	}

	public void setHazardousSurchargeCostTotal(double hazardousSurchargeCostTotal) {
		this.hazardousSurchargeCostTotal = hazardousSurchargeCostTotal;
	}

	public double getLashingUnlashingCostTotal() {
		return lashingUnlashingCostTotal;
	}

	public void setLashingUnlashingCostTotal(double lashingUnlashingCostTotal) {
		this.lashingUnlashingCostTotal = lashingUnlashingCostTotal;
	}

	public double getIttCostTotal() {
		return ittCostTotal;
	}

	public void setIttCostTotal(double ittCostTotal) {
		this.ittCostTotal = ittCostTotal;
	}

	public double getOthersCostTotal() {
		return othersCostTotal;
	}

	public void setOthersCostTotal(double othersCostTotal) {
		this.othersCostTotal = othersCostTotal;
	}
	
	double reStowCostBudgetedTotal = 0.0;
	double ittCostBudgetedTotal = 0.0;

	public double getReStowCostBudgetedTotal() {
		return reStowCostBudgetedTotal;
	}

	public void setReStowCostBudgetedTotal(double reStowCostBudgetedTotal) {
		this.reStowCostBudgetedTotal = reStowCostBudgetedTotal;
	}

	public double getIttCostBudgetedTotal() {
		return ittCostBudgetedTotal;
	}

	public void setIttCostBudgetedTotal(double ittCostBudgetedTotal) {
		this.ittCostBudgetedTotal = ittCostBudgetedTotal;
	}
	
	double offhire_fo_vls_rate = 0.0;
	double offhire_do_ls_rate = 0.0;

	public double getOffhire_fo_vls_rate() {
		return offhire_fo_vls_rate;
	}

	public void setOffhire_fo_vls_rate(double offhire_fo_vls_rate) {
		this.offhire_fo_vls_rate = offhire_fo_vls_rate;
	}

	public double getOffhire_do_ls_rate() {
		return offhire_do_ls_rate;
	}

	public void setOffhire_do_ls_rate(double offhire_do_ls_rate) {
		this.offhire_do_ls_rate = offhire_do_ls_rate;
	}
	
	double etsEmissionTradingSchemeTotal = 0.0;

	public double getEtsEmissionTradingSchemeTotal() {
		return etsEmissionTradingSchemeTotal;
	}

	public void setEtsEmissionTradingSchemeTotal(double etsEmissionTradingSchemeTotal) {
		this.etsEmissionTradingSchemeTotal = etsEmissionTradingSchemeTotal;
	}
	
	private Integer serialNo;

	public Integer getSerialNo() {
		return serialNo;
	}

	public void setSerialNo(Integer serialNo) {
		this.serialNo = serialNo;
	}
	
	double stateAgentEmptyMonitoringTotal = 0.0;

	double tsCostPrivateVendorTotal = 0.0;

	public double getTsCostPrivateVendorTotal() {
		return tsCostPrivateVendorTotal;
	}

	public void setTsCostPrivateVendorTotal(double tsCostPrivateVendorTotal) {
		this.tsCostPrivateVendorTotal = tsCostPrivateVendorTotal;
	}

	public double getStateAgentEmptyMonitoringTotal() {
		return stateAgentEmptyMonitoringTotal;
	}

	public void setStateAgentEmptyMonitoringTotal(double stateAgentEmptyMonitoringTotal) {
		this.stateAgentEmptyMonitoringTotal = stateAgentEmptyMonitoringTotal;
	}

	public double getReeferAllowanceAmount() {
		return reeferAllowanceAmount;
	}

	public void setReeferAllowanceAmount(double reeferAllowanceAmount) {
		this.reeferAllowanceAmount = reeferAllowanceAmount;
	}

	public double getReeferAllowanceProforma() {
		return reeferAllowanceProforma;
	}

	public void setReeferAllowanceProforma(double reeferAllowanceProforma) {
		this.reeferAllowanceProforma = reeferAllowanceProforma;
	}
	
}