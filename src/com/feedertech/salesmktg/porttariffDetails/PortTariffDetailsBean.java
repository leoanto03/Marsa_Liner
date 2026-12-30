package com.feedertech.salesmktg.porttariffDetails;

import java.util.List;
import java.util.Map;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "PORT_TARIFF_HDR", formCode = "F0150")
public class PortTariffDetailsBean {
private double importLaden20;
private double importLaden40;
private double exportLaden20;
private double exportLaden40;
private double importEmpty20;
private double importEmpty40;
private double exportEmpty20;
private double exportEmpty40;

private double noofcontainer;
private double laden;
private double empty;
private double noof20;
private double noof40;
private double STEVEDORE;

public double getNoofcontainer() {
	return noofcontainer;
}

public void setNoofcontainer(double noofcontainer) {
	this.noofcontainer = noofcontainer;
}

public double getLaden() {
	return laden;
}

public void setLaden(double laden) {
	this.laden = laden;
}

public double getEmpty() {
	return empty;
}

public void setEmpty(double empty) {
	this.empty = empty;
}

public double getNoof20() {
	return noof20;
}

public void setNoof20(double noof20) {
	this.noof20 = noof20;
}

public double getNoof40() {
	return noof40;
}

public void setNoof40(double noof40) {
	this.noof40 = noof40;
}

public double getSTEVEDORE() {
	return STEVEDORE;
}

public void setSTEVEDORE(double sTEVEDORE) {
	STEVEDORE = sTEVEDORE;
}


private double importLaden20FICY;
public double getImportLaden20FICY() {
	return importLaden20FICY;
}

public void setImportLaden20FICY(double importLaden20FICY) {
	this.importLaden20FICY = importLaden20FICY;
}

public double getImportLaden40FICY() {
	return importLaden40FICY;
}

public void setImportLaden40FICY(double importLaden40FICY) {
	this.importLaden40FICY = importLaden40FICY;
}

public double getImportEmpty20FICY() {
	return importEmpty20FICY;
}

public void setImportEmpty20FICY(double importEmpty20FICY) {
	this.importEmpty20FICY = importEmpty20FICY;
}

public double getImportEmpty40FICY() {
	return importEmpty40FICY;
}

public void setImportEmpty40FICY(double importEmpty40FICY) {
	this.importEmpty40FICY = importEmpty40FICY;
}

public double getExportEmpty20FICY() {
	return exportEmpty20FICY;
}

public void setExportEmpty20FICY(double exportEmpty20FICY) {
	this.exportEmpty20FICY = exportEmpty20FICY;
}

public double getExportEmpty40FICY() {
	return exportEmpty40FICY;
}

public void setExportEmpty40FICY(double exportEmpty40FICY) {
	this.exportEmpty40FICY = exportEmpty40FICY;
}

public double getExportLaden20FICY() {
	return exportLaden20FICY;
}

public void setExportLaden20FICY(double exportLaden20FICY) {
	this.exportLaden20FICY = exportLaden20FICY;
}

public double getExportLaden40FICY() {
	return exportLaden40FICY;
}

public void setExportLaden40FICY(double exportLaden40FICY) {
	this.exportLaden40FICY = exportLaden40FICY;
}


private double importLaden40FICY;
private double importEmpty20FICY;
private double importEmpty40FICY;
private double exportEmpty20FICY;
private double exportEmpty40FICY;
private double exportLaden20FICY;
private double exportLaden40FICY;
private String startTime;
private String endTime;
private String diff;

public String getDiff() {
	return diff;
}

public void setDiff(String diff) {
	this.diff = diff;
}

public String getStartTime() {
	return startTime;
}

public void setStartTime(String startTime) {
	this.startTime = startTime;
}

public String getEndTime() {
	return endTime;
}

public void setEndTime(String endTime) {
	this.endTime = endTime;
}


private double acctHdCode;
private double amount;
private String invoiceNo;
private String arrivalTugOvertime = "NO";
public String getArrivalTugOvertime() {
	return arrivalTugOvertime;
}

public void setArrivalTugOvertime(String arrivalTugOvertime) {
	this.arrivalTugOvertime = arrivalTugOvertime;
}

public String getDepTugOvertime() {
	return depTugOvertime;
}

public void setDepTugOvertime(String depTugOvertime) {
	this.depTugOvertime = depTugOvertime;
}


private String depTugOvertime="NO";

public double getImportLaden20() {
	return importLaden20;
}

public void setImportLaden20(double importLaden20) {
	this.importLaden20 = importLaden20;
}

public double getImportLaden40() {
	return importLaden40;
}

public void setImportLaden40(double importLaden40) {
	this.importLaden40 = importLaden40;
}

public double getExportLaden20() {
	return exportLaden20;
}

public void setExportLaden20(double exportLaden20) {
	this.exportLaden20 = exportLaden20;
}

public double getExportLaden40() {
	return exportLaden40;
}

public void setExportLaden40(double exportLaden40) {
	this.exportLaden40 = exportLaden40;
}

public double getImportEmpty20() {
	return importEmpty20;
}

public void setImportEmpty20(double importEmpty20) {
	this.importEmpty20 = importEmpty20;
}

public double getImportEmpty40() {
	return importEmpty40;
}

public void setImportEmpty40(double importEmpty40) {
	this.importEmpty40 = importEmpty40;
}

public double getExportEmpty20() {
	return exportEmpty20;
}

public void setExportEmpty20(double exportEmpty20) {
	this.exportEmpty20 = exportEmpty20;
}

public double getExportEmpty40() {
	return exportEmpty40;
}

public void setExportEmpty40(double exportEmpty40) {
	this.exportEmpty40 = exportEmpty40;
}


private double bcAmount;
	public String getInvoiceNo() {
	return invoiceNo;
}

public void setInvoiceNo(String invoiceNo) {
	this.invoiceNo = invoiceNo;
}

public double getBcAmount() {
	return bcAmount;
}

public void setBcAmount(double bcAmount) {
	this.bcAmount = bcAmount;
}


	private String tariffCode;
	private String vesselCode;
	private String vesselName;
	public double getAcctHdCode() {
		return acctHdCode;
	}

	public void setAcctHdCode(double acctHdCode) {
		this.acctHdCode = acctHdCode;
	}


	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}


	private String voyageCode;
	private String portCode;
	private String portseq;
	private double GST;
	private double GSTlocal;
	private double NA = 0.0;
	private double GRT = 0.0;
	private double TEU = 0.0;
	
	private double summerDraft = 0.0;
	private double dwt = 0.0;
	public double getDwt() {
		return dwt;
	}

	public void setDwt(double dwt) {
		this.dwt = dwt;
	}


	private double beam = 0.0;
	
	private double NRT = 0.0;
	
	public double getTEU() {
		return TEU;
	}

	public void setTEU(double tEU) {
		TEU = tEU;
	}

	public double getSummerDraft() {
		return summerDraft;
	}

	public void setSummerDraft(double summerDraft) {
		this.summerDraft = summerDraft;
	}

	public double getBeam() {
		return beam;
	}

	public void setBeam(double beam) {
		this.beam = beam;
	}


	private double ASSIST = 0.0;
	private double NOCALL = 0.0;
	private double TUGHRS = 0.0;
	private double ANCHORHRS = 0.0;
	private double ANCHORDAYS = 0.0;
	public double getANCHORDAYS() {
		return ANCHORDAYS;
	}

	public void setANCHORDAYS(double aNCHORDAYS) {
		ANCHORDAYS = aNCHORDAYS;
	}

	public double getANCHORHRS() {
		return ANCHORHRS;
	}

	public void setANCHORHRS(double aNCHORHRS) {
		ANCHORHRS = aNCHORHRS;
	}


	private double BERTHHRS = 0.0;
	private double ANCHHRS = 0.0;
	private double TCALL = 0.0;
	private String LOA;
	private double OTHRS = 0.0;
	private double GRANEHRS = 0.0;
	private double DISTONS = 0.0;
	private double LOADTONS = 0.0;
	private double PILOTAGE = 0.0;
	private double UNBERTH = 0.0;
	private double ARRDRAFTAFT = 0.0;
	private double DEPDRAFTAFT = 0.0;
	private double berthinghrs1 = 0.0;
	private double nominalTue = 0.0;
	
	private boolean fifDiscount;
	
	private boolean jeacall=false;
	private boolean HZAcall=false;
	private boolean JEDcall=false;
	
	public boolean isJeacall() {
		return jeacall;
	}

	public void setJeacall(boolean jeacall) {
		this.jeacall = jeacall;
	}

	public boolean isHZAcall() {
		return HZAcall;
	}

	public void setHZAcall(boolean hZAcall) {
		HZAcall = hZAcall;
	}

	public boolean isJEDcall() {
		return JEDcall;
	}

	public void setJEDcall(boolean jEDcall) {
		JEDcall = jEDcall;
	}


	private boolean EGSOKsani;

	public boolean isEGSOKsani() {
		return EGSOKsani;
	}

	public void setEGSOKsani(boolean eGSOKsani) {
		EGSOKsani = eGSOKsani;
	}

	public boolean isFifDiscount() {
		return fifDiscount;
	}

	public void setFifDiscount(boolean fifDiscount) {
		this.fifDiscount = fifDiscount;
	}

	private String tot20;
	private String tot40;
	private String total2040;

	private double depatueghrs1 = 0.0;

	private double HATCHCOVER = 0.0;
	private double GEARBOX = 0.0;
	private double GEARBOX20 = 0.0;
	private double GEARBOX40 = 0.0;
	public double getGEARBOX20() {
		return GEARBOX20;
	}

	public void setGEARBOX20(double gEARBOX20) {
		GEARBOX20 = gEARBOX20;
	}

	public double getGEARBOX40() {
		return GEARBOX40;
	}

	public void setGEARBOX40(double gEARBOX40) {
		GEARBOX40 = gEARBOX40;
	}


	private double UNITS = 1.0;

	private double NOHRS = 0.0;
	private double NOMOVES = 0.0;
	private double NODAY = 0;

	private double CNTDAYS = 0;

	private String arrivalDate;
	private String berthedDate;

	private String departureDate;
	private String arrivedharbourEOSP;

	private String tugBerthNo;
	private String tugUnberthNo;
	private String tugHrsBerth;
	private String tugHrsUnberth;

	private String currency;
	private double exchangeRate;

	private String vessel;
	private String voyage;
	private String port;

	private List portList;

	private int servicecount;

	private double estimateovertime;

	private String id;
	private String text;
	private double serviceTax;
	private String sector;
	private String regtonnage;
	private double TUGINHRS;
	private double TUGOUTHRS;
	private String totalDaysFromArrival;
	private String berthNo;
	private double total;
	private double totalUsd;
	private int rebate;
	private double pilothrs;
	private double NoTUGIN;
	private double NoTUGOUT;
	private double NOTUGDEP;
	private double NOTUGARR;
	private double ARRTUGHRS;
	private double DEPTUGHRS;
	
	
	public double getARRTUGHRS() {
		return ARRTUGHRS;
	}

	public void setARRTUGHRS(double aRRTUGHRS) {
		ARRTUGHRS = aRRTUGHRS;
	}

	public double getDEPTUGHRS() {
		return DEPTUGHRS;
	}

	public void setDEPTUGHRS(double dEPTUGHRS) {
		DEPTUGHRS = dEPTUGHRS;
	}

	public double getNOTUGARR() {
		return NOTUGARR;
	}

	public void setNOTUGARR(double nOTUGARR) {
		NOTUGARR = nOTUGARR;
	}

	public double getNOTUGDEP() {
		return NOTUGDEP;
	}

	public void setNOTUGDEP(double nOTUGDEP) {
		NOTUGDEP = nOTUGDEP;
	}


	private Map<String, String> eachChargesAmt;
	private List<CalcTariffBean> calcTariff;
	private double mooringBoatHrs;
	private double underDeck;
	private double onDeck;
	private String vesseloptr;
	private double noofBerth;
	private int berthinghrs;
	private int depatueghrs;
	private String pilotOnBoard;
	private String pilotAway;
	private String pilotSailing;
	private double noTractors;
	private double arrHP1;
	private double arrHP2;
	private double arrHP3;
	private double arrHP4;

	private double depHP1;
	private double depHP2;
	private double depHP3;
	private double depHP4;

	private double depHP1Hrs;
	private double depHP2Hrs;
	private double depHP3Hrs;
	private double depHP4Hrs;

	private double arrHP1Hrs;
	private double arrHP2Hrs;
	private double arrHP3Hrs;
	private double arrHP4Hrs;
	private String valuechange;
	
	

	public String getPilotAway() {
		return pilotAway;
	}

	public void setPilotAway(String pilotAway) {
		this.pilotAway = pilotAway;
	}

	public String getTot20() {
		return tot20;
	}

	public void setTot20(String tot20) {
		this.tot20 = tot20;
	}

	public String getTot40() {
		return tot40;
	}

	public void setTot40(String tot40) {
		this.tot40 = tot40;
	}

	public String getTotal2040() {
		return total2040;
	}

	public void setTotal2040(String total2040) {
		this.total2040 = total2040;
	}

	public double getNominalTue() {
		return nominalTue;
	}

	public void setNominalTue(double nominalTue) {
		this.nominalTue = nominalTue;
	}

	public double getBerthinghrs1() {
		return berthinghrs1;
	}

	public double getARRDRAFTAFT() {
		return ARRDRAFTAFT;
	}

	public void setARRDRAFTAFT(double aRRDRAFTAFT) {
		ARRDRAFTAFT = aRRDRAFTAFT;
	}

	public double getDEPDRAFTAFT() {
		return DEPDRAFTAFT;
	}

	public void setDEPDRAFTAFT(double dEPDRAFTAFT) {
		DEPDRAFTAFT = dEPDRAFTAFT;
	}

	public void setBerthinghrs1(double berthinghrs1) {
		this.berthinghrs1 = berthinghrs1;
	}

	public double getDepatueghrs1() {
		return depatueghrs1;
	}

	public void setDepatueghrs1(double depatueghrs1) {
		this.depatueghrs1 = depatueghrs1;
	}

	public double getCNTDAYS() {
		return CNTDAYS;
	}

	public void setCNTDAYS(double cNTDAYS) {
		CNTDAYS = cNTDAYS;
	}

	public String getTariffCode() {
		return tariffCode;
	}

	public void setTariffCode(String tariffCode) {
		this.tariffCode = tariffCode;
	}

	@AuditLoggable(fieldName = "vessel_id", displayName = "Vessel")
	public String getVesselCode() {
		return vesselCode;
	}

	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}

	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	@AuditLoggable(fieldName = "voyage_id", displayName = "Voyage")
	public String getVoyageCode() {
		return voyageCode;
	}

	public void setVoyageCode(String voyageCode) {
		this.voyageCode = voyageCode;
	}

	@AuditLoggable(fieldName = "port_code", displayName = "Port")
	public String getPortCode() {
		return portCode;
	}

	public void setPortCode(String portCode) {
		this.portCode = portCode;
	}

	@AuditLoggable(fieldName = "port_sequence", displayName = "Port Sequence")
	public String getPortseq() {
		return portseq;
	}

	public void setPortseq(String portseq) {
		this.portseq = portseq;
	}

	public double getNA() {
		return NA;
	}

	public void setNA(double nA) {
		NA = nA;
	}

	@AuditLoggable(fieldName = "grt", displayName = "GRT")
	public double getGRT() {
		return GRT;
	}

	public void setGRT(double gRT) {
		GRT = gRT;
	}

	@AuditLoggable(fieldName = "nrt", displayName = "NRT")
	public double getNRT() {
		return NRT;
	}

	public void setNRT(double nRT) {
		NRT = nRT;
	}

	public double getASSIST() {
		return ASSIST;
	}

	public void setASSIST(double aSSIST) {
		ASSIST = aSSIST;
	}

	public double getNOCALL() {
		return NOCALL;
	}

	public void setNOCALL(double nOCALL) {
		NOCALL = nOCALL;
	}

	public double getTUGHRS() {
		return TUGHRS;
	}

	public void setTUGHRS(double tUGHRS) {
		TUGHRS = tUGHRS;
	}

	public double getBERTHHRS() {
		return BERTHHRS;
	}

	public void setBERTHHRS(double bERTHHRS) {
		BERTHHRS = bERTHHRS;
	}

	public double getANCHHRS() {
		return ANCHHRS;
	}

	public void setANCHHRS(double aNCHHRS) {
		ANCHHRS = aNCHHRS;
	}

	public double getTCALL() {
		return TCALL;
	}

	public void setTCALL(double tCALL) {
		TCALL = tCALL;
	}

	@AuditLoggable(fieldName = "loa", displayName = "LOA")
	public String getLOA() {
		return LOA;
	}

	public void setLOA(String lOA) {
		LOA = lOA;
	}

	public double getOTHRS() {
		return OTHRS;
	}

	public void setOTHRS(double oTHRS) {
		OTHRS = oTHRS;
	}

	public double getGRANEHRS() {
		return GRANEHRS;
	}

	public void setGRANEHRS(double gRANEHRS) {
		GRANEHRS = gRANEHRS;
	}

	@AuditLoggable(fieldName = "discharge_tons", displayName = "Discharge Tons")
	public double getDISTONS() {
		return DISTONS;
	}

	public void setDISTONS(double dISTONS) {
		DISTONS = dISTONS;
	}

	@AuditLoggable(fieldName = "load_tons", displayName = "Load Tons")
	public double getLOADTONS() {
		return LOADTONS;
	}

	public void setLOADTONS(double lOADTONS) {
		LOADTONS = lOADTONS;
	}

	public double getPILOTAGE() {
		return PILOTAGE;
	}

	public void setPILOTAGE(double pILOTAGE) {
		PILOTAGE = pILOTAGE;
	}

	public double getUNBERTH() {
		return UNBERTH;
	}

	public void setUNBERTH(double uNBERTH) {
		UNBERTH = uNBERTH;
	}

	@AuditLoggable(fieldName = "hatch_cover_moves", displayName = "Hatch Cover Moves")
	public double getHATCHCOVER() {
		return HATCHCOVER;
	}

	public void setHATCHCOVER(double hATCHCOVER) {
		HATCHCOVER = hATCHCOVER;
	}

	public double getGEARBOX() {
		return GEARBOX;
	}

	public void setGEARBOX(double gEARBOX) {
		GEARBOX = gEARBOX;
	}

	public double getUNITS() {
		return UNITS;
	}

	public void setUNITS(double uNITS) {
		UNITS = uNITS;
	}

	@AuditLoggable(fieldName = "total_hrs", displayName = "Total Hrs")
	public double getNOHRS() {
		return NOHRS;
	}

	public void setNOHRS(double nOHRS) {
		NOHRS = nOHRS;
	}

	@AuditLoggable(fieldName = "total_moves", displayName = "No Of Moves")
	public double getNOMOVES() {
		return NOMOVES;
	}

	public void setNOMOVES(double nOMOVES) {
		NOMOVES = nOMOVES;
	}

	public double getNODAY() {
		return NODAY;
	}

	public void setNODAY(double nODAY) {
		NODAY = nODAY;
	}

	@AuditLoggable(fieldName = "vessel_arrived", displayName = "Arrival Time")
	public String getArrivalDate() {
		return arrivalDate;
	}

	public void setArrivalDate(String arrivalDate) {
		this.arrivalDate = arrivalDate;
	}

	@AuditLoggable(fieldName = "vessel_berthed", displayName = "Berth Time")
	public String getBerthedDate() {
		return berthedDate;
	}

	public void setBerthedDate(String berthedDate) {
		this.berthedDate = berthedDate;
	}

	@AuditLoggable(fieldName = "vessel_departure", displayName = "Departure Time")
	public String getDepartureDate() {
		return departureDate;
	}

	public void setDepartureDate(String departureDate) {
		this.departureDate = departureDate;
	}

	@AuditLoggable(fieldName = "toatl_tug_berth", displayName = "Total tug Berthing")
	public String getTugBerthNo() {
		return tugBerthNo;
	}

	public void setTugBerthNo(String tugBerthNo) {
		this.tugBerthNo = tugBerthNo;
	}

	@AuditLoggable(fieldName = "toatl_tug_unberth", displayName = "Total Tug Unberthing")
	public String getTugUnberthNo() {
		return tugUnberthNo;
	}

	public void setTugUnberthNo(String tugUnberthNo) {
		this.tugUnberthNo = tugUnberthNo;
	}

	@AuditLoggable(fieldName = "tug_berth_hrs", displayName = "Tug Berthing Hrs")
	public String getTugHrsBerth() {
		return tugHrsBerth;
	}

	public void setTugHrsBerth(String tugHrsBerth) {
		this.tugHrsBerth = tugHrsBerth;
	}

	@AuditLoggable(fieldName = "vessel_arrived", displayName = "Tug Unberthing Hrs")
	public String getTugHrsUnberth() {
		return tugHrsUnberth;
	}

	public void setTugHrsUnberth(String tugHrsUnberth) {
		this.tugHrsUnberth = tugHrsUnberth;
	}

	@AuditLoggable(fieldName = "from_date", displayName = "Currency")
	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	@AuditLoggable(fieldName = "exg_rate", displayName = "Exchange Rate")
	public double getExchangeRate() {
		return exchangeRate;
	}

	public void setExchangeRate(double exchangeRate) {
		this.exchangeRate = exchangeRate;
	}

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

	public String getPort() {
		return port;
	}

	public void setPort(String port) {
		this.port = port;
	}

	public List getPortList() {
		return portList;
	}

	public void setPortList(List portList) {
		this.portList = portList;
	}

	public int getServicecount() {
		return servicecount;
	}

	public void setServicecount(int servicecount) {
		this.servicecount = servicecount;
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

	public String getTotalDaysFromArrival() {
		return totalDaysFromArrival;
	}

	public void setTotalDaysFromArrival(String totalDaysFromArrival) {
		this.totalDaysFromArrival = totalDaysFromArrival;
	}

	public double getServiceTax() {
		return serviceTax;
	}

	public void setServiceTax(double serviceTax) {
		this.serviceTax = serviceTax;
	}

	public String getSector() {
		return sector;
	}

	public void setSector(String sector) {
		this.sector = sector;
	}

	public String getRegtonnage() {
		return regtonnage;
	}

	public void setRegtonnage(String regtonnage) {
		this.regtonnage = regtonnage;
	}

	public double getTUGINHRS() {
		return TUGINHRS;
	}

	public void setTUGINHRS(double tUGINHRS) {
		TUGINHRS = tUGINHRS;
	}

	public double getTUGOUTHRS() {
		return TUGOUTHRS;
	}

	public void setTUGOUTHRS(double tUGOUTHRS) {
		TUGOUTHRS = tUGOUTHRS;
	}

	public double getEstimateovertime() {
		return estimateovertime;
	}

	public void setEstimateovertime(double estimateovertime) {
		this.estimateovertime = estimateovertime;
	}

	public String getBerthNo() {
		return berthNo;
	}

	public void setBerthNo(String berthNo) {
		this.berthNo = berthNo;
	}

	public double getTotal() {
		return total;
	}

	public void setTotal(double total) {
		this.total = total;
	}

	public double getTotalUsd() {
		return totalUsd;
	}

	public void setTotalUsd(double totalUsd) {
		this.totalUsd = totalUsd;
	}

	public int getRebate() {
		return rebate;
	}

	public void setRebate(int rebate) {
		this.rebate = rebate;
	}

	public double getPilothrs() {
		return pilothrs;
	}

	public void setPilothrs(double pilothrs) {
		this.pilothrs = pilothrs;
	}

	public double getNoTUGIN() {
		return NoTUGIN;
	}

	public void setNoTUGIN(double noTUGIN) {
		NoTUGIN = noTUGIN;
	}

	public double getNoTUGOUT() {
		return NoTUGOUT;
	}

	public void setNoTUGOUT(double noTUGOUT) {
		NoTUGOUT = noTUGOUT;
	}

	public Map<String, String> getEachChargesAmt() {
		return eachChargesAmt;
	}

	public void setEachChargesAmt(Map<String, String> eachChargesAmt) {
		this.eachChargesAmt = eachChargesAmt;
	}

	public List<CalcTariffBean> getCalcTariff() {
		return calcTariff;
	}

	public void setCalcTariff(List<CalcTariffBean> calcTariff) {
		this.calcTariff = calcTariff;
	}

	public double getMooringBoatHrs() {
		return mooringBoatHrs;
	}

	public void setMooringBoatHrs(double mooringBoatHrs) {
		this.mooringBoatHrs = mooringBoatHrs;
	}

	public double getUnderDeck() {
		return underDeck;
	}

	public void setUnderDeck(double underDeck) {
		this.underDeck = underDeck;
	}

	public double getOnDeck() {
		return onDeck;
	}

	public void setOnDeck(double onDeck) {
		this.onDeck = onDeck;
	}

	public String getVesseloptr() {
		return vesseloptr;
	}

	public void setVesseloptr(String vesseloptr) {
		this.vesseloptr = vesseloptr;
	}

	public double getNoofBerth() {
		return noofBerth;
	}

	public void setNoofBerth(double noofBerth) {
		this.noofBerth = noofBerth;
	}

	public int getBerthinghrs() {
		return berthinghrs;
	}

	public void setBerthinghrs(int berthinghrs) {
		this.berthinghrs = berthinghrs;
	}

	public int getDepatueghrs() {
		return depatueghrs;
	}

	public void setDepatueghrs(int depatueghrs) {
		this.depatueghrs = depatueghrs;
	}

	public String getArrivedharbourEOSP() {
		return arrivedharbourEOSP;
	}

	public void setArrivedharbourEOSP(String arrivedharbourEOSP) {
		this.arrivedharbourEOSP = arrivedharbourEOSP;
	}

	public double getGST() {
		return GST;
	}

	public void setGST(double gST) {
		GST = gST;
	}

	public double getGSTlocal() {
		return GSTlocal;
	}

	public void setGSTlocal(double gSTlocal) {
		GSTlocal = gSTlocal;
	}

	public String getPilotOnBoard() {
		return pilotOnBoard;
	}

	public void setPilotOnBoard(String pilotOnBoard) {
		this.pilotOnBoard = pilotOnBoard;
	}

	public String getPilotSailing() {
		return pilotSailing;
	}

	public void setPilotSailing(String pilotSailing) {
		this.pilotSailing = pilotSailing;
	}

	public double getArrHP1Hrs() {
		return arrHP1Hrs;
	}

	public void setArrHP1Hrs(double arrHP1Hrs) {
		this.arrHP1Hrs = arrHP1Hrs;
	}

	public double getArrHP2Hrs() {
		return arrHP2Hrs;
	}

	public void setArrHP2Hrs(double arrHP2Hrs) {
		this.arrHP2Hrs = arrHP2Hrs;
	}

	public double getArrHP3Hrs() {
		return arrHP3Hrs;
	}

	public void setArrHP3Hrs(double arrHP3Hrs) {
		this.arrHP3Hrs = arrHP3Hrs;
	}

	public double getArrHP4Hrs() {
		return arrHP4Hrs;
	}

	public void setArrHP4Hrs(double arrHP4Hrs) {
		this.arrHP4Hrs = arrHP4Hrs;
	}

	public double getNoTractors() {
		return noTractors;
	}

	public void setNoTractors(double noTractors) {
		this.noTractors = noTractors;
	}

	public double getArrHP1() {
		return arrHP1;
	}

	public void setArrHP1(double arrHP1) {
		this.arrHP1 = arrHP1;
	}

	public double getArrHP2() {
		return arrHP2;
	}

	public void setArrHP2(double arrHP2) {
		this.arrHP2 = arrHP2;
	}

	public double getArrHP3() {
		return arrHP3;
	}

	public void setArrHP3(double arrHP3) {
		this.arrHP3 = arrHP3;
	}

	public double getArrHP4() {
		return arrHP4;
	}

	public void setArrHP4(double arrHP4) {
		this.arrHP4 = arrHP4;
	}

	public double getDepHP1() {
		return depHP1;
	}

	public void setDepHP1(double depHP1) {
		this.depHP1 = depHP1;
	}

	public double getDepHP2() {
		return depHP2;
	}

	public void setDepHP2(double depHP2) {
		this.depHP2 = depHP2;
	}

	public double getDepHP3() {
		return depHP3;
	}

	public void setDepHP3(double depHP3) {
		this.depHP3 = depHP3;
	}

	public double getDepHP4() {
		return depHP4;
	}

	public void setDepHP4(double depHP4) {
		this.depHP4 = depHP4;
	}

	public double getDepHP1Hrs() {
		return depHP1Hrs;
	}

	public void setDepHP1Hrs(double depHP1Hrs) {
		this.depHP1Hrs = depHP1Hrs;
	}

	public double getDepHP2Hrs() {
		return depHP2Hrs;
	}

	public void setDepHP2Hrs(double depHP2Hrs) {
		this.depHP2Hrs = depHP2Hrs;
	}

	public double getDepHP3Hrs() {
		return depHP3Hrs;
	}

	public void setDepHP3Hrs(double depHP3Hrs) {
		this.depHP3Hrs = depHP3Hrs;
	}

	public double getDepHP4Hrs() {
		return depHP4Hrs;
	}

	public void setDepHP4Hrs(double depHP4Hrs) {
		this.depHP4Hrs = depHP4Hrs;
	}

	public String getValuechange() {
		return valuechange;
	}

	public void setValuechange(String valuechange) {
		this.valuechange = valuechange;
	}

	private double berthingDelay;
	public double getBerthingDelay() {
		return berthingDelay;
	}

	public void setBerthingDelay(double berthingDelay) {
		this.berthingDelay = berthingDelay;
	}
	
	private int arrivalhrs;

	public int getArrivalhrs() {
		return arrivalhrs;
	}

	public void setArrivalhrs(int arrivalhrs) {
		this.arrivalhrs = arrivalhrs;
	}
	
	private String completedLoading;

	public String getCompletedLoading() {
		return completedLoading;
	}

	public void setCompletedLoading(String completedLoading) {
		this.completedLoading = completedLoading;
	}
	
	private String yearPlace;

	public String getYearPlace() {
		return yearPlace;
	}

	public void setYearPlace(String yearPlace) {
		this.yearPlace = yearPlace;
	}
	
	private String noOfPilotage;

	public String getNoOfPilotage() {
		return noOfPilotage;
	}

	public void setNoOfPilotage(String noOfPilotage) {
		this.noOfPilotage = noOfPilotage;
	}
	
	private String totalCargoWeight;

	public String getTotalCargoWeight() {
		return totalCargoWeight;
	}

	public void setTotalCargoWeight(String totalCargoWeight) {
		this.totalCargoWeight = totalCargoWeight;
	}
	
	private String dieselPriceArrival;
	private String dieselPriceDeparture;

	public String getDieselPriceArrival() {
		return dieselPriceArrival;
	}

	public void setDieselPriceArrival(String dieselPriceArrival) {
		this.dieselPriceArrival = dieselPriceArrival;
	}

	public String getDieselPriceDeparture() {
		return dieselPriceDeparture;
	}

	public void setDieselPriceDeparture(String dieselPriceDeparture) {
		this.dieselPriceDeparture = dieselPriceDeparture;
	}
	
	private double GARHRS = 0.0;

	public double getGARHRS() {
		return GARHRS;
	}

	public void setGARHRS(double gARHRS) {
		GARHRS = gARHRS;
	}
	
	private String dardanellesInImo;
	private String dardanellesOutImo;

	public String getDardanellesInImo() {
		return dardanellesInImo;
	}

	public void setDardanellesInImo(String dardanellesInImo) {
		this.dardanellesInImo = dardanellesInImo;
	}

	public String getDardanellesOutImo() {
		return dardanellesOutImo;
	}

	public void setDardanellesOutImo(String dardanellesOutImo) {
		this.dardanellesOutImo = dardanellesOutImo;
	}
	
	private String customsOvertimeHrsLoading;
	private String customsOvertimeHrsDischarge;
	
	private String lashingUnlashingEmptyCont;
	private String lashingUnlashingFullCont;
	
	

	public String getLashingUnlashingEmptyCont() {
		return lashingUnlashingEmptyCont;
	}

	public void setLashingUnlashingEmptyCont(String lashingUnlashingEmptyCont) {
		this.lashingUnlashingEmptyCont = lashingUnlashingEmptyCont;
	}

	public String getLashingUnlashingFullCont() {
		return lashingUnlashingFullCont;
	}

	public void setLashingUnlashingFullCont(String lashingUnlashingFullCont) {
		this.lashingUnlashingFullCont = lashingUnlashingFullCont;
	}

	public String getCustomsOvertimeHrsLoading() {
		return customsOvertimeHrsLoading;
	}

	public void setCustomsOvertimeHrsLoading(String customsOvertimeHrsLoading) {
		this.customsOvertimeHrsLoading = customsOvertimeHrsLoading;
	}

	public String getCustomsOvertimeHrsDischarge() {
		return customsOvertimeHrsDischarge;
	}

	public void setCustomsOvertimeHrsDischarge(String customsOvertimeHrsDischarge) {
		this.customsOvertimeHrsDischarge = customsOvertimeHrsDischarge;
	}
	
	private String shifting = "NO";

	public String getShifting() {
		return shifting;
	}

	public void setShifting(String shifting) {
		this.shifting = shifting;
	}
	
	private String arrivalDateAway;

	public String getArrivalDateAway() {
		return arrivalDateAway;
	}

	public void setArrivalDateAway(String arrivalDateAway) {
		this.arrivalDateAway = arrivalDateAway;
	}
	
	private double ANCHDAYS = 0.0;

	public double getANCHDAYS() {
		return ANCHDAYS;
	}

	public void setANCHDAYS(double aNCHDAYS) {
		ANCHDAYS = aNCHDAYS;
	}
	
	private String additionalShifting = "NO";

	public String getAdditionalShifting() {
		return additionalShifting;
	}

	public void setAdditionalShifting(String additionalShifting) {
		this.additionalShifting = additionalShifting;
	}
	
	private int ftCountFor20;
	private int ftCountFor40;

	public int getFtCountFor20() {
		return ftCountFor20;
	}

	public void setFtCountFor20(int ftCountFor20) {
		this.ftCountFor20 = ftCountFor20;
	}

	public int getFtCountFor40() {
		return ftCountFor40;
	}

	public void setFtCountFor40(int ftCountFor40) {
		this.ftCountFor40 = ftCountFor40;
	}
	
	private String itt20Container;
	private String itt40Container;
	private String itt45Container;

	public String getItt20Container() {
		return itt20Container;
	}

	public void setItt20Container(String itt20Container) {
		this.itt20Container = itt20Container;
	}

	public String getItt40Container() {
		return itt40Container;
	}

	public void setItt40Container(String itt40Container) {
		this.itt40Container = itt40Container;
	}

	public String getItt45Container() {
		return itt45Container;
	}

	public void setItt45Container(String itt45Container) {
		this.itt45Container = itt45Container;
	}
	
	private String hkgTugInTime;
	private String hkgTugOutTime;

	public String getHkgTugInTime() {
		return hkgTugInTime;
	}

	public void setHkgTugInTime(String hkgTugInTime) {
		this.hkgTugInTime = hkgTugInTime;
	}

	public String getHkgTugOutTime() {
		return hkgTugOutTime;
	}

	public void setHkgTugOutTime(String hkgTugOutTime) {
		this.hkgTugOutTime = hkgTugOutTime;
	}
	
	private int dayCount;
	private int nightCount;

	public int getDayCount() {
		return dayCount;
	}

	public void setDayCount(int dayCount) {
		this.dayCount = dayCount;
	}

	public int getNightCount() {
		return nightCount;
	}

	public void setNightCount(int nightCount) {
		this.nightCount = nightCount;
	}
	
	private String dardanellesPassage = "NO";

	public String getDardanellesPassage() {
		return dardanellesPassage;
	}

	public void setDardanellesPassage(String dardanellesPassage) {
		this.dardanellesPassage = dardanellesPassage;
	}
	
	private String mooringAndUnmooringMaptm;
	private String customsFeesMaptm;
	private String merchantMarineMaptm;
	private String administrativeFormalitiesMaptm;
	private String hatchCoverMaptm;
	private String terminalSecurityMaptm;
	private String gearBoxMaptm;

	public String getMooringAndUnmooringMaptm() {
		return mooringAndUnmooringMaptm;
	}

	public void setMooringAndUnmooringMaptm(String mooringAndUnmooringMaptm) {
		this.mooringAndUnmooringMaptm = mooringAndUnmooringMaptm;
	}

	public String getCustomsFeesMaptm() {
		return customsFeesMaptm;
	}

	public void setCustomsFeesMaptm(String customsFeesMaptm) {
		this.customsFeesMaptm = customsFeesMaptm;
	}

	public String getMerchantMarineMaptm() {
		return merchantMarineMaptm;
	}

	public void setMerchantMarineMaptm(String merchantMarineMaptm) {
		this.merchantMarineMaptm = merchantMarineMaptm;
	}

	public String getAdministrativeFormalitiesMaptm() {
		return administrativeFormalitiesMaptm;
	}

	public void setAdministrativeFormalitiesMaptm(String administrativeFormalitiesMaptm) {
		this.administrativeFormalitiesMaptm = administrativeFormalitiesMaptm;
	}

	public String getHatchCoverMaptm() {
		return hatchCoverMaptm;
	}

	public void setHatchCoverMaptm(String hatchCoverMaptm) {
		this.hatchCoverMaptm = hatchCoverMaptm;
	}

	public String getTerminalSecurityMaptm() {
		return terminalSecurityMaptm;
	}

	public void setTerminalSecurityMaptm(String terminalSecurityMaptm) {
		this.terminalSecurityMaptm = terminalSecurityMaptm;
	}

	public String getGearBoxMaptm() {
		return gearBoxMaptm;
	}

	public void setGearBoxMaptm(String gearBoxMaptm) {
		this.gearBoxMaptm = gearBoxMaptm;
	}
	
	private String bunkerAdjHours;

	public String getBunkerAdjHours() {
		return bunkerAdjHours;
	}

	public void setBunkerAdjHours(String bunkerAdjHours) {
		this.bunkerAdjHours = bunkerAdjHours;
	}
	
	private String tugServiceWithoutShipAid = "NO";
	private String tugPushing = "NO";

	public String getTugServiceWithoutShipAid() {
		return tugServiceWithoutShipAid;
	}

	public void setTugServiceWithoutShipAid(String tugServiceWithoutShipAid) {
		this.tugServiceWithoutShipAid = tugServiceWithoutShipAid;
	}

	public String getTugPushing() {
		return tugPushing;
	}

	public void setTugPushing(String tugPushing) {
		this.tugPushing = tugPushing;
	}
	
	private String garbageMaptm;
	private String nauticalDuesMaptm;
	private String anchorageDuesMaptm;
	private String vesselDuesMaptm;
	private String computerTaxMaptm;
//	private String mooringAndUnmooringDayMaptm;
//	private String mooringAndUnmooringNightMaptm;

	public String getGarbageMaptm() {
		return garbageMaptm;
	}

	public void setGarbageMaptm(String garbageMaptm) {
		this.garbageMaptm = garbageMaptm;
	}

	public String getNauticalDuesMaptm() {
		return nauticalDuesMaptm;
	}

	public void setNauticalDuesMaptm(String nauticalDuesMaptm) {
		this.nauticalDuesMaptm = nauticalDuesMaptm;
	}

	public String getAnchorageDuesMaptm() {
		return anchorageDuesMaptm;
	}

	public void setAnchorageDuesMaptm(String anchorageDuesMaptm) {
		this.anchorageDuesMaptm = anchorageDuesMaptm;
	}

	public String getVesselDuesMaptm() {
		return vesselDuesMaptm;
	}

	public void setVesselDuesMaptm(String vesselDuesMaptm) {
		this.vesselDuesMaptm = vesselDuesMaptm;
	}

	public String getComputerTaxMaptm() {
		return computerTaxMaptm;
	}

	public void setComputerTaxMaptm(String computerTaxMaptm) {
		this.computerTaxMaptm = computerTaxMaptm;
	}

//	public String getMooringAndUnmooringDayMaptm() {
//		return mooringAndUnmooringDayMaptm;
//	}
//
//	public void setMooringAndUnmooringDayMaptm(String mooringAndUnmooringDayMaptm) {
//		this.mooringAndUnmooringDayMaptm = mooringAndUnmooringDayMaptm;
//	}
//
//	public String getMooringAndUnmooringNightMaptm() {
//		return mooringAndUnmooringNightMaptm;
//	}
//
//	public void setMooringAndUnmooringNightMaptm(String mooringAndUnmooringNightMaptm) {
//		this.mooringAndUnmooringNightMaptm = mooringAndUnmooringNightMaptm;
//	}
	
	private String lashingUnlashing;

	public String getLashingUnlashing() {
		return lashingUnlashing;
	}

	public void setLashingUnlashing(String lashingUnlashing) {
		this.lashingUnlashing = lashingUnlashing;
	}
	
	private String nmOverTenMiles;

	public String getNmOverTenMiles() {
		return nmOverTenMiles;
	}

	public void setNmOverTenMiles(String nmOverTenMiles) {
		this.nmOverTenMiles = nmOverTenMiles;
	}
	
	private String pilotageInOverTenCnsha;
	private String pilotageOutOverTenCnsha;

	public String getPilotageInOverTenCnsha() {
		return pilotageInOverTenCnsha;
	}

	public void setPilotageInOverTenCnsha(String pilotageInOverTenCnsha) {
		this.pilotageInOverTenCnsha = pilotageInOverTenCnsha;
	}

	public String getPilotageOutOverTenCnsha() {
		return pilotageOutOverTenCnsha;
	}

	public void setPilotageOutOverTenCnsha(String pilotageOutOverTenCnsha) {
		this.pilotageOutOverTenCnsha = pilotageOutOverTenCnsha;
	}
	
	private String mooringDayMaptm;
	private String mooringNightMaptm;
	private String unMooringDayMaptm;
	private String unMooringNightMaptm;

	public String getMooringDayMaptm() {
		return mooringDayMaptm;
	}

	public void setMooringDayMaptm(String mooringDayMaptm) {
		this.mooringDayMaptm = mooringDayMaptm;
	}

	public String getMooringNightMaptm() {
		return mooringNightMaptm;
	}

	public void setMooringNightMaptm(String mooringNightMaptm) {
		this.mooringNightMaptm = mooringNightMaptm;
	}

	public String getUnMooringDayMaptm() {
		return unMooringDayMaptm;
	}

	public void setUnMooringDayMaptm(String unMooringDayMaptm) {
		this.unMooringDayMaptm = unMooringDayMaptm;
	}

	public String getUnMooringNightMaptm() {
		return unMooringNightMaptm;
	}

	public void setUnMooringNightMaptm(String unMooringNightMaptm) {
		this.unMooringNightMaptm = unMooringNightMaptm;
	}
	
	private String anchrogeChargesMarocMasom;
	private String mooringUnmooringMarocMasom;
	private String watchmanServiceChargesMarocMasom;
	private String hatchCoverChargesMarocMasom;
	private String lashingUnlashingMarocMasom;
	private String garbageChargesMarocMasom;
	private String customFeesMarocMasom;
	private String marineFeesMarocMasom;
	private String policeFeesMarocMasom;
	private String portnetFeesMarocMasom;
	private String administrativeFormalitiesMarocMasom;
	private String customsClearanceMarocMasom;
	private String customsChancelleryDuesMarocMasom;

	public String getAnchrogeChargesMarocMasom() {
		return anchrogeChargesMarocMasom;
	}

	public void setAnchrogeChargesMarocMasom(String anchrogeChargesMarocMasom) {
		this.anchrogeChargesMarocMasom = anchrogeChargesMarocMasom;
	}

	public String getMooringUnmooringMarocMasom() {
		return mooringUnmooringMarocMasom;
	}

	public void setMooringUnmooringMarocMasom(String mooringUnmooringMarocMasom) {
		this.mooringUnmooringMarocMasom = mooringUnmooringMarocMasom;
	}

	public String getWatchmanServiceChargesMarocMasom() {
		return watchmanServiceChargesMarocMasom;
	}

	public void setWatchmanServiceChargesMarocMasom(String watchmanServiceChargesMarocMasom) {
		this.watchmanServiceChargesMarocMasom = watchmanServiceChargesMarocMasom;
	}

	public String getHatchCoverChargesMarocMasom() {
		return hatchCoverChargesMarocMasom;
	}

	public void setHatchCoverChargesMarocMasom(String hatchCoverChargesMarocMasom) {
		this.hatchCoverChargesMarocMasom = hatchCoverChargesMarocMasom;
	}

	public String getLashingUnlashingMarocMasom() {
		return lashingUnlashingMarocMasom;
	}

	public void setLashingUnlashingMarocMasom(String lashingUnlashingMarocMasom) {
		this.lashingUnlashingMarocMasom = lashingUnlashingMarocMasom;
	}

	public String getGarbageChargesMarocMasom() {
		return garbageChargesMarocMasom;
	}

	public void setGarbageChargesMarocMasom(String garbageChargesMarocMasom) {
		this.garbageChargesMarocMasom = garbageChargesMarocMasom;
	}

	public String getCustomFeesMarocMasom() {
		return customFeesMarocMasom;
	}

	public void setCustomFeesMarocMasom(String customFeesMarocMasom) {
		this.customFeesMarocMasom = customFeesMarocMasom;
	}

	public String getMarineFeesMarocMasom() {
		return marineFeesMarocMasom;
	}

	public void setMarineFeesMarocMasom(String marineFeesMarocMasom) {
		this.marineFeesMarocMasom = marineFeesMarocMasom;
	}

	public String getPoliceFeesMarocMasom() {
		return policeFeesMarocMasom;
	}

	public void setPoliceFeesMarocMasom(String policeFeesMarocMasom) {
		this.policeFeesMarocMasom = policeFeesMarocMasom;
	}

	public String getPortnetFeesMarocMasom() {
		return portnetFeesMarocMasom;
	}

	public void setPortnetFeesMarocMasom(String portnetFeesMarocMasom) {
		this.portnetFeesMarocMasom = portnetFeesMarocMasom;
	}

	public String getAdministrativeFormalitiesMarocMasom() {
		return administrativeFormalitiesMarocMasom;
	}

	public void setAdministrativeFormalitiesMarocMasom(String administrativeFormalitiesMarocMasom) {
		this.administrativeFormalitiesMarocMasom = administrativeFormalitiesMarocMasom;
	}

	public String getCustomsClearanceMarocMasom() {
		return customsClearanceMarocMasom;
	}

	public void setCustomsClearanceMarocMasom(String customsClearanceMarocMasom) {
		this.customsClearanceMarocMasom = customsClearanceMarocMasom;
	}

	public String getCustomsChancelleryDuesMarocMasom() {
		return customsChancelleryDuesMarocMasom;
	}

	public void setCustomsChancelleryDuesMarocMasom(String customsChancelleryDuesMarocMasom) {
		this.customsChancelleryDuesMarocMasom = customsChancelleryDuesMarocMasom;
	}
	
	private String noOfWatchman;
	private String noOfShift;

	public String getNoOfWatchman() {
		return noOfWatchman;
	}

	public void setNoOfWatchman(String noOfWatchman) {
		this.noOfWatchman = noOfWatchman;
	}

	public String getNoOfShift() {
		return noOfShift;
	}

	public void setNoOfShift(String noOfShift) {
		this.noOfShift = noOfShift;
	}
	
	private String daCount;

	public String getDaCount() {
		return daCount;
	}

	public void setDaCount(String daCount) {
		this.daCount = daCount;
	}
	
	private String tugBoatInMaptm;
	private String tugBoatOutMaptm;
	private String pilotageInMaptm;
	private String pilotageOutMaptm;
	private String tugBoatInMarocMasom;
	private String tugBoatOutMarocMasom;
	private String berthDuesMarocMasom;
	private String entranceDuesMarocMasom;
	private String pilotageInMarocMasom;
	private String pilotageOutMarocMasom;
	private String portDues;
	private String canalTolls;
	private String tugBoatOut;
	private String unMooring;

	public String getTugBoatInMaptm() {
		return tugBoatInMaptm;
	}

	public void setTugBoatInMaptm(String tugBoatInMaptm) {
		this.tugBoatInMaptm = tugBoatInMaptm;
	}

	public String getTugBoatOutMaptm() {
		return tugBoatOutMaptm;
	}

	public void setTugBoatOutMaptm(String tugBoatOutMaptm) {
		this.tugBoatOutMaptm = tugBoatOutMaptm;
	}

	public String getPilotageInMaptm() {
		return pilotageInMaptm;
	}

	public void setPilotageInMaptm(String pilotageInMaptm) {
		this.pilotageInMaptm = pilotageInMaptm;
	}

	public String getPilotageOutMaptm() {
		return pilotageOutMaptm;
	}

	public void setPilotageOutMaptm(String pilotageOutMaptm) {
		this.pilotageOutMaptm = pilotageOutMaptm;
	}

	public String getTugBoatInMarocMasom() {
		return tugBoatInMarocMasom;
	}

	public void setTugBoatInMarocMasom(String tugBoatInMarocMasom) {
		this.tugBoatInMarocMasom = tugBoatInMarocMasom;
	}

	public String getTugBoatOutMarocMasom() {
		return tugBoatOutMarocMasom;
	}

	public void setTugBoatOutMarocMasom(String tugBoatOutMarocMasom) {
		this.tugBoatOutMarocMasom = tugBoatOutMarocMasom;
	}

	public String getBerthDuesMarocMasom() {
		return berthDuesMarocMasom;
	}

	public void setBerthDuesMarocMasom(String berthDuesMarocMasom) {
		this.berthDuesMarocMasom = berthDuesMarocMasom;
	}

	public String getEntranceDuesMarocMasom() {
		return entranceDuesMarocMasom;
	}

	public void setEntranceDuesMarocMasom(String entranceDuesMarocMasom) {
		this.entranceDuesMarocMasom = entranceDuesMarocMasom;
	}

	public String getPilotageInMarocMasom() {
		return pilotageInMarocMasom;
	}

	public void setPilotageInMarocMasom(String pilotageInMarocMasom) {
		this.pilotageInMarocMasom = pilotageInMarocMasom;
	}

	public String getPilotageOutMarocMasom() {
		return pilotageOutMarocMasom;
	}

	public void setPilotageOutMarocMasom(String pilotageOutMarocMasom) {
		this.pilotageOutMarocMasom = pilotageOutMarocMasom;
	}
	
	private String portInImo;
	private String portOutImo;

	public String getPortInImo() {
		return portInImo;
	}

	public void setPortInImo(String portInImo) {
		this.portInImo = portInImo;
	}

	public String getPortOutImo() {
		return portOutImo;
	}

	public void setPortOutImo(String portOutImo) {
		this.portOutImo = portOutImo;
	}
	
	private String tugBoatImo;
	private String pilotageInImo;
	private String pilotageOutImo;
	private String mooringImo;
	private String unMooringImo;
	private String pilotageInGulfImo;
	private String pilotageOutGulfImo;

	public String getTugBoatImo() {
		return tugBoatImo;
	}

	public void setTugBoatImo(String tugBoatImo) {
		this.tugBoatImo = tugBoatImo;
	}

	public String getPilotageInImo() {
		return pilotageInImo;
	}

	public void setPilotageInImo(String pilotageInImo) {
		this.pilotageInImo = pilotageInImo;
	}

	public String getPilotageOutImo() {
		return pilotageOutImo;
	}

	public void setPilotageOutImo(String pilotageOutImo) {
		this.pilotageOutImo = pilotageOutImo;
	}

	public String getMooringImo() {
		return mooringImo;
	}

	public void setMooringImo(String mooringImo) {
		this.mooringImo = mooringImo;
	}

	public String getUnMooringImo() {
		return unMooringImo;
	}

	public void setUnMooringImo(String unMooringImo) {
		this.unMooringImo = unMooringImo;
	}

	public String getPilotageInGulfImo() {
		return pilotageInGulfImo;
	}

	public void setPilotageInGulfImo(String pilotageInGulfImo) {
		this.pilotageInGulfImo = pilotageInGulfImo;
	}

	public String getPilotageOutGulfImo() {
		return pilotageOutGulfImo;
	}

	public void setPilotageOutGulfImo(String pilotageOutGulfImo) {
		this.pilotageOutGulfImo = pilotageOutGulfImo;
	}
	
	private String doubleBanging = "NO";

	public String getDoubleBanging() {
		return doubleBanging;
	}

	public void setDoubleBanging(String doubleBanging) {
		this.doubleBanging = doubleBanging;
	}
	
	private String craneOtHours;

	public String getCraneOtHours() {
		return craneOtHours;
	}

	public void setCraneOtHours(String craneOtHours) {
		this.craneOtHours = craneOtHours;
	}
	
	private String firstLineAshore;
	private String lastLineAshore;

	public String getFirstLineAshore() {
		return firstLineAshore;
	}

	public void setFirstLineAshore(String firstLineAshore) {
		this.firstLineAshore = firstLineAshore;
	}

	public String getLastLineAshore() {
		return lastLineAshore;
	}

	public void setLastLineAshore(String lastLineAshore) {
		this.lastLineAshore = lastLineAshore;
	}
	
	private String berthOneAndTwo = "NO";

	public String getBerthOneAndTwo() {
		return berthOneAndTwo;
	}

	public void setBerthOneAndTwo(String berthOneAndTwo) {
		this.berthOneAndTwo = berthOneAndTwo;
	}
	
	private String tugBoatInMaaga;
	private String tugBoatOutMaaga;

	public String getTugBoatInMaaga() {
		return tugBoatInMaaga;
	}

	public void setTugBoatInMaaga(String tugBoatInMaaga) {
		this.tugBoatInMaaga = tugBoatInMaaga;
	}

	public String getTugBoatOutMaaga() {
		return tugBoatOutMaaga;
	}

	public void setTugBoatOutMaaga(String tugBoatOutMaaga) {
		this.tugBoatOutMaaga = tugBoatOutMaaga;
	}
	
	private String pilotageInDayLight;
	private String pilotageInNight;
	private String dockingFeeDayLight;
	private String dockingFeeNight;
	private String pilotageTugBoatInDayLight;
	private String pilotageTugBoatInNight;
	private String pilotageOutDayLight;
	private String pilotageOutNight;
	private String pilotageTugBoatOutDayLight;
	private String pilotageTugBoatOutNight;
	private String harbousDuesMaaga;
	private String entryDuesMaaga;
	private String anchorageChargesMaaga;
	private String customsFeesMaaga;
	private String customsClearenceFees;
	private String customsChancelleryDues;
	private String marineFeesMaaga;
	private String policeFeesMaaga;
	private String portnetFeesMaaga;
	private String administrativeFormalitiesMaaga;
	private String watchmanFeesMaaga;
	private String shipSweepFeesMaaga;
	private String unMooringDayMaaga;
	private String garbageMaaga;
	private String mobilisationMaaga;

	public String getPilotageInDayLight() {
		return pilotageInDayLight;
	}

	public void setPilotageInDayLight(String pilotageInDayLight) {
		this.pilotageInDayLight = pilotageInDayLight;
	}

	public String getPilotageInNight() {
		return pilotageInNight;
	}

	public void setPilotageInNight(String pilotageInNight) {
		this.pilotageInNight = pilotageInNight;
	}

	public String getDockingFeeDayLight() {
		return dockingFeeDayLight;
	}

	public void setDockingFeeDayLight(String dockingFeeDayLight) {
		this.dockingFeeDayLight = dockingFeeDayLight;
	}

	public String getDockingFeeNight() {
		return dockingFeeNight;
	}

	public void setDockingFeeNight(String dockingFeeNight) {
		this.dockingFeeNight = dockingFeeNight;
	}

	public String getPilotageTugBoatInDayLight() {
		return pilotageTugBoatInDayLight;
	}

	public void setPilotageTugBoatInDayLight(String pilotageTugBoatInDayLight) {
		this.pilotageTugBoatInDayLight = pilotageTugBoatInDayLight;
	}

	public String getPilotageTugBoatInNight() {
		return pilotageTugBoatInNight;
	}

	public void setPilotageTugBoatInNight(String pilotageTugBoatInNight) {
		this.pilotageTugBoatInNight = pilotageTugBoatInNight;
	}

	public String getPilotageOutDayLight() {
		return pilotageOutDayLight;
	}

	public void setPilotageOutDayLight(String pilotageOutDayLight) {
		this.pilotageOutDayLight = pilotageOutDayLight;
	}

	public String getPilotageOutNight() {
		return pilotageOutNight;
	}

	public void setPilotageOutNight(String pilotageOutNight) {
		this.pilotageOutNight = pilotageOutNight;
	}

	public String getPilotageTugBoatOutDayLight() {
		return pilotageTugBoatOutDayLight;
	}

	public void setPilotageTugBoatOutDayLight(String pilotageTugBoatOutDayLight) {
		this.pilotageTugBoatOutDayLight = pilotageTugBoatOutDayLight;
	}

	public String getPilotageTugBoatOutNight() {
		return pilotageTugBoatOutNight;
	}

	public void setPilotageTugBoatOutNight(String pilotageTugBoatOutNight) {
		this.pilotageTugBoatOutNight = pilotageTugBoatOutNight;
	}

	public String getHarbousDuesMaaga() {
		return harbousDuesMaaga;
	}

	public void setHarbousDuesMaaga(String harbousDuesMaaga) {
		this.harbousDuesMaaga = harbousDuesMaaga;
	}

	public String getEntryDuesMaaga() {
		return entryDuesMaaga;
	}

	public void setEntryDuesMaaga(String entryDuesMaaga) {
		this.entryDuesMaaga = entryDuesMaaga;
	}

	public String getAnchorageChargesMaaga() {
		return anchorageChargesMaaga;
	}

	public void setAnchorageChargesMaaga(String anchorageChargesMaaga) {
		this.anchorageChargesMaaga = anchorageChargesMaaga;
	}

	public String getCustomsFeesMaaga() {
		return customsFeesMaaga;
	}

	public void setCustomsFeesMaaga(String customsFeesMaaga) {
		this.customsFeesMaaga = customsFeesMaaga;
	}

	public String getCustomsClearenceFees() {
		return customsClearenceFees;
	}

	public void setCustomsClearenceFees(String customsClearenceFees) {
		this.customsClearenceFees = customsClearenceFees;
	}

	public String getCustomsChancelleryDues() {
		return customsChancelleryDues;
	}

	public void setCustomsChancelleryDues(String customsChancelleryDues) {
		this.customsChancelleryDues = customsChancelleryDues;
	}

	public String getMarineFeesMaaga() {
		return marineFeesMaaga;
	}

	public void setMarineFeesMaaga(String marineFeesMaaga) {
		this.marineFeesMaaga = marineFeesMaaga;
	}

	public String getPoliceFeesMaaga() {
		return policeFeesMaaga;
	}

	public void setPoliceFeesMaaga(String policeFeesMaaga) {
		this.policeFeesMaaga = policeFeesMaaga;
	}

	public String getPortnetFeesMaaga() {
		return portnetFeesMaaga;
	}

	public void setPortnetFeesMaaga(String portnetFeesMaaga) {
		this.portnetFeesMaaga = portnetFeesMaaga;
	}

	public String getAdministrativeFormalitiesMaaga() {
		return administrativeFormalitiesMaaga;
	}

	public void setAdministrativeFormalitiesMaaga(String administrativeFormalitiesMaaga) {
		this.administrativeFormalitiesMaaga = administrativeFormalitiesMaaga;
	}

	public String getWatchmanFeesMaaga() {
		return watchmanFeesMaaga;
	}

	public void setWatchmanFeesMaaga(String watchmanFeesMaaga) {
		this.watchmanFeesMaaga = watchmanFeesMaaga;
	}

	public String getShipSweepFeesMaaga() {
		return shipSweepFeesMaaga;
	}

	public void setShipSweepFeesMaaga(String shipSweepFeesMaaga) {
		this.shipSweepFeesMaaga = shipSweepFeesMaaga;
	}

	public String getUnMooringDayMaaga() {
		return unMooringDayMaaga;
	}

	public void setUnMooringDayMaaga(String unMooringDayMaaga) {
		this.unMooringDayMaaga = unMooringDayMaaga;
	}

	public String getGarbageMaaga() {
		return garbageMaaga;
	}

	public void setGarbageMaaga(String garbageMaaga) {
		this.garbageMaaga = garbageMaaga;
	}

	public String getMobilisationMaaga() {
		return mobilisationMaaga;
	}

	public void setMobilisationMaaga(String mobilisationMaaga) {
		this.mobilisationMaaga = mobilisationMaaga;
	}
	
	private String departureSpeedBoatHrs;
	private String arrivalSpeedBoatHrs;

	public String getDepartureSpeedBoatHrs() {
		return departureSpeedBoatHrs;
	}

	public void setDepartureSpeedBoatHrs(String departureSpeedBoatHrs) {
		this.departureSpeedBoatHrs = departureSpeedBoatHrs;
	}

	public String getArrivalSpeedBoatHrs() {
		return arrivalSpeedBoatHrs;
	}

	public void setArrivalSpeedBoatHrs(String arrivalSpeedBoatHrs) {
		this.arrivalSpeedBoatHrs = arrivalSpeedBoatHrs;
	}
	
	private String arrivalRentOfSpeedBoatsDay;
	private String arrivalRentOfSpeedBoatsNight;
	private String departureRentOfSpeedBoatsDay;
	private String departureRentOfSpeedBoatsNight;

	public String getArrivalRentOfSpeedBoatsDay() {
		return arrivalRentOfSpeedBoatsDay;
	}

	public void setArrivalRentOfSpeedBoatsDay(String arrivalRentOfSpeedBoatsDay) {
		this.arrivalRentOfSpeedBoatsDay = arrivalRentOfSpeedBoatsDay;
	}

	public String getArrivalRentOfSpeedBoatsNight() {
		return arrivalRentOfSpeedBoatsNight;
	}

	public void setArrivalRentOfSpeedBoatsNight(String arrivalRentOfSpeedBoatsNight) {
		this.arrivalRentOfSpeedBoatsNight = arrivalRentOfSpeedBoatsNight;
	}

	public String getDepartureRentOfSpeedBoatsDay() {
		return departureRentOfSpeedBoatsDay;
	}

	public void setDepartureRentOfSpeedBoatsDay(String departureRentOfSpeedBoatsDay) {
		this.departureRentOfSpeedBoatsDay = departureRentOfSpeedBoatsDay;
	}

	public String getDepartureRentOfSpeedBoatsNight() {
		return departureRentOfSpeedBoatsNight;
	}

	public void setDepartureRentOfSpeedBoatsNight(String departureRentOfSpeedBoatsNight) {
		this.departureRentOfSpeedBoatsNight = departureRentOfSpeedBoatsNight;
	}
	
	private String shorePowerUsage;

	public String getShorePowerUsage() {
		return shorePowerUsage;
	}

	public void setShorePowerUsage(String shorePowerUsage) {
		this.shorePowerUsage = shorePowerUsage;
	}
	
	private String lashingUnlashingContainerCountOnHoliday;
	private String reHatchCover;

	public String getLashingUnlashingContainerCountOnHoliday() {
		return lashingUnlashingContainerCountOnHoliday;
	}

	public void setLashingUnlashingContainerCountOnHoliday(String lashingUnlashingContainerCountOnHoliday) {
		this.lashingUnlashingContainerCountOnHoliday = lashingUnlashingContainerCountOnHoliday;
	}

	public String getReHatchCover() {
		return reHatchCover;
	}

	public void setReHatchCover(String reHatchCover) {
		this.reHatchCover = reHatchCover;
	}
	
	private String additionalTugUsed = "NO";

	public String getAdditionalTugUsed() {
		return additionalTugUsed;
	}

	public void setAdditionalTugUsed(String additionalTugUsed) {
		this.additionalTugUsed = additionalTugUsed;
	}
	
	private String motorBoatUsedDays;

	public String getMotorBoatUsedDays() {
		return motorBoatUsedDays;
	}

	public void setMotorBoatUsedDays(String motorBoatUsedDays) {
		this.motorBoatUsedDays = motorBoatUsedDays;
	}
	
	private String anchoredAway;

	public String getAnchoredAway() {
		return anchoredAway;
	}

	public void setAnchoredAway(String anchoredAway) {
		this.anchoredAway = anchoredAway;
	}
	
	private String totalCraneHours;

	public String getTotalCraneHours() {
		return totalCraneHours;
	}

	public void setTotalCraneHours(String totalCraneHours) {
		this.totalCraneHours = totalCraneHours;
	}
	
	private double empty20;
	private double empty40;
	private double empty45;

	public double getEmpty20() {
		return empty20;
	}

	public void setEmpty20(double empty20) {
		this.empty20 = empty20;
	}

	public double getEmpty40() {
		return empty40;
	}

	public void setEmpty40(double empty40) {
		this.empty40 = empty40;
	}

	public double getEmpty45() {
		return empty45;
	}

	public void setEmpty45(double empty45) {
		this.empty45 = empty45;
	}
	
	private String lashingUnlashingContainerCountAfterMidNight;
	private String hatchCoverMovesDuringTheHoliday;
	private String hatchCoverMovesAfterMidNight;

	public String getLashingUnlashingContainerCountAfterMidNight() {
		return lashingUnlashingContainerCountAfterMidNight;
	}

	public void setLashingUnlashingContainerCountAfterMidNight(String lashingUnlashingContainerCountAfterMidNight) {
		this.lashingUnlashingContainerCountAfterMidNight = lashingUnlashingContainerCountAfterMidNight;
	}

	public String getHatchCoverMovesDuringTheHoliday() {
		return hatchCoverMovesDuringTheHoliday;
	}

	public void setHatchCoverMovesDuringTheHoliday(String hatchCoverMovesDuringTheHoliday) {
		this.hatchCoverMovesDuringTheHoliday = hatchCoverMovesDuringTheHoliday;
	}

	public String getHatchCoverMovesAfterMidNight() {
		return hatchCoverMovesAfterMidNight;
	}

	public void setHatchCoverMovesAfterMidNight(String hatchCoverMovesAfterMidNight) {
		this.hatchCoverMovesAfterMidNight = hatchCoverMovesAfterMidNight;
	}
	
	private String arrivalRobContainerWeight;

	public String getArrivalRobContainerWeight() {
		return arrivalRobContainerWeight;
	}

	public void setArrivalRobContainerWeight(String arrivalRobContainerWeight) {
		this.arrivalRobContainerWeight = arrivalRobContainerWeight;
	}
	
	private double tugOneTimeArrival;

	public double getTugOneTimeArrival() {
		return tugOneTimeArrival;
	}

	public void setTugOneTimeArrival(double tugOneTimeArrival) {
		this.tugOneTimeArrival = tugOneTimeArrival;
	}
	
	private int totalMovesCount;

	public int getTotalMovesCount() {
		return totalMovesCount;
	}

	public void setTotalMovesCount(int totalMovesCount) {
		this.totalMovesCount = totalMovesCount;
	}
	
	private String noOfGangsUsed;

	public String getNoOfGangsUsed() {
		return noOfGangsUsed;
	}

	public void setNoOfGangsUsed(String noOfGangsUsed) {
		this.noOfGangsUsed = noOfGangsUsed;
	}
	
	private String mooringUnmooringImo;

	public String getMooringUnmooringImo() {
		return mooringUnmooringImo;
	}

	public void setMooringUnmooringImo(String mooringUnmooringImo) {
		this.mooringUnmooringImo = mooringUnmooringImo;
	}
	
	private String tugBoatInImo;
	private String tugBoatOutImo;

	public String getTugBoatInImo() {
		return tugBoatInImo;
	}

	public void setTugBoatInImo(String tugBoatInImo) {
		this.tugBoatInImo = tugBoatInImo;
	}

	public String getTugBoatOutImo() {
		return tugBoatOutImo;
	}

	public void setTugBoatOutImo(String tugBoatOutImo) {
		this.tugBoatOutImo = tugBoatOutImo;
	}
	
	private int usedCranes;

	public int getUsedCranes() {
		return usedCranes;
	}

	public void setUsedCranes(int usedCranes) {
		this.usedCranes = usedCranes;
	}
	
	private double containerNumber = 0.0;

	public double getContainerNumber() {
		return containerNumber;
	}

	public void setContainerNumber(double containerNumber) {
		this.containerNumber = containerNumber;
	}
	
	private double imco;

	public double getImco() {
		return imco;
	}

	public void setImco(double imco) {
		this.imco = imco;
	}
	
	private double totalMoves = 0.0;

	public double getTotalMoves() {
		return totalMoves;
	}

	public void setTotalMoves(double totalMoves) {
		this.totalMoves = totalMoves;
	}
	
	private String numberOfMarineEventAlert;

	public String getNumberOfMarineEventAlert() {
		return numberOfMarineEventAlert;
	}

	public void setNumberOfMarineEventAlert(String numberOfMarineEventAlert) {
		this.numberOfMarineEventAlert = numberOfMarineEventAlert;
	}
	
	private double vesselNautical;

	public double getVesselNautical() {
		return vesselNautical;
	}

	public void setVesselNautical(double vesselNautical) {
		this.vesselNautical = vesselNautical;
	}
	
	private String shipGarbageVolume;

	public String getShipGarbageVolume() {
		return shipGarbageVolume;
	}

	public void setShipGarbageVolume(String shipGarbageVolume) {
		this.shipGarbageVolume = shipGarbageVolume;
	}
	
	private String numberOfRopesUsedIn;

	public String getNumberOfRopesUsedIn() {
		return numberOfRopesUsedIn;
	}

	public void setNumberOfRopesUsedIn(String numberOfRopesUsedIn) {
		this.numberOfRopesUsedIn = numberOfRopesUsedIn;
	}
	
	private String numberOfRopesUsedOut;

	public String getNumberOfRopesUsedOut() {
		return numberOfRopesUsedOut;
	}

	public void setNumberOfRopesUsedOut(String numberOfRopesUsedOut) {
		this.numberOfRopesUsedOut = numberOfRopesUsedOut;
	}

	private String additionalTugUsedIn = "NO";
	
	public String getAdditionalTugUsedIn() {
		return additionalTugUsedIn;
	}

	public void setAdditionalTugUsedIn(String additionalTugUsedIn) {
		this.additionalTugUsedIn = additionalTugUsedIn;
	}
	
	private String neapingPriority = "NO";
	private String nsdIdleBerthDate;
	private String nsdIdleUnberthDate;
	private String contactedPilotForSailDate;

	public String getNeapingPriority() {
		return neapingPriority;
	}

	public void setNeapingPriority(String neapingPriority) {
		this.neapingPriority = neapingPriority;
	}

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

	public String getContactedPilotForSailDate() {
		return contactedPilotForSailDate;
	}

	public void setContactedPilotForSailDate(String contactedPilotForSailDate) {
		this.contactedPilotForSailDate = contactedPilotForSailDate;
	}

	public String getPortDues() {
		return portDues;
	}

	public void setPortDues(String portDues) {
		this.portDues = portDues;
	}

	public String getCanalTolls() {
		return canalTolls;
	}

	public void setCanalTolls(String canalTolls) {
		this.canalTolls = canalTolls;
	}
	
	private String totalOilConsumption;
	
	public String getTotalOilConsumption() {
		return totalOilConsumption;
	}

	public void setTotalOilConsumption(String totalOilConsumption) {
		this.totalOilConsumption = totalOilConsumption;
	}
	
	private double scnt;
	private double sdrRate;
	private String southBondVessel;
	private String northBondVessel;
	private int tiresOnDeck;

	public double getScnt() {
		return scnt;
	}

	public void setScnt(double scnt) {
		this.scnt = scnt;
	}

	public double getSdrRate() {
		return sdrRate;
	}

	public void setSdrRate(double sdrRate) {
		this.sdrRate = sdrRate;
	}

	public String getSouthBondVessel() {
		return southBondVessel;
	}

	public void setSouthBondVessel(String southBondVessel) {
		this.southBondVessel = southBondVessel;
	}

	public String getNorthBondVessel() {
		return northBondVessel;
	}

	public void setNorthBondVessel(String northBondVessel) {
		this.northBondVessel = northBondVessel;
	}

	public int getTiresOnDeck() {
		return tiresOnDeck;
	}

	public void setTiresOnDeck(int tiresOnDeck) {
		this.tiresOnDeck = tiresOnDeck;
	}
	
	private String berthToBerthShifting;

	public String getBerthToBerthShifting() {
		return berthToBerthShifting;
	}

	public void setBerthToBerthShifting(String berthToBerthShifting) {
		this.berthToBerthShifting = berthToBerthShifting;
	}
	
	private String pilotageInGulfImoContainer;
	private String pilotageOutGulfImoContainer;
	
	public String getPilotageInGulfImoContainer() {
		return pilotageInGulfImoContainer;
	}

	public void setPilotageInGulfImoContainer(String pilotageInGulfImoContainer) {
		this.pilotageInGulfImoContainer = pilotageInGulfImoContainer;
	}

	public String getPilotageOutGulfImoContainer() {
		return pilotageOutGulfImoContainer;
	}

	public void setPilotageOutGulfImoContainer(String pilotageOutGulfImoContainer) {
		this.pilotageOutGulfImoContainer = pilotageOutGulfImoContainer;
	}
	
	private double berthUnberthHours;
	
	public double getBerthUnberthHours() {
		return berthUnberthHours;
	}
	
	public void setBerthUnberthHours(double berthUnberthHours) {
		this.berthUnberthHours = berthUnberthHours;
	}
	
	private double hatchCoverCbmM3;

	public double getHatchCoverCbmM3() {
		return hatchCoverCbmM3;
	}

	public void setHatchCoverCbmM3(double hatchCoverCbmM3) {
		this.hatchCoverCbmM3 = hatchCoverCbmM3;
	}
	
	private double totalHatchCoverMoves;
	
	public double getTotalHatchCoverMoves() {
		return this.totalHatchCoverMoves;	
	}
	
	public void setTotalHatchCoverMoves(double totalHatchCoverMoves) {
		this.totalHatchCoverMoves = totalHatchCoverMoves;
	}
	
	private double fuelPriceForMgo;
	private double lashingUnlashingCtnr;

	public double getFuelPriceForMgo() {
		return fuelPriceForMgo;
	}

	public void setFuelPriceForMgo(double fuelPriceForMgo) {
		this.fuelPriceForMgo = fuelPriceForMgo;
	}

	public double getLashingUnlashingCtnr() {
		return lashingUnlashingCtnr;
	}

	public void setLashingUnlashingCtnr(double lashingUnlashingCtnr) {
		this.lashingUnlashingCtnr = lashingUnlashingCtnr;
	}
	
	private double tugBerthHrs;

	public double getTugBerthHrs() {
		return tugBerthHrs;
	}

	public void setTugBerthHrs(double tugBerthHrs) {
		this.tugBerthHrs = tugBerthHrs;
	}

	public String getTugBoatOut() {
		return tugBoatOut;
	}

	public void setTugBoatOut(String tugBoatOut) {
		this.tugBoatOut = tugBoatOut;
	}

	public String getUnMooring() {
		return unMooring;
	}

	public void setUnMooring(String unMooring) {
		this.unMooring = unMooring;
	}
	
	private List<String> hatchCoverOvertimeShift;
	private int noOfOvertimeHatchesShift1;
	private int noOfOvertimeHatchesShift2;
	private int noOfOvertimeHatchesShift3;
	private int noOfOvertimeHatchesShift4;

	public List<String> getHatchCoverOvertimeShift() {
		return hatchCoverOvertimeShift;
	}

	public void setHatchCoverOvertimeShift(List<String> hatchCoverOvertimeShift) {
		this.hatchCoverOvertimeShift = hatchCoverOvertimeShift;
	}

	public int getNoOfOvertimeHatchesShift1() {
		return noOfOvertimeHatchesShift1;
	}

	public void setNoOfOvertimeHatchesShift1(int noOfOvertimeHatchesShift1) {
		this.noOfOvertimeHatchesShift1 = noOfOvertimeHatchesShift1;
	}

	public int getNoOfOvertimeHatchesShift2() {
		return noOfOvertimeHatchesShift2;
	}

	public void setNoOfOvertimeHatchesShift2(int noOfOvertimeHatchesShift2) {
		this.noOfOvertimeHatchesShift2 = noOfOvertimeHatchesShift2;
	}

	public int getNoOfOvertimeHatchesShift3() {
		return noOfOvertimeHatchesShift3;
	}

	public void setNoOfOvertimeHatchesShift3(int noOfOvertimeHatchesShift3) {
		this.noOfOvertimeHatchesShift3 = noOfOvertimeHatchesShift3;
	}

	public int getNoOfOvertimeHatchesShift4() {
		return noOfOvertimeHatchesShift4;
	}

	public void setNoOfOvertimeHatchesShift4(int noOfOvertimeHatchesShift4) {
		this.noOfOvertimeHatchesShift4 = noOfOvertimeHatchesShift4;
	}
	
}
