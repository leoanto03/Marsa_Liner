package com.feedertech.Schedulers;

import java.util.List;

public class PortTariffDetailsBean {

	private String tariffCode;
	private String vesselCode;
	private String vesselName;
	private String voyageCode;
	private String portCode;
	private String portseq;

	private double NA = 0.0;
	private double GRT = 0.0;
	private double NRT = 0.0;
	private double ASSIST = 0.0;
	private double NOCALL = 0.0;
	private double TUGHRS = 0.0;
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

	private double HATCHCOVER = 0.0;
	private double GEARBOX = 0.0;
	private double UNITS = 1.0;

	private double NOHRS = 0.0;
	private double NOMOVES = 0.0;
	private double NODAY = 0;

	private String arrivalDate;
	private String berthedDate;
	private String departureDate;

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

	private String id;
	private String text;
	private double serviceTax;
	private String sector;
	private String regtonnage;
	private double TUGINHRS;
	private double TUGOUTHRS;

	private String totalDaysFromArrival;

	private double totalAmount;

	private double totalAmountUSD;

	public String getTariffCode() {
		return tariffCode;
	}

	public void setTariffCode(String tariffCode) {
		this.tariffCode = tariffCode;
	}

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

	public String getVoyageCode() {
		return voyageCode;
	}

	public void setVoyageCode(String voyageCode) {
		this.voyageCode = voyageCode;
	}

	public String getPortCode() {
		return portCode;
	}

	public void setPortCode(String portCode) {
		this.portCode = portCode;
	}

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

	public double getGRT() {
		return GRT;
	}

	public void setGRT(double gRT) {
		GRT = gRT;
	}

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

	public double getDISTONS() {
		return DISTONS;
	}

	public void setDISTONS(double dISTONS) {
		DISTONS = dISTONS;
	}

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

	public double getNOHRS() {
		return NOHRS;
	}

	public void setNOHRS(double nOHRS) {
		NOHRS = nOHRS;
	}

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

	public String getArrivalDate() {
		return arrivalDate;
	}

	public void setArrivalDate(String arrivalDate) {
		this.arrivalDate = arrivalDate;
	}

	public String getBerthedDate() {
		return berthedDate;
	}

	public void setBerthedDate(String berthedDate) {
		this.berthedDate = berthedDate;
	}

	public String getDepartureDate() {
		return departureDate;
	}

	public void setDepartureDate(String departureDate) {
		this.departureDate = departureDate;
	}

	public String getTugBerthNo() {
		return tugBerthNo;
	}

	public void setTugBerthNo(String tugBerthNo) {
		this.tugBerthNo = tugBerthNo;
	}

	public String getTugUnberthNo() {
		return tugUnberthNo;
	}

	public void setTugUnberthNo(String tugUnberthNo) {
		this.tugUnberthNo = tugUnberthNo;
	}

	public String getTugHrsBerth() {
		return tugHrsBerth;
	}

	public void setTugHrsBerth(String tugHrsBerth) {
		this.tugHrsBerth = tugHrsBerth;
	}

	public String getTugHrsUnberth() {
		return tugHrsUnberth;
	}

	public void setTugHrsUnberth(String tugHrsUnberth) {
		this.tugHrsUnberth = tugHrsUnberth;
	}

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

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

	public double getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}

	public double getTotalAmountUSD() {
		return totalAmountUSD;
	}

	public void setTotalAmountUSD(double totalAmountUSD) {
		this.totalAmountUSD = totalAmountUSD;
	}
private String berthNo;
	public String getBerthNo() {
		return berthNo;
	}

	public void setBerthNo(String berthNo) {
		this.berthNo = berthNo;
	}
}