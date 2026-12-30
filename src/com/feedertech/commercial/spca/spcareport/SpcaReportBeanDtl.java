package com.feedertech.commercial.spca.spcareport;

public class SpcaReportBeanDtl {
	
	private String sectorId;
	private String voyageNo;
	private String vessel;
	private String schDateTime;
	private String eospDeptDatetime;
	private String id;
	private String arrivalDate;
	private String arrivalPort;
	private String country;
	private String distanceCover;
	private String speed;
	private String perDayFO;
	private String tcpSpeed;
	private String timeGMT;
	private String timeACTHrs;
	private String timeACTDays;
	private String timeTCP;
	private String fuelOilROB;
	private String fuelOilACT;
	private String fuelOilTCP;
	private String gasOilROB;
	private String gasOilACT;
	private String gasOilTCP;
	private String seaStateDirection;
	private String seaStateSEA;
	private String seaStateDepatureDt;
	private String seaStateGMT;
	private String seaStateHrs;
	private String seaStateDays;
	private String seaStatePerDayFO;
	private String bunkerFO;
	private String bunkerGO;
	private String fuelOilROB1;
	private String fuelOilACT1;
	private String fuelOilTCP1;
	private String gasOilROB1;
	private String gasOilACT1;
	private String gasOilTCP1;
	private String reeferA;
	private String reeferD;
	private String reeferL;
	private String reeferT;
	private String cargoWeightA;
	private String cargoWeightD;
	private String cargoWeightL;
	private String cargoWeightT;
	private String undescCargo;
	 
    private String gmt;
    private String eospFoDeptRob;
    private String eospGoDeptRob;
    private String windForce;
    private String seaCondition;
    private String dwtOnSailing;
    private String ballastOnBoard;
    private String cragoWeightONBoard;
    private String eospDraftFwd;
    private String eospDraftAft;
    private String deptDraftFwd;
    private String deptDraftAft;
    private String reportType;
    private String status;
    private String act;
    private String tcp;
    private String adDraft;
    
    private String  direction ;
    private String eosp;
    private String distanceCoveredPilot ;
    private String  timetakenPilot ;
    private String  hfoRob ;
    private String  mgoRob ;
    private String hfoConsump ;
    private String  mgoConsump ;
    private String  pilotBoardDateTime;
    private String  hFoRobPilotBoard ;
    private String  hGoRobPilotBoard ;
    private String  pilotArrivalBerth;
    private String  hfoRobArrivalBerth ;
    private String  hgoRobArrivalBerth ;
    private String  drafAft ;
    private String draftFwd ;
    private String  averageSpeed ;
    private String  rpm ;
    private String  pitch ;
    private String slip ;
    private String windDirection ;   
 
    private String completedCargoOps;
    private String fuelConsumedDuringPortStay;
    private String bunkerSuppliedHfo;
    private String bunkerSuppliedMgo;
    private String pob;
    private String pobRobFo;
    private String pobRobGo;
    private String unberth;
    private String unberthedRobFo;
    private String unberthedRobGo;
    private String bospTime;
    private String bospHfoRob;
    private String bospMgoRob;
    private String nextPort;
    private String distnceToGo;
    private String draftAft;
    private String aveperTeu;
    private String noOfTugsUnberthing;
    private String noOfHoursUnberthing;
    private String steveDoreDamage;
    private String hatchCoverMoves;
    private String economicalSpeed;
    private String npETA;
    private String stabilityGm;
    private String stabilityBm;
    private String stabilityTm;
    
    private String errorMsg;
    private String subject;
    private boolean spcaError;
    
	public String getCompletedCargoOps() {
		return completedCargoOps;
	}

	public void setCompletedCargoOps(String completedCargoOps) {
		this.completedCargoOps = completedCargoOps;
	}

	public String getFuelConsumedDuringPortStay() {
		return fuelConsumedDuringPortStay;
	}

	public void setFuelConsumedDuringPortStay(String fuelConsumedDuringPortStay) {
		this.fuelConsumedDuringPortStay = fuelConsumedDuringPortStay;
	}

	public String getBunkerSuppliedHfo() {
		return bunkerSuppliedHfo;
	}

	public void setBunkerSuppliedHfo(String bunkerSuppliedHfo) {
		this.bunkerSuppliedHfo = bunkerSuppliedHfo;
	}

	public String getBunkerSuppliedMgo() {
		return bunkerSuppliedMgo;
	}

	public void setBunkerSuppliedMgo(String bunkerSuppliedMgo) {
		this.bunkerSuppliedMgo = bunkerSuppliedMgo;
	}

	public String getPob() {
		return pob;
	}

	public void setPob(String pob) {
		this.pob = pob;
	}

	public String getPobRobFo() {
		return pobRobFo;
	}

	public void setPobRobFo(String pobRobFo) {
		this.pobRobFo = pobRobFo;
	}

	public String getPobRobGo() {
		return pobRobGo;
	}

	public void setPobRobGo(String pobRobGo) {
		this.pobRobGo = pobRobGo;
	}

	public String getUnberth() {
		return unberth;
	}

	public void setUnberth(String unberth) {
		this.unberth = unberth;
	}

	public String getUnberthedRobFo() {
		return unberthedRobFo;
	}

	public void setUnberthedRobFo(String unberthedRobFo) {
		this.unberthedRobFo = unberthedRobFo;
	}

	public String getUnberthedRobGo() {
		return unberthedRobGo;
	}

	public void setUnberthedRobGo(String unberthedRobGo) {
		this.unberthedRobGo = unberthedRobGo;
	}

	public String getBospTime() {
		return bospTime;
	}

	public void setBospTime(String bospTime) {
		this.bospTime = bospTime;
	}

	public String getBospHfoRob() {
		return bospHfoRob;
	}

	public void setBospHfoRob(String bospHfoRob) {
		this.bospHfoRob = bospHfoRob;
	}

	public String getBospMgoRob() {
		return bospMgoRob;
	}

	public void setBospMgoRob(String bospMgoRob) {
		this.bospMgoRob = bospMgoRob;
	}

	public String getNextPort() {
		return nextPort;
	}

	public void setNextPort(String nextPort) {
		this.nextPort = nextPort;
	}

	public String getDistnceToGo() {
		return distnceToGo;
	}

	public void setDistnceToGo(String distnceToGo) {
		this.distnceToGo = distnceToGo;
	}

	public String getDraftAft() {
		return draftAft;
	}

	public void setDraftAft(String draftAft) {
		this.draftAft = draftAft;
	}

	public String getAveperTeu() {
		return aveperTeu;
	}

	public void setAveperTeu(String aveperTeu) {
		this.aveperTeu = aveperTeu;
	}

	public String getNoOfTugsUnberthing() {
		return noOfTugsUnberthing;
	}

	public void setNoOfTugsUnberthing(String noOfTugsUnberthing) {
		this.noOfTugsUnberthing = noOfTugsUnberthing;
	}

	public String getNoOfHoursUnberthing() {
		return noOfHoursUnberthing;
	}

	public void setNoOfHoursUnberthing(String noOfHoursUnberthing) {
		this.noOfHoursUnberthing = noOfHoursUnberthing;
	}

	public String getSteveDoreDamage() {
		return steveDoreDamage;
	}

	public void setSteveDoreDamage(String steveDoreDamage) {
		this.steveDoreDamage = steveDoreDamage;
	}

	public String getHatchCoverMoves() {
		return hatchCoverMoves;
	}

	public void setHatchCoverMoves(String hatchCoverMoves) {
		this.hatchCoverMoves = hatchCoverMoves;
	}

	public String getEconomicalSpeed() {
		return economicalSpeed;
	}

	public void setEconomicalSpeed(String economicalSpeed) {
		this.economicalSpeed = economicalSpeed;
	}

	public String getNpETA() {
		return npETA;
	}

	public void setNpETA(String npETA) {
		this.npETA = npETA;
	}

	public String getStabilityGm() {
		return stabilityGm;
	}

	public void setStabilityGm(String stabilityGm) {
		this.stabilityGm = stabilityGm;
	}

	public String getStabilityBm() {
		return stabilityBm;
	}

	public void setStabilityBm(String stabilityBm) {
		this.stabilityBm = stabilityBm;
	}

	public String getStabilityTm() {
		return stabilityTm;
	}

	public void setStabilityTm(String stabilityTm) {
		this.stabilityTm = stabilityTm;
	}

	public String getDirection() {
		return direction;
	}

	public void setDirection(String direction) {
		this.direction = direction;
	}

	public String getEosp() {
		return eosp;
	}

	public void setEosp(String eosp) {
		this.eosp = eosp;
	}

	public String getDistanceCoveredPilot() {
		return distanceCoveredPilot;
	}

	public void setDistanceCoveredPilot(String distanceCoveredPilot) {
		this.distanceCoveredPilot = distanceCoveredPilot;
	}

	

	public String getTimetakenPilot() {
		return timetakenPilot;
	}

	public void setTimetakenPilot(String timetakenPilot) {
		this.timetakenPilot = timetakenPilot;
	}

	public String getHfoRob() {
		return hfoRob;
	}

	public void setHfoRob(String hfoRob) {
		this.hfoRob = hfoRob;
	}

	public String getMgoRob() {
		return mgoRob;
	}

	public void setMgoRob(String mgoRob) {
		this.mgoRob = mgoRob;
	}

	public String getHfoConsump() {
		return hfoConsump;
	}

	public void setHfoConsump(String hfoConsump) {
		this.hfoConsump = hfoConsump;
	}

	public String getMgoConsump() {
		return mgoConsump;
	}

	public void setMgoConsump(String mgoConsump) {
		this.mgoConsump = mgoConsump;
	}

	public String getPilotBoardDateTime() {
		return pilotBoardDateTime;
	}

	public void setPilotBoardDateTime(String pilotBoardDateTime) {
		this.pilotBoardDateTime = pilotBoardDateTime;
	}

	public String gethFoRobPilotBoard() {
		return hFoRobPilotBoard;
	}

	public void sethFoRobPilotBoard(String hFoRobPilotBoard) {
		this.hFoRobPilotBoard = hFoRobPilotBoard;
	}

	public String gethGoRobPilotBoard() {
		return hGoRobPilotBoard;
	}

	public void sethGoRobPilotBoard(String hGoRobPilotBoard) {
		this.hGoRobPilotBoard = hGoRobPilotBoard;
	}

	public String getPilotArrivalBerth() {
		return pilotArrivalBerth;
	}

	public void setPilotArrivalBerth(String pilotArrivalBerth) {
		this.pilotArrivalBerth = pilotArrivalBerth;
	}

	public String getHfoRobArrivalBerth() {
		return hfoRobArrivalBerth;
	}

	public void setHfoRobArrivalBerth(String hfoRobArrivalBerth) {
		this.hfoRobArrivalBerth = hfoRobArrivalBerth;
	}

	public String getHgoRobArrivalBerth() {
		return hgoRobArrivalBerth;
	}

	public void setHgoRobArrivalBerth(String hgoRobArrivalBerth) {
		this.hgoRobArrivalBerth = hgoRobArrivalBerth;
	}

	public String getDrafAft() {
		return drafAft;
	}

	public void setDrafAft(String drafAft) {
		this.drafAft = drafAft;
	}

	public String getDraftFwd() {
		return draftFwd;
	}

	public void setDraftFwd(String draftFwd) {
		this.draftFwd = draftFwd;
	}

	public String getAverageSpeed() {
		return averageSpeed;
	}

	public void setAverageSpeed(String averageSpeed) {
		this.averageSpeed = averageSpeed;
	}

	public String getRpm() {
		return rpm;
	}

	public void setRpm(String rpm) {
		this.rpm = rpm;
	}

	public String getPitch() {
		return pitch;
	}

	public void setPitch(String pitch) {
		this.pitch = pitch;
	}

	public String getSlip() {
		return slip;
	}

	public void setSlip(String slip) {
		this.slip = slip;
	}

	public String getWindDirection() {
		return windDirection;
	}

	public void setWindDirection(String windDirection) {
		this.windDirection = windDirection;
	}

	public String getArrivalDate() {
		return arrivalDate;
	}

	public void setArrivalDate(String arrivalDate) {
		this.arrivalDate = arrivalDate;
	}

	public String getArrivalPort() {
		return arrivalPort;
	}

	public void setArrivalPort(String arrivalPort) {
		this.arrivalPort = arrivalPort;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public String getDistanceCover() {
		return distanceCover;
	}

	public void setDistanceCover(String distanceCover) {
		this.distanceCover = distanceCover;
	}

	public String getSpeed() {
		return speed;
	}

	public void setSpeed(String speed) {
		this.speed = speed;
	}

	public String getPerDayFO() {
		return perDayFO;
	}

	public void setPerDayFO(String perDayFO) {
		this.perDayFO = perDayFO;
	}

	public String getTcpSpeed() {
		return tcpSpeed;
	}

	public void setTcpSpeed(String tcpSpeed) {
		this.tcpSpeed = tcpSpeed;
	}

	public String getTimeGMT() {
		return timeGMT;
	}

	public void setTimeGMT(String timeGMT) {
		this.timeGMT = timeGMT;
	}

	public String getTimeACTHrs() {
		return timeACTHrs;
	}

	public void setTimeACTHrs(String timeACTHrs) {
		this.timeACTHrs = timeACTHrs;
	}

	public String getTimeACTDays() {
		return timeACTDays;
	}

	public void setTimeACTDays(String timeACTDays) {
		this.timeACTDays = timeACTDays;
	}

	public String getTimeTCP() {
		return timeTCP;
	}

	public void setTimeTCP(String timeTCP) {
		this.timeTCP = timeTCP;
	}

	public String getFuelOilROB() {
		return fuelOilROB;
	}

	public void setFuelOilROB(String fuelOilROB) {
		this.fuelOilROB = fuelOilROB;
	}

	public String getFuelOilACT() {
		return fuelOilACT;
	}

	public void setFuelOilACT(String fuelOilACT) {
		this.fuelOilACT = fuelOilACT;
	}

	public String getFuelOilTCP() {
		return fuelOilTCP;
	}

	public void setFuelOilTCP(String fuelOilTCP) {
		this.fuelOilTCP = fuelOilTCP;
	}

	public String getGasOilROB() {
		return gasOilROB;
	}

	public void setGasOilROB(String gasOilROB) {
		this.gasOilROB = gasOilROB;
	}

	public String getGasOilACT() {
		return gasOilACT;
	}

	public void setGasOilACT(String gasOilACT) {
		this.gasOilACT = gasOilACT;
	}

	public String getGasOilTCP() {
		return gasOilTCP;
	}

	public void setGasOilTCP(String gasOilTCP) {
		this.gasOilTCP = gasOilTCP;
	}

	public String getSeaStateDirection() {
		return seaStateDirection;
	}

	public void setSeaStateDirection(String seaStateDirection) {
		this.seaStateDirection = seaStateDirection;
	}

	public String getSeaStateSEA() {
		return seaStateSEA;
	}

	public void setSeaStateSEA(String seaStateSEA) {
		this.seaStateSEA = seaStateSEA;
	}

	public String getSeaStateDepatureDt() {
		return seaStateDepatureDt;
	}

	public void setSeaStateDepatureDt(String seaStateDepatureDt) {
		this.seaStateDepatureDt = seaStateDepatureDt;
	}

	public String getSeaStateGMT() {
		return seaStateGMT;
	}

	public void setSeaStateGMT(String seaStateGMT) {
		this.seaStateGMT = seaStateGMT;
	}

	public String getSeaStateHrs() {
		return seaStateHrs;
	}

	public void setSeaStateHrs(String seaStateHrs) {
		this.seaStateHrs = seaStateHrs;
	}

	public String getSeaStateDays() {
		return seaStateDays;
	}

	public void setSeaStateDays(String seaStateDays) {
		this.seaStateDays = seaStateDays;
	}

	public String getSeaStatePerDayFO() {
		return seaStatePerDayFO;
	}

	public void setSeaStatePerDayFO(String seaStatePerDayFO) {
		this.seaStatePerDayFO = seaStatePerDayFO;
	}

	public String getBunkerFO() {
		return bunkerFO;
	}

	public void setBunkerFO(String bunkerFO) {
		this.bunkerFO = bunkerFO;
	}

	public String getBunkerGO() {
		return bunkerGO;
	}

	public void setBunkerGO(String bunkerGO) {
		this.bunkerGO = bunkerGO;
	}

	public String getFuelOilROB1() {
		return fuelOilROB1;
	}

	public void setFuelOilROB1(String fuelOilROB1) {
		this.fuelOilROB1 = fuelOilROB1;
	}

	public String getFuelOilACT1() {
		return fuelOilACT1;
	}

	public void setFuelOilACT1(String fuelOilACT1) {
		this.fuelOilACT1 = fuelOilACT1;
	}

	public String getFuelOilTCP1() {
		return fuelOilTCP1;
	}

	public void setFuelOilTCP1(String fuelOilTCP1) {
		this.fuelOilTCP1 = fuelOilTCP1;
	}

	public String getGasOilROB1() {
		return gasOilROB1;
	}

	public void setGasOilROB1(String gasOilROB1) {
		this.gasOilROB1 = gasOilROB1;
	}

	public String getGasOilACT1() {
		return gasOilACT1;
	}

	public void setGasOilACT1(String gasOilACT1) {
		this.gasOilACT1 = gasOilACT1;
	}

	public String getGasOilTCP1() {
		return gasOilTCP1;
	}

	public void setGasOilTCP1(String gasOilTCP1) {
		this.gasOilTCP1 = gasOilTCP1;
	}

	public String getReeferA() {
		return reeferA;
	}

	public void setReeferA(String reeferA) {
		this.reeferA = reeferA;
	}

	public String getReeferD() {
		return reeferD;
	}

	public void setReeferD(String reeferD) {
		this.reeferD = reeferD;
	}

	public String getReeferL() {
		return reeferL;
	}

	public void setReeferL(String reeferL) {
		this.reeferL = reeferL;
	}

	public String getReeferT() {
		return reeferT;
	}

	public void setReeferT(String reeferT) {
		this.reeferT = reeferT;
	}

	public String getCargoWeightA() {
		return cargoWeightA;
	}

	public void setCargoWeightA(String cargoWeightA) {
		this.cargoWeightA = cargoWeightA;
	}

	public String getCargoWeightD() {
		return cargoWeightD;
	}

	public void setCargoWeightD(String cargoWeightD) {
		this.cargoWeightD = cargoWeightD;
	}

	public String getCargoWeightL() {
		return cargoWeightL;
	}

	public void setCargoWeightL(String cargoWeightL) {
		this.cargoWeightL = cargoWeightL;
	}

	public String getCargoWeightT() {
		return cargoWeightT;
	}

	public void setCargoWeightT(String cargoWeightT) {
		this.cargoWeightT = cargoWeightT;
	}

	public String getUndescCargo() {
		return undescCargo;
	}

	public void setUndescCargo(String undescCargo) {
		this.undescCargo = undescCargo;
	}

	public String getSectorId() {
		return sectorId;
	}

	public void setSectorId(String sectorId) {
		this.sectorId = sectorId;
	}

	public String getVoyageNo() {
		return voyageNo;
	}

	public void setVoyageNo(String voyageNo) {
		this.voyageNo = voyageNo;
	}

	public String getVessel() {
		return vessel;
	}

	public void setVessel(String vessel) {
		this.vessel = vessel;
	}

	public String getSchDateTime() {
		return schDateTime;
	}

	public void setSchDateTime(String schDateTime) {
		this.schDateTime = schDateTime;
	}

	public String getEospDeptDatetime() {
		return eospDeptDatetime;
	}

	public void setEospDeptDatetime(String eospDeptDatetime) {
		this.eospDeptDatetime = eospDeptDatetime;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getGmt() {
		return gmt;
	}

	public void setGmt(String gmt) {
		this.gmt = gmt;
	}

	public String getEospFoDeptRob() {
		return eospFoDeptRob;
	}

	public void setEospFoDeptRob(String eospFoDeptRob) {
		this.eospFoDeptRob = eospFoDeptRob;
	}

	public String getEospGoDeptRob() {
		return eospGoDeptRob;
	}

	public void setEospGoDeptRob(String eospGoDeptRob) {
		this.eospGoDeptRob = eospGoDeptRob;
	}

	public String getWindForce() {
		return windForce;
	}

	public void setWindForce(String windForce) {
		this.windForce = windForce;
	}

	public String getSeaCondition() {
		return seaCondition;
	}

	public void setSeaCondition(String seaCondition) {
		this.seaCondition = seaCondition;
	}

	public String getDwtOnSailing() {
		return dwtOnSailing;
	}

	public void setDwtOnSailing(String dwtOnSailing) {
		this.dwtOnSailing = dwtOnSailing;
	}

	public String getBallastOnBoard() {
		return ballastOnBoard;
	}

	public void setBallastOnBoard(String ballastOnBoard) {
		this.ballastOnBoard = ballastOnBoard;
	}

	

	public String getCragoWeightONBoard() {
		return cragoWeightONBoard;
	}

	public void setCragoWeightONBoard(String cragoWeightONBoard) {
		this.cragoWeightONBoard = cragoWeightONBoard;
	}

	public String getEospDraftFwd() {
		return eospDraftFwd;
	}

	public void setEospDraftFwd(String eospDraftFwd) {
		this.eospDraftFwd = eospDraftFwd;
	}

	public String getEospDraftAft() {
		return eospDraftAft;
	}

	public void setEospDraftAft(String eospDraftAft) {
		this.eospDraftAft = eospDraftAft;
	}

	public String getDeptDraftFwd() {
		return deptDraftFwd;
	}

	public void setDeptDraftFwd(String deptDraftFwd) {
		this.deptDraftFwd = deptDraftFwd;
	}

	public String getDeptDraftAft() {
		return deptDraftAft;
	}

	public void setDeptDraftAft(String deptDraftAft) {
		this.deptDraftAft = deptDraftAft;
	}

	public String getReportType() {
		return reportType;
	}

	public void setReportType(String reportType) {
		this.reportType = reportType;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getAct() {
		return act;
	}

	public void setAct(String act) {
		this.act = act;
	}

	public String getTcp() {
		return tcp;
	}

	public void setTcp(String tcp) {
		this.tcp = tcp;
	}

	public String getAdDraft() {
		return adDraft;
	}

	public void setAdDraft(String adDraft) {
		this.adDraft = adDraft;
	}

	public String getErrorMsg() {
		return errorMsg;
	}

	public void setErrorMsg(String errorMsg) {
		this.errorMsg = errorMsg;
	}

	public String getSubject() {
		return subject;
	}

	public void setSubject(String subject) {
		this.subject = subject;
	}

	public boolean isSpcaError() {
		return spcaError;
	}

	public void setSpcaError(boolean spcaError) {
		this.spcaError = spcaError;
	}

	
	
}