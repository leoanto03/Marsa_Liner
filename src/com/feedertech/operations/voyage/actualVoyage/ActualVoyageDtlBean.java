package com.feedertech.operations.voyage.actualVoyage;

import java.util.List;

public class ActualVoyageDtlBean {

	private String fromPort;

	private String rotationNo;
	private String vesselName1;
	private String voyageId1;

	private Integer portStayHour;

	private Integer portStayMin;

	private Integer portStayContHour;

	private Integer steamingHour;

	private Integer steamingMin;

	private Integer steamingContHour;

	private String toPort;

	private double speed;

	private Integer distance;

	private String eta;
	private String berth;

	private String etd;
	private String actualArrival;
	private String actualBerthing;
//	private String portstayHrs;
//	private String portstayMin;
	private Integer portstayCount;
	private String actualDeparture;

	private String remarks;
	
	private Integer loadMoves;
	private Integer disMoves;
	private Integer ttlMoves;
	private double portStay;
	private Integer berthProd;
	private String vName;
	private double loadTonnage;
	private double disTonnage;
	private String completedDischarge;
	private String commencedDischarge;
	private double totalOPS;
	private Integer loadTeus;
	private Integer disTeus;
	private String arrivalDate;	
	private String delayDays;	
	
	private String delayHrs;	
	
	private double optrnHrs;	
	private double pilotIn;	
	private double pilotOut;	
	private double seaDistance;	
	private double seaSpeed;	
    private double seaTsSpeed;	
    private double seaTsDay;
    private double portIndays;	
    private double bunkerConsSpeed;	
    private double bunkerConsPerDaySpeed; 	
    private double bunkerConsPerDayatPort;	
    private double proformaMoves;	
    private double bunkerLegProfoma;
    private String errorMsg;
    private String service;
    private String etbdt;
	
	private List<ActualVoyageDtlBean> opsdetailsList ;
	

	
	public List<ActualVoyageDtlBean> getOpsdetailsList() {
		return opsdetailsList;
	}

	public void setOpsdetailsList(List<ActualVoyageDtlBean> opsdetailsList) {
		this.opsdetailsList = opsdetailsList;
	}

	public Integer getPortstayCount() {
		return portstayCount;
	}

	public void setPortstayCount(Integer portstayCount) {
		this.portstayCount = portstayCount;
	}

	public String getActualArrival() {
		return actualArrival;
	}

	public void setActualArrival(String actualArrival) {
		this.actualArrival = actualArrival;
	}

	public String getActualBerthing() {
		return actualBerthing;
	}

	public void setActualBerthing(String actualBerthing) {
		this.actualBerthing = actualBerthing;
	}

	public String getActualDeparture() {
		return actualDeparture;
	}

	public void setActualDeparture(String actualDeparture) {
		this.actualDeparture = actualDeparture;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getFromPort() {
		return fromPort;
	}

	public void setFromPort(String fromPort) {
		this.fromPort = fromPort;
	}

	public String getRotationNo() {
		return rotationNo;
	}

	public void setRotationNo(String rotationNo) {
		this.rotationNo = rotationNo;
	}

	public Integer getPortStayHour() {
		return portStayHour;
	}

	public void setPortStayHour(Integer portStayHour) {
		this.portStayHour = portStayHour;
	}

	public Integer getPortStayMin() {
		return portStayMin;
	}

	public void setPortStayMin(Integer portStayMin) {
		this.portStayMin = portStayMin;
	}

	public Integer getPortStayContHour() {
		return portStayContHour;
	}

	public void setPortStayContHour(Integer portStayContHour) {
		this.portStayContHour = portStayContHour;
	}

	public Integer getSteamingHour() {
		return steamingHour;
	}

	public void setSteamingHour(Integer steamingHour) {
		this.steamingHour = steamingHour;
	}

	public Integer getSteamingMin() {
		return steamingMin;
	}

	public void setSteamingMin(Integer steamingMin) {
		this.steamingMin = steamingMin;
	}

	public Integer getSteamingContHour() {
		return steamingContHour;
	}

	public void setSteamingContHour(Integer steamingContHour) {
		this.steamingContHour = steamingContHour;
	}

	public String getToPort() {
		return toPort;
	}

	public void setToPort(String toPort) {
		this.toPort = toPort;
	}

	public String getEta() {
		return eta;
	}

	public void setEta(String eta) {
		this.eta = eta;
	}

	public String getEtd() {
		return etd;
	}

	public void setEtd(String etd) {
		this.etd = etd;
	}

	public Integer getPortSequence() {
		return portSequence;
	}

	public void setPortSequence(Integer portSequence) {
		this.portSequence = portSequence;
	}

	public double getSpeed() {
		return speed;
	}

	public void setSpeed(double speed) {
		this.speed = speed;
	}

	public Integer getDistance() {
		return distance;
	}

	public void setDistance(Integer distance) {
		this.distance = distance;
	}

	public String getBerth() {
		return berth;
	}

	public void setBerth(String berth) {
		this.berth = berth;
	}

	private Integer portSequence;

	public String getVesselName1() {
		return vesselName1;
	}

	public void setVesselName1(String vesselName1) {
		this.vesselName1 = vesselName1;
	}

	public String getVoyageId1() {
		return voyageId1;
	}

	public void setVoyageId1(String voyageId1) {
		this.voyageId1 = voyageId1;
	}

	public Integer getLoadMoves() {
		return loadMoves;
	}

	public void setLoadMoves(Integer loadMoves) {
		this.loadMoves = loadMoves;
	}

	public Integer getDisMoves() {
		return disMoves;
	}

	public void setDisMoves(Integer disMoves) {
		this.disMoves = disMoves;
	}

	public Integer getTtlMoves() {
		return ttlMoves;
	}

	public void setTtlMoves(Integer ttlMoves) {
		this.ttlMoves = ttlMoves;
	}

	public double getPortStay() {
		return portStay;
	}

	public void setPortStay(double portStay) {
		this.portStay = portStay;
	}

	public Integer getBerthProd() {
		return berthProd;
	}

	public void setBerthprod(Integer berthProd) {
		this.berthProd = berthProd;
	}

	public String getvName() {
		return vName;
	}

	public void setvName(String vName) {
		this.vName = vName;
	}

	public String getCompletedDischarge() {
		return completedDischarge;
	}

	public void setCompletedDischarge(String completedDischarge) {
		this.completedDischarge = completedDischarge;
	}

	public String getCommencedDischarge() {
		return commencedDischarge;
	}

	public void setCommencedDischarge(String commencedDischarge) {
		this.commencedDischarge = commencedDischarge;
	}

	public double getLoadTonnage() {
		return loadTonnage;
	}

	public void setLoadTonnage(double loadTonnage) {
		this.loadTonnage = loadTonnage;
	}

	public double getDisTonnage() {
		return disTonnage;
	}

	public void setDisTonnage(double disTonnage) {
		this.disTonnage = disTonnage;
	}

	public Integer getLoadTeus() {
		return loadTeus;
	}

	public void setLoadTeus(Integer loadTeus) {
		this.loadTeus = loadTeus;
	}

	public Integer getDisTeus() {
		return disTeus;
	}

	public void setDisTeus(Integer disTeus) {
		this.disTeus = disTeus;
	}

	public double getTotalOPS() {
		return totalOPS;
	}

	public void setTotalOPS(double totalOPS) {
		this.totalOPS = totalOPS;
	}

	public String getArrivalDate() {
		return arrivalDate;
	}

	public void setArrivalDate(String arrivalDate) {
		this.arrivalDate = arrivalDate;
	}

	public String getDelayDays() {
		return delayDays;
	}

	public void setDelayDays(String delayDays) {
		this.delayDays = delayDays;
	}

	public String getDelayHrs() {
		return delayHrs;
	}

	public void setDelayHrs(String delayHrs) {
		this.delayHrs = delayHrs;
	}

	public double getOptrnHrs() {
		return optrnHrs;
	}

	public void setOptrnHrs(double optrnHrs) {
		this.optrnHrs = optrnHrs;
	}

	public double getPilotIn() {
		return pilotIn;
	}

	public void setPilotIn(double pilotIn) {
		this.pilotIn = pilotIn;
	}

	public double getPilotOut() {
		return pilotOut;
	}

	public void setPilotOut(double pilotOut) {
		this.pilotOut = pilotOut;
	}

	public double getSeaDistance() {
		return seaDistance;
	}

	public void setSeaDistance(double seaDistance) {
		this.seaDistance = seaDistance;
	}

	public double getSeaSpeed() {
		return seaSpeed;
	}

	public void setSeaSpeed(double seaSpeed) {
		this.seaSpeed = seaSpeed;
	}

	public double getSeaTsSpeed() {
		return seaTsSpeed;
	}

	public void setSeaTsSpeed(double seaTsSpeed) {
		this.seaTsSpeed = seaTsSpeed;
	}

	public double getSeaTsDay() {
		return seaTsDay;
	}

	public void setSeaTsDay(double seaTsDay) {
		this.seaTsDay = seaTsDay;
	}

	public double getPortIndays() {
		return portIndays;
	}

	public void setPortIndays(double portIndays) {
		this.portIndays = portIndays;
	}

	public double getBunkerConsSpeed() {
		return bunkerConsSpeed;
	}

	public void setBunkerConsSpeed(double bunkerConsSpeed) {
		this.bunkerConsSpeed = bunkerConsSpeed;
	}

	public double getBunkerConsPerDaySpeed() {
		return bunkerConsPerDaySpeed;
	}

	public void setBunkerConsPerDaySpeed(double bunkerConsPerDaySpeed) {
		this.bunkerConsPerDaySpeed = bunkerConsPerDaySpeed;
	}

	public double getBunkerConsPerDayatPort() {
		return bunkerConsPerDayatPort;
	}

	public void setBunkerConsPerDayatPort(double bunkerConsPerDayatPort) {
		this.bunkerConsPerDayatPort = bunkerConsPerDayatPort;
	}

	public double getProformaMoves() {
		return proformaMoves;
	}

	public void setProformaMoves(double proformaMoves) {
		this.proformaMoves = proformaMoves;
	}

	public double getBunkerLegProfoma() {
		return bunkerLegProfoma;
	}

	public void setBunkerLegProfoma(double bunkerLegProfoma) {
		this.bunkerLegProfoma = bunkerLegProfoma;
	}

	public void setBerthProd(Integer berthProd) {
		this.berthProd = berthProd;
	}

	public String getErrorMsg() {
		return errorMsg;
	}

	public void setErrorMsg(String errorMsg) {
		this.errorMsg = errorMsg;
	}

	public String getService() {
		return service;
	}

	public void setService(String service) {
		this.service = service;
	}

	public String getEtbdt() {
		return etbdt;
	}

	public void setEtbdt(String etbdt) {
		this.etbdt = etbdt;
	}

	
	

	
}
