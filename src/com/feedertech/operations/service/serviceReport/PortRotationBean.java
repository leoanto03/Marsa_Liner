package com.feedertech.operations.service.serviceReport;

import java.util.List;

public class PortRotationBean {

	private Integer serviceNo;
	private String serviceCode;	
	private boolean edit;	
	
	private String portName;
	private String voyageNo;
	private String vesselId;
	private String serviceName;
	private Integer colspanCount;
	
	private String vesselconDraft;
	
	private String sequence;
	private String port;
	private String nextvoyage;
	private List<PortRotationBean> portCodes;
	private List<PortRotationBean> proformadetails;
	private List<PortRotationBean> portcostlist;
	
	
	private String vessel_code;
	private double main_eng_cons;
	private double aux_eng_cons;
	
	private String created_by;
	private String created_dt;
	private String modified_by; 
	public String getCreated_by() {
		return created_by;
	}
	public void setCreated_by(String created_by) {
		this.created_by = created_by;
	}
	public String getCreated_dt() {
		return created_dt;
	}
	public void setCreated_dt(String created_dt) {
		this.created_dt = created_dt;
	}
	public String getModified_by() {
		return modified_by;
	}
	public void setModified_by(String modified_by) {
		this.modified_by = modified_by;
	}
	public String getModified_dt() {
		return modified_dt;
	}
	public void setModified_dt(String modified_dt) {
		this.modified_dt = modified_dt;
	}

	private String modified_dt;
	
	private List<PortRotationBean> getvesselconsumption;
	

	
	
	public String getPort() {
		return port;
	}
	public void setPort(String port) {
		this.port = port;
	}
	
	public List<PortRotationBean> getPortcode() {
		return portcode;
	}
	public void setPortcode(List<PortRotationBean> portcode) {
		this.portcode = portcode;
	}

	private double fuelCost;
	private double ewriCost;
	private double miscCost;
	private double totalCost;
	private double slotperTeus;
	private double ttlportCost;
	private double ttlportCostmanual;
	private double mdtonPort;
	private double ifotonPort;
	private double rvcharterHire;
	private double mgoport;
	private double ifoport;
	private double effectivecapacity;
	private double porttimeDays;
	private double distanceIn;
	private double speed;
	private String loa;
	private double dwt;
	private double grt;
	private double agencyFee;
	private double infobunkerpricejea;
	private double ifoatSea;
	private double ifoportidle;
	private double mgobunkerprice;
	private double mgoatsea;
	private double mgoportidle;
	private double rvbunkercost;
	private double crewbonus;
	private double clcover;
	private double suezcanaltool;
	private double daradanellesnbsb;
	
	private double guardCode;
	private double postCost;
	private double charterhireCost;
	private double bunkerCost;
	private double mdconsumptiontonport;
	private double ifoconsumptiontonSea;
	private double chireDays;
	private double mgosea;
	private double ifosea;
	private double nominalcapacity;
	private double seatimeDays;
	private double beam;
	private double draft;
	private double reefer;
	private double nrt;
	private double voyageDays;
	private double teusUtilization;
	
	private double mdrateperton;
	private double iforateperton;
	
	private String createdDate;
	private String empName;
	private double portCons;
	private double seaCons;
	private List<PortRotationBean>  portfromto;
	private String fromport;
	private String toport;
	private double distance;
	private double steaming_hour;
	private double portstay;
	
	
	private List<PortRotationBean>  portcode;
	
	public List<PortRotationBean> getPortfromto() {
		return portfromto;
	}
	public void setPortfromto(List<PortRotationBean> portfromto) {
		this.portfromto = portfromto;
	}
	
	public String getToport() {
		return toport;
	}
	public void setToport(String toport) {
		this.toport = toport;
	}
	public double getPortCons() {
		return portCons;
	}
	public void setPortCons(double portCons) {
		this.portCons = portCons;
	}
	public double getSeaCons() {
		return seaCons;
	}
	public void setSeaCons(double seaCons) {
		this.seaCons = seaCons;
	}
	public String getEmpName() {
		return empName;
	}
	public void setEmpName(String empName) {
		this.empName = empName;
	}
	
	public String getCreatedDate() {
		return createdDate;
	}
	public void setCreatedDate(String createdDate) {
		this.createdDate = createdDate;
	}
	public Integer getColspanCount() {
		return colspanCount;
	}
	public void setColspanCount(Integer colspanCount) {
		this.colspanCount = colspanCount;
	}
	public double getTeusUtilization() {
		return teusUtilization;
	}
	public void setTeusUtilization(double teusUtilization) {
		this.teusUtilization = teusUtilization;
	}
	public Integer getServiceNo() {
		return serviceNo;
	}
	public void setServiceNo(Integer serviceNo) {
		this.serviceNo = serviceNo;
	}
	public String getServiceCode() {
		return serviceCode;
	}
	public void setServiceCode(String serviceCode) {
		this.serviceCode = serviceCode;
	}
	public boolean isEdit() {
		return edit;
	}
	public void setEdit(boolean edit) {
		this.edit = edit;
	}
	public String getPortName() {
		return portName;
	}
	public void setPortName(String portName) {
		this.portName = portName;
	}
	public String getVoyageNo() {
		return voyageNo;
	}
	public void setVoyageNo(String voyageNo) {
		this.voyageNo = voyageNo;
	}
	public String getVesselId() {
		return vesselId;
	}
	public void setVesselId(String vesselId) {
		this.vesselId = vesselId;
	}
	public String getServiceName() {
		return serviceName;
	}
	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}
	public double getFuelCost() {
		return fuelCost;
	}
	public void setFuelCost(double fuelCost) {
		this.fuelCost = fuelCost;
	}
	public double getEwriCost() {
		return ewriCost;
	}
	public void setEwriCost(double ewriCost) {
		this.ewriCost = ewriCost;
	}
	public double getMiscCost() {
		return miscCost;
	}
	public void setMiscCost(double miscCost) {
		this.miscCost = miscCost;
	}
	public double getTotalCost() {
		return totalCost;
	}
	public void setTotalCost(double totalCost) {
		this.totalCost = totalCost;
	}
	public double getSlotperTeus() {
		return slotperTeus;
	}
	public void setSlotperTeus(double slotperTeus) {
		this.slotperTeus = slotperTeus;
	}
	public double getTtlportCost() {
		return ttlportCost;
	}
	public void setTtlportCost(double ttlportCost) {
		this.ttlportCost = ttlportCost;
	}
	public double getMdtonPort() {
		return mdtonPort;
	}
	public void setMdtonPort(double mdtonPort) {
		this.mdtonPort = mdtonPort;
	}
	public double getIfotonPort() {
		return ifotonPort;
	}
	public void setIfotonPort(double ifotonPort) {
		this.ifotonPort = ifotonPort;
	}
	public double getRvcharterHire() {
		return rvcharterHire;
	}
	public void setRvcharterHire(double rvcharterHire) {
		this.rvcharterHire = rvcharterHire;
	}
	public double getMgoport() {
		return mgoport;
	}
	public void setMgoport(double mgoport) {
		this.mgoport = mgoport;
	}
	public double getIfoport() {
		return ifoport;
	}
	public void setIfoport(double ifoport) {
		this.ifoport = ifoport;
	}
	public double getEffectivecapacity() {
		return effectivecapacity;
	}
	public void setEffectivecapacity(double effectivecapacity) {
		this.effectivecapacity = effectivecapacity;
	}
	public double getPorttimeDays() {
		return porttimeDays;
	}
	public void setPorttimeDays(double porttimeDays) {
		this.porttimeDays = porttimeDays;
	}
	public double getDistanceIn() {
		return distanceIn;
	}
	public void setDistanceIn(double distanceIn) {
		this.distanceIn = distanceIn;
	}
	public double getSpeed() {
		return speed;
	}
	public void setSpeed(double speed) {
		this.speed = speed;
	}
	
	public String getLoa() {
		return loa;
	}
	public void setLoa(String loa) {
		this.loa = loa;
	}
	public double getDwt() {
		return dwt;
	}
	public void setDwt(double dwt) {
		this.dwt = dwt;
	}
	public double getGrt() {
		return grt;
	}
	public void setGrt(double grt) {
		this.grt = grt;
	}
	public double getAgencyFee() {
		return agencyFee;
	}
	public void setAgencyFee(double agencyFee) {
		this.agencyFee = agencyFee;
	}
	public double getGuardCode() {
		return guardCode;
	}
	public void setGuardCode(double guardCode) {
		this.guardCode = guardCode;
	}
	public double getPostCost() {
		return postCost;
	}
	public void setPostCost(double postCost) {
		this.postCost = postCost;
	}
	public double getCharterhireCost() {
		return charterhireCost;
	}
	public void setCharterhireCost(double charterhireCost) {
		this.charterhireCost = charterhireCost;
	}
	public double getBunkerCost() {
		return bunkerCost;
	}
	public void setBunkerCost(double bunkerCost) {
		this.bunkerCost = bunkerCost;
	}
	public double getMdconsumptiontonport() {
		return mdconsumptiontonport;
	}
	public void setMdconsumptiontonport(double mdconsumptiontonport) {
		this.mdconsumptiontonport = mdconsumptiontonport;
	}
	public double getIfoconsumptiontonSea() {
		return ifoconsumptiontonSea;
	}
	public void setIfoconsumptiontonSea(double ifoconsumptiontonSea) {
		this.ifoconsumptiontonSea = ifoconsumptiontonSea;
	}
	public double getChireDays() {
		return chireDays;
	}
	public void setChireDays(double chireDays) {
		this.chireDays = chireDays;
	}
	public double getMgosea() {
		return mgosea;
	}
	public void setMgosea(double mgosea) {
		this.mgosea = mgosea;
	}
	public double getIfosea() {
		return ifosea;
	}
	public void setIfosea(double ifosea) {
		this.ifosea = ifosea;
	}
	public double getNominalcapacity() {
		return nominalcapacity;
	}
	public void setNominalcapacity(double nominalcapacity) {
		this.nominalcapacity = nominalcapacity;
	}
	public double getSeatimeDays() {
		return seatimeDays;
	}
	public void setSeatimeDays(double seatimeDays) {
		this.seatimeDays = seatimeDays;
	}
	public double getBeam() {
		return beam;
	}
	public void setBeam(double beam) {
		this.beam = beam;
	}
	public double getDraft() {
		return draft;
	}
	public void setDraft(double draft) {
		this.draft = draft;
	}
	public double getReefer() {
		return reefer;
	}
	public void setReefer(double reefer) {
		this.reefer = reefer;
	}
	public double getNrt() {
		return nrt;
	}
	public void setNrt(double nrt) {
		this.nrt = nrt;
	}
	public double getVoyageDays() {
		return voyageDays;
	}
	public void setVoyageDays(double voyageDays) {
		this.voyageDays = voyageDays;
	}
	public double getMdrateperton() {
		return mdrateperton;
	}
	public void setMdrateperton(double mdrateperton) {
		this.mdrateperton = mdrateperton;
	}
	public double getIforateperton() {
		return iforateperton;
	}
	public void setIforateperton(double iforateperton) {
		this.iforateperton = iforateperton;
	}
	
	private double portCost;
	private double portCostmanual;

	public double getPortCost() {
		return portCost;
	}
	public void setPortCost(double portCost) {
		this.portCost = portCost;
	}
	public double getInfobunkerpricejea() {
		return infobunkerpricejea;
	}
	public void setInfobunkerpricejea(double infobunkerpricejea) {
		this.infobunkerpricejea = infobunkerpricejea;
	}
	public double getIfoatSea() {
		return ifoatSea;
	}
	public void setIfoatSea(double ifoatSea) {
		this.ifoatSea = ifoatSea;
	}
	public double getIfoportidle() {
		return ifoportidle;
	}
	public void setIfoportidle(double ifoportidle) {
		this.ifoportidle = ifoportidle;
	}
	public double getMgobunkerprice() {
		return mgobunkerprice;
	}
	public void setMgobunkerprice(double mgobunkerprice) {
		this.mgobunkerprice = mgobunkerprice;
	}
	public double getMgoatsea() {
		return mgoatsea;
	}
	public void setMgoatsea(double mgoatsea) {
		this.mgoatsea = mgoatsea;
	}
	public double getMgoportidle() {
		return mgoportidle;
	}
	public void setMgoportidle(double mgoportidle) {
		this.mgoportidle = mgoportidle;
	}
	public double getRvbunkercost() {
		return rvbunkercost;
	}
	public void setRvbunkercost(double rvbunkercost) {
		this.rvbunkercost = rvbunkercost;
	}
	public double getCrewbonus() {
		return crewbonus;
	}
	public void setCrewbonus(double crewbonus) {
		this.crewbonus = crewbonus;
	}
	public double getClcover() {
		return clcover;
	}
	public void setClcover(double clcover) {
		this.clcover = clcover;
	}
	public String getFromport() {
		return fromport;
	}
	public void setFromport(String fromport) {
		this.fromport = fromport;
	}
	public double getDistance() {
		return distance;
	}
	public void setDistance(double distance) {
		this.distance = distance;
	}
	public double getSteaming_hour() {
		return steaming_hour;
	}
	public void setSteaming_hour(double steaming_hour) {
		this.steaming_hour = steaming_hour;
	}
	public String getSequence() {
		return sequence;
	}
	public void setSequence(String sequence) {
		this.sequence = sequence;
	}
	public String getNextvoyage() {
		return nextvoyage;
	}
	public void setNextvoyage(String nextvoyage) {
		this.nextvoyage = nextvoyage;
	}
	public List<PortRotationBean> getPortCodes() {
		return portCodes;
	}
	public void setPortCodes(List<PortRotationBean> portCodes) {
		this.portCodes = portCodes;
	}
	public double getPortstay() {
		return portstay;
	}
	public void setPortstay(double portstay) {
		this.portstay = portstay;
	}
	public String getVessel_code() {
		return vessel_code;
	}
	public void setVessel_code(String vessel_code) {
		this.vessel_code = vessel_code;
	}
	public double getMain_eng_cons() {
		return main_eng_cons;
	}
	public void setMain_eng_cons(double main_eng_cons) {
		this.main_eng_cons = main_eng_cons;
	}
	public List<PortRotationBean> getGetvesselconsumption() {
		return getvesselconsumption;
	}
	public void setGetvesselconsumption(List<PortRotationBean> getvesselconsumption) {
		this.getvesselconsumption = getvesselconsumption;
	}
	public double getAux_eng_cons() {
		return aux_eng_cons;
	}
	public void setAux_eng_cons(double aux_eng_cons) {
		this.aux_eng_cons = aux_eng_cons;
	}
	public List<PortRotationBean> getProformadetails() {
		return proformadetails;
	}
	public void setProformadetails(List<PortRotationBean> proformadetails) {
		this.proformadetails = proformadetails;
	}
	public List<PortRotationBean> getPortcostlist() {
		return portcostlist;
	}
	public void setPortcostlist(List<PortRotationBean> portcostlist) {
		this.portcostlist = portcostlist;
	}
	public double getPortCostmanual() {
		return portCostmanual;
	}
	public void setPortCostmanual(double portCostmanual) {
		this.portCostmanual = portCostmanual;
	}
	public double getTtlportCostmanual() {
		return ttlportCostmanual;
	}
	public void setTtlportCostmanual(double ttlportCostmanual) {
		this.ttlportCostmanual = ttlportCostmanual;
	}
	public double getSuezcanaltool() {
		return suezcanaltool;
	}
	public void setSuezcanaltool(double suezcanaltool) {
		this.suezcanaltool = suezcanaltool;
	}
	public double getDaradanellesnbsb() {
		return daradanellesnbsb;
	}
	public void setDaradanellesnbsb(double daradanellesnbsb) {
		this.daradanellesnbsb = daradanellesnbsb;
	}
	public String getVesselconDraft() {
		return vesselconDraft;
	}
	public void setVesselconDraft(String vesselconDraft) {
		this.vesselconDraft = vesselconDraft;
	}
	
	
	

	
	
	
		
	

	
	

	

}
