package com.feedertech.operation.report.schedulesimulator;

import java.util.List;

public class ScheduleSimulatorBean {
	
	//private String objSectorCodes;
	private String proformaName;
	private String fuelPrice;
	private String vesselCode;
	private String service;
	private String id;
	private String text;
	private String sim_id;
	private String actvoyage;
	private String provoyage;
	private String remarks;
	
	private String bunkerrate;
	
	
	public String getBunkerrate() {
		return bunkerrate;
	}

	public void setBunkerrate(String bunkerrate) {
		this.bunkerrate = bunkerrate;
	}

	private String voyageCode;
	private String port;
	private String terminal;
	private String eta;
	private String idletime;
	private String pilottime;
	private String etb;
	private String delayvsproformaETB;
	private String etd;
	private String delayvsproformaETD;
	private String moves;
	private String portstay;
	private String berthProductivity;
	private String pilottimeout;
	private String buffertime;
	private String distancetonextport;
	private String proformaport;
	private String plannedport;
	private Integer vesselsminsp;
	private Integer vesselsmaxsp;
	private String proformafuel;
	private String plannedfuel;
	private String estimatedadditional;
	private String estimatedfuelcost;
	private Integer berth_hour;
	private Integer berth_min;
	private Integer stay_hrs;
	private String simulatorPreVoy;
	private boolean success;
	private String message;
	private Integer vesselsmin;
	private Integer vesselsmax;
	
	
	private Integer steaming_hour;
	private Integer steaming_min;
	private Integer steaming_cont_hour;
	private Integer steaming_cont_min;
	
	private Integer pilot_in_hrs;
	private Integer pilot_out_hrs;
	
	private String window_hrs;
	private String qdate;
	
	private List<ScheduleSimulatorBean> searchList;
	private List<ScheduleSimulatorCurBean> profamaList;
	
	private List<ScheduleSimulatorBean> scheduleSimulatorBeanDetail;
	private List<ScheduleSimulatorCurBean> scheduleSimulatorBeanDetail1;
	private List<ScheduleSimulatorvesselconBean> getvesselconsumption;
	
	private double totalPortStay;
    private double totalideltime;
    private double totalmoves;
    private double totalberth;
    private double totalbuffertime;
    private double totaldistance;
    private double totalProformaport;
    private double totalPlannedport;
    
    private double totalPortStay1;
    private double totalideltime1;
    private double totalmoves1;
    private double totalberth1;
    private double totalbuffertime1;
    private double totaldistance1;
    private double totalProformaport1;
    private double totalPlannedport1;
    private double totalPlannedfuel1;
    private double totalProformafuel1;
    private double totalEstimatedadditional1;
    private double totalEstimatedfuelcost1;
    private double totalProformafuel;
    private double totalPlannedfuel;
    private double totalEstimatedadditional;
    private double totalEstimatedfuelcost;
    
    private double totalPortStay2;
    private double totalideltime2;
    private double totalmoves2;
    private double totalberth2;
    private double totalbuffertime2;
    private double totaldistance2;
    private double totalProformaport2;
    private double totalPlannedport2;
    private double totalPlannedfuel2;
    private double totalProformafuel2;
    private double totalEstimatedadditional2;
    private double totalEstimatedfuelcost2;
    private double averageProformaport2;
    private double averagePlannedport2;
	
    public double getTotalPortStay2() {
		return totalPortStay2;
	}

	public void setTotalPortStay2(double totalPortStay2) {
		this.totalPortStay2 = totalPortStay2;
	}

	public double getTotalideltime2() {
		return totalideltime2;
	}

	public void setTotalideltime2(double totalideltime2) {
		this.totalideltime2 = totalideltime2;
	}

	public double getTotalmoves2() {
		return totalmoves2;
	}

	public void setTotalmoves2(double totalmoves2) {
		this.totalmoves2 = totalmoves2;
	}

	public double getTotalberth2() {
		return totalberth2;
	}

	public void setTotalberth2(double totalberth2) {
		this.totalberth2 = totalberth2;
	}

	public double getTotalbuffertime2() {
		return totalbuffertime2;
	}

	public void setTotalbuffertime2(double totalbuffertime2) {
		this.totalbuffertime2 = totalbuffertime2;
	}

	public double getTotaldistance2() {
		return totaldistance2;
	}

	public void setTotaldistance2(double totaldistance2) {
		this.totaldistance2 = totaldistance2;
	}

	public double getTotalProformaport2() {
		return totalProformaport2;
	}

	public void setTotalProformaport2(double totalProformaport2) {
		this.totalProformaport2 = totalProformaport2;
	}

	public double getTotalPlannedport2() {
		return totalPlannedport2;
	}

	public void setTotalPlannedport2(double totalPlannedport2) {
		this.totalPlannedport2 = totalPlannedport2;
	}

	public double getTotalPlannedfuel2() {
		return totalPlannedfuel2;
	}

	public void setTotalPlannedfuel2(double totalPlannedfuel2) {
		this.totalPlannedfuel2 = totalPlannedfuel2;
	}

	public double getTotalProformafuel2() {
		return totalProformafuel2;
	}

	public void setTotalProformafuel2(double totalProformafuel2) {
		this.totalProformafuel2 = totalProformafuel2;
	}

	public double getTotalEstimatedadditional2() {
		return totalEstimatedadditional2;
	}

	public void setTotalEstimatedadditional2(double totalEstimatedadditional2) {
		this.totalEstimatedadditional2 = totalEstimatedadditional2;
	}

	public double getTotalEstimatedfuelcost2() {
		return totalEstimatedfuelcost2;
	}

	public void setTotalEstimatedfuelcost2(double totalEstimatedfuelcost2) {
		this.totalEstimatedfuelcost2 = totalEstimatedfuelcost2;
	}

	private double averageProformaport;
    private double averagePlannedport;
    
    private double averageProformaport1;
    private double averagePlannedport1;
    
	public double getAverageProformaport1() {
		return averageProformaport1;
	}

	public void setAverageProformaport1(double averageProformaport1) {
		this.averageProformaport1 = averageProformaport1;
	}

	public double getAveragePlannedport1() {
		return averagePlannedport1;
	}

	public void setAveragePlannedport1(double averagePlannedport1) {
		this.averagePlannedport1 = averagePlannedport1;
	}

	public double getAverageProformaport() {
		return averageProformaport;
	}

	public void setAverageProformaport(double averageProformaport) {
		this.averageProformaport = averageProformaport;
	}

	public double getAveragePlannedport() {
		return averagePlannedport;
	}

	public void setAveragePlannedport(double averagePlannedport) {
		this.averagePlannedport = averagePlannedport;
	}

	public double getTotalPortStay() {
		return totalPortStay;
	}

	public void setTotalPortStay(double totalPortStay) {
		this.totalPortStay = totalPortStay;
	}

	public double getTotalideltime() {
		return totalideltime;
	}

	public void setTotalideltime(double totalideltime) {
		this.totalideltime = totalideltime;
	}

	public double getTotalmoves() {
		return totalmoves;
	}

	public void setTotalmoves(double totalmoves) {
		this.totalmoves = totalmoves;
	}

	public double getTotalberth() {
		return totalberth;
	}

	public void setTotalberth(double totalberth) {
		this.totalberth = totalberth;
	}

	public double getTotalbuffertime() {
		return totalbuffertime;
	}

	public void setTotalbuffertime(double totalbuffertime) {
		this.totalbuffertime = totalbuffertime;
	}

	public double getTotaldistance() {
		return totaldistance;
	}

	public void setTotaldistance(double totaldistance) {
		this.totaldistance = totaldistance;
	}

	public double getTotalProformaport() {
		return totalProformaport;
	}

	public void setTotalProformaport(double totalProformaport) {
		this.totalProformaport = totalProformaport;
	}

	public double getTotalPlannedport() {
		return totalPlannedport;
	}

	public void setTotalPlannedport(double totalPlannedport) {
		this.totalPlannedport = totalPlannedport;
	}

	public double getTotalPortStay1() {
		return totalPortStay1;
	}

	public void setTotalPortStay1(double totalPortStay1) {
		this.totalPortStay1 = totalPortStay1;
	}

	public double getTotalideltime1() {
		return totalideltime1;
	}

	public void setTotalideltime1(double totalideltime1) {
		this.totalideltime1 = totalideltime1;
	}

	public double getTotalmoves1() {
		return totalmoves1;
	}

	public void setTotalmoves1(double totalmoves1) {
		this.totalmoves1 = totalmoves1;
	}

	public double getTotalberth1() {
		return totalberth1;
	}

	public void setTotalberth1(double totalberth1) {
		this.totalberth1 = totalberth1;
	}

	public double getTotalbuffertime1() {
		return totalbuffertime1;
	}

	public void setTotalbuffertime1(double totalbuffertime1) {
		this.totalbuffertime1 = totalbuffertime1;
	}

	public double getTotaldistance1() {
		return totaldistance1;
	}

	public void setTotaldistance1(double totaldistance1) {
		this.totaldistance1 = totaldistance1;
	}

	public double getTotalProformaport1() {
		return totalProformaport1;
	}

	public void setTotalProformaport1(double totalProformaport1) {
		this.totalProformaport1 = totalProformaport1;
	}

	public double getTotalPlannedport1() {
		return totalPlannedport1;
	}

	public void setTotalPlannedport1(double totalPlannedport1) {
		this.totalPlannedport1 = totalPlannedport1;
	}

	public double getTotalPlannedfuel1() {
		return totalPlannedfuel1;
	}

	public void setTotalPlannedfuel1(double totalPlannedfuel1) {
		this.totalPlannedfuel1 = totalPlannedfuel1;
	}

	public double getTotalProformafuel1() {
		return totalProformafuel1;
	}

	public void setTotalProformafuel1(double totalProformafuel1) {
		this.totalProformafuel1 = totalProformafuel1;
	}

	public double getTotalEstimatedadditional1() {
		return totalEstimatedadditional1;
	}

	public void setTotalEstimatedadditional1(double totalEstimatedadditional1) {
		this.totalEstimatedadditional1 = totalEstimatedadditional1;
	}

	public double getTotalEstimatedfuelcost1() {
		return totalEstimatedfuelcost1;
	}

	public void setTotalEstimatedfuelcost1(double totalEstimatedfuelcost1) {
		this.totalEstimatedfuelcost1 = totalEstimatedfuelcost1;
	}

	public double getTotalProformafuel() {
		return totalProformafuel;
	}

	public void setTotalProformafuel(double totalProformafuel) {
		this.totalProformafuel = totalProformafuel;
	}

	public double getTotalPlannedfuel() {
		return totalPlannedfuel;
	}

	public void setTotalPlannedfuel(double totalPlannedfuel) {
		this.totalPlannedfuel = totalPlannedfuel;
	}

	public double getTotalEstimatedadditional() {
		return totalEstimatedadditional;
	}

	public void setTotalEstimatedadditional(double totalEstimatedadditional) {
		this.totalEstimatedadditional = totalEstimatedadditional;
	}

	public Integer getPilot_in_hrs() {
		return pilot_in_hrs;
	}

	public void setPilot_in_hrs(Integer pilot_in_hrs) {
		this.pilot_in_hrs = pilot_in_hrs;
	}

	public Integer getPilot_out_hrs() {
		return pilot_out_hrs;
	}

	public void setPilot_out_hrs(Integer pilot_out_hrs) {
		this.pilot_out_hrs = pilot_out_hrs;
	}

	private Integer speed;
	private Integer distance_next_port;
	public Integer getSteaming_hour() {
		return steaming_hour;
	}

	public void setSteaming_hour(Integer steaming_hour) {
		this.steaming_hour = steaming_hour;
	}

	public Integer getSteaming_min() {
		return steaming_min;
	}

	public void setSteaming_min(Integer steaming_min) {
		this.steaming_min = steaming_min;
	}

	public Integer getSteaming_cont_min() {
		return steaming_cont_min;
	}

	public void setSteaming_cont_min(Integer steaming_cont_min) {
		this.steaming_cont_min = steaming_cont_min;
	}

	public Integer getSpeed() {
		return speed;
	}

	public void setSpeed(Integer speed) {
		this.speed = speed;
	}

	public Integer getDistance_next_port() {
		return distance_next_port;
	}

	public void setDistance_next_port(Integer distance_next_port) {
		this.distance_next_port = distance_next_port;
	}

	public Integer getBerth_hour() {
		return berth_hour;
	}

	public void setBerth_hour(Integer berth_hour) {
		this.berth_hour = berth_hour;
	}

	public Integer getBerth_min() {
		return berth_min;
	}

	public void setBerth_min(Integer berth_min) {
		this.berth_min = berth_min;
	}

	public Integer getStay_hrs() {
		return stay_hrs;
	}

	public void setStay_hrs(Integer stay_hrs) {
		this.stay_hrs = stay_hrs;
	}

	public Integer getStay_hrs_con() {
		return stay_hrs_con;
	}

	public void setStay_hrs_con(Integer stay_hrs_con) {
		this.stay_hrs_con = stay_hrs_con;
	}

	public Integer getStay_min() {
		return stay_min;
	}

	public void setStay_min(Integer stay_min) {
		this.stay_min = stay_min;
	}

	private Integer stay_hrs_con;
	private Integer stay_min;
	
	
	
	
	
	
	
	
	

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}

	public String getVoyageCode() {
		return voyageCode;
	}

	public void setVoyageCode(String voyageCode) {
		this.voyageCode = voyageCode;
	}

	public String getPort() {
		return port;
	}

	public void setPort(String port) {
		this.port = port;
	}

	public String getTerminal() {
		return terminal;
	}

	public void setTerminal(String terminal) {
		this.terminal = terminal;
	}
	public String getIdletime() {
		return idletime;
	}

	public void setIdletime(String idletime) {
		this.idletime = idletime;
	}

	public String getPilottime() {
		return pilottime;
	}

	public void setPilottime(String pilottime) {
		this.pilottime = pilottime;
	}

	public String getEtb() {
		return etb;
	}

	public void setEtb(String etb) {
		this.etb = etb;
	}

	public String getDelayvsproformaETB() {
		return delayvsproformaETB;
	}

	public void setDelayvsproformaETB(String delayvsproformaETB) {
		this.delayvsproformaETB = delayvsproformaETB;
	}

	public String getEtd() {
		return etd;
	}

	public void setEtd(String etd) {
		this.etd = etd;
	}

	public String getDelayvsproformaETD() {
		return delayvsproformaETD;
	}

	public void setDelayvsproformaETD(String delayvsproformaETD) {
		this.delayvsproformaETD = delayvsproformaETD;
	}

	public String getMoves() {
		return moves;
	}

	public void setMoves(String moves) {
		this.moves = moves;
	}

	public String getPortstay() {
		return portstay;
	}

	public void setPortstay(String portstay) {
		this.portstay = portstay;
	}

	public String getBerthProductivity() {
		return berthProductivity;
	}

	public void setBerthProductivity(String berthProductivity) {
		this.berthProductivity = berthProductivity;
	}

	public String getPilottimeout() {
		return pilottimeout;
	}

	public void setPilottimeout(String pilottimeout) {
		this.pilottimeout = pilottimeout;
	}

	public String getBuffertime() {
		return buffertime;
	}

	public void setBuffertime(String buffertime) {
		this.buffertime = buffertime;
	}

	public String getDistancetonextport() {
		return distancetonextport;
	}

	public void setDistancetonextport(String distancetonextport) {
		this.distancetonextport = distancetonextport;
	}



	public String getPlannedport() {
		return plannedport;
	}

	public void setPlannedport(String plannedport) {
		this.plannedport = plannedport;
	}


	public Integer getVesselsminsp() {
		return vesselsminsp;
	}

	public void setVesselsminsp(Integer vesselsminsp) {
		this.vesselsminsp = vesselsminsp;
	}

	public Integer getVesselsmaxsp() {
		return vesselsmaxsp;
	}

	public void setVesselsmaxsp(Integer vesselsmaxsp) {
		this.vesselsmaxsp = vesselsmaxsp;
	}

	public String getProformafuel() {
		return proformafuel;
	}

	public void setProformafuel(String proformafuel) {
		this.proformafuel = proformafuel;
	}

	public String getPlannedfuel() {
		return plannedfuel;
	}

	public void setPlannedfuel(String plannedfuel) {
		this.plannedfuel = plannedfuel;
	}

	public String getEstimatedadditional() {
		return estimatedadditional;
	}

	public void setEstimatedadditional(String estimatedadditional) {
		this.estimatedadditional = estimatedadditional;
	}

	public String getEstimatedfuelcost() {
		return estimatedfuelcost;
	}

	public void setEstimatedfuelcost(String estimatedfuelcost) {
		this.estimatedfuelcost = estimatedfuelcost;
	}

//	public String getObjSectorCodes() {
//		return objSectorCodes;
//	}
//
//	public void setObjSectorCodes(String objSectorCodes) {
//		this.objSectorCodes = objSectorCodes;
//	}

	public String getProformaName() {
		return proformaName;
	}

	public void setProformaName(String proformaName) {
		this.proformaName = proformaName;
	}

	public String getFuelPrice() {
		return fuelPrice;
	}

	public void setFuelPrice(String fuelPrice) {
		this.fuelPrice = fuelPrice;
	}

	public String getVesselCode() {
		return vesselCode;
	}

	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}

	public String getService() {
		return service;
	}

	public void setService(String service) {
		this.service = service;
	}

	public String getEta() {
		return eta;
	}

	public void setEta(String eta) {
		this.eta = eta;
	}

	public Integer getSteaming_cont_hour() {
		return steaming_cont_hour;
	}

	public void setSteaming_cont_hour(Integer steaming_cont_hour) {
		this.steaming_cont_hour = steaming_cont_hour;
	}


	public String getProformaport() {
		return proformaport;
	}

	public void setProformaport(String proformaport) {
		this.proformaport = proformaport;
	}

	public String getSimulatorPreVoy() {
		return simulatorPreVoy;
	}

	public void setSimulatorPreVoy(String simulatorPreVoy) {
		this.simulatorPreVoy = simulatorPreVoy;
	}


	public List<ScheduleSimulatorBean> getScheduleSimulatorBeanDetail() {
		return scheduleSimulatorBeanDetail;
	}

	public void setScheduleSimulatorBeanDetail(List<ScheduleSimulatorBean> scheduleSimulatorBeanDetail) {
		this.scheduleSimulatorBeanDetail = scheduleSimulatorBeanDetail;
	}

	public List<ScheduleSimulatorCurBean> getScheduleSimulatorBeanDetail1() {
		return scheduleSimulatorBeanDetail1;
	}

	public void setScheduleSimulatorBeanDetail1(List<ScheduleSimulatorCurBean> scheduleSimulatorBeanDetail1) {
		this.scheduleSimulatorBeanDetail1 = scheduleSimulatorBeanDetail1;
	}

	public boolean isSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String getWindow_hrs() {
		return window_hrs;
	}

	public void setWindow_hrs(String window_hrs) {
		this.window_hrs = window_hrs;
	}

	public String getSim_id() {
		return sim_id;
	}

	public void setSim_id(String sim_id) {
		this.sim_id = sim_id;
	}

	public List<ScheduleSimulatorBean> getSearchList() {
		return searchList;
	}

	public void setSearchList(List<ScheduleSimulatorBean> searchList) {
		this.searchList = searchList;
	}

	public List<ScheduleSimulatorCurBean> getProfamaList() {
		return profamaList;
	}

	public void setProfamaList(List<ScheduleSimulatorCurBean> profamaList) {
		this.profamaList = profamaList;
	}

	public String getProvoyage() {
		return provoyage;
	}

	public void setProvoyage(String provoyage) {
		this.provoyage = provoyage;
	}

	public String getActvoyage() {
		return actvoyage;
	}

	public void setActvoyage(String actvoyage) {
		this.actvoyage = actvoyage;
	}

	public List<ScheduleSimulatorvesselconBean> getGetvesselconsumption() {
		return getvesselconsumption;
	}

	public void setGetvesselconsumption(List<ScheduleSimulatorvesselconBean> getvesselconsumption) {
		this.getvesselconsumption = getvesselconsumption;
	}

	public String getQdate() {
		return qdate;
	}

	public void setQdate(String qdate) {
		this.qdate = qdate;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public double getTotalEstimatedfuelcost() {
		return totalEstimatedfuelcost;
	}

	public void setTotalEstimatedfuelcost(double totalEstimatedfuelcost) {
		this.totalEstimatedfuelcost = totalEstimatedfuelcost;
	}

	public Integer getVesselsmax() {
		return vesselsmax;
	}

	public void setVesselsmax(Integer vesselsmax) {
		this.vesselsmax = vesselsmax;
	}

	public Integer getVesselsmin() {
		return vesselsmin;
	}

	public void setVesselsmin(Integer vesselsmin) {
		this.vesselsmin = vesselsmin;
	}

	public double getAverageProformaport2() {
		return averageProformaport2;
	}

	public void setAverageProformaport2(double averageProformaport2) {
		this.averageProformaport2 = averageProformaport2;
	}

	public double getAveragePlannedport2() {
		return averagePlannedport2;
	}

	public void setAveragePlannedport2(double averagePlannedport2) {
		this.averagePlannedport2 = averagePlannedport2;
	}

	
	


	

}
