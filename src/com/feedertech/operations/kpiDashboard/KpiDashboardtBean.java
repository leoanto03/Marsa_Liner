package com.feedertech.operations.kpiDashboard;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "VESSEL_ARRIVAL_HDR", formCode = "F0117")
public class KpiDashboardtBean {
	
	
	 
	private String waitingfromDate;
	private String waitingtoDate;
	private String prodfromDate;
	private String prodtoDate; 
	private String service;
	private String waitingService;
	private String prodService;
	private String bunkerfromDate;
	private String bunkertoDate; 
	private String bunkerService;
	
	private String voyage_no;
	private String dep_port;
	private Double lsmgo_cons;
	private Double fovls_cons;
	private Double go_cons;
	private Double fohs_cons;
	private String weekno;
	private Integer quarterpart;
	private String monthd;
	private Integer dep_seq;
	private String dep_date;
	private String arr_port;
	private Integer arr_seq;
	private String vessel_arrived_harbour;
	private String sector_id;
	private String charterCost;
	private String completiondate;
 	private Double proforma_cons;
 	private Double proforma_fo_cons;
 	private Double proforma_go_cons;
 	private Double proforma_fovls_cons;
 	private Double proforma_lsmgo_cons;
	
	
	
	
	public Double getProforma_fo_cons() {
		return proforma_fo_cons;
	}

	public void setProforma_fo_cons(Double proforma_fo_cons) {
		this.proforma_fo_cons = proforma_fo_cons;
	}

	public Double getProforma_go_cons() {
		return proforma_go_cons;
	}

	public void setProforma_go_cons(Double proforma_go_cons) {
		this.proforma_go_cons = proforma_go_cons;
	}

	public Double getProforma_fovls_cons() {
		return proforma_fovls_cons;
	}

	public void setProforma_fovls_cons(Double proforma_fovls_cons) {
		this.proforma_fovls_cons = proforma_fovls_cons;
	}

	public Double getProforma_lsmgo_cons() {
		return proforma_lsmgo_cons;
	}

	public void setProforma_lsmgo_cons(Double proforma_lsmgo_cons) {
		this.proforma_lsmgo_cons = proforma_lsmgo_cons;
	}
	private String charterfromDate;
	private String chartertoDate;
	private String portfromDate;
	private String porttoDate; 
	private String miscfromDate;
	private String misctoDate;
	private String charterService;
	private String portService;
	private String miscService; 
	private Integer charterHire; 
	private Integer proformaCharterCost;
	private Integer portCost;
	private Integer proformaPortCost;
	private Integer miscCost;
	private Integer proformaMiscCost;
	
	private String bunkerVessel;
	private String bunkerVoyage;			
	private String  charterVessel;
	private String charterVoyage;
	private String portVessel;
	private String portVoyage;
	private String miscVessel;
	private String miscVoyage;
	
	
	private String portCode;
	private String fromDate;
	private String toDate; 
	private String anchored; 
	private double portStay; 
 	private Integer totalMoves;
	private Integer totalTeus;
	private double berthingDelay1;
	private double berthStay;
	private double idlePostTime;
	private double idleBerth;
	private double berthProd;
	private String voyageCode;
	private String bunkerPort;
	private Integer lowSulphur;
	private Integer highSulphur;
	private Integer mgoSulphur;
	private Integer mgoHighSulphur;
	private Integer mopsSulphur;
	
	private Integer ittCharges;
	private Integer bargingFee;
	private Integer lashAndunlashChrg;
	private Integer dardanellesCharges;
	private Integer portChangeChrg;
	private Integer suezCanalCharges;
	private Integer restowCost;
	private Integer reeferCost;
	private Integer hazardousSurCost;
	private Integer lashAndunlashCost;
	private Integer ittCost;
 	private Integer agencyCost;
	 
	private double fohsCost;
	private double goCost;
	private double fovlsCost;
	private double lsmgoCost;
	private double proformaFoCost;
	private double proformaGoCost;
	private double proformaFovlsCost;
	private double proformaLsmgoCost;

 
	public Double getProforma_cons() {
		return proforma_cons;
	}

	public void setProforma_cons(Double proforma_cons) {
		this.proforma_cons = proforma_cons;
	}

	public Integer getAgencyCost() {
		return agencyCost;
	}

	public void setAgencyCost(Integer agencyCost) {
		this.agencyCost = agencyCost;
	}

	public Integer getIttCharges() {
		return ittCharges;
	}

	public void setIttCharges(Integer ittCharges) {
		this.ittCharges = ittCharges;
	}

	public Integer getBargingFee() {
		return bargingFee;
	}

	public void setBargingFee(Integer bargingFee) {
		this.bargingFee = bargingFee;
	}

	public Integer getLashAndunlashChrg() {
		return lashAndunlashChrg;
	}

	public void setLashAndunlashChrg(Integer lashAndunlashChrg) {
		this.lashAndunlashChrg = lashAndunlashChrg;
	}

	public Integer getDardanellesCharges() {
		return dardanellesCharges;
	}

	public void setDardanellesCharges(Integer dardanellesCharges) {
		this.dardanellesCharges = dardanellesCharges;
	}

	public Integer getPortChangeChrg() {
		return portChangeChrg;
	}

	public void setPortChangeChrg(Integer portChangeChrg) {
		this.portChangeChrg = portChangeChrg;
	}

	public Integer getSuezCanalCharges() {
		return suezCanalCharges;
	}

	public void setSuezCanalCharges(Integer suezCanalCharges) {
		this.suezCanalCharges = suezCanalCharges;
	}

	public Integer getRestowCost() {
		return restowCost;
	}

	public void setRestowCost(Integer restowCost) {
		this.restowCost = restowCost;
	}

	public Integer getReeferCost() {
		return reeferCost;
	}

	public void setReeferCost(Integer reeferCost) {
		this.reeferCost = reeferCost;
	}

	public Integer getHazardousSurCost() {
		return hazardousSurCost;
	}

	public void setHazardousSurCost(Integer hazardousSurCost) {
		this.hazardousSurCost = hazardousSurCost;
	}

	public Integer getLashAndunlashCost() {
		return lashAndunlashCost;
	}

	public void setLashAndunlashCost(Integer lashAndunlashCost) {
		this.lashAndunlashCost = lashAndunlashCost;
	}

	public Integer getIttCost() {
		return ittCost;
	}

	public void setIttCost(Integer ittCost) {
		this.ittCost = ittCost;
	}

	public Integer getLowSulphur() {
		return lowSulphur;
	}

	public void setLowSulphur(Integer lowSulphur) {
		this.lowSulphur = lowSulphur;
	}

	public Integer getHighSulphur() {
		return highSulphur;
	}

	public void setHighSulphur(Integer highSulphur) {
		this.highSulphur = highSulphur;
	}

	public Integer getMgoSulphur() {
		return mgoSulphur;
	}

	public void setMgoSulphur(Integer mgoSulphur) {
		this.mgoSulphur = mgoSulphur;
	}

	public Integer getMgoHighSulphur() {
		return mgoHighSulphur;
	}

	public void setMgoHighSulphur(Integer mgoHighSulphur) {
		this.mgoHighSulphur = mgoHighSulphur;
	}

	public Integer getMopsSulphur() {
		return mopsSulphur;
	}

	public void setMopsSulphur(Integer mopsSulphur) {
		this.mopsSulphur = mopsSulphur;
	}

	 

	public String getBunkerPort() {
		return bunkerPort;
	}

	public void setBunkerPort(String bunkerPort) {
		this.bunkerPort = bunkerPort;
	}

	public String getVoyageCode() {
		return voyageCode;
	}

	public void setVoyageCode(String voyageCode) {
		this.voyageCode = voyageCode;
	}

	public double getBerthingDelay1() {
		return berthingDelay1;
	}

	public void setBerthingDelay1(double berthingDelay1) {
		this.berthingDelay1 = berthingDelay1;
	}

	public double getBerthStay() {
		return berthStay;
	}

	public void setBerthStay(double berthStay) {
		this.berthStay = berthStay;
	}

	public double getIdlePostTime() {
		return idlePostTime;
	}

	public void setIdlePostTime(double idlePostTime) {
		this.idlePostTime = idlePostTime;
	}

	public double getIdleBerth() {
		return idleBerth;
	}

	public void setIdleBerth(double idleBerth) {
		this.idleBerth = idleBerth;
	}

	public double getBerthProd() {
		return berthProd;
	}

	public void setBerthProd(double berthProd) {
		this.berthProd = berthProd;
	}

	public String getCharterCost() {
		return charterCost;
	}

	public void setCharterCost(String charterCost) {
		this.charterCost = charterCost;
	}

	public String getCompletiondate() {
		return completiondate;
	}

	public void setCompletiondate(String completiondate) {
		this.completiondate = completiondate;
	}

	public String getSector_id() {
		return sector_id;
	}

	public void setSector_id(String sector_id) {
		this.sector_id = sector_id;
	}

	public Integer getDep_seq() {
		return dep_seq;
	}

	public void setDep_seq(Integer dep_seq) {
		this.dep_seq = dep_seq;
	}

	public String getDep_date() {
		return dep_date;
	}

	public void setDep_date(String dep_date) {
		this.dep_date = dep_date;
	}

	public String getArr_port() {
		return arr_port;
	}

	public void setArr_port(String arr_port) {
		this.arr_port = arr_port;
	}

	public Integer getArr_seq() {
		return arr_seq;
	}

	public void setArr_seq(Integer arr_seq) {
		this.arr_seq = arr_seq;
	}

	public String getVessel_arrived_harbour() {
		return vessel_arrived_harbour;
	}

	public void setVessel_arrived_harbour(String vessel_arrived_harbour) {
		this.vessel_arrived_harbour = vessel_arrived_harbour;
	}

	public String getBunkerVessel() {
		return bunkerVessel;
	}

	public void setBunkerVessel(String bunkerVessel) {
		this.bunkerVessel = bunkerVessel;
	}

	public String getBunkerVoyage() {
		return bunkerVoyage;
	}

	public void setBunkerVoyage(String bunkerVoyage) {
		this.bunkerVoyage = bunkerVoyage;
	}

	public String getCharterVessel() {
		return charterVessel;
	}

	public void setCharterVessel(String charterVessel) {
		this.charterVessel = charterVessel;
	}

	public String getCharterVoyage() {
		return charterVoyage;
	}

	public void setCharterVoyage(String charterVoyage) {
		this.charterVoyage = charterVoyage;
	}

	public String getPortVessel() {
		return portVessel;
	}

	public void setPortVessel(String portVessel) {
		this.portVessel = portVessel;
	}

	public String getPortVoyage() {
		return portVoyage;
	}

	public void setPortVoyage(String portVoyage) {
		this.portVoyage = portVoyage;
	}

	public String getMiscVessel() {
		return miscVessel;
	}

	public void setMiscVessel(String miscVessel) {
		this.miscVessel = miscVessel;
	}

	public String getMiscVoyage() {
		return miscVoyage;
	}

	public void setMiscVoyage(String miscVoyage) {
		this.miscVoyage = miscVoyage;
	}

	public Integer getPortCost() {
		return portCost;
	}

	public void setPortCost(Integer portCost) {
		this.portCost = portCost;
	}

	public Integer getMiscCost() {
		return miscCost;
	}

	public void setMiscCost(Integer miscCost) {
		this.miscCost = miscCost;
	}

	public String getCharterService() {
		return charterService;
	}

	public void setCharterService(String charterService) {
		this.charterService = charterService;
	}

	public String getPortService() {
		return portService;
	}

	public void setPortService(String portService) {
		this.portService = portService;
	}

	public String getMiscService() {
		return miscService;
	}

	public void setMiscService(String miscService) {
		this.miscService = miscService;
	}

	public String getCharterfromDate() {
		return charterfromDate;
	}

	public void setCharterfromDate(String charterfromDate) {
		this.charterfromDate = charterfromDate;
	}

	public String getChartertoDate() {
		return chartertoDate;
	}

	public void setChartertoDate(String chartertoDate) {
		this.chartertoDate = chartertoDate;
	}

	public String getPortfromDate() {
		return portfromDate;
	}

	public void setPortfromDate(String portfromDate) {
		this.portfromDate = portfromDate;
	}

	public String getPorttoDate() {
		return porttoDate;
	}

	public void setPorttoDate(String porttoDate) {
		this.porttoDate = porttoDate;
	}

	public String getMiscfromDate() {
		return miscfromDate;
	}

	public void setMiscfromDate(String miscfromDate) {
		this.miscfromDate = miscfromDate;
	}

	public String getMisctoDate() {
		return misctoDate;
	}

	public void setMisctoDate(String misctoDate) {
		this.misctoDate = misctoDate;
	}

	public Integer getCharterHire() {
		return charterHire;
	}

	public void setCharterHire(Integer charterHire) {
		this.charterHire = charterHire;
	}

	public String getMonthd() {
		return monthd;
	}

	public void setMonthd(String monthd) {
		this.monthd = monthd;
	}

	public Double getLsmgo_cons() {
		return lsmgo_cons;
	}

	public void setLsmgo_cons(Double lsmgo_cons) {
		this.lsmgo_cons = lsmgo_cons;
	}

	public Double getFovls_cons() {
		return fovls_cons;
	}

	public void setFovls_cons(Double fovls_cons) {
		this.fovls_cons = fovls_cons;
	}

	public Double getGo_cons() {
		return go_cons;
	}

	public void setGo_cons(Double go_cons) {
		this.go_cons = go_cons;
	}

	public Double getFohs_cons() {
		return fohs_cons;
	}

	public void setFohs_cons(Double fohs_cons) {
		this.fohs_cons = fohs_cons;
	}

	public String getWeekno() {
		return weekno;
	}

	public void setWeekno(String weekno) {
		this.weekno = weekno;
	}

	public Integer getQuarterpart() {
		return quarterpart;
	}

	public void setQuarterpart(Integer quarterpart) {
		this.quarterpart = quarterpart;
	}

	public String getVoyage_no() {
		return voyage_no;
	}

	public void setVoyage_no(String voyage_no) {
		this.voyage_no = voyage_no;
	}

	public String getDep_port() {
		return dep_port;
	}

	public void setDep_port(String dep_port) {
		this.dep_port = dep_port;
	}
 

	public String getBunkerfromDate() {
		return bunkerfromDate;
	}

	public void setBunkerfromDate(String bunkerfromDate) {
		this.bunkerfromDate = bunkerfromDate;
	}

	public String getBunkertoDate() {
		return bunkertoDate;
	}

	public void setBunkertoDate(String bunkertoDate) {
		this.bunkertoDate = bunkertoDate;
	}

	public String getBunkerService() {
		return bunkerService;
	}

	public void setBunkerService(String bunkerService) {
		this.bunkerService = bunkerService;
	}

	public String getWaitingfromDate() {
		return waitingfromDate;
	}

	public void setWaitingfromDate(String waitingfromDate) {
		this.waitingfromDate = waitingfromDate;
	}

	public String getWaitingtoDate() {
		return waitingtoDate;
	}

	public void setWaitingtoDate(String waitingtoDate) {
		this.waitingtoDate = waitingtoDate;
	}

	public String getProdfromDate() {
		return prodfromDate;
	}

	public void setProdfromDate(String prodfromDate) {
		this.prodfromDate = prodfromDate;
	}

	public String getProdtoDate() {
		return prodtoDate;
	}

	public void setProdtoDate(String prodtoDate) {
		this.prodtoDate = prodtoDate;
	}
  

	public String getWaitingService() {
		return waitingService;
	}

	public void setWaitingService(String waitingService) {
		this.waitingService = waitingService;
	}

	public String getProdService() {
		return prodService;
	}

	public void setProdService(String prodService) {
		this.prodService = prodService;
	}
 
  
	public Integer getTotalTeus() {
		return totalTeus;
	}

	public void setTotalTeus(Integer totalTeus) {
		this.totalTeus = totalTeus;
	} 
 	private boolean isEdit = false;
	  

	public void setEdit(boolean isEdit) {
		this.isEdit = isEdit;
	}
   
	 
	@AuditLoggable(fieldName = "to_port", displayName = "Port")
	public String getPortCode() {
		return portCode;
	}

	public void setPortCode(String portCode) {
		this.portCode = portCode;
	}

	 
	public boolean getIsEdit() {
		return isEdit;
	}

	public void setIsEdit(boolean isEdit) {
		this.isEdit = isEdit;
	}

	 

	public String getFromDate() {
		return fromDate;
	}

	public void setFromDate(String fromDate) {
		this.fromDate = fromDate;
	}

	public String getToDate() {
		return toDate;
	}

	public void setToDate(String toDate) {
		this.toDate = toDate;
	}

	 

	public String getAnchored() {
		return anchored;
	}

	public void setAnchored(String anchored) {
		this.anchored = anchored;
	}

	 

	

	public double getPortStay() {
		return portStay;
	}

	public void setPortStay(double portStay) {
		this.portStay = portStay;
	}

	 
	public String getService() {
		return service;
	}

	public void setService(String service) {
		this.service = service;
	}
  
	public Integer getTotalMoves() {
		return totalMoves;
	}

	public void setTotalMoves(Integer totalMoves) {
		this.totalMoves = totalMoves;
	}

	public Integer getProformaCharterCost() {
		return proformaCharterCost;
	}

	public void setProformaCharterCost(Integer proformaCharterCost) {
		this.proformaCharterCost = proformaCharterCost;
	}

	public Integer getProformaPortCost() {
		return proformaPortCost;
	}

	public void setProformaPortCost(Integer proformaPortCost) {
		this.proformaPortCost = proformaPortCost;
	}

	public Integer getProformaMiscCost() {
		return proformaMiscCost;
	}

	public void setProformaMiscCost(Integer proformaMiscCost) {
		this.proformaMiscCost = proformaMiscCost;
	} 

	public double getFohsCost() {
		return fohsCost;
	}

	public void setFohsCost(double fohsCost) {
		this.fohsCost = fohsCost;
	}

	public double getGoCost() {
		return goCost;
	}

	public void setGoCost(double goCost) {
		this.goCost = goCost;
	}

	public double getFovlsCost() {
		return fovlsCost;
	}

	public void setFovlsCost(double fovlsCost) {
		this.fovlsCost = fovlsCost;
	}

	public double getLsmgoCost() {
		return lsmgoCost;
	}

	public void setLsmgoCost(double lsmgoCost) {
		this.lsmgoCost = lsmgoCost;
	}

	public double getProformaFoCost() {
		return proformaFoCost;
	}

	public void setProformaFoCost(double proformaFoCost) {
		this.proformaFoCost = proformaFoCost;
	}

	public double getProformaGoCost() {
		return proformaGoCost;
	}

	public void setProformaGoCost(double proformaGoCost) {
		this.proformaGoCost = proformaGoCost;
	}

	public double getProformaFovlsCost() {
		return proformaFovlsCost;
	}

	public void setProformaFovlsCost(double proformaFovlsCost) {
		this.proformaFovlsCost = proformaFovlsCost;
	}

	public double getProformaLsmgoCost() {
		return proformaLsmgoCost;
	}

	public void setProformaLsmgoCost(double proformaLsmgoCost) {
		this.proformaLsmgoCost = proformaLsmgoCost;
	}


}
