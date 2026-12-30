package com.feedertech.operation.report.schedulesimulator;

public class ScheduleSimulatorCurBean {
	
	private String proformaName;
	private String fuelPrice;
	private String vesselCode;
	private String service;
	private String id;
	private String text;
	private String sim_id;
	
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
	
	
	
	private Integer steaming_hour;
	private Integer steaming_min;
	private Integer steaming_cont_hour;
	private Integer steaming_cont_min;
	
	private double pilot_in_hrs;
	private Integer pilot_out_hrs;
	private double steaming_hrs;
	private double streaming_hrs;
	private Integer cursch_id;
	
	private String std;
	private String dst;
	private String dstStartDate;
	private String dstEndDate;
	
	
	public String getStd() {
		return std;
	}
	public void setStd(String std) {
		this.std = std;
	}
	public String getDst() {
		return dst;
	}
	public void setDst(String dst) {
		this.dst = dst;
	}
	public String getDstStartDate() {
		return dstStartDate;
	}
	public void setDstStartDate(String dstStartDate) {
		this.dstStartDate = dstStartDate;
	}
	public String getDstEndDate() {
		return dstEndDate;
	}
	public void setDstEndDate(String dstEndDate) {
		this.dstEndDate = dstEndDate;
	}
	private String window_hrs;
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
	public String getEta() {
		return eta;
	}
	public void setEta(String eta) {
		this.eta = eta;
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
	public String getSimulatorPreVoy() {
		return simulatorPreVoy;
	}
	public void setSimulatorPreVoy(String simulatorPreVoy) {
		this.simulatorPreVoy = simulatorPreVoy;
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
	public Integer getSteaming_cont_hour() {
		return steaming_cont_hour;
	}
	public void setSteaming_cont_hour(Integer steaming_cont_hour) {
		this.steaming_cont_hour = steaming_cont_hour;
	}
	public Integer getSteaming_cont_min() {
		return steaming_cont_min;
	}
	public void setSteaming_cont_min(Integer steaming_cont_min) {
		this.steaming_cont_min = steaming_cont_min;
	}
	
	public Integer getPilot_out_hrs() {
		return pilot_out_hrs;
	}
	public void setPilot_out_hrs(Integer pilot_out_hrs) {
		this.pilot_out_hrs = pilot_out_hrs;
	}
	public String getWindow_hrs() {
		return window_hrs;
	}
	public void setWindow_hrs(String window_hrs) {
		this.window_hrs = window_hrs;
	}
	public double getPilot_in_hrs() {
		return pilot_in_hrs;
	}
	public void setPilot_in_hrs(double pilot_in_hrs) {
		this.pilot_in_hrs = pilot_in_hrs;
	}
	public String getProformaport() {
		return proformaport;
	}
	public void setProformaport(String proformaport) {
		this.proformaport = proformaport;
	}
	public String getSim_id() {
		return sim_id;
	}
	public void setSim_id(String sim_id) {
		this.sim_id = sim_id;
	}
	public double getSteaming_hrs() {
		return steaming_hrs;
	}
	public void setSteaming_hrs(double steaming_hrs) {
		this.steaming_hrs = steaming_hrs;
	}
	public double getStreaming_hrs() {
		return streaming_hrs;
	}
	public void setStreaming_hrs(double streaming_hrs) {
		this.streaming_hrs = streaming_hrs;
	}
	public Integer getCursch_id() {
		return cursch_id;
	}
	public void setCursch_id(Integer cursch_id) {
		this.cursch_id = cursch_id;
	}
	

}
