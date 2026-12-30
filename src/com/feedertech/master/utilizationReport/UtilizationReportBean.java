package com.feedertech.master.utilizationReport;

import java.util.List;
import java.util.Map;

import com.feedertech.commercial.bunkerType.ArrivalBunkerTypeBean;
import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;
import com.feedertech.finance.controlscreen.estimates.Estimates;

@AuditLoggableType(tableName = "VESSEL_ARRIVAL_HDR", formCode = "F0117")
public class UtilizationReportBean {
private String estimatestatus;
	private String vesselCode;
	private String voyageId;
	private String port;
	private String arrivalId;
	private String arrivalIdCR;
	private String vesselName;
	private String	arrival_id;
	private String portCode;
	private String portSeq;
	private String vesselFlag;
	private String callSign;
	private String harbourDate;
	private String pilotStationDate;
	private String anchoredDate;
	private String anchoredAwayDate;
	private String pilotOnBoardDate;
	private String birthedOnDate;
	private String birthNo;
	private String noOfTugs;
	private String forward;
	private String after;
	private String expectDepartDate;
	private String berthingDelay;
	private String berthingDelayHour;
	private String berthingDelayMin;
	private String comments;
	private String tugBirthTime;
	private String flagOfficialNo;
	private String tugOvertime="NO";
	private String vesselOptr;
	private String remarks;
	

	private String portisocode;
	
	private String wfmdt;
	private String berthreson;
	private String shiftremarks;
	private String odremarks;
	private Double outofwin;
	private Double opshrs;
	private String winportstay;
	private Integer winmoves;
	private Double bmph;
	private Integer excessmoves;
	private Double cmph;
	private Integer scrans;
	private Integer totalTeus;
	private String winmoves1;
	
	
	//////////////////////////////////////

	private String sailingDate;
 	private Integer wbDischargeTeus;
	private Integer ebDischargeTeus;
	private Integer nbDischargeTeus;
	private Integer sbDischargeTeus;
	
	private Integer ebDischargeTons;
	private Integer wbDischargeTons;
	private Integer nbDischargeTons;
	private Integer sbDischargeTons;
	
	private Integer wbAllocationTeus;
	private Integer ebAllocationTeus;
	private Integer nbAllocationTeus;
	private Integer sbAllocationTeus;
	
	private Integer ebAllocationTons;
	private Integer wbAllocationTons;
	private Integer nbAllocationTons;
	private Integer sbAllocationTons;
	
	private Integer wbUtilizationTeus;
	private Integer ebUtilizationTeus;
	private Integer nbUtilizationTeus;
	private Integer sbUtilizationTeus;
	
	private Integer ebUtilizationTons;
	private Integer wbUtilizationTons;
	private Integer nbUtilizationTons;
	private Integer sbUtilizationTons;
	
	private String polBound;
	private String pol;
	private String pod;
	private String voyage;
	private String vessel;
	private String sector;
	private String podBound;
	private String portPair;
	
	private String chartHeaderOne;
	private String chartHeaderTwo;
	
	
	 
	private List<Map<String, Object>> nblist;
	private List<Map<String, Object>> sblist;
	 
	
	

	public List<Map<String, Object>> getNblist() {
		return nblist;
	}

	public void setNblist(List<Map<String, Object>> nblist) {
		this.nblist = nblist;
	}

	public List<Map<String, Object>> getSblist() {
		return sblist;
	}

	public void setSblist(List<Map<String, Object>> sblist) {
		this.sblist = sblist;
	}

	public String getChartHeaderOne() {
		return chartHeaderOne;
	}

	public void setChartHeaderOne(String chartHeaderOne) {
		this.chartHeaderOne = chartHeaderOne;
	}

	public String getChartHeaderTwo() {
		return chartHeaderTwo;
	}

	public void setChartHeaderTwo(String chartHeaderTwo) {
		this.chartHeaderTwo = chartHeaderTwo;
	}

	public String getPodBound() {
		return podBound;
	}

	public void setPodBound(String podBound) {
		this.podBound = podBound;
	}

	public String getSailingDate() {
		return sailingDate;
	}

	public void setSailingDate(String sailingDate) {
		this.sailingDate = sailingDate;
	}

	public Integer getWbDischargeTeus() {
		return wbDischargeTeus;
	}

	public void setWbDischargeTeus(Integer wbDischargeTeus) {
		this.wbDischargeTeus = wbDischargeTeus;
	}

	public Integer getEbDischargeTeus() {
		return ebDischargeTeus;
	}

	public void setEbDischargeTeus(Integer ebDischargeTeus) {
		this.ebDischargeTeus = ebDischargeTeus;
	}

	public Integer getNbDischargeTeus() {
		return nbDischargeTeus;
	}

	public void setNbDischargeTeus(Integer nbDischargeTeus) {
		this.nbDischargeTeus = nbDischargeTeus;
	}

	public Integer getSbDischargeTeus() {
		return sbDischargeTeus;
	}

	public void setSbDischargeTeus(Integer sbDischargeTeus) {
		this.sbDischargeTeus = sbDischargeTeus;
	}

	public Integer getEbDischargeTons() {
		return ebDischargeTons;
	}

	public void setEbDischargeTons(Integer ebDischargeTons) {
		this.ebDischargeTons = ebDischargeTons;
	}

	public Integer getWbDischargeTons() {
		return wbDischargeTons;
	}

	public void setWbDischargeTons(Integer wbDischargeTons) {
		this.wbDischargeTons = wbDischargeTons;
	}

	public Integer getNbDischargeTons() {
		return nbDischargeTons;
	}

	public void setNbDischargeTons(Integer nbDischargeTons) {
		this.nbDischargeTons = nbDischargeTons;
	}

	public Integer getSbDischargeTons() {
		return sbDischargeTons;
	}

	public void setSbDischargeTons(Integer sbDischargeTons) {
		this.sbDischargeTons = sbDischargeTons;
	}

	public Integer getWbAllocationTeus() {
		return wbAllocationTeus;
	}

	public void setWbAllocationTeus(Integer wbAllocationTeus) {
		this.wbAllocationTeus = wbAllocationTeus;
	}

	public Integer getEbAllocationTeus() {
		return ebAllocationTeus;
	}

	public void setEbAllocationTeus(Integer ebAllocationTeus) {
		this.ebAllocationTeus = ebAllocationTeus;
	}

	public Integer getNbAllocationTeus() {
		return nbAllocationTeus;
	}

	public void setNbAllocationTeus(Integer nbAllocationTeus) {
		this.nbAllocationTeus = nbAllocationTeus;
	}

	public Integer getSbAllocationTeus() {
		return sbAllocationTeus;
	}

	public void setSbAllocationTeus(Integer sbAllocationTeus) {
		this.sbAllocationTeus = sbAllocationTeus;
	}

	public Integer getEbAllocationTons() {
		return ebAllocationTons;
	}

	public void setEbAllocationTons(Integer ebAllocationTons) {
		this.ebAllocationTons = ebAllocationTons;
	}

	public Integer getWbAllocationTons() {
		return wbAllocationTons;
	}

	public void setWbAllocationTons(Integer wbAllocationTons) {
		this.wbAllocationTons = wbAllocationTons;
	}

	public Integer getNbAllocationTons() {
		return nbAllocationTons;
	}

	public void setNbAllocationTons(Integer nbAllocationTons) {
		this.nbAllocationTons = nbAllocationTons;
	}

	public Integer getSbAllocationTons() {
		return sbAllocationTons;
	}

	public void setSbAllocationTons(Integer sbAllocationTons) {
		this.sbAllocationTons = sbAllocationTons;
	}

	public Integer getWbUtilizationTeus() {
		return wbUtilizationTeus;
	}

	public void setWbUtilizationTeus(Integer wbUtilizationTeus) {
		this.wbUtilizationTeus = wbUtilizationTeus;
	}

	public Integer getEbUtilizationTeus() {
		return ebUtilizationTeus;
	}

	public void setEbUtilizationTeus(Integer ebUtilizationTeus) {
		this.ebUtilizationTeus = ebUtilizationTeus;
	}

	public Integer getNbUtilizationTeus() {
		return nbUtilizationTeus;
	}

	public void setNbUtilizationTeus(Integer nbUtilizationTeus) {
		this.nbUtilizationTeus = nbUtilizationTeus;
	}

	public Integer getSbUtilizationTeus() {
		return sbUtilizationTeus;
	}

	public void setSbUtilizationTeus(Integer sbUtilizationTeus) {
		this.sbUtilizationTeus = sbUtilizationTeus;
	}

	public Integer getEbUtilizationTons() {
		return ebUtilizationTons;
	}

	public void setEbUtilizationTons(Integer ebUtilizationTons) {
		this.ebUtilizationTons = ebUtilizationTons;
	}

	public Integer getWbUtilizationTons() {
		return wbUtilizationTons;
	}

	public void setWbUtilizationTons(Integer wbUtilizationTons) {
		this.wbUtilizationTons = wbUtilizationTons;
	}

	public Integer getNbUtilizationTons() {
		return nbUtilizationTons;
	}

	public void setNbUtilizationTons(Integer nbUtilizationTons) {
		this.nbUtilizationTons = nbUtilizationTons;
	}

	public Integer getSbUtilizationTons() {
		return sbUtilizationTons;
	}

	public void setSbUtilizationTons(Integer sbUtilizationTons) {
		this.sbUtilizationTons = sbUtilizationTons;
	}

	public String getPolBound() {
		return polBound;
	}

	public void setPolBound(String polBound) {
		this.polBound = polBound;
	}

	public String getPol() {
		return pol;
	}

	public void setPol(String pol) {
		this.pol = pol;
	}

	public String getPod() {
		return pod;
	}

	public void setPod(String pod) {
		this.pod = pod;
	}

	public String getVoyage() {
		return voyage;
	}

	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}

	public String getVessel() {
		return vessel;
	}

	public void setVessel(String vessel) {
		this.vessel = vessel;
	}

	public String getSector() {
		return sector;
	}

	public void setSector(String sector) {
		this.sector = sector;
	}

	public Double getOpshrs() {
		return opshrs;
	}

	public void setOpshrs(Double opshrs) {
		this.opshrs = opshrs;
	}

	public Integer getWinmoves() {
		return winmoves;
	}

	public void setWinmoves(Integer winmoves) {
		this.winmoves = winmoves;
	}

	 

	public Double getBmph() {
		return bmph;
	}

	public void setBmph(Double bmph) {
		this.bmph = bmph;
	}

	public Double getCmph() {
		return cmph;
	}

	public void setCmph(Double cmph) {
		this.cmph = cmph;
	}

	public Integer getExcessmoves() {
		return excessmoves;
	}

	public void setExcessmoves(Integer excessmoves) {
		this.excessmoves = excessmoves;
	}

 

	public Integer getScrans() {
		return scrans;
	}

	public void setScrans(Integer scrans) {
		this.scrans = scrans;
	}

	public Integer getTotalTeus() {
		return totalTeus;
	}

	public void setTotalTeus(Integer totalTeus) {
		this.totalTeus = totalTeus;
	}

	public String getWinmoves1() {
		return winmoves1;
	}

	public void setWinmoves1(String winmoves1) {
		this.winmoves1 = winmoves1;
	}

 

	public String getWfmdt() {
		return wfmdt;
	}

	public void setWfmdt(String wfmdt) {
		this.wfmdt = wfmdt;
	}

	public String getBerthreson() {
		return berthreson;
	}

	public void setBerthreson(String berthreson) {
		this.berthreson = berthreson;
	}

	public String getShiftremarks() {
		return shiftremarks;
	}

	public void setShiftremarks(String shiftremarks) {
		this.shiftremarks = shiftremarks;
	}

	public String getOdremarks() {
		return odremarks;
	}

	public void setOdremarks(String odremarks) {
		this.odremarks = odremarks;
	}

	public Double getOutofwin() {
		return outofwin;
	}

	public void setOutofwin(Double outofwin) {
		this.outofwin = outofwin;
	} 
	public String getWinportstay() {
		return winportstay;
	}

	public void setWinportstay(String winportstay) {
		this.winportstay = winportstay;
	}
  
	public String getPortisocode() {
		return portisocode;
	}

	public void setPortisocode(String portisocode) {
		this.portisocode = portisocode;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getTugOvertime() {
		return tugOvertime;
	}

	public void setTugOvertime(String tugOvertime) {
		this.tugOvertime = tugOvertime;
	}

	private List<ArrivalBunkerTypeBean> bunkerTypeList;
	private boolean isEdit = false;
	private String tug1Hour;
	private String tug1Min;
	private String tug2Hour;
	private Double tug1hp;
	private Double tug2hp;
	private Double tug3hp;
	private Double tug4hp;
	private String holiday;
	public String getHoliday() {
		return holiday;
	}

	public void setHoliday(String holiday) {
		this.holiday = holiday;
	}

	public Double getTug1hp() {
		return tug1hp;
	}

	public void setTug1hp(Double tug1hp) {
		this.tug1hp = tug1hp;
	}

	public Double getTug2hp() {
		return tug2hp;
	}

	public void setTug2hp(Double tug2hp) {
		this.tug2hp = tug2hp;
	}

	public Double getTug3hp() {
		return tug3hp;
	}

	public void setTug3hp(Double tug3hp) {
		this.tug3hp = tug3hp;
	}

	public Double getTug4hp() {
		return tug4hp;
	}

	public void setTug4hp(Double tug4hp) {
		this.tug4hp = tug4hp;
	}

	public void setEdit(boolean isEdit) {
		this.isEdit = isEdit;
	}

	private String tug2Min;
	private String tug3Hour;
	private String tug3Min;
	private String tug4Hour;
	private String tug4Min;
	private String cntype;
	private String remarks_first_approval;
	private String remarks_second_approval;
	private String tug1;
	private String tug2;
	private String tug3;
	private String tug4;
	private String createdBy;
	private String pilotAway;
	private double prevDeptQuantity;
	private String eStatus;
	private String goStatus;
	private String foStatus;
	private double cost = 0.0;
	//vessel performance
	private String voyageCode;
	private String fromDate;
	private String toDate;
	private String eosp;
	private String pilotStation;
	private String anchored;
	private String anchoredAway;
	private String pilotOnBoard;
	private String berthed;
	private String berthNo;
	private String draftFwd;
	private String draftAwt;
	private String etd;	
	
	private String departureDate;
	private String comLoading;
	private String compLoading;
	private String cmDischarged;
	private String pobForSail;
	private String vesselSail;
	private String compDischarge;
	private String cosp;
	private String vesselUnBerth;
	private String nxtPort;
	private String draftAf;
	private String draftFw;
	private String etaNxtPort;
	private String speed;
	private String miscCost;
	private String noOfHatches;
	private String totalHatches;
	private String gearBox;
	private double portStay;
	private String ancillaries;
	private String slotLoss;
	private String foConsumpionQty;
	private String goConsumptionQty;
	private String fuelSuppliedDate;
	private String foSuppliedQty;
	private String foSuppliedRate;
	private String goSuppliedQty;
	private String goSuppliedRate;
	
	private Integer slNo;
	private Integer noOfCalls;
	private String service;
	private String rot;
	private Integer weekNo;
	private Integer productWeekNo;
	private String month;
	private Integer totalMoves;
	private String arrived;
	private Integer loading;
	private Integer dish;
	private String rotationNo;
	private String arrivedMonth;
	private Integer crans;
	private double berthStay;
	private double productivity;
	private Integer week;
	private String portISO;
	private double berthingDelay1;
	private String portCodeISO;
	private Integer pilotHrs;
	private String company;
	
	private String level1Approval;
	private String level2Approval;
	private String status;
	private int rowId;
	private String arrivedDate;
	private String vesselId;
	private String status1;
	private String status2;
	private String wfm;
	private String wdu;
	private String wmv;
	private double waitingTime;
	private double idleBerth;
	private double berthProd;
	private double terminalProd;
	private String weekAndYear;
	private double idleUnBerth;
	private double idlePostTime;
	private Integer totLoad;
	private Integer totDischarge;
	
	private Integer dischargeTeus;
	private Integer loadTeus;
	
	private Integer loadtotal20;
	private Integer loadtotal40;
	private Integer dischargetotal20;
	private Integer dischargetotal40;
	
	private String opsCommenced;
	private String opsCompleted;
	
	private Double  shiftingDelay;
	private Double  loadtonnage;
	private Double  disctonnage;
	private Double  totaltonnage;
	
	// onboard sectors- Galex,SGS,CSC
	
	private Integer seq;
 	private Integer loadTon; 
	private Integer disTeus; 
	private Integer disTon; 
	private Integer onbTeus; 
	private Integer onbTon; 
	private Integer alloTeus; 
	private Integer alloTon;
	private Integer utiTeus;
	private Integer utiTon;
	private Integer diffTeus;
	private Integer diffTon;
  
	private Double actualspeed;
	private Double proformaspeed;
	
	
	
	
	
	public Double getActualspeed() {
		return actualspeed;
	}

	public void setActualspeed(Double actualspeed) {
		this.actualspeed = actualspeed;
	}

	public Double getProformaspeed() {
		return proformaspeed;
	}

	public void setProformaspeed(Double proformaspeed) {
		this.proformaspeed = proformaspeed;
	}

	public Integer getSeq() {
		return seq;
	}

	public void setSeq(Integer seq) {
		this.seq = seq;
	}

	public Integer getLoadTon() {
		return loadTon;
	}

	public void setLoadTon(Integer loadTon) {
		this.loadTon = loadTon;
	}

	public Integer getDisTeus() {
		return disTeus;
	}

	public void setDisTeus(Integer disTeus) {
		this.disTeus = disTeus;
	}

	public Integer getDisTon() {
		return disTon;
	}

	public void setDisTon(Integer disTon) {
		this.disTon = disTon;
	}

	public Integer getOnbTeus() {
		return onbTeus;
	}

	public void setOnbTeus(Integer onbTeus) {
		this.onbTeus = onbTeus;
	}

	public Integer getOnbTon() {
		return onbTon;
	}

	public void setOnbTon(Integer onbTon) {
		this.onbTon = onbTon;
	}

	public Integer getAlloTeus() {
		return alloTeus;
	}

	public void setAlloTeus(Integer alloTeus) {
		this.alloTeus = alloTeus;
	}

	public Integer getAlloTon() {
		return alloTon;
	}

	public void setAlloTon(Integer alloTon) {
		this.alloTon = alloTon;
	}

	public Integer getUtiTeus() {
		return utiTeus;
	}

	public void setUtiTeus(Integer utiTeus) {
		this.utiTeus = utiTeus;
	}

	public Integer getUtiTon() {
		return utiTon;
	}

	public void setUtiTon(Integer utiTon) {
		this.utiTon = utiTon;
	}

	public Integer getDiffTeus() {
		return diffTeus;
	}

	public void setDiffTeus(Integer diffTeus) {
		this.diffTeus = diffTeus;
	}

	public Integer getDiffTon() {
		return diffTon;
	}

	public void setDiffTon(Integer diffTon) {
		this.diffTon = diffTon;
	}

	public Double getShiftingDelay() {
		return shiftingDelay;
	}

	public void setShiftingDelay(Double shiftingDelay) {
		this.shiftingDelay = shiftingDelay;
	}

	public Double getLoadtonnage() {
		return loadtonnage;
	}

	public void setLoadtonnage(Double loadtonnage) {
		this.loadtonnage = loadtonnage;
	}

	public Double getDisctonnage() {
		return disctonnage;
	}

	public void setDisctonnage(Double disctonnage) {
		this.disctonnage = disctonnage;
	}

	public Double getTotaltonnage() {
		return totaltonnage;
	}

	public void setTotaltonnage(Double totaltonnage) {
		this.totaltonnage = totaltonnage;
	}

	public String getOpsCommenced() {
		return opsCommenced;
	}

	public void setOpsCommenced(String opsCommenced) {
		this.opsCommenced = opsCommenced;
	}

	public String getOpsCompleted() {
		return opsCompleted;
	}

	public void setOpsCompleted(String opsCompleted) {
		this.opsCompleted = opsCompleted;
	}

	public Integer getDischargeTeus() {
		return dischargeTeus;
	}

	public void setDischargeTeus(Integer dischargeTeus) {
		this.dischargeTeus = dischargeTeus;
	}

	public Integer getLoadTeus() {
		return loadTeus;
	}

	public void setLoadTeus(Integer loadTeus) {
		this.loadTeus = loadTeus;
	}

	public Integer getLoadtotal20() {
		return loadtotal20;
	}

	public void setLoadtotal20(Integer loadtotal20) {
		this.loadtotal20 = loadtotal20;
	}

	public Integer getLoadtotal40() {
		return loadtotal40;
	}

	public void setLoadtotal40(Integer loadtotal40) {
		this.loadtotal40 = loadtotal40;
	}

	public Integer getDischargetotal20() {
		return dischargetotal20;
	}

	public void setDischargetotal20(Integer dischargetotal20) {
		this.dischargetotal20 = dischargetotal20;
	}

	public Integer getDischargetotal40() {
		return dischargetotal40;
	}

	public void setDischargetotal40(Integer dischargetotal40) {
		this.dischargetotal40 = dischargetotal40;
	}

	public Integer getTotLoad() {
		return totLoad;
	}

	public void setTotLoad(Integer totLoad) {
		this.totLoad = totLoad;
	}

	public Integer getTotDischarge() {
		return totDischarge;
	}

	public void setTotDischarge(Integer totDischarge) {
		this.totDischarge = totDischarge;
	}

	public double getIdlePostTime() {
		return idlePostTime;
	}

	public void setIdlePostTime(double idlePostTime) {
		this.idlePostTime = idlePostTime;
	}

	public double getIdleUnBerth() {
		return idleUnBerth;
	}

	public void setIdleUnBerth(double idleUnBerth) {
		this.idleUnBerth = idleUnBerth;
	}

	public Integer getProductWeekNo() {
		return productWeekNo;
	}

	public void setProductWeekNo(Integer productWeekNo) {
		this.productWeekNo = productWeekNo;
	}

	public double getWaitingTime() {
		return waitingTime;
	}

	public void setWaitingTime(double waitingTime) {
		this.waitingTime = waitingTime;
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

	public double getTerminalProd() {
		return terminalProd;
	}

	public void setTerminalProd(double terminalProd) {
		this.terminalProd = terminalProd;
	}

	public String getWeekAndYear() {
		return weekAndYear;
	}

	public void setWeekAndYear(String weekAndYear) {
		this.weekAndYear = weekAndYear;
	}
 

	public String getWfm() {
		return wfm;
	}

	public void setWfm(String wfm) {
		this.wfm = wfm;
	}

	public String getWdu() {
		return wdu;
	}

	public void setWdu(String wdu) {
		this.wdu = wdu;
	}

	public String getWmv() {
		return wmv;
	}

	public void setWmv(String wmv) {
		this.wmv = wmv;
	}

	public int getRowId() {
		return rowId;
	}

	public void setRowId(int rowId) {
		this.rowId = rowId;
	}

	public String getArrivedDate() {
		return arrivedDate;
	}

	public void setArrivedDate(String arrivedDate) {
		this.arrivedDate = arrivedDate;
	}

	public String getVesselId() {
		return vesselId;
	}

	public void setVesselId(String vesselId) {
		this.vesselId = vesselId;
	}

	public String getStatus1() {
		return status1;
	}

	public void setStatus1(String status1) {
		this.status1 = status1;
	}

	public String getStatus2() {
		return status2;
	}

	public void setStatus2(String status2) {
		this.status2 = status2;
	}

	@AuditLoggable(fieldName = "vessel", displayName = "Vessel")
	public String getVesselCode() {
		return vesselCode;
	}

	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}

	@AuditLoggable(fieldName = "voyage_id", displayName = "Voyage")
	public String getVoyageId() {
		return voyageId;
	}

	public void setVoyageId(String voyageId) {
		this.voyageId = voyageId;
	}

	public String getPort() {
		return port;
	}

	public void setPort(String port) {
		this.port = port;
	}

	public String getArrivalId() {
		return arrivalId;
	}

	public void setArrivalId(String arrivalId) {
		this.arrivalId = arrivalId;
	}

	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	@AuditLoggable(fieldName = "port_sequence", displayName = "Port Sequence")
	public String getPortSeq() {
		return portSeq;
	}

	public void setPortSeq(String portSeq) {
		this.portSeq = portSeq;
	}

	@AuditLoggable(fieldName = "vessel_flag", displayName = "Vessel Flag")
	public String getVesselFlag() {
		return vesselFlag;
	}

	public void setVesselFlag(String vesselFlag) {
		this.vesselFlag = vesselFlag;
	}

	@AuditLoggable(fieldName = "to_port", displayName = "Port")
	public String getPortCode() {
		return portCode;
	}

	public void setPortCode(String portCode) {
		this.portCode = portCode;
	}

	public String getCallSign() {
		return callSign;
	}

	public void setCallSign(String callSign) {
		this.callSign = callSign;
	}

	@AuditLoggable(fieldName = "vessel_arrived_harbour", displayName = "Vessel Arrived Outer Harbour(EOSP) ON")
	public String getHarbourDate() {
		return harbourDate;
	}

	public void setHarbourDate(String harbourDate) {
		this.harbourDate = harbourDate;
	}

	@AuditLoggable(fieldName = "vessel_pilot_station", displayName = "Vessel Arrived Pilot Station ON")
	public String getPilotStationDate() {
		return pilotStationDate;
	}

	public void setPilotStationDate(String pilotStationDate) {
		this.pilotStationDate = pilotStationDate;
	}

	@AuditLoggable(fieldName = "anchored", displayName = "Anchored ON")
	public String getAnchoredDate() {
		return anchoredDate;
	}

	public void setAnchoredDate(String anchoredDate) {
		this.anchoredDate = anchoredDate;
	}

	@AuditLoggable(fieldName = "pilot_on_board", displayName = "Pilot On Board ON")
	public String getPilotOnBoardDate() {
		return pilotOnBoardDate;
	}

	public void setPilotOnBoardDate(String pilotOnBoardDate) {
		this.pilotOnBoardDate = pilotOnBoardDate;
	}

	@AuditLoggable(fieldName = "berthed", displayName = "Berthed ON")
	public String getBirthedOnDate() {
		return birthedOnDate;
	}

	public void setBirthedOnDate(String birthedOnDate) {
		this.birthedOnDate = birthedOnDate;
	}

	@AuditLoggable(fieldName = "draff_fwd", displayName = "Arrival Draft FWD")
	public String getForward() {
		return forward;
	}

	public void setForward(String forward) {
		this.forward = forward;
	}

	@AuditLoggable(fieldName = "draff_aft", displayName = "Arrival Draft AFT")
	public String getAfter() {
		return after;
	}

	public void setAfter(String after) {
		this.after = after;
	}

	@AuditLoggable(fieldName = "etd", displayName = "Expected Time of Departure")
	public String getExpectDepartDate() {
		return expectDepartDate;
	}

	public void setExpectDepartDate(String expectDepartDate) {
		this.expectDepartDate = expectDepartDate;
	}

	
	

	public String getBerthingDelay() {
		return berthingDelay;
	}

	public void setBerthingDelay(String berthingDelay) {
		this.berthingDelay = berthingDelay;
	}

	@AuditLoggable(fieldName = "comments", displayName = "Comments")
	public String getComments() {
		return comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}

	public List<ArrivalBunkerTypeBean> getBunkerTypeList() {
		return bunkerTypeList;
	}

	public void setBunkerTypeList(List<ArrivalBunkerTypeBean> bunkerTypeList) {
		this.bunkerTypeList = bunkerTypeList;
	}

	public String getTugBirthTime() {
		return tugBirthTime;
	}

	public void setTugBirthTime(String tugBirthTime) {
		this.tugBirthTime = tugBirthTime;
	}

	public boolean getIsEdit() {
		return isEdit;
	}

	public void setIsEdit(boolean isEdit) {
		this.isEdit = isEdit;
	}

	@AuditLoggable(fieldName = "berth_no", displayName = "Berth No")
	public String getBirthNo() {
		return birthNo;
	}

	public void setBirthNo(String birthNo) {
		this.birthNo = birthNo;
	}

	public String getNoOfTugs() {
		return noOfTugs;
	}

	public void setNoOfTugs(String noOfTugs) {
		this.noOfTugs = noOfTugs;
	}

	public String getFlagOfficialNo() {
		return flagOfficialNo;
	}

	public void setFlagOfficialNo(String flagOfficialNo) {
		this.flagOfficialNo = flagOfficialNo;
	}

	@AuditLoggable(fieldName = "anchored_away", displayName = "Anchor Aweigh")
	public String getAnchoredAwayDate() {
		return anchoredAwayDate;
	}

	public void setAnchoredAwayDate(String anchoredAwayDate) {
		this.anchoredAwayDate = anchoredAwayDate;
	}

	@AuditLoggable(fieldName = "sailing_delay_hrs", displayName = "Berthing Delay Hour")
	public String getBerthingDelayHour() {
		return berthingDelayHour;
	}

	public void setBerthingDelayHour(String berthingDelayHour) {
		this.berthingDelayHour = berthingDelayHour;
	}

	@AuditLoggable(fieldName = "sailing_delay_min", displayName = "Berthing Delay Min")
	public String getBerthingDelayMin() {
		return berthingDelayMin;
	}

	public void setBerthingDelayMin(String berthingDelayMin) {
	}

	@AuditLoggable(fieldName = "tug_1_hour", displayName = "Tug-1 Hour")
	public String getTug1Hour() {
		return tug1Hour;
	}

	public void setTug1Hour(String tug1Hour) {
		this.tug1Hour = tug1Hour;
	}

	@AuditLoggable(fieldName = "tug_1_min", displayName = "Tug-1 Min")
	public String getTug1Min() {
		return tug1Min;
	}

	public void setTug1Min(String tug1Min) {
		this.tug1Min = tug1Min;
	}

	@AuditLoggable(fieldName = "tug_2_hour", displayName = "Tug-2 Hour")
	public String getTug2Hour() {
		return tug2Hour;
	}

	public void setTug2Hour(String tug2Hour) {
		this.tug2Hour = tug2Hour;
	}

	@AuditLoggable(fieldName = "tug_3_hour", displayName = "Tug-3 Hour")
	public String getTug3Hour() {
		return tug3Hour;
	}

	public void setTug3Hour(String tug3Hour) {
		this.tug3Hour = tug3Hour;
	}

	@AuditLoggable(fieldName = "tug_2_min", displayName = "Tug-2 Min")
	public String getTug2Min() {
		return tug2Min;
	}

	public void setTug2Min(String tug2Min) {
		this.tug2Min = tug2Min;
	}

	@AuditLoggable(fieldName = "tug_3_min", displayName = "Tug-3 Min")
	public String getTug3Min() {
		return tug3Min;
	}

	public void setTug3Min(String tug3Min) {
		this.tug3Min = tug3Min;
	}

	@AuditLoggable(fieldName = "tug_4_hour", displayName = "Tug-4 Hour")
	public String getTug4Hour() {
		return tug4Hour;
	}

	public void setTug4Hour(String tug4Hour) {
		this.tug4Hour = tug4Hour;
	}

	@AuditLoggable(fieldName = "tug_4_min", displayName = "Tug-4 Min")
	public String getTug4Min() {
		return tug4Min;
	}

	public void setTug4Min(String tug4Min) {
		this.tug4Min = tug4Min;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public String getTug1() {
		return tug1;
	}

	public void setTug1(String tug1) {
		this.tug1 = tug1;
	}

	public String getTug2() {
		return tug2;
	}

	public void setTug2(String tug2) {
		this.tug2 = tug2;
	}

	public String getTug3() {
		return tug3;
	}

	public void setTug3(String tug3) {
		this.tug3 = tug3;
	}

	public String getTug4() {
		return tug4;
	}

	public void setTug4(String tug4) {
		this.tug4 = tug4;
	}

	@AuditLoggable(fieldName = "pilot_away", displayName = "Pilot Away/FEW")
	public String getPilotAway() {
		return pilotAway;
	}

	public void setPilotAway(String pilotAway) {
		this.pilotAway = pilotAway;
	}

	public double getPrevDeptQuantity() {
		return prevDeptQuantity;
	}

	public void setPrevDeptQuantity(double prevDeptQuantity) {
		this.prevDeptQuantity = prevDeptQuantity;
	}

	public String geteStatus() {
		return eStatus;
	}

	public void seteStatus(String eStatus) {
		this.eStatus = eStatus;
	}

	public String getGoStatus() {
		return goStatus;
	}

	public void setGoStatus(String goStatus) {
		this.goStatus = goStatus;
	}

	public String getFoStatus() {
		return foStatus;
	}

	public void setFoStatus(String foStatus) {
		this.foStatus = foStatus;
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

	public String getEosp() {
		return eosp;
	}

	public void setEosp(String eosp) {
		this.eosp = eosp;
	}

	public String getPilotStation() {
		return pilotStation;
	}

	public void setPilotStation(String pilotStation) {
		this.pilotStation = pilotStation;
	}

	public String getAnchored() {
		return anchored;
	}

	public void setAnchored(String anchored) {
		this.anchored = anchored;
	}

	public String getAnchoredAway() {
		return anchoredAway;
	}

	public void setAnchoredAway(String anchoredAway) {
		this.anchoredAway = anchoredAway;
	}

	public String getPilotOnBoard() {
		return pilotOnBoard;
	}

	public void setPilotOnBoard(String pilotOnBoard) {
		this.pilotOnBoard = pilotOnBoard;
	}

	public String getBerthed() {
		return berthed;
	}

	public void setBerthed(String berthed) {
		this.berthed = berthed;
	}

	public String getBerthNo() {
		return berthNo;
	}

	public void setBerthNo(String berthNo) {
		this.berthNo = berthNo;
	}

	public String getDraftFwd() {
		return draftFwd;
	}

	public void setDraftFwd(String draftFwd) {
		this.draftFwd = draftFwd;
	}

	public String getDraftAwt() {
		return draftAwt;
	}

	public void setDraftAwt(String draftAwt) {
		this.draftAwt = draftAwt;
	}

	public String getEtd() {
		return etd;
	}

	public void setEtd(String etd) {
		this.etd = etd;
	}

	public String getDepartureDate() {
		return departureDate;
	}

	public void setDepartureDate(String departureDate) {
		this.departureDate = departureDate;
	}

	public String getComLoading() {
		return comLoading;
	}

	public void setComLoading(String comLoading) {
		this.comLoading = comLoading;
	}

	public String getCompLoading() {
		return compLoading;
	}

	public void setCompLoading(String compLoading) {
		this.compLoading = compLoading;
	}

	public String getCmDischarged() {
		return cmDischarged;
	}

	public void setCmDischarged(String cmDischarged) {
		this.cmDischarged = cmDischarged;
	}

	public String getPobForSail() {
		return pobForSail;
	}

	public void setPobForSail(String pobForSail) {
		this.pobForSail = pobForSail;
	}

	public String getVesselSail() {
		return vesselSail;
	}

	public void setVesselSail(String vesselSail) {
		this.vesselSail = vesselSail;
	}

	public String getCompDischarge() {
		return compDischarge;
	}

	public void setCompDischarge(String compDischarge) {
		this.compDischarge = compDischarge;
	}

	public String getCosp() {
		return cosp;
	}

	public void setCosp(String cosp) {
		this.cosp = cosp;
	}

	public String getVesselUnBerth() {
		return vesselUnBerth;
	}

	public void setVesselUnBerth(String vesselUnBerth) {
		this.vesselUnBerth = vesselUnBerth;
	}

	public String getNxtPort() {
		return nxtPort;
	}

	public void setNxtPort(String nxtPort) {
		this.nxtPort = nxtPort;
	}

	public String getDraftAf() {
		return draftAf;
	}

	public void setDraftAf(String draftAf) {
		this.draftAf = draftAf;
	}

	public String getDraftFw() {
		return draftFw;
	}

	public void setDraftFw(String draftFw) {
		this.draftFw = draftFw;
	}

	public String getEtaNxtPort() {
		return etaNxtPort;
	}

	public void setEtaNxtPort(String etaNxtPort) {
		this.etaNxtPort = etaNxtPort;
	}

	public String getSpeed() {
		return speed;
	}

	public void setSpeed(String speed) {
		this.speed = speed;
	}

	public String getMiscCost() {
		return miscCost;
	}

	public void setMiscCost(String miscCost) {
		this.miscCost = miscCost;
	}

	public String getNoOfHatches() {
		return noOfHatches;
	}

	public void setNoOfHatches(String noOfHatches) {
		this.noOfHatches = noOfHatches;
	}

	public String getTotalHatches() {
		return totalHatches;
	}

	public void setTotalHatches(String totalHatches) {
		this.totalHatches = totalHatches;
	}

	public String getGearBox() {
		return gearBox;
	}

	public void setGearBox(String gearBox) {
		this.gearBox = gearBox;
	}

	

	public double getPortStay() {
		return portStay;
	}

	public void setPortStay(double portStay) {
		this.portStay = portStay;
	}

	public String getAncillaries() {
		return ancillaries;
	}

	public void setAncillaries(String ancillaries) {
		this.ancillaries = ancillaries;
	}

	public String getSlotLoss() {
		return slotLoss;
	}

	public void setSlotLoss(String slotLoss) {
		this.slotLoss = slotLoss;
	}

	public String getFoConsumpionQty() {
		return foConsumpionQty;
	}

	public void setFoConsumpionQty(String foConsumpionQty) {
		this.foConsumpionQty = foConsumpionQty;
	}

	public String getGoConsumptionQty() {
		return goConsumptionQty;
	}

	public void setGoConsumptionQty(String goConsumptionQty) {
		this.goConsumptionQty = goConsumptionQty;
	}

	public String getFuelSuppliedDate() {
		return fuelSuppliedDate;
	}

	public void setFuelSuppliedDate(String fuelSuppliedDate) {
		this.fuelSuppliedDate = fuelSuppliedDate;
	}

	public String getFoSuppliedQty() {
		return foSuppliedQty;
	}

	public void setFoSuppliedQty(String foSuppliedQty) {
		this.foSuppliedQty = foSuppliedQty;
	}

	public String getFoSuppliedRate() {
		return foSuppliedRate;
	}

	public void setFoSuppliedRate(String foSuppliedRate) {
		this.foSuppliedRate = foSuppliedRate;
	}

	public String getGoSuppliedQty() {
		return goSuppliedQty;
	}

	public void setGoSuppliedQty(String goSuppliedQty) {
		this.goSuppliedQty = goSuppliedQty;
	}

	public String getGoSuppliedRate() {
		return goSuppliedRate;
	}

	public void setGoSuppliedRate(String goSuppliedRate) {
		this.goSuppliedRate = goSuppliedRate;
	}

	public String getVoyageCode() {
		return voyageCode;
	}

	public void setVoyageCode(String voyageCode) {
		this.voyageCode = voyageCode;
	}

	public Integer getNoOfCalls() {
		return noOfCalls;
	}

	public void setNoOfCalls(Integer noOfCalls) {
		this.noOfCalls = noOfCalls;
	}

	public String getService() {
		return service;
	}

	public void setService(String service) {
		this.service = service;
	}

	public String getRot() {
		return rot;
	}

	public void setRot(String rot) {
		this.rot = rot;
	}

	public Integer getWeekNo() {
		return weekNo;
	}

	public void setWeekNo(Integer weekNo) {
		this.weekNo = weekNo;
	}

	public String getMonth() {
		return month;
	}

	public void setMonth(String month) {
		this.month = month;
	}

	public Integer getSlNo() {
		return slNo;
	}

	public void setSlNo(Integer slNo) {
		this.slNo = slNo;
	}

	

	public Integer getTotalMoves() {
		return totalMoves;
	}

	public void setTotalMoves(Integer totalMoves) {
		this.totalMoves = totalMoves;
	}

	public String getArrived() {
		return arrived;
	}

	public void setArrived(String arrived) {
		this.arrived = arrived;
	}

	public Integer getLoading() {
		return loading;
	}

	public void setLoading(Integer loading) {
		this.loading = loading;
	}

	public Integer getDish() {
		return dish;
	}

	public void setDish(Integer dish) {
		this.dish = dish;
	}

	private Integer loadmoves;
	private Integer dismoves;
	
	

	

	public Integer getLoadmoves() {
		return loadmoves;
	}

	public void setLoadmoves(Integer loadmoves) {
		this.loadmoves = loadmoves;
	}

	public Integer getDismoves() {
		return dismoves;
	}

	public void setDismoves(Integer dismoves) {
		this.dismoves = dismoves;
	}

	public String getRotationNo() {
		return rotationNo;
	}

	public void setRotationNo(String rotationNo) {
		this.rotationNo = rotationNo;
	}

	public String getArrivedMonth() {
		return arrivedMonth;
	}

	public void setArrivedMonth(String arrivedMonth) {
		this.arrivedMonth = arrivedMonth;
	}

	public Integer getCrans() {
		return crans;
	}

	public void setCrans(Integer crans) {
		this.crans = crans;
	}

	public double getBerthStay() {
		return berthStay;
	}

	public void setBerthStay(double berthStay) {
		this.berthStay = berthStay;
	}

	public double getProductivity() {
		return productivity;
	}

	public void setProductivity(double productivity) {
		this.productivity = productivity;
	}

	public Integer getWeek() {
		return week;
	}

	public void setWeek(Integer week) {
		this.week = week;
	}

	public String getPortISO() {
		return portISO;
	}

	public void setPortISO(String portISO) {
		this.portISO = portISO;
	}

	public double getBerthingDelay1() {
		return berthingDelay1;
	}

	public void setBerthingDelay1(double berthingDelay1) {
		this.berthingDelay1 = berthingDelay1;
	}

	public String getPortCodeISO() {
		return portCodeISO;
	}

	public void setPortCodeISO(String portCodeISO) {
		this.portCodeISO = portCodeISO;
	}

	public Integer getPilotHrs() {
		return pilotHrs;
	}

	public void setPilotHrs(Integer pilotHrs) {
		this.pilotHrs = pilotHrs;
	}

	public String getCompany() {
		return company;
	}

	public void setCompany(String company) {
		this.company = company;
	}

	public String getArrivalIdCR() {
		return arrivalIdCR;
	}

	public void setArrivalIdCR(String arrivalIdCR) {
		this.arrivalIdCR = arrivalIdCR;
	}

	public String getLevel1Approval() {
		return level1Approval;
	}

	public void setLevel1Approval(String level1Approval) {
		this.level1Approval = level1Approval;
	}

	public String getLevel2Approval() {
		return level2Approval;
	}

	public void setLevel2Approval(String level2Approval) {
		this.level2Approval = level2Approval;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getArrival_id() {
		return arrival_id;
	}

	public void setArrival_id(String arrival_id) {
		this.arrival_id = arrival_id;
	}

	public String getEstimatestatus() {
		return estimatestatus;
	}

	public void setEstimatestatus(String estimatestatus) {
		this.estimatestatus = estimatestatus;
	}

	public String getCntype() {
		return cntype;
	}

	public void setCntype(String cntype) {
		this.cntype = cntype;
	}

	public String getRemarks_first_approval() {
		return remarks_first_approval;
	}

	public void setRemarks_first_approval(String remarks_first_approval) {
		this.remarks_first_approval = remarks_first_approval;
	}

	public String getRemarks_second_approval() {
		return remarks_second_approval;
	}

	public void setRemarks_second_approval(String remarks_second_approval) {
		this.remarks_second_approval = remarks_second_approval;
	}

	public double getCost() {
		return cost;
	}

	public void setCost(double cost) {
		this.cost = cost;
	}

	public String getVesselOptr() {
		return vesselOptr;
	}

	public void setVesselOptr(String vesselOptr) {
		this.vesselOptr = vesselOptr;
	}

	private Estimates estimatescharterHireCost;
	private Estimates estimatesbunkerFOCost;
	private Estimates estimatesbunkerGOCost;
	private Estimates estimates;

	public Estimates getEstimatescharterHireCost() {
		return estimatescharterHireCost;
	}

	public void setEstimatescharterHireCost(Estimates estimatescharterHireCost) {
		this.estimatescharterHireCost = estimatescharterHireCost;
	}

	public Estimates getEstimatesbunkerFOCost() {
		return estimatesbunkerFOCost;
	}

	public void setEstimatesbunkerFOCost(Estimates estimatesbunkerFOCost) {
		this.estimatesbunkerFOCost = estimatesbunkerFOCost;
	}

	public Estimates getEstimatesbunkerGOCost() {
		return estimatesbunkerGOCost;
	}

	public void setEstimatesbunkerGOCost(Estimates estimatesbunkerGOCost) {
		this.estimatesbunkerGOCost = estimatesbunkerGOCost;
	}

	public Estimates getEstimates() {
		return estimates;
	}

	public void setEstimates(Estimates estimates) {
		this.estimates = estimates;
	}
	
	private String pilotboard;
	private String unberth;

	public String getPilotboard() {
		return pilotboard;
	}

	public void setPilotboard(String pilotboard) {
		this.pilotboard = pilotboard;
	}

	public String getUnberth() {
		return unberth;
	}

	public void setUnberth(String unberth) {
		this.unberth = unberth;
	}
	
	private String dieselPrice;

	public String getDieselPrice() {
		return dieselPrice;
	}

	public void setDieselPrice(String dieselPrice) {
		this.dieselPrice = dieselPrice;
	}

	public String getPortPair() {
		return portPair;
	}

	public void setPortPair(String portPair) {
		this.portPair = portPair;
	}
	

}
