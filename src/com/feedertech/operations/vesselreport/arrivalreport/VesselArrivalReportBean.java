package com.feedertech.operations.vesselreport.arrivalreport;

import java.util.List;

import com.feedertech.commercial.bunkerType.ArrivalBunkerTypeBean;
import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;
import com.feedertech.finance.controlscreen.estimates.Estimates;
import com.feedertech.operations.vesselreport.departurereport.MandatoryTugsUsedBean;

@AuditLoggableType(tableName = "VESSEL_ARRIVAL_HDR", formCode = "F0117")
public class VesselArrivalReportBean {
	private String estimatestatus;
	private String vesselCode;
	private String voyageId;
	private String port;
	private String arrivalId;
	private String arrivalIdCR;
	private String vesselName;
	private String arrival_id;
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
	private String tugOvertime = "NO";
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

	// tool tips
	private String voyageloadT;
	private String voyagediscT;
	private String voyagetotalT;

	private String voyageidleBerth;
	private String voyageidleUnBerth;
	private String voyageidlePostTime;
	private String voyageberthingDelay;
	private String voyageopshrs;
	private String voyageberthProd;
	private String voyageloadtotal20;
	private String voyageloadtotal40;
	private String voyagedischargetotal20;
	private String voyagedischargetotal40;
	private String voyagetotalMoves;
	private String voyageidtotLoad;
	private String voyagetotDischarge;
	private String voyagedismoves;
	private String voyagebmph;
	private String voyagecmph;
	private String voyageshiftingDelay;
	private String voyageloadmoves;
	private String voyagearrtugused;
	private String voyagearrmandtugused;
	private String voyagearrbowthrusters;
	private String voyagedeptugused;
	private String voyagedepmandtugused;
	private String voyagedepbowthrusters;

	private String voyageportStay;
	private String voyageberthStay;
	private String voyageloadtonnage;
	private String voyagedisctonnage;
	private String voyagetotaltonnage;
	private String voyagetotalladen;
	private String voyagetotalmty;

	private String voyageloadmty20;
	private String voyageloadmty40;
	private String voyageloadladen20;
	private String voyageloadladen40;

	private String voyagedismty20;
	private String voyagedismty40;
	private String voyagedisladen20;
	private String voyagedisladen40;

	private String option;
	private String consolidateOption;
	private MandatoryTugsUsedBean tugsMand;
	
	
	private String harbourDateFoQty;
	public String getHarbourDateFoQty() {
		return harbourDateFoQty;
	}

	public void setHarbourDateFoQty(String harbourDateFoQty) {
		this.harbourDateFoQty = harbourDateFoQty;
	}

	public String getHarbourDateDoQty() {
		return harbourDateDoQty;
	}

	public void setHarbourDateDoQty(String harbourDateDoQty) {
		this.harbourDateDoQty = harbourDateDoQty;
	}

	public String getHarbourDateDoDate() {
		return harbourDateDoDate;
	}

	public void setHarbourDateDoDate(String harbourDateDoDate) {
		this.harbourDateDoDate = harbourDateDoDate;
	}

	public String getPilotStationDateFoQty() {
		return pilotStationDateFoQty;
	}

	public void setPilotStationDateFoQty(String pilotStationDateFoQty) {
		this.pilotStationDateFoQty = pilotStationDateFoQty;
	}

	public String getPilotStationDateDoQty() {
		return pilotStationDateDoQty;
	}

	public void setPilotStationDateDoQty(String pilotStationDateDoQty) {
		this.pilotStationDateDoQty = pilotStationDateDoQty;
	}

	public String getPilotStationDateDoDate() {
		return pilotStationDateDoDate;
	}

	public void setPilotStationDateDoDate(String pilotStationDateDoDate) {
		this.pilotStationDateDoDate = pilotStationDateDoDate;
	}

	public String getAnchoredDateFoQty() {
		return anchoredDateFoQty;
	}

	public void setAnchoredDateFoQty(String anchoredDateFoQty) {
		this.anchoredDateFoQty = anchoredDateFoQty;
	}

	public String getAnchoredDateDoQty() {
		return anchoredDateDoQty;
	}

	public void setAnchoredDateDoQty(String anchoredDateDoQty) {
		this.anchoredDateDoQty = anchoredDateDoQty;
	}

	public String getAnchoredDateDoDate() {
		return anchoredDateDoDate;
	}

	public void setAnchoredDateDoDate(String anchoredDateDoDate) {
		this.anchoredDateDoDate = anchoredDateDoDate;
	}

	public String getAnchoredAwayDateFoQty() {
		return anchoredAwayDateFoQty;
	}

	public void setAnchoredAwayDateFoQty(String anchoredAwayDateFoQty) {
		this.anchoredAwayDateFoQty = anchoredAwayDateFoQty;
	}

	public String getAnchoredAwayDateDoQty() {
		return anchoredAwayDateDoQty;
	}

	public void setAnchoredAwayDateDoQty(String anchoredAwayDateDoQty) {
		this.anchoredAwayDateDoQty = anchoredAwayDateDoQty;
	}

	public String getAnchoredAwayDateDoDate() {
		return anchoredAwayDateDoDate;
	}

	public void setAnchoredAwayDateDoDate(String anchoredAwayDateDoDate) {
		this.anchoredAwayDateDoDate = anchoredAwayDateDoDate;
	}

	public String getPilotOnBoardDateFoQty() {
		return pilotOnBoardDateFoQty;
	}

	public void setPilotOnBoardDateFoQty(String pilotOnBoardDateFoQty) {
		this.pilotOnBoardDateFoQty = pilotOnBoardDateFoQty;
	}

	public String getPilotOnBoardDateDoQty() {
		return pilotOnBoardDateDoQty;
	}

	public void setPilotOnBoardDateDoQty(String pilotOnBoardDateDoQty) {
		this.pilotOnBoardDateDoQty = pilotOnBoardDateDoQty;
	}

	public String getPilotOnBoardDateDoDate() {
		return pilotOnBoardDateDoDate;
	}

	public void setPilotOnBoardDateDoDate(String pilotOnBoardDateDoDate) {
		this.pilotOnBoardDateDoDate = pilotOnBoardDateDoDate;
	}

	public String getBirthedOnDateFoQty() {
		return birthedOnDateFoQty;
	}

	public void setBirthedOnDateFoQty(String birthedOnDateFoQty) {
		this.birthedOnDateFoQty = birthedOnDateFoQty;
	}

	public String getBirthedOnDateDoQty() {
		return birthedOnDateDoQty;
	}

	public void setBirthedOnDateDoQty(String birthedOnDateDoQty) {
		this.birthedOnDateDoQty = birthedOnDateDoQty;
	}

	public String getBirthedOnDateDoDate() {
		return birthedOnDateDoDate;
	}

	public void setBirthedOnDateDoDate(String birthedOnDateDoDate) {
		this.birthedOnDateDoDate = birthedOnDateDoDate;
	}

	public String getPilotAwayFoQty() {
		return pilotAwayFoQty;
	}

	public void setPilotAwayFoQty(String pilotAwayFoQty) {
		this.pilotAwayFoQty = pilotAwayFoQty;
	}

	public String getPilotAwayDoQty() {
		return pilotAwayDoQty;
	}

	public void setPilotAwayDoQty(String pilotAwayDoQty) {
		this.pilotAwayDoQty = pilotAwayDoQty;
	}

	public String getPilotAwayDoDate() {
		return pilotAwayDoDate;
	}

	public void setPilotAwayDoDate(String pilotAwayDoDate) {
		this.pilotAwayDoDate = pilotAwayDoDate;
	}

	public String getAnchorDropDate() {
		return anchorDropDate;
	}

	public void setAnchorDropDate(String anchorDropDate) {
		this.anchorDropDate = anchorDropDate;
	}

	public String getAnchorDropFoQty() {
		return anchorDropFoQty;
	}

	public void setAnchorDropFoQty(String anchorDropFoQty) {
		this.anchorDropFoQty = anchorDropFoQty;
	}

	public String getAnchorDropDoQty() {
		return anchorDropDoQty;
	}

	public void setAnchorDropDoQty(String anchorDropDoQty) {
		this.anchorDropDoQty = anchorDropDoQty;
	}

	public String getAnchorDropDoDate() {
		return anchorDropDoDate;
	}

	public void setAnchorDropDoDate(String anchorDropDoDate) {
		this.anchorDropDoDate = anchorDropDoDate;
	}

	public String getBerthingPobDate() {
		return berthingPobDate;
	}

	public void setBerthingPobDate(String berthingPobDate) {
		this.berthingPobDate = berthingPobDate;
	}

	public String getBerthingPobFoQty() {
		return berthingPobFoQty;
	}

	public void setBerthingPobFoQty(String berthingPobFoQty) {
		this.berthingPobFoQty = berthingPobFoQty;
	}

	public String getBerthingPobDoQty() {
		return berthingPobDoQty;
	}

	public void setBerthingPobDoQty(String berthingPobDoQty) {
		this.berthingPobDoQty = berthingPobDoQty;
	}

	public String getBerthingPobDoDate() {
		return berthingPobDoDate;
	}

	public void setBerthingPobDoDate(String berthingPobDoDate) {
		this.berthingPobDoDate = berthingPobDoDate;
	}

	public String getAllFastDate() {
		return allFastDate;
	}

	public void setAllFastDate(String allFastDate) {
		this.allFastDate = allFastDate;
	}

	public String getAllFastFoQty() {
		return allFastFoQty;
	}

	public void setAllFastFoQty(String allFastFoQty) {
		this.allFastFoQty = allFastFoQty;
	}

	public String getAllFastDoQty() {
		return allFastDoQty;
	}

	public void setAllFastDoQty(String allFastDoQty) {
		this.allFastDoQty = allFastDoQty;
	}

	public String getAllFastDoDate() {
		return allFastDoDate;
	}

	public void setAllFastDoDate(String allFastDoDate) {
		this.allFastDoDate = allFastDoDate;
	}

	private String harbourDateDoQty;
	private String harbourDateDoDate;

	private String pilotStationDateFoQty;
	private String pilotStationDateDoQty;
	private String pilotStationDateDoDate;

	private String anchoredDateFoQty;
	private String anchoredDateDoQty;
	private String anchoredDateDoDate;

	private String anchoredAwayDateFoQty;
	private String anchoredAwayDateDoQty;
	private String anchoredAwayDateDoDate;

	private String pilotOnBoardDateFoQty;
	private String pilotOnBoardDateDoQty;
	private String pilotOnBoardDateDoDate;

	private String birthedOnDateFoQty;
	private String birthedOnDateDoQty;
	private String birthedOnDateDoDate;

	private String pilotAwayFoQty;
	private String pilotAwayDoQty;
	private String pilotAwayDoDate;

	private String anchorDropDate;
	private String anchorDropFoQty;
	private String anchorDropDoQty;
	private String anchorDropDoDate;

	private String berthingPobDate;
	private String berthingPobFoQty;
	private String berthingPobDoQty;
	private String berthingPobDoDate;

	private String allFastDate;
	private String allFastFoQty;
	private String allFastDoQty;
	private String allFastDoDate;

	
	public String getVoyagearrtugused() {
		return voyagearrtugused;
	}

	public void setVoyagearrtugused(String voyagearrtugused) {
		this.voyagearrtugused = voyagearrtugused;
	}

	public String getVoyagearrmandtugused() {
		return voyagearrmandtugused;
	}

	public void setVoyagearrmandtugused(String voyagearrmandtugused) {
		this.voyagearrmandtugused = voyagearrmandtugused;
	}

	public String getVoyagearrbowthrusters() {
		return voyagearrbowthrusters;
	}

	public void setVoyagearrbowthrusters(String voyagearrbowthrusters) {
		this.voyagearrbowthrusters = voyagearrbowthrusters;
	}

	public String getVoyagedeptugused() {
		return voyagedeptugused;
	}

	public void setVoyagedeptugused(String voyagedeptugused) {
		this.voyagedeptugused = voyagedeptugused;
	}

	public String getVoyagedepmandtugused() {
		return voyagedepmandtugused;
	}

	public void setVoyagedepmandtugused(String voyagedepmandtugused) {
		this.voyagedepmandtugused = voyagedepmandtugused;
	}

	public String getVoyagedepbowthrusters() {
		return voyagedepbowthrusters;
	}

	public void setVoyagedepbowthrusters(String voyagedepbowthrusters) {
		this.voyagedepbowthrusters = voyagedepbowthrusters;
	}

	public Integer getDeptugused() {
		return deptugused;
	}

	public void setDeptugused(Integer deptugused) {
		this.deptugused = deptugused;
	}

	public Integer getArrtugused() {
		return arrtugused;
	}

	public void setArrtugused(Integer arrtugused) {
		this.arrtugused = arrtugused;
	}

	public Integer getArrmandtugused() {
		return arrmandtugused;
	}

	public void setArrmandtugused(Integer arrmandtugused) {
		this.arrmandtugused = arrmandtugused;
	}

	public Integer getArrbowthrusters() {
		return arrbowthrusters;
	}

	public void setArrbowthrusters(Integer arrbowthrusters) {
		this.arrbowthrusters = arrbowthrusters;
	}

	public Integer getDepmandtugused() {
		return depmandtugused;
	}

	public void setDepmandtugused(Integer depmandtugused) {
		this.depmandtugused = depmandtugused;
	}

	public Integer getDepbowthrusters() {
		return depbowthrusters;
	}

	public void setDepbowthrusters(Integer depbowthrusters) {
		this.depbowthrusters = depbowthrusters;
	}

	public MandatoryTugsUsedBean getTugsMand() {
		return tugsMand;
	}

	public void setTugsMand(MandatoryTugsUsedBean tugsMand) {
		this.tugsMand = tugsMand;
	}

	public String getVoyagetotalladen() {
		return voyagetotalladen;
	}

	public void setVoyagetotalladen(String voyagetotalladen) {
		this.voyagetotalladen = voyagetotalladen;
	}

	public String getVoyagetotalmty() {
		return voyagetotalmty;
	}

	public void setVoyagetotalmty(String voyagetotalmty) {
		this.voyagetotalmty = voyagetotalmty;
	}

	public String getConsolidateOption() {
		return consolidateOption;
	}

	public void setConsolidateOption(String consolidateOption) {
		this.consolidateOption = consolidateOption;
	}

	public String getOption() {
		return option;
	}

	public void setOption(String option) {
		this.option = option;
	}

	public String getVoyageidleBerth() {
		return voyageidleBerth;
	}

	public void setVoyageidleBerth(String voyageidleBerth) {
		this.voyageidleBerth = voyageidleBerth;
	}

	public String getVoyageidleUnBerth() {
		return voyageidleUnBerth;
	}

	public void setVoyageidleUnBerth(String voyageidleUnBerth) {
		this.voyageidleUnBerth = voyageidleUnBerth;
	}

	public String getVoyageidlePostTime() {
		return voyageidlePostTime;
	}

	public void setVoyageidlePostTime(String voyageidlePostTime) {
		this.voyageidlePostTime = voyageidlePostTime;
	}

	public String getVoyageberthingDelay() {
		return voyageberthingDelay;
	}

	public void setVoyageberthingDelay(String voyageberthingDelay) {
		this.voyageberthingDelay = voyageberthingDelay;
	}

	public String getVoyageopshrs() {
		return voyageopshrs;
	}

	public void setVoyageopshrs(String voyageopshrs) {
		this.voyageopshrs = voyageopshrs;
	}

	public String getVoyageberthProd() {
		return voyageberthProd;
	}

	public void setVoyageberthProd(String voyageberthProd) {
		this.voyageberthProd = voyageberthProd;
	}

	public String getVoyageloadtotal20() {
		return voyageloadtotal20;
	}

	public void setVoyageloadtotal20(String voyageloadtotal20) {
		this.voyageloadtotal20 = voyageloadtotal20;
	}

	public String getVoyageloadtotal40() {
		return voyageloadtotal40;
	}

	public void setVoyageloadtotal40(String voyageloadtotal40) {
		this.voyageloadtotal40 = voyageloadtotal40;
	}

	public String getVoyagedischargetotal20() {
		return voyagedischargetotal20;
	}

	public void setVoyagedischargetotal20(String voyagedischargetotal20) {
		this.voyagedischargetotal20 = voyagedischargetotal20;
	}

	public String getVoyagedischargetotal40() {
		return voyagedischargetotal40;
	}

	public void setVoyagedischargetotal40(String voyagedischargetotal40) {
		this.voyagedischargetotal40 = voyagedischargetotal40;
	}

	public String getVoyagetotalMoves() {
		return voyagetotalMoves;
	}

	public void setVoyagetotalMoves(String voyagetotalMoves) {
		this.voyagetotalMoves = voyagetotalMoves;
	}

	public String getVoyageidtotLoad() {
		return voyageidtotLoad;
	}

	public void setVoyageidtotLoad(String voyageidtotLoad) {
		this.voyageidtotLoad = voyageidtotLoad;
	}

	public String getVoyagetotDischarge() {
		return voyagetotDischarge;
	}

	public void setVoyagetotDischarge(String voyagetotDischarge) {
		this.voyagetotDischarge = voyagetotDischarge;
	}

	public String getVoyagedismoves() {
		return voyagedismoves;
	}

	public void setVoyagedismoves(String voyagedismoves) {
		this.voyagedismoves = voyagedismoves;
	}

	public String getVoyagebmph() {
		return voyagebmph;
	}

	public void setVoyagebmph(String voyagebmph) {
		this.voyagebmph = voyagebmph;
	}

	public String getVoyagecmph() {
		return voyagecmph;
	}

	public void setVoyagecmph(String voyagecmph) {
		this.voyagecmph = voyagecmph;
	}

	public String getVoyageshiftingDelay() {
		return voyageshiftingDelay;
	}

	public void setVoyageshiftingDelay(String voyageshiftingDelay) {
		this.voyageshiftingDelay = voyageshiftingDelay;
	}

	public String getVoyageloadmoves() {
		return voyageloadmoves;
	}

	public void setVoyageloadmoves(String voyageloadmoves) {
		this.voyageloadmoves = voyageloadmoves;
	}

	public String getVoyageportStay() {
		return voyageportStay;
	}

	public void setVoyageportStay(String voyageportStay) {
		this.voyageportStay = voyageportStay;
	}

	public String getVoyageberthStay() {
		return voyageberthStay;
	}

	public void setVoyageberthStay(String voyageberthStay) {
		this.voyageberthStay = voyageberthStay;
	}

	public String getVoyageloadtonnage() {
		return voyageloadtonnage;
	}

	public void setVoyageloadtonnage(String voyageloadtonnage) {
		this.voyageloadtonnage = voyageloadtonnage;
	}

	public String getVoyagedisctonnage() {
		return voyagedisctonnage;
	}

	public void setVoyagedisctonnage(String voyagedisctonnage) {
		this.voyagedisctonnage = voyagedisctonnage;
	}

	public String getVoyagetotaltonnage() {
		return voyagetotaltonnage;
	}

	public void setVoyagetotaltonnage(String voyagetotaltonnage) {
		this.voyagetotaltonnage = voyagetotaltonnage;
	}

	public String getVoyagediscT() {
		return voyagediscT;
	}

	public void setVoyagediscT(String voyagediscT) {
		this.voyagediscT = voyagediscT;
	}

	public String getVoyagetotalT() {
		return voyagetotalT;
	}

	public void setVoyagetotalT(String voyagetotalT) {
		this.voyagetotalT = voyagetotalT;
	}

	public String getVoyageloadT() {
		return voyageloadT;
	}

	public void setVoyageloadT(String voyageloadT) {
		this.voyageloadT = voyageloadT;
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
	// vessel performance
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
	private Integer arrtugused;
	private Integer arrmandtugused;
	private Integer arrbowthrusters;
	private Integer deptugused;
	private Integer depmandtugused;
	private Integer depbowthrusters;

	private Integer dischargeTeus;
	private Integer loadTeus;

	private Integer loadtotal20;
	private Integer loadtotal40;
	private Integer dischargetotal20;
	private Integer dischargetotal40;

	private String opsCommenced;
	private String opsCompleted;

	private Double shiftingDelay;
	private Double loadtonnage;
	private Double disctonnage;
	private Double totaltonnage;

	private Integer loadladen;
	private Integer loadmty;
	private Integer disladen;
	private Integer dismty;
	private Double totalladen;
	private Double totalmty;

	private Integer loadmty20;
	private Integer loadmty40;
	private Integer loadladen20;
	private Integer loadladen40;

	private Integer dismty20;
	private Integer dismty40;
	private Integer disladen20;
	private Integer disladen40;

	// avg bean

	private double avgidleBerth;
	private double avgidlePostTime;
	private double avgidleUnBerth;
	private double avgberthingDelay;
	private Integer avgloadtotal20;
	private Integer avgloadtotal40;
	private Integer avgdischargetotal20;
	private Integer avgdischargetotal40;
	private Integer avgtotalmoves;
	private Integer avgtotLoad;
	private Integer avgtotDischarge;
	private Integer avgloadteus;
	private Integer avgdischargeteus;
	private Integer avgtotalteus;
	private Double avgloadtonnage;
	private Double avgdisctonnage;
	private Double avgtotaltonnage;
	private double avgportStay;
	private double avgberthStay;
	private Double avgtotalladen;
	private Double avgtotalmty;

	private Integer avgloadmty20;
	private Integer avgloadmty40;
	private Integer avgloadladen20;
	private Integer avgloadladen40;

	private Integer avgdismty20;
	private Integer avgdismty40;
	private Integer avgdisladen20;
	private Integer avgdisladen40;

	private boolean prevVoyageClosed;
	private String prevVoyageClosingDate;

	private double prevVoyClosingFOQty;
	private double prevVoyClosingGOQty;
	private double prevVoyClosingVLSFOQty;
	private double prevVoyClosingLSMGOQty;

	public double getPrevVoyClosingFOQty() {
		return prevVoyClosingFOQty;
	}

	public void setPrevVoyClosingFOQty(double prevVoyClosingFOQty) {
		this.prevVoyClosingFOQty = prevVoyClosingFOQty;
	}

	public double getPrevVoyClosingGOQty() {
		return prevVoyClosingGOQty;
	}

	public void setPrevVoyClosingGOQty(double prevVoyClosingGOQty) {
		this.prevVoyClosingGOQty = prevVoyClosingGOQty;
	}

	public double getPrevVoyClosingVLSFOQty() {
		return prevVoyClosingVLSFOQty;
	}

	public void setPrevVoyClosingVLSFOQty(double prevVoyClosingVLSFOQty) {
		this.prevVoyClosingVLSFOQty = prevVoyClosingVLSFOQty;
	}

	public double getPrevVoyClosingLSMGOQty() {
		return prevVoyClosingLSMGOQty;
	}

	public void setPrevVoyClosingLSMGOQty(double prevVoyClosingLSMGOQty) {
		this.prevVoyClosingLSMGOQty = prevVoyClosingLSMGOQty;
	}

	public boolean isPrevVoyageClosed() {
		return prevVoyageClosed;
	}

	public void setPrevVoyageClosed(boolean prevVoyageClosed) {
		this.prevVoyageClosed = prevVoyageClosed;
	}

	public String getPrevVoyageClosingDate() {
		return prevVoyageClosingDate;
	}

	public void setPrevVoyageClosingDate(String prevVoyageClosingDate) {
		this.prevVoyageClosingDate = prevVoyageClosingDate;
	}

	public String getVoyageloadmty20() {
		return voyageloadmty20;
	}

	public void setVoyageloadmty20(String voyageloadmty20) {
		this.voyageloadmty20 = voyageloadmty20;
	}

	public String getVoyageloadmty40() {
		return voyageloadmty40;
	}

	public void setVoyageloadmty40(String voyageloadmty40) {
		this.voyageloadmty40 = voyageloadmty40;
	}

	public String getVoyageloadladen20() {
		return voyageloadladen20;
	}

	public void setVoyageloadladen20(String voyageloadladen20) {
		this.voyageloadladen20 = voyageloadladen20;
	}

	public String getVoyageloadladen40() {
		return voyageloadladen40;
	}

	public void setVoyageloadladen40(String voyageloadladen40) {
		this.voyageloadladen40 = voyageloadladen40;
	}

	public String getVoyagedismty20() {
		return voyagedismty20;
	}

	public void setVoyagedismty20(String voyagedismty20) {
		this.voyagedismty20 = voyagedismty20;
	}

	public String getVoyagedismty40() {
		return voyagedismty40;
	}

	public void setVoyagedismty40(String voyagedismty40) {
		this.voyagedismty40 = voyagedismty40;
	}

	public String getVoyagedisladen20() {
		return voyagedisladen20;
	}

	public void setVoyagedisladen20(String voyagedisladen20) {
		this.voyagedisladen20 = voyagedisladen20;
	}

	public String getVoyagedisladen40() {
		return voyagedisladen40;
	}

	public void setVoyagedisladen40(String voyagedisladen40) {
		this.voyagedisladen40 = voyagedisladen40;
	}

	public Integer getAvgloadmty20() {
		return avgloadmty20;
	}

	public void setAvgloadmty20(Integer avgloadmty20) {
		this.avgloadmty20 = avgloadmty20;
	}

	public Integer getAvgloadmty40() {
		return avgloadmty40;
	}

	public void setAvgloadmty40(Integer avgloadmty40) {
		this.avgloadmty40 = avgloadmty40;
	}

	public Integer getAvgloadladen20() {
		return avgloadladen20;
	}

	public void setAvgloadladen20(Integer avgloadladen20) {
		this.avgloadladen20 = avgloadladen20;
	}

	public Integer getAvgloadladen40() {
		return avgloadladen40;
	}

	public void setAvgloadladen40(Integer avgloadladen40) {
		this.avgloadladen40 = avgloadladen40;
	}

	public Integer getAvgdismty20() {
		return avgdismty20;
	}

	public void setAvgdismty20(Integer avgdismty20) {
		this.avgdismty20 = avgdismty20;
	}

	public Integer getAvgdismty40() {
		return avgdismty40;
	}

	public void setAvgdismty40(Integer avgdismty40) {
		this.avgdismty40 = avgdismty40;
	}

	public Integer getAvgdisladen20() {
		return avgdisladen20;
	}

	public void setAvgdisladen20(Integer avgdisladen20) {
		this.avgdisladen20 = avgdisladen20;
	}

	public Integer getAvgdisladen40() {
		return avgdisladen40;
	}

	public void setAvgdisladen40(Integer avgdisladen40) {
		this.avgdisladen40 = avgdisladen40;
	}

	public Integer getLoadmty20() {
		return loadmty20;
	}

	public void setLoadmty20(Integer loadmty20) {
		this.loadmty20 = loadmty20;
	}

	public Integer getLoadmty40() {
		return loadmty40;
	}

	public void setLoadmty40(Integer loadmty40) {
		this.loadmty40 = loadmty40;
	}

	public Integer getLoadladen20() {
		return loadladen20;
	}

	public void setLoadladen20(Integer loadladen20) {
		this.loadladen20 = loadladen20;
	}

	public Integer getLoadladen40() {
		return loadladen40;
	}

	public void setLoadladen40(Integer loadladen40) {
		this.loadladen40 = loadladen40;
	}

	public Integer getDismty20() {
		return dismty20;
	}

	public void setDismty20(Integer dismty20) {
		this.dismty20 = dismty20;
	}

	public Integer getDismty40() {
		return dismty40;
	}

	public void setDismty40(Integer dismty40) {
		this.dismty40 = dismty40;
	}

	public Integer getDisladen20() {
		return disladen20;
	}

	public void setDisladen20(Integer disladen20) {
		this.disladen20 = disladen20;
	}

	public Integer getDisladen40() {
		return disladen40;
	}

	public void setDisladen40(Integer disladen40) {
		this.disladen40 = disladen40;
	}

	public Double getAvgtotalladen() {
		return avgtotalladen;
	}

	public void setAvgtotalladen(Double avgtotalladen) {
		this.avgtotalladen = avgtotalladen;
	}

	public Double getAvgtotalmty() {
		return avgtotalmty;
	}

	public void setAvgtotalmty(Double avgtotalmty) {
		this.avgtotalmty = avgtotalmty;
	}

	public Integer getLoadladen() {
		return loadladen;
	}

	public void setLoadladen(Integer loadladen) {
		this.loadladen = loadladen;
	}

	public Integer getLoadmty() {
		return loadmty;
	}

	public void setLoadmty(Integer loadmty) {
		this.loadmty = loadmty;
	}

	public Integer getDisladen() {
		return disladen;
	}

	public void setDisladen(Integer disladen) {
		this.disladen = disladen;
	}

	public Integer getDismty() {
		return dismty;
	}

	public void setDismty(Integer dismty) {
		this.dismty = dismty;
	}

	public Double getTotalladen() {
		return totalladen;
	}

	public void setTotalladen(Double totalladen) {
		this.totalladen = totalladen;
	}

	public Double getTotalmty() {
		return totalmty;
	}

	public void setTotalmty(Double totalmty) {
		this.totalmty = totalmty;
	}

	public double getAvgidleBerth() {
		return avgidleBerth;
	}

	public void setAvgidleBerth(double avgidleBerth) {
		this.avgidleBerth = avgidleBerth;
	}

	public double getAvgidlePostTime() {
		return avgidlePostTime;
	}

	public void setAvgidlePostTime(double avgidlePostTime) {
		this.avgidlePostTime = avgidlePostTime;
	}

	public double getAvgidleUnBerth() {
		return avgidleUnBerth;
	}

	public void setAvgidleUnBerth(double avgidleUnBerth) {
		this.avgidleUnBerth = avgidleUnBerth;
	}

	public double getAvgberthingDelay() {
		return avgberthingDelay;
	}

	public void setAvgberthingDelay(double avgberthingDelay) {
		this.avgberthingDelay = avgberthingDelay;
	}

	public Integer getAvgloadtotal20() {
		return avgloadtotal20;
	}

	public void setAvgloadtotal20(Integer avgloadtotal20) {
		this.avgloadtotal20 = avgloadtotal20;
	}

	public Integer getAvgloadtotal40() {
		return avgloadtotal40;
	}

	public void setAvgloadtotal40(Integer avgloadtotal40) {
		this.avgloadtotal40 = avgloadtotal40;
	}

	public Integer getAvgdischargetotal20() {
		return avgdischargetotal20;
	}

	public void setAvgdischargetotal20(Integer avgdischargetotal20) {
		this.avgdischargetotal20 = avgdischargetotal20;
	}

	public Integer getAvgdischargetotal40() {
		return avgdischargetotal40;
	}

	public void setAvgdischargetotal40(Integer avgdischargetotal40) {
		this.avgdischargetotal40 = avgdischargetotal40;
	}

	public Integer getAvgtotalmoves() {
		return avgtotalmoves;
	}

	public void setAvgtotalmoves(Integer avgtotalmoves) {
		this.avgtotalmoves = avgtotalmoves;
	}

	public Integer getAvgtotLoad() {
		return avgtotLoad;
	}

	public void setAvgtotLoad(Integer avgtotLoad) {
		this.avgtotLoad = avgtotLoad;
	}

	public Integer getAvgtotDischarge() {
		return avgtotDischarge;
	}

	public void setAvgtotDischarge(Integer avgtotDischarge) {
		this.avgtotDischarge = avgtotDischarge;
	}

	public Integer getAvgloadteus() {
		return avgloadteus;
	}

	public void setAvgloadteus(Integer avgloadteus) {
		this.avgloadteus = avgloadteus;
	}

	public Integer getAvgdischargeteus() {
		return avgdischargeteus;
	}

	public void setAvgdischargeteus(Integer avgdischargeteus) {
		this.avgdischargeteus = avgdischargeteus;
	}

	public Integer getAvgtotalteus() {
		return avgtotalteus;
	}

	public void setAvgtotalteus(Integer avgtotalteus) {
		this.avgtotalteus = avgtotalteus;
	}

	public Double getAvgloadtonnage() {
		return avgloadtonnage;
	}

	public void setAvgloadtonnage(Double avgloadtonnage) {
		this.avgloadtonnage = avgloadtonnage;
	}

	public Double getAvgdisctonnage() {
		return avgdisctonnage;
	}

	public void setAvgdisctonnage(Double avgdisctonnage) {
		this.avgdisctonnage = avgdisctonnage;
	}

	public Double getAvgtotaltonnage() {
		return avgtotaltonnage;
	}

	public void setAvgtotaltonnage(Double avgtotaltonnage) {
		this.avgtotaltonnage = avgtotaltonnage;
	}

	public double getAvgportStay() {
		return avgportStay;
	}

	public void setAvgportStay(double avgportStay) {
		this.avgportStay = avgportStay;
	}

	public double getAvgberthStay() {
		return avgberthStay;
	}

	public void setAvgberthStay(double avgberthStay) {
		this.avgberthStay = avgberthStay;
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

	private String firstLineAshore;

	public String getFirstLineAshore() {
		return firstLineAshore;
	}

	public void setFirstLineAshore(String firstLineAshore) {
		this.firstLineAshore = firstLineAshore;
	}

	private String arrivalSpeedBoatHrs;

	public String getArrivalSpeedBoatHrs() {
		return arrivalSpeedBoatHrs;
	}

	public void setArrivalSpeedBoatHrs(String arrivalSpeedBoatHrs) {
		this.arrivalSpeedBoatHrs = arrivalSpeedBoatHrs;
	}

	private String nsdIdleBerthDate;
	private String nsdIdleUnberthDate;

	public String getNsdIdleBerthDate() {
		return nsdIdleBerthDate;
	}

	public void setNsdIdleBerthDate(String nsdIdleBerthDate) {
		this.nsdIdleBerthDate = nsdIdleBerthDate;
	}

	public String getNsdIdleUnberthDate() {
		return nsdIdleUnberthDate;
	}

	public void setNsdIdleUnberthDate(String nsdIdleUnberthDate) {
		this.nsdIdleUnberthDate = nsdIdleUnberthDate;
	}

	private String numberOfRopesUsed;

	public String getNumberOfRopesUsed() {
		return numberOfRopesUsed;
	}

	public void setNumberOfRopesUsed(String numberOfRopesUsed) {
		this.numberOfRopesUsed = numberOfRopesUsed;
	}

	private String additionalTugUsed = "NO";

	public String getAdditionalTugUsed() {
		return additionalTugUsed;
	}

	public void setAdditionalTugUsed(String additionalTugUsed) {
		this.additionalTugUsed = additionalTugUsed;
	}

	private String neapingPriority = "NO";

	@AuditLoggable(fieldName = "neaping_priority", displayName = "Neaping Priority")
	public String getNeapingPriority() {
		return neapingPriority;
	}

	public void setNeapingPriority(String neapingPriority) {
		this.neapingPriority = neapingPriority;
	}

	private String reason;

	public String getReason() {
		return reason;
	}

	public void setReason(String reason) {
		this.reason = reason;
	}

}
