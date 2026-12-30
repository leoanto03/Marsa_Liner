package com.feedertech.commercial.bunkerPlatt;

public class BunkerPlatts {

	private String dayWeekId;
	private String dayWeekIdBunkerWise;
	private String year;
	
	
	public String getYear() {
		return year;
	}

	public void setYear(String year) {
		this.year = year;
	}

	public String getDayWeekIdBunkerWise() {
		return dayWeekIdBunkerWise;
	}

	public void setDayWeekIdBunkerWise(String dayWeekIdBunkerWise) {
		this.dayWeekIdBunkerWise = dayWeekIdBunkerWise;
	}

	public String getDayWeekId() {
		return dayWeekId;
	}

	public void setDayWeekId(String dayWeekId) {
		this.dayWeekId = dayWeekId;
	}

	private String fromDateFilter;
	private String toDateFilter;
	
	private String date;
	private String port;
	private boolean portStatus;
	private String portYear;
	private String highsulphur;
	private String diffStatus;
	private String yearPort;
	private String bunkerTypePort;

	private Double lowsulpharQtyPsa;
	private Double lowsulpharQtyAefuj;
	private Double lowsulpharQtyInnsa;
	private Double lowsulpharQtyLkcmb;
	private Double lowsulpharQtyEsalg;
	private Double lowsulpharQtyGigib;
	
	private String fromdate;
	private String daily;
	private String date1;
	private Double avgAefuj;
	private Double avgPsa;
	private String weekno;

	private String lowsulphurdiffStatus;
	private String highsulphurdiffStatus;
	private String mgsulphurdiffStatus;
	private String mgohighsulphurdiffStatus;
	private String sulphurmgodiffStatus;
	private String mopssulphurdiffStatus;
	private String goppmsulphurdiffStatus;
	private String mopssulphur;
	private String sulphurmgo;
	private String goppmsulphur;
	private String biofuel;
	private String biofuelUcome;
	private String biofuelFame;

	private String lowsulphur;
	private String mgsulphur;

	private String lowsulphurDiff;
	private String mgsulphurDiff;
	private String mgohighsulphurDiff;
	private String highsulphurDiff;
	private String mopssulphurDiff;
	private String mopssulphurPrevValue;
	private String bioFuelDiff;
	private String bioFuelPrevValue;
	private String bioFuelUcomeDiff;
	private String bioFuelUcomePrevValue;
	private String bioFuelFameDiff;
	private String bioFuelFamePrevValue;
	private String sulphurmgoDiff;
	private String goppmsulphurDiff;
	private String bunkerCode;

	private String toDate;
	private String bunkerType;
	private String toDatevlsfo;
	private String fromdatevlsfo;
	private String number;
	

	
	private Double hsfoFUJ = 0.0;
	private Double mgoFUJ = 0.0;
	private Double lsmgoFUJ = 0.0;
	private Double mopsFUJ = 0.0;
	private Double vlsfoFUJ = 0.0;
	private Double biofuelFUJ = 0.0;
	private Double biofuelucomeFUJ = 0.0;
	private Double biofuelfameFUJ = 0.0;
	
	private Double hsfoSIN = 0.0;
	private Double mgoSIN = 0.0;
	private Double lsmgoSIN = 0.0;
	private Double mopsSIN = 0.0;
	private Double vlsfoSIN = 0.0;
	private Double biofuelSIN = 0.0;
	private Double biofuelucomeSIN = 0.0;
	private Double biofuelfameSIN = 0.0;
	
	private Double hsfoMUM = 0.0;
	private Double mgoMUM = 0.0;
	private Double lsmgoMUM = 0.0;
	private Double mopsMUM = 0.0;
	private Double vlsfoMUM = 0.0;
	private Double biofuelMUM = 0.0;
	private Double biofuelucomeMUM = 0.0;
	private Double biofuelfameMUM = 0.0;
	
	private Double hsfoCOL = 0.0;
	private Double mgoCOL = 0.0;
	private Double lsmgoCOL = 0.0;
	private Double mopsCOL = 0.0;
	private Double vlsfoCOL = 0.0;
	private Double biofuelCOL = 0.0;
	private Double biofuelucomeCOL = 0.0;
	private Double biofuelfameCOL = 0.0;
	
	private Double hsfoALG = 0.0;
	private Double mgoALG = 0.0;
	private Double lsmgoALG = 0.0;
	private Double mopsALG = 0.0;
	private Double vlsfoALG = 0.0;
	private Double biofuelALG = 0.0;
	private Double biofuelucomeALG = 0.0;
	private Double biofuelfameALG = 0.0;
	
	private Double hsfoGIB = 0.0;
	private Double mgoGIB = 0.0;
	private Double lsmgoGIB = 0.0;
	private Double mopsGIB = 0.0;
	private Double vlsfoGIB = 0.0;
	private Double biofuelGIB = 0.0;
	private Double biofuelucomeGIB = 0.0;
	private Double biofuelfameGIB = 0.0;
	
	private Double hsfoINC = 0.0;
	private Double mgoINC = 0.0;
	private Double lsmgoINC = 0.0;
	private Double mopsINC = 0.0;
	private Double vlsfoINC = 0.0;
	private Double biofuelINC = 0.0;
	private Double biofuelucomeINC = 0.0;
	private Double biofuelfameINC = 0.0;
	
	private Double hsfoFUJDiff = 0.0;
	private Double mgoFUJDiff = 0.0;
	private Double lsmgoFUJDiff = 0.0;
	private Double mopsFUJDiff = 0.0;
	private Double mopsFUJPrevValue = 0.0;
	private Double vlsfoFUJDiff = 0.0;
	private Double biofuelFUJDiff = 0.0;
	private Double biofuelucomeFUJDiff = 0.0;
	private Double biofuelfameFUJDiff = 0.0;
	
	private Double hsfoSINDiff = 0.0;
	private Double mgoSINDiff = 0.0;
	private Double lsmgoSINDiff = 0.0;
	private Double mopsSINDiff = 0.0;
	private Double mopsSINPrevValue = 0.0;
	private Double vlsfoSINDiff = 0.0;
	private Double biofuelSINDiff = 0.0;
	private Double biofuelucomeSINDiff = 0.0;
	private Double biofuelfameSINDiff = 0.0;
	
	private Double hsfoMUMDiff = 0.0;
	private Double mgoMUMDiff = 0.0;
	private Double lsmgoMUMDiff = 0.0;
	private Double mopsMUMDiff = 0.0;
	private Double mopsMUMPrevValue = 0.0;
	private Double vlsfoMUMDiff = 0.0;
	private Double biofuelMUMDiff = 0.0;
	private Double biofuelucomeMUMDiff = 0.0;
	private Double biofuelfameMUMDiff = 0.0;
	
	private Double hsfoCOLDiff = 0.0;
	private Double mgoCOLDiff = 0.0;
	private Double lsmgoCOLDiff = 0.0;
	private Double mopsCOLDiff = 0.0;
	private Double mopsCOLPrevValue = 0.0;
	private Double vlsfoCOLDiff = 0.0;
	private Double biofuelCOLDiff = 0.0;
	private Double biofuelucomeCOLDiff = 0.0;
	private Double biofuelfameCOLDiff = 0.0;
	
	private Double hsfoALGDiff = 0.0;
	private Double mgoALGDiff = 0.0;
	private Double lsmgoALGDiff = 0.0;
	private Double mopsALGDiff = 0.0;
	private Double mopsALGPrevValue = 0.0;
	private Double vlsfoALGDiff = 0.0;
	private Double biofuelALGDiff = 0.0;
	private Double biofuelucomeALGDiff = 0.0;
	private Double biofuelfameALGDiff = 0.0;
	
	private Double hsfoGIBDiff = 0.0;
	private Double mgoGIBDiff = 0.0;
	private Double lsmgoGIBDiff = 0.0;
	private Double mopsGIBDiff = 0.0;
	private Double mopsGIBPrevValue = 0.0;
	private Double vlsfoGIBDiff = 0.0;
	private Double biofuelGIBDiff = 0.0;
	private Double biofuelucomeGIBDiff = 0.0;
	private Double biofuelfameGIBDiff = 0.0;
	
	private Double hsfoINCDiff = 0.0;
	private Double mgoINCDiff = 0.0;
	private Double lsmgoINCDiff = 0.0;
	private Double mopsINCDiff = 0.0;
	private Double mopsINCPrevValue = 0.0;
	private Double vlsfoINCDiff = 0.0;
	private Double biofuelINCDiff = 0.0;
	private Double biofuelucomeINCDiff = 0.0;
	private Double biofuelfameINCDiff = 0.0;
	
	private Double hsfoKHOR = 0.0;
	private Double mgoKHOR = 0.0;
	private Double lsmgoKHOR = 0.0;
	private Double mopsKHOR = 0.0;
	private Double vlsfoKHOR = 0.0;
	private Double biofuelKHOR = 0.0;
	private Double biofuelucomeKHOR = 0.0;
	private Double biofuelfameKHOR = 0.0;
	
	private Double hsfoKHORDiff = 0.0;
	private Double mgoKHORDiff = 0.0;
	private Double lsmgoKHORDiff = 0.0;
	private Double mopsKHORDiff = 0.0;
	private Double mopsKHORPrevValue = 0.0;
	private Double vlsfoKHORDiff = 0.0;
	private Double biofuelKHORDiff = 0.0;
	private Double biofuelucomeKHORDiff = 0.0;
	private Double biofuelfameKHORDiff = 0.0;
	
	private Double hsfoKUWA = 0.0;
	private Double mgoKUWA = 0.0;
	private Double lsmgoKUWA = 0.0;
	private Double mopsKUWA = 0.0;
	private Double vlsfoKUWA = 0.0;
	private Double biofuelKUWA = 0.0;
	private Double biofuelucomeKUWA = 0.0;
	private Double biofuelfameKUWA = 0.0;
	
	private Double hsfoKUWADiff = 0.0;
	private Double mgoKUWADiff = 0.0;
	private Double lsmgoKUWADiff = 0.0;
	private Double mopsKUWADiff = 0.0;
	private Double mopsKUWAPrevValue = 0.0;
	private Double vlsfoKUWADiff = 0.0;
	private Double biofuelKUWADiff = 0.0;
	private Double biofuelucomeKUWADiff = 0.0;
	private Double biofuelfameKUWADiff = 0.0;
	
	private Double hsfoNIGE = 0.0;
	private Double mgoNIGE = 0.0;
	private Double lsmgoNIGE = 0.0;
	private Double mopsNIGE = 0.0;
	private Double vlsfoNIGE = 0.0;
	private Double biofuelNIGE = 0.0;
	private Double biofuelucomeNIGE = 0.0;
	private Double biofuelfameNIGE = 0.0;
	
	private Double hsfoNIGEDiff = 0.0;
	private Double mgoNIGEDiff = 0.0;
	private Double lsmgoNIGEDiff = 0.0;
	private Double mopsNIGEDiff = 0.0;
	private Double mopsNIGEPrevValue = 0.0;
	private Double vlsfoNIGEDiff = 0.0;
	private Double biofuelNIGEDiff = 0.0;
	private Double biofuelucomeNIGEDiff = 0.0;
	private Double biofuelfameNIGEDiff = 0.0;
	
	private Double hsfoSKOREA = 0.0;
	private Double mgoSKOREA = 0.0;
	private Double lsmgoSKOREA = 0.0;
	private Double mopsSKOREA = 0.0;
	private Double vlsfoSKOREA = 0.0;
	private Double biofuelSKOREA = 0.0;
	private Double biofuelucomeSKOREA = 0.0;
	private Double biofuelfameSKOREA = 0.0;
	
	private Double hsfoSKOREADiff = 0.0;
	private Double mgoSKOREADiff = 0.0;
	private Double lsmgoSKOREADiff = 0.0;
	private Double mopsSKOREADiff = 0.0;
	private Double mopsSKOREAPrevValue = 0.0;
	private Double vlsfoSKOREADiff = 0.0;
	private Double biofuelSKOREADiff = 0.0;
	private Double biofuelucomeSKOREADiff = 0.0;
	private Double biofuelfameSKOREADiff = 0.0;
	
	private Double hsfoSKOREAW = 0.0;
	private Double mgoSKOREAW = 0.0;
	private Double lsmgoSKOREAW = 0.0;
	private Double mopsSKOREAW = 0.0;
	private Double vlsfoSKOREAW = 0.0;
	private Double biofuelSKOREAW = 0.0;
	private Double biofuelucomeSKOREAW = 0.0;
	private Double biofuelfameSKOREAW = 0.0;
	
	private Double hsfoSKOREAWDiff = 0.0;
	private Double mgoSKOREAWDiff = 0.0;
	private Double lsmgoSKOREAWDiff = 0.0;
	private Double mopsSKOREAWDiff = 0.0;
	private Double mopsSKOREAWPrevValue = 0.0;
	private Double vlsfoSKOREAWDiff = 0.0;
	private Double biofuelSKOREAWDiff = 0.0;
	private Double biofuelucomeSKOREAWDiff = 0.0;
	private Double biofuelfameSKOREAWDiff = 0.0;
	
	private Double hsfoSHANKAI = 0.0;
	private Double mgoSHANKAI = 0.0;
	private Double lsmgoSHANKAI = 0.0;
	private Double mopsSHANKAI = 0.0;
	private Double vlsfoSHANKAI = 0.0;
	private Double biofuelSHANKAI = 0.0;
	private Double biofuelucomeSHANKAI = 0.0;
	private Double biofuelfameSHANKAI = 0.0;
	
	private Double hsfoSHANKAIDiff = 0.0;
	private Double mgoSHANKAIDiff = 0.0;
	private Double lsmgoSHANKAIDiff = 0.0;
	private Double mopsSHANKAIDiff = 0.0;
	private Double mopsSHANKAIPrevValue = 0.0;
	private Double vlsfoSHANKAIDiff = 0.0;
	private Double biofuelSHANKAIDiff = 0.0;
	private Double biofuelucomeSHANKAIDiff = 0.0;
	private Double biofuelfameSHANKAIDiff = 0.0;
	
	private Double hsfoHONKON = 0.0;
	private Double mgoHONKON = 0.0;
	private Double lsmgoHONKON = 0.0;
	private Double mopsHONKON = 0.0;
	private Double vlsfoHONKON = 0.0;
	private Double biofuelHONKON = 0.0;
	private Double biofuelucomeHONKON = 0.0;
	private Double biofuelfameHONKON = 0.0;
	
	private Double hsfoHONKONDiff = 0.0;
	private Double mgoHONKONDiff = 0.0;
	private Double lsmgoHONKONDiff = 0.0;
	private Double mopsHONKONDiff = 0.0;
	private Double mopsHONKONPrevValue = 0.0;
	private Double vlsfoHONKONDiff = 0.0;
	private Double biofuelHONKONDiff = 0.0;
	private Double biofuelucomeHONKONDiff = 0.0;
	private Double biofuelfameHONKONDiff = 0.0;
	
	private Double hsfoJAPAN = 0.0;
	private Double mgoJAPAN = 0.0;
	private Double lsmgoJAPAN = 0.0;
	private Double mopsJAPAN = 0.0;
	private Double vlsfoJAPAN = 0.0;
	private Double biofuelJAPAN = 0.0;
	private Double biofuelucomeJAPAN = 0.0;
	private Double biofuelfameJAPAN = 0.0;
	
	private Double hsfoJAPANDiff = 0.0;
	private Double mgoJAPANDiff = 0.0;
	private Double lsmgoJAPANDiff = 0.0;
	private Double mopsJAPANDiff = 0.0;
	private Double mopsJAPANPrevValue = 0.0;
	private Double vlsfoJAPANDiff = 0.0;
	private Double biofuelJAPANDiff = 0.0;
	private Double biofuelucomeJAPANDiff = 0.0;
	private Double biofuelfameJAPANDiff = 0.0;
	
	private Double hsfoWJAPAN = 0.0;
	private Double mgoWJAPAN = 0.0;
	private Double lsmgoWJAPAN = 0.0;
	private Double mopsWJAPAN = 0.0;
	private Double vlsfoWJAPAN = 0.0;
	private Double biofuelWJAPAN = 0.0;
	private Double biofuelucomeWJAPAN = 0.0;
	private Double biofuelfameWJAPAN = 0.0;
	
	private Double hsfoWJAPANDiff = 0.0;
	private Double mgoWJAPANDiff = 0.0;
	private Double lsmgoWJAPANDiff = 0.0;
	private Double mopsWJAPANDiff = 0.0;
	private Double mopsWJAPANPrevValue = 0.0;
	private Double vlsfoWJAPANDiff = 0.0;
	private Double biofuelWJAPANDiff = 0.0;
	private Double biofuelucomeWJAPANDiff = 0.0;
	private Double biofuelfameWJAPANDiff = 0.0;
	
	private Double hsfoBUSAN = 0.0;
	private Double mgoBUSAN = 0.0;
	private Double lsmgoBUSAN = 0.0;
	private Double mopsBUSAN = 0.0;
	private Double vlsfoBUSAN = 0.0;
	private Double biofuelBUSAN = 0.0;
	private Double biofuelucomeBUSAN = 0.0;
	private Double biofuelfameBUSAN = 0.0;
	
	private Double hsfoBUSANDiff = 0.0;
	private Double mgoBUSANDiff = 0.0;
	private Double lsmgoBUSANDiff = 0.0;
	private Double mopsBUSANDiff = 0.0;
	private Double mopsBUSANPrevValue = 0.0;
	private Double vlsfoBUSANDiff = 0.0;
	private Double biofuelBUSANDiff = 0.0;
	private Double biofuelucomeBUSANDiff = 0.0;
	private Double biofuelfameBUSANDiff = 0.0;
	
	private Double hsfoZHOUS = 0.0;
	private Double mgoZHOUS = 0.0;
	private Double lsmgoZHOUS = 0.0;
	private Double mopsZHOUS = 0.0;
	private Double vlsfoZHOUS = 0.0;
	private Double biofuelZHOUS = 0.0;
	private Double biofuelucomeZHOUS = 0.0;
	private Double biofuelfameZHOUS = 0.0;
	
	private Double hsfoZHOUSDiff = 0.0;
	private Double mgoZHOUSDiff = 0.0;
	private Double lsmgoZHOUSDiff = 0.0;
	private Double mopsZHOUSDiff = 0.0;
	private Double mopsZHOUSPrevValue = 0.0;
	private Double vlsfoZHOUSDiff = 0.0;
	private Double biofuelZHOUSDiff = 0.0;
	private Double biofuelucomeZHOUSDiff = 0.0;
	private Double biofuelfameZHOUSDiff = 0.0;
	
	private Double hsfoMELBON = 0.0;
	private Double mgoMELBON = 0.0;
	private Double lsmgoMELBON = 0.0;
	private Double mopsMELBON = 0.0;
	private Double vlsfoMELBON = 0.0;
	private Double biofuelMELBON = 0.0;
	private Double biofuelucomeMELBON = 0.0;
	private Double biofuelfameMELBON = 0.0;
	
	private Double hsfoMELBONDiff = 0.0;
	private Double mgoMELBONDiff = 0.0;
	private Double lsmgoMELBONDiff = 0.0;
	private Double mopsMELBONDiff = 0.0;
	private Double mopsMELBONPrevValue = 0.0;
	private Double vlsfoMELBONDiff = 0.0;
	private Double biofuelMELBONDiff = 0.0;
	private Double biofuelucomeMELBONDiff = 0.0;
	private Double biofuelfameMELBONDiff = 0.0;
	
	private Double hsfoSYDNY = 0.0;
	private Double mgoSYDNY = 0.0;
	private Double lsmgoSYDNY = 0.0;
	private Double mopsSYDNY = 0.0;
	private Double vlsfoSYDNY = 0.0;
	private Double biofuelSYDNY = 0.0;
	private Double biofuelucomeSYDNY = 0.0;
	private Double biofuelfameSYDNY = 0.0;
	
	private Double hsfoSYDNYDiff = 0.0;
	private Double mgoSYDNYDiff = 0.0;
	private Double lsmgoSYDNYDiff = 0.0;
	private Double mopsSYDNYDiff = 0.0;
	private Double mopsSYDNYPrevValue = 0.0;
	private Double vlsfoSYDNYDiff = 0.0;
	private Double biofuelSYDNYDiff = 0.0;
	private Double biofuelucomeSYDNYDiff = 0.0;
	private Double biofuelfameSYDNYDiff = 0.0;

	private String termDealT1;
	private String termDealT2;
	private String termDealJeddah;
	private String cochinDutyPaidValue;
	private String vizagDutyPaidValue;
	private String cochinDutyPaidPerc;
	

	private Double lsmgoPIRAE = 0.0;
	private Double vlsfoPIRAE = 0.0;
	private Double lsmgoPIRAEDiff = 0.0;
	private Double vlsfoPIRAEDiff = 0.0;

	private Double lsmgoLOME = 0.0;
	private Double vlsfoLOME = 0.0;
	private Double lsmgoLOMEDiff = 0.0;
	private Double vlsfoLOMEDiff = 0.0;
	
	

	public Double getLsmgoLOME() {
		return lsmgoLOME;
	}

	public void setLsmgoLOME(Double lsmgoLOME) {
		this.lsmgoLOME = lsmgoLOME;
	}

	public Double getVlsfoLOME() {
		return vlsfoLOME;
	}

	public void setVlsfoLOME(Double vlsfoLOME) {
		this.vlsfoLOME = vlsfoLOME;
	}

	public Double getLsmgoLOMEDiff() {
		return lsmgoLOMEDiff;
	}

	public void setLsmgoLOMEDiff(Double lsmgoLOMEDiff) {
		this.lsmgoLOMEDiff = lsmgoLOMEDiff;
	}

	public Double getVlsfoLOMEDiff() {
		return vlsfoLOMEDiff;
	}

	public void setVlsfoLOMEDiff(Double vlsfoLOMEDiff) {
		this.vlsfoLOMEDiff = vlsfoLOMEDiff;
	}

	public Double getLsmgoPIRAE() {
		return lsmgoPIRAE;
	}

	public void setLsmgoPIRAE(Double lsmgoPIRAE) {
		this.lsmgoPIRAE = lsmgoPIRAE;
	}

	public Double getVlsfoPIRAE() {
		return vlsfoPIRAE;
	}

	public void setVlsfoPIRAE(Double vlsfoPIRAE) {
		this.vlsfoPIRAE = vlsfoPIRAE;
	}

	public Double getLsmgoPIRAEDiff() {
		return lsmgoPIRAEDiff;
	}

	public void setLsmgoPIRAEDiff(Double lsmgoPIRAEDiff) {
		this.lsmgoPIRAEDiff = lsmgoPIRAEDiff;
	}

	public Double getVlsfoPIRAEDiff() {
		return vlsfoPIRAEDiff;
	}

	public void setVlsfoPIRAEDiff(Double vlsfoPIRAEDiff) {
		this.vlsfoPIRAEDiff = vlsfoPIRAEDiff;
	}

	public String getTermDealT1() {
		return termDealT1;
	}

	public void setTermDealT1(String termDealT1) {
		this.termDealT1 = termDealT1;
	}

	public String getTermDealT2() {
		return termDealT2;
	}

	public void setTermDealT2(String termDealT2) {
		this.termDealT2 = termDealT2;
	}

	public String getTermDealJeddah() {
		return termDealJeddah;
	}

	public void setTermDealJeddah(String termDealJeddah) {
		this.termDealJeddah = termDealJeddah;
	}

	public String getVizagDutyPaidValue() {
		return vizagDutyPaidValue;
	}

	public void setVizagDutyPaidValue(String vizagDutyPaidValue) {
		this.vizagDutyPaidValue = vizagDutyPaidValue;
	}

	public String getCochinDutyPaidValue() {
		return cochinDutyPaidValue;
	}

	public void setCochinDutyPaidValue(String cochinDutyPaidValue) {
		this.cochinDutyPaidValue = cochinDutyPaidValue;
	}

	public String getCochinDutyPaidPerc() {
		return cochinDutyPaidPerc;
	}

	public void setCochinDutyPaidPerc(String cochinDutyPaidPerc) {
		this.cochinDutyPaidPerc = cochinDutyPaidPerc;
	}

	public Double getMopsFUJPrevValue() {
		return mopsFUJPrevValue;
	}

	public void setMopsFUJPrevValue(Double mopsFUJPrevValue) {
		this.mopsFUJPrevValue = mopsFUJPrevValue;
	}

	public Double getMopsSINPrevValue() {
		return mopsSINPrevValue;
	}

	public void setMopsSINPrevValue(Double mopsSINPrevValue) {
		this.mopsSINPrevValue = mopsSINPrevValue;
	}

	public Double getMopsMUMPrevValue() {
		return mopsMUMPrevValue;
	}

	public void setMopsMUMPrevValue(Double mopsMUMPrevValue) {
		this.mopsMUMPrevValue = mopsMUMPrevValue;
	}

	public Double getMopsCOLPrevValue() {
		return mopsCOLPrevValue;
	}

	public void setMopsCOLPrevValue(Double mopsCOLPrevValue) {
		this.mopsCOLPrevValue = mopsCOLPrevValue;
	}

	public Double getMopsALGPrevValue() {
		return mopsALGPrevValue;
	}

	public void setMopsALGPrevValue(Double mopsALGPrevValue) {
		this.mopsALGPrevValue = mopsALGPrevValue;
	}

	public Double getMopsGIBPrevValue() {
		return mopsGIBPrevValue;
	}

	public void setMopsGIBPrevValue(Double mopsGIBPrevValue) {
		this.mopsGIBPrevValue = mopsGIBPrevValue;
	}

	public Double getMopsINCPrevValue() {
		return mopsINCPrevValue;
	}

	public void setMopsINCPrevValue(Double mopsINCPrevValue) {
		this.mopsINCPrevValue = mopsINCPrevValue;
	}

	public String getMopssulphurPrevValue() {
		return mopssulphurPrevValue;
	}

	public void setMopssulphurPrevValue(String mopssulphurPrevValue) {
		this.mopssulphurPrevValue = mopssulphurPrevValue;
	}

	public String getBiofuel() {
		return biofuel;
	}

	public void setBiofuel(String biofuel) {
		this.biofuel = biofuel;
	}

	public String getBiofuelUcome() {
		return biofuelUcome;
	}

	public void setBiofuelUcome(String biofuelUcome) {
		this.biofuelUcome = biofuelUcome;
	}

	public String getBiofuelFame() {
		return biofuelFame;
	}

	public void setBiofuelFame(String biofuelFame) {
		this.biofuelFame = biofuelFame;
	}

	public String getBioFuelDiff() {
		return bioFuelDiff;
	}

	public void setBioFuelDiff(String bioFuelDiff) {
		this.bioFuelDiff = bioFuelDiff;
	}

	public String getBioFuelPrevValue() {
		return bioFuelPrevValue;
	}

	public void setBioFuelPrevValue(String bioFuelPrevValue) {
		this.bioFuelPrevValue = bioFuelPrevValue;
	}

	public String getBioFuelUcomeDiff() {
		return bioFuelUcomeDiff;
	}

	public void setBioFuelUcomeDiff(String bioFuelUcomeDiff) {
		this.bioFuelUcomeDiff = bioFuelUcomeDiff;
	}

	public String getBioFuelUcomePrevValue() {
		return bioFuelUcomePrevValue;
	}

	public void setBioFuelUcomePrevValue(String bioFuelUcomePrevValue) {
		this.bioFuelUcomePrevValue = bioFuelUcomePrevValue;
	}

	public String getBioFuelFameDiff() {
		return bioFuelFameDiff;
	}

	public void setBioFuelFameDiff(String bioFuelFameDiff) {
		this.bioFuelFameDiff = bioFuelFameDiff;
	}

	public String getBioFuelFamePrevValue() {
		return bioFuelFamePrevValue;
	}

	public void setBioFuelFamePrevValue(String bioFuelFamePrevValue) {
		this.bioFuelFamePrevValue = bioFuelFamePrevValue;
	}

	public String getSulphurmgoDiff() {
		return sulphurmgoDiff;
	}

	public void setSulphurmgoDiff(String sulphurmgoDiff) {
		this.sulphurmgoDiff = sulphurmgoDiff;
	}

	public String getGoppmsulphurDiff() {
		return goppmsulphurDiff;
	}

	public void setGoppmsulphurDiff(String goppmsulphurDiff) {
		this.goppmsulphurDiff = goppmsulphurDiff;
	}

	public String getMopssulphurDiff() {
		return mopssulphurDiff;
	}

	public void setMopssulphurDiff(String mopssulphurDiff) {
		this.mopssulphurDiff = mopssulphurDiff;
	}

	public String getMgohighsulphurDiff() {
		return mgohighsulphurDiff;
	}

	public void setMgohighsulphurDiff(String mgohighsulphurDiff) {
		this.mgohighsulphurDiff = mgohighsulphurDiff;
	}

	public String getHighsulphurDiff() {
		return highsulphurDiff;
	}

	public void setHighsulphurDiff(String highsulphurDiff) {
		this.highsulphurDiff = highsulphurDiff;
	}

	public String getLowsulphurDiff() {
		return lowsulphurDiff;
	}

	public void setLowsulphurDiff(String lowsulphurDiff) {
		this.lowsulphurDiff = lowsulphurDiff;
	}

	public String getMgsulphurDiff() {
		return mgsulphurDiff;
	}

	public void setMgsulphurDiff(String mgsulphurDiff) {
		this.mgsulphurDiff = mgsulphurDiff;
	}

	public Double getHsfoFUJDiff() {
		return hsfoFUJDiff;
	}

	public void setHsfoFUJDiff(Double hsfoFUJDiff) {
		this.hsfoFUJDiff = hsfoFUJDiff;
	}

	public Double getMgoFUJDiff() {
		return mgoFUJDiff;
	}

	public void setMgoFUJDiff(Double mgoFUJDiff) {
		this.mgoFUJDiff = mgoFUJDiff;
	}

	public Double getLsmgoFUJDiff() {
		return lsmgoFUJDiff;
	}

	public void setLsmgoFUJDiff(Double lsmgoFUJDiff) {
		this.lsmgoFUJDiff = lsmgoFUJDiff;
	}

	public Double getMopsFUJDiff() {
		return mopsFUJDiff;
	}

	public void setMopsFUJDiff(Double mopsFUJDiff) {
		this.mopsFUJDiff = mopsFUJDiff;
	}

	public Double getVlsfoFUJDiff() {
		return vlsfoFUJDiff;
	}

	public void setVlsfoFUJDiff(Double vlsfoFUJDiff) {
		this.vlsfoFUJDiff = vlsfoFUJDiff;
	}

	public Double getBiofuelFUJDiff() {
		return biofuelFUJDiff;
	}

	public void setBiofuelFUJDiff(Double biofuelFUJDiff) {
		this.biofuelFUJDiff = biofuelFUJDiff;
	}

	public Double getBiofuelucomeFUJDiff() {
		return biofuelucomeFUJDiff;
	}

	public void setBiofuelucomeFUJDiff(Double biofuelucomeFUJDiff) {
		this.biofuelucomeFUJDiff = biofuelucomeFUJDiff;
	}

	public Double getBiofuelfameFUJDiff() {
		return biofuelfameFUJDiff;
	}

	public void setBiofuelfameFUJDiff(Double biofuelfameFUJDiff) {
		this.biofuelfameFUJDiff = biofuelfameFUJDiff;
	}

	public Double getHsfoSINDiff() {
		return hsfoSINDiff;
	}

	public void setHsfoSINDiff(Double hsfoSINDiff) {
		this.hsfoSINDiff = hsfoSINDiff;
	}

	public Double getMgoSINDiff() {
		return mgoSINDiff;
	}

	public void setMgoSINDiff(Double mgoSINDiff) {
		this.mgoSINDiff = mgoSINDiff;
	}

	public Double getLsmgoSINDiff() {
		return lsmgoSINDiff;
	}

	public void setLsmgoSINDiff(Double lsmgoSINDiff) {
		this.lsmgoSINDiff = lsmgoSINDiff;
	}

	public Double getMopsSINDiff() {
		return mopsSINDiff;
	}

	public void setMopsSINDiff(Double mopsSINDiff) {
		this.mopsSINDiff = mopsSINDiff;
	}

	public Double getVlsfoSINDiff() {
		return vlsfoSINDiff;
	}

	public void setVlsfoSINDiff(Double vlsfoSINDiff) {
		this.vlsfoSINDiff = vlsfoSINDiff;
	}

	public Double getHsfoMUMDiff() {
		return hsfoMUMDiff;
	}

	public void setHsfoMUMDiff(Double hsfoMUMDiff) {
		this.hsfoMUMDiff = hsfoMUMDiff;
	}

	public Double getMgoMUMDiff() {
		return mgoMUMDiff;
	}

	public void setMgoMUMDiff(Double mgoMUMDiff) {
		this.mgoMUMDiff = mgoMUMDiff;
	}

	public Double getLsmgoMUMDiff() {
		return lsmgoMUMDiff;
	}

	public void setLsmgoMUMDiff(Double lsmgoMUMDiff) {
		this.lsmgoMUMDiff = lsmgoMUMDiff;
	}

	public Double getMopsMUMDiff() {
		return mopsMUMDiff;
	}

	public void setMopsMUMDiff(Double mopsMUMDiff) {
		this.mopsMUMDiff = mopsMUMDiff;
	}

	public Double getVlsfoMUMDiff() {
		return vlsfoMUMDiff;
	}

	public void setVlsfoMUMDiff(Double vlsfoMUMDiff) {
		this.vlsfoMUMDiff = vlsfoMUMDiff;
	}

	public Double getHsfoCOLDiff() {
		return hsfoCOLDiff;
	}

	public void setHsfoCOLDiff(Double hsfoCOLDiff) {
		this.hsfoCOLDiff = hsfoCOLDiff;
	}

	public Double getMgoCOLDiff() {
		return mgoCOLDiff;
	}

	public void setMgoCOLDiff(Double mgoCOLDiff) {
		this.mgoCOLDiff = mgoCOLDiff;
	}

	public Double getLsmgoCOLDiff() {
		return lsmgoCOLDiff;
	}

	public void setLsmgoCOLDiff(Double lsmgoCOLDiff) {
		this.lsmgoCOLDiff = lsmgoCOLDiff;
	}

	public Double getMopsCOLDiff() {
		return mopsCOLDiff;
	}

	public void setMopsCOLDiff(Double mopsCOLDiff) {
		this.mopsCOLDiff = mopsCOLDiff;
	}

	public Double getVlsfoCOLDiff() {
		return vlsfoCOLDiff;
	}

	public void setVlsfoCOLDiff(Double vlsfoCOLDiff) {
		this.vlsfoCOLDiff = vlsfoCOLDiff;
	}

	public Double getHsfoALGDiff() {
		return hsfoALGDiff;
	}

	public void setHsfoALGDiff(Double hsfoALGDiff) {
		this.hsfoALGDiff = hsfoALGDiff;
	}

	public Double getMgoALGDiff() {
		return mgoALGDiff;
	}

	public void setMgoALGDiff(Double mgoALGDiff) {
		this.mgoALGDiff = mgoALGDiff;
	}

	public Double getLsmgoALGDiff() {
		return lsmgoALGDiff;
	}

	public void setLsmgoALGDiff(Double lsmgoALGDiff) {
		this.lsmgoALGDiff = lsmgoALGDiff;
	}

	public Double getMopsALGDiff() {
		return mopsALGDiff;
	}

	public void setMopsALGDiff(Double mopsALGDiff) {
		this.mopsALGDiff = mopsALGDiff;
	}

	public Double getVlsfoALGDiff() {
		return vlsfoALGDiff;
	}

	public void setVlsfoALGDiff(Double vlsfoALGDiff) {
		this.vlsfoALGDiff = vlsfoALGDiff;
	}

	public Double getHsfoGIBDiff() {
		return hsfoGIBDiff;
	}

	public void setHsfoGIBDiff(Double hsfoGIBDiff) {
		this.hsfoGIBDiff = hsfoGIBDiff;
	}

	public Double getMgoGIBDiff() {
		return mgoGIBDiff;
	}

	public void setMgoGIBDiff(Double mgoGIBDiff) {
		this.mgoGIBDiff = mgoGIBDiff;
	}

	public Double getLsmgoGIBDiff() {
		return lsmgoGIBDiff;
	}

	public void setLsmgoGIBDiff(Double lsmgoGIBDiff) {
		this.lsmgoGIBDiff = lsmgoGIBDiff;
	}

	public Double getMopsGIBDiff() {
		return mopsGIBDiff;
	}

	public void setMopsGIBDiff(Double mopsGIBDiff) {
		this.mopsGIBDiff = mopsGIBDiff;
	}

	public Double getVlsfoGIBDiff() {
		return vlsfoGIBDiff;
	}

	public void setVlsfoGIBDiff(Double vlsfoGIBDiff) {
		this.vlsfoGIBDiff = vlsfoGIBDiff;
	}

	public Double getBiofuelGIBDiff() {
		return biofuelGIBDiff;
	}

	public void setBiofuelGIBDiff(Double biofuelGIBDiff) {
		this.biofuelGIBDiff = biofuelGIBDiff;
	}

	public Double getBiofuelucomeGIBDiff() {
		return biofuelucomeGIBDiff;
	}

	public void setBiofuelucomeGIBDiff(Double biofuelucomeGIBDiff) {
		this.biofuelucomeGIBDiff = biofuelucomeGIBDiff;
	}

	public Double getBiofuelfameGIBDiff() {
		return biofuelfameGIBDiff;
	}

	public void setBiofuelfameGIBDiff(Double biofuelfameGIBDiff) {
		this.biofuelfameGIBDiff = biofuelfameGIBDiff;
	}

	public Double getHsfoINCDiff() {
		return hsfoINCDiff;
	}

	public void setHsfoINCDiff(Double hsfoINCDiff) {
		this.hsfoINCDiff = hsfoINCDiff;
	}

	public Double getMgoINCDiff() {
		return mgoINCDiff;
	}

	public void setMgoINCDiff(Double mgoINCDiff) {
		this.mgoINCDiff = mgoINCDiff;
	}

	public Double getLsmgoINCDiff() {
		return lsmgoINCDiff;
	}

	public void setLsmgoINCDiff(Double lsmgoINCDiff) {
		this.lsmgoINCDiff = lsmgoINCDiff;
	}

	public Double getMopsINCDiff() {
		return mopsINCDiff;
	}

	public void setMopsINCDiff(Double mopsINCDiff) {
		this.mopsINCDiff = mopsINCDiff;
	}

	public Double getVlsfoINCDiff() {
		return vlsfoINCDiff;
	}

	public void setVlsfoINCDiff(Double vlsfoINCDiff) {
		this.vlsfoINCDiff = vlsfoINCDiff;
	}

	public Double getBiofuelFUJ() {
		return biofuelFUJ;
	}

	public void setBiofuelFUJ(Double biofuelFUJ) {
		this.biofuelFUJ = biofuelFUJ;
	}

	public Double getBiofuelucomeFUJ() {
		return biofuelucomeFUJ;
	}

	public void setBiofuelucomeFUJ(Double biofuelucomeFUJ) {
		this.biofuelucomeFUJ = biofuelucomeFUJ;
	}

	public Double getBiofuelfameFUJ() {
		return biofuelfameFUJ;
	}

	public void setBiofuelfameFUJ(Double biofuelfameFUJ) {
		this.biofuelfameFUJ = biofuelfameFUJ;
	}

	public Double getBiofuelSIN() {
		return biofuelSIN;
	}

	public void setBiofuelSIN(Double biofuelSIN) {
		this.biofuelSIN = biofuelSIN;
	}

	public Double getBiofuelucomeSIN() {
		return biofuelucomeSIN;
	}

	public void setBiofuelucomeSIN(Double biofuelucomeSIN) {
		this.biofuelucomeSIN = biofuelucomeSIN;
	}

	public Double getBiofuelfameSIN() {
		return biofuelfameSIN;
	}

	public void setBiofuelfameSIN(Double biofuelfameSIN) {
		this.biofuelfameSIN = biofuelfameSIN;
	}

	public Double getBiofuelMUM() {
		return biofuelMUM;
	}

	public void setBiofuelMUM(Double biofuelMUM) {
		this.biofuelMUM = biofuelMUM;
	}

	public Double getBiofuelucomeMUM() {
		return biofuelucomeMUM;
	}

	public void setBiofuelucomeMUM(Double biofuelucomeMUM) {
		this.biofuelucomeMUM = biofuelucomeMUM;
	}

	public Double getBiofuelfameMUM() {
		return biofuelfameMUM;
	}

	public void setBiofuelfameMUM(Double biofuelfameMUM) {
		this.biofuelfameMUM = biofuelfameMUM;
	}

	public Double getBiofuelCOL() {
		return biofuelCOL;
	}

	public void setBiofuelCOL(Double biofuelCOL) {
		this.biofuelCOL = biofuelCOL;
	}

	public Double getBiofuelucomeCOL() {
		return biofuelucomeCOL;
	}

	public void setBiofuelucomeCOL(Double biofuelucomeCOL) {
		this.biofuelucomeCOL = biofuelucomeCOL;
	}

	public Double getBiofuelfameCOL() {
		return biofuelfameCOL;
	}

	public void setBiofuelfameCOL(Double biofuelfameCOL) {
		this.biofuelfameCOL = biofuelfameCOL;
	}

	public Double getBiofuelALG() {
		return biofuelALG;
	}

	public void setBiofuelALG(Double biofuelALG) {
		this.biofuelALG = biofuelALG;
	}

	public Double getBiofuelucomeALG() {
		return biofuelucomeALG;
	}

	public void setBiofuelucomeALG(Double biofuelucomeALG) {
		this.biofuelucomeALG = biofuelucomeALG;
	}

	public Double getBiofuelfameALG() {
		return biofuelfameALG;
	}

	public void setBiofuelfameALG(Double biofuelfameALG) {
		this.biofuelfameALG = biofuelfameALG;
	}

	public Double getBiofuelGIB() {
		return biofuelGIB;
	}

	public void setBiofuelGIB(Double biofuelGIB) {
		this.biofuelGIB = biofuelGIB;
	}

	public Double getBiofuelucomeGIB() {
		return biofuelucomeGIB;
	}

	public void setBiofuelucomeGIB(Double biofuelucomeGIB) {
		this.biofuelucomeGIB = biofuelucomeGIB;
	}

	public Double getBiofuelfameGIB() {
		return biofuelfameGIB;
	}

	public void setBiofuelfameGIB(Double biofuelfameGIB) {
		this.biofuelfameGIB = biofuelfameGIB;
	}

	public Double getBiofuelINC() {
		return biofuelINC;
	}

	public void setBiofuelINC(Double biofuelINC) {
		this.biofuelINC = biofuelINC;
	}

	public Double getBiofuelucomeINC() {
		return biofuelucomeINC;
	}

	public void setBiofuelucomeINC(Double biofuelucomeINC) {
		this.biofuelucomeINC = biofuelucomeINC;
	}

	public Double getBiofuelfameINC() {
		return biofuelfameINC;
	}

	public void setBiofuelfameINC(Double biofuelfameINC) {
		this.biofuelfameINC = biofuelfameINC;
	}

	public Double getBiofuelSINDiff() {
		return biofuelSINDiff;
	}

	public void setBiofuelSINDiff(Double biofuelSINDiff) {
		this.biofuelSINDiff = biofuelSINDiff;
	}

	public Double getBiofuelucomeSINDiff() {
		return biofuelucomeSINDiff;
	}

	public void setBiofuelucomeSINDiff(Double biofuelucomeSINDiff) {
		this.biofuelucomeSINDiff = biofuelucomeSINDiff;
	}

	public Double getBiofuelfameSINDiff() {
		return biofuelfameSINDiff;
	}

	public void setBiofuelfameSINDiff(Double biofuelfameSINDiff) {
		this.biofuelfameSINDiff = biofuelfameSINDiff;
	}

	public Double getBiofuelMUMDiff() {
		return biofuelMUMDiff;
	}

	public void setBiofuelMUMDiff(Double biofuelMUMDiff) {
		this.biofuelMUMDiff = biofuelMUMDiff;
	}

	public Double getBiofuelucomeMUMDiff() {
		return biofuelucomeMUMDiff;
	}

	public void setBiofuelucomeMUMDiff(Double biofuelucomeMUMDiff) {
		this.biofuelucomeMUMDiff = biofuelucomeMUMDiff;
	}

	public Double getBiofuelfameMUMDiff() {
		return biofuelfameMUMDiff;
	}

	public void setBiofuelfameMUMDiff(Double biofuelfameMUMDiff) {
		this.biofuelfameMUMDiff = biofuelfameMUMDiff;
	}

	public Double getBiofuelCOLDiff() {
		return biofuelCOLDiff;
	}

	public void setBiofuelCOLDiff(Double biofuelCOLDiff) {
		this.biofuelCOLDiff = biofuelCOLDiff;
	}

	public Double getBiofuelucomeCOLDiff() {
		return biofuelucomeCOLDiff;
	}

	public void setBiofuelucomeCOLDiff(Double biofuelucomeCOLDiff) {
		this.biofuelucomeCOLDiff = biofuelucomeCOLDiff;
	}

	public Double getBiofuelfameCOLDiff() {
		return biofuelfameCOLDiff;
	}

	public void setBiofuelfameCOLDiff(Double biofuelfameCOLDiff) {
		this.biofuelfameCOLDiff = biofuelfameCOLDiff;
	}

	public Double getBiofuelALGDiff() {
		return biofuelALGDiff;
	}

	public void setBiofuelALGDiff(Double biofuelALGDiff) {
		this.biofuelALGDiff = biofuelALGDiff;
	}

	public Double getBiofuelucomeALGDiff() {
		return biofuelucomeALGDiff;
	}

	public void setBiofuelucomeALGDiff(Double biofuelucomeALGDiff) {
		this.biofuelucomeALGDiff = biofuelucomeALGDiff;
	}

	public Double getBiofuelfameALGDiff() {
		return biofuelfameALGDiff;
	}

	public void setBiofuelfameALGDiff(Double biofuelfameALGDiff) {
		this.biofuelfameALGDiff = biofuelfameALGDiff;
	}

	public Double getBiofuelINCDiff() {
		return biofuelINCDiff;
	}

	public void setBiofuelINCDiff(Double biofuelINCDiff) {
		this.biofuelINCDiff = biofuelINCDiff;
	}

	public Double getBiofuelucomeINCDiff() {
		return biofuelucomeINCDiff;
	}

	public void setBiofuelucomeINCDiff(Double biofuelucomeINCDiff) {
		this.biofuelucomeINCDiff = biofuelucomeINCDiff;
	}

	public Double getBiofuelfameINCDiff() {
		return biofuelfameINCDiff;
	}

	public void setBiofuelfameINCDiff(Double biofuelfameINCDiff) {
		this.biofuelfameINCDiff = biofuelfameINCDiff;
	}

	public Double getHsfoKHOR() {
		return hsfoKHOR;
	}

	public void setHsfoKHOR(Double hsfoKHOR) {
		this.hsfoKHOR = hsfoKHOR;
	}

	public Double getMgoKHOR() {
		return mgoKHOR;
	}

	public void setMgoKHOR(Double mgoKHOR) {
		this.mgoKHOR = mgoKHOR;
	}

	public Double getLsmgoKHOR() {
		return lsmgoKHOR;
	}

	public void setLsmgoKHOR(Double lsmgoKHOR) {
		this.lsmgoKHOR = lsmgoKHOR;
	}

	public Double getMopsKHOR() {
		return mopsKHOR;
	}

	public void setMopsKHOR(Double mopsKHOR) {
		this.mopsKHOR = mopsKHOR;
	}

	public Double getVlsfoKHOR() {
		return vlsfoKHOR;
	}

	public void setVlsfoKHOR(Double vlsfoKHOR) {
		this.vlsfoKHOR = vlsfoKHOR;
	}

	public Double getBiofuelKHOR() {
		return biofuelKHOR;
	}

	public void setBiofuelKHOR(Double biofuelKHOR) {
		this.biofuelKHOR = biofuelKHOR;
	}

	public Double getBiofuelucomeKHOR() {
		return biofuelucomeKHOR;
	}

	public void setBiofuelucomeKHOR(Double biofuelucomeKHOR) {
		this.biofuelucomeKHOR = biofuelucomeKHOR;
	}

	public Double getBiofuelfameKHOR() {
		return biofuelfameKHOR;
	}

	public void setBiofuelfameKHOR(Double biofuelfameKHOR) {
		this.biofuelfameKHOR = biofuelfameKHOR;
	}

	public Double getHsfoKHORDiff() {
		return hsfoKHORDiff;
	}

	public void setHsfoKHORDiff(Double hsfoKHORDiff) {
		this.hsfoKHORDiff = hsfoKHORDiff;
	}

	public Double getMgoKHORDiff() {
		return mgoKHORDiff;
	}

	public void setMgoKHORDiff(Double mgoKHORDiff) {
		this.mgoKHORDiff = mgoKHORDiff;
	}

	public Double getLsmgoKHORDiff() {
		return lsmgoKHORDiff;
	}

	public void setLsmgoKHORDiff(Double lsmgoKHORDiff) {
		this.lsmgoKHORDiff = lsmgoKHORDiff;
	}

	public Double getMopsKHORDiff() {
		return mopsKHORDiff;
	}

	public void setMopsKHORDiff(Double mopsKHORDiff) {
		this.mopsKHORDiff = mopsKHORDiff;
	}

	public Double getMopsKHORPrevValue() {
		return mopsKHORPrevValue;
	}

	public void setMopsKHORPrevValue(Double mopsKHORPrevValue) {
		this.mopsKHORPrevValue = mopsKHORPrevValue;
	}

	public Double getVlsfoKHORDiff() {
		return vlsfoKHORDiff;
	}

	public void setVlsfoKHORDiff(Double vlsfoKHORDiff) {
		this.vlsfoKHORDiff = vlsfoKHORDiff;
	}

	public Double getBiofuelKHORDiff() {
		return biofuelKHORDiff;
	}

	public void setBiofuelKHORDiff(Double biofuelKHORDiff) {
		this.biofuelKHORDiff = biofuelKHORDiff;
	}

	public Double getBiofuelucomeKHORDiff() {
		return biofuelucomeKHORDiff;
	}

	public void setBiofuelucomeKHORDiff(Double biofuelucomeKHORDiff) {
		this.biofuelucomeKHORDiff = biofuelucomeKHORDiff;
	}

	public Double getBiofuelfameKHORDiff() {
		return biofuelfameKHORDiff;
	}

	public void setBiofuelfameKHORDiff(Double biofuelfameKHORDiff) {
		this.biofuelfameKHORDiff = biofuelfameKHORDiff;
	}

	public Double getHsfoKUWA() {
		return hsfoKUWA;
	}

	public void setHsfoKUWA(Double hsfoKUWA) {
		this.hsfoKUWA = hsfoKUWA;
	}

	public Double getMgoKUWA() {
		return mgoKUWA;
	}

	public void setMgoKUWA(Double mgoKUWA) {
		this.mgoKUWA = mgoKUWA;
	}

	public Double getLsmgoKUWA() {
		return lsmgoKUWA;
	}

	public void setLsmgoKUWA(Double lsmgoKUWA) {
		this.lsmgoKUWA = lsmgoKUWA;
	}

	public Double getMopsKUWA() {
		return mopsKUWA;
	}

	public void setMopsKUWA(Double mopsKUWA) {
		this.mopsKUWA = mopsKUWA;
	}

	public Double getVlsfoKUWA() {
		return vlsfoKUWA;
	}

	public void setVlsfoKUWA(Double vlsfoKUWA) {
		this.vlsfoKUWA = vlsfoKUWA;
	}

	public Double getBiofuelKUWA() {
		return biofuelKUWA;
	}

	public void setBiofuelKUWA(Double biofuelKUWA) {
		this.biofuelKUWA = biofuelKUWA;
	}

	public Double getBiofuelucomeKUWA() {
		return biofuelucomeKUWA;
	}

	public void setBiofuelucomeKUWA(Double biofuelucomeKUWA) {
		this.biofuelucomeKUWA = biofuelucomeKUWA;
	}

	public Double getBiofuelfameKUWA() {
		return biofuelfameKUWA;
	}

	public void setBiofuelfameKUWA(Double biofuelfameKUWA) {
		this.biofuelfameKUWA = biofuelfameKUWA;
	}

	public Double getHsfoKUWADiff() {
		return hsfoKUWADiff;
	}

	public void setHsfoKUWADiff(Double hsfoKUWADiff) {
		this.hsfoKUWADiff = hsfoKUWADiff;
	}

	public Double getMgoKUWADiff() {
		return mgoKUWADiff;
	}

	public void setMgoKUWADiff(Double mgoKUWADiff) {
		this.mgoKUWADiff = mgoKUWADiff;
	}

	public Double getLsmgoKUWADiff() {
		return lsmgoKUWADiff;
	}

	public void setLsmgoKUWADiff(Double lsmgoKUWADiff) {
		this.lsmgoKUWADiff = lsmgoKUWADiff;
	}

	public Double getMopsKUWADiff() {
		return mopsKUWADiff;
	}

	public void setMopsKUWADiff(Double mopsKUWADiff) {
		this.mopsKUWADiff = mopsKUWADiff;
	}

	public Double getMopsKUWAPrevValue() {
		return mopsKUWAPrevValue;
	}

	public void setMopsKUWAPrevValue(Double mopsKUWAPrevValue) {
		this.mopsKUWAPrevValue = mopsKUWAPrevValue;
	}

	public Double getVlsfoKUWADiff() {
		return vlsfoKUWADiff;
	}

	public void setVlsfoKUWADiff(Double vlsfoKUWADiff) {
		this.vlsfoKUWADiff = vlsfoKUWADiff;
	}

	public Double getBiofuelKUWADiff() {
		return biofuelKUWADiff;
	}

	public void setBiofuelKUWADiff(Double biofuelKUWADiff) {
		this.biofuelKUWADiff = biofuelKUWADiff;
	}

	public Double getBiofuelucomeKUWADiff() {
		return biofuelucomeKUWADiff;
	}

	public void setBiofuelucomeKUWADiff(Double biofuelucomeKUWADiff) {
		this.biofuelucomeKUWADiff = biofuelucomeKUWADiff;
	}

	public Double getBiofuelfameKUWADiff() {
		return biofuelfameKUWADiff;
	}

	public void setBiofuelfameKUWADiff(Double biofuelfameKUWADiff) {
		this.biofuelfameKUWADiff = biofuelfameKUWADiff;
	}

	public Double getHsfoNIGE() {
		return hsfoNIGE;
	}

	public void setHsfoNIGE(Double hsfoNIGE) {
		this.hsfoNIGE = hsfoNIGE;
	}

	public Double getMgoNIGE() {
		return mgoNIGE;
	}

	public void setMgoNIGE(Double mgoNIGE) {
		this.mgoNIGE = mgoNIGE;
	}

	public Double getLsmgoNIGE() {
		return lsmgoNIGE;
	}

	public void setLsmgoNIGE(Double lsmgoNIGE) {
		this.lsmgoNIGE = lsmgoNIGE;
	}

	public Double getMopsNIGE() {
		return mopsNIGE;
	}

	public void setMopsNIGE(Double mopsNIGE) {
		this.mopsNIGE = mopsNIGE;
	}

	public Double getVlsfoNIGE() {
		return vlsfoNIGE;
	}

	public void setVlsfoNIGE(Double vlsfoNIGE) {
		this.vlsfoNIGE = vlsfoNIGE;
	}

	public Double getBiofuelNIGE() {
		return biofuelNIGE;
	}

	public void setBiofuelNIGE(Double biofuelNIGE) {
		this.biofuelNIGE = biofuelNIGE;
	}

	public Double getBiofuelucomeNIGE() {
		return biofuelucomeNIGE;
	}

	public void setBiofuelucomeNIGE(Double biofuelucomeNIGE) {
		this.biofuelucomeNIGE = biofuelucomeNIGE;
	}

	public Double getBiofuelfameNIGE() {
		return biofuelfameNIGE;
	}

	public void setBiofuelfameNIGE(Double biofuelfameNIGE) {
		this.biofuelfameNIGE = biofuelfameNIGE;
	}

	public Double getHsfoNIGEDiff() {
		return hsfoNIGEDiff;
	}

	public void setHsfoNIGEDiff(Double hsfoNIGEDiff) {
		this.hsfoNIGEDiff = hsfoNIGEDiff;
	}

	public Double getMgoNIGEDiff() {
		return mgoNIGEDiff;
	}

	public void setMgoNIGEDiff(Double mgoNIGEDiff) {
		this.mgoNIGEDiff = mgoNIGEDiff;
	}

	public Double getLsmgoNIGEDiff() {
		return lsmgoNIGEDiff;
	}

	public void setLsmgoNIGEDiff(Double lsmgoNIGEDiff) {
		this.lsmgoNIGEDiff = lsmgoNIGEDiff;
	}

	public Double getMopsNIGEDiff() {
		return mopsNIGEDiff;
	}

	public void setMopsNIGEDiff(Double mopsNIGEDiff) {
		this.mopsNIGEDiff = mopsNIGEDiff;
	}

	public Double getMopsNIGEPrevValue() {
		return mopsNIGEPrevValue;
	}

	public void setMopsNIGEPrevValue(Double mopsNIGEPrevValue) {
		this.mopsNIGEPrevValue = mopsNIGEPrevValue;
	}

	public Double getVlsfoNIGEDiff() {
		return vlsfoNIGEDiff;
	}

	public void setVlsfoNIGEDiff(Double vlsfoNIGEDiff) {
		this.vlsfoNIGEDiff = vlsfoNIGEDiff;
	}

	public Double getBiofuelNIGEDiff() {
		return biofuelNIGEDiff;
	}

	public void setBiofuelNIGEDiff(Double biofuelNIGEDiff) {
		this.biofuelNIGEDiff = biofuelNIGEDiff;
	}

	public Double getBiofuelucomeNIGEDiff() {
		return biofuelucomeNIGEDiff;
	}

	public void setBiofuelucomeNIGEDiff(Double biofuelucomeNIGEDiff) {
		this.biofuelucomeNIGEDiff = biofuelucomeNIGEDiff;
	}

	public Double getBiofuelfameNIGEDiff() {
		return biofuelfameNIGEDiff;
	}

	public void setBiofuelfameNIGEDiff(Double biofuelfameNIGEDiff) {
		this.biofuelfameNIGEDiff = biofuelfameNIGEDiff;
	}

	public Double getHsfoSKOREA() {
		return hsfoSKOREA;
	}

	public void setHsfoSKOREA(Double hsfoSKOREA) {
		this.hsfoSKOREA = hsfoSKOREA;
	}

	public Double getMgoSKOREA() {
		return mgoSKOREA;
	}

	public void setMgoSKOREA(Double mgoSKOREA) {
		this.mgoSKOREA = mgoSKOREA;
	}

	public Double getLsmgoSKOREA() {
		return lsmgoSKOREA;
	}

	public void setLsmgoSKOREA(Double lsmgoSKOREA) {
		this.lsmgoSKOREA = lsmgoSKOREA;
	}

	public Double getMopsSKOREA() {
		return mopsSKOREA;
	}

	public void setMopsSKOREA(Double mopsSKOREA) {
		this.mopsSKOREA = mopsSKOREA;
	}

	public Double getVlsfoSKOREA() {
		return vlsfoSKOREA;
	}

	public void setVlsfoSKOREA(Double vlsfoSKOREA) {
		this.vlsfoSKOREA = vlsfoSKOREA;
	}

	public Double getBiofuelSKOREA() {
		return biofuelSKOREA;
	}

	public void setBiofuelSKOREA(Double biofuelSKOREA) {
		this.biofuelSKOREA = biofuelSKOREA;
	}

	public Double getBiofuelucomeSKOREA() {
		return biofuelucomeSKOREA;
	}

	public void setBiofuelucomeSKOREA(Double biofuelucomeSKOREA) {
		this.biofuelucomeSKOREA = biofuelucomeSKOREA;
	}

	public Double getBiofuelfameSKOREA() {
		return biofuelfameSKOREA;
	}

	public void setBiofuelfameSKOREA(Double biofuelfameSKOREA) {
		this.biofuelfameSKOREA = biofuelfameSKOREA;
	}

	public Double getHsfoSKOREADiff() {
		return hsfoSKOREADiff;
	}

	public void setHsfoSKOREADiff(Double hsfoSKOREADiff) {
		this.hsfoSKOREADiff = hsfoSKOREADiff;
	}

	public Double getMgoSKOREADiff() {
		return mgoSKOREADiff;
	}

	public void setMgoSKOREADiff(Double mgoSKOREADiff) {
		this.mgoSKOREADiff = mgoSKOREADiff;
	}

	public Double getLsmgoSKOREADiff() {
		return lsmgoSKOREADiff;
	}

	public void setLsmgoSKOREADiff(Double lsmgoSKOREADiff) {
		this.lsmgoSKOREADiff = lsmgoSKOREADiff;
	}

	public Double getMopsSKOREADiff() {
		return mopsSKOREADiff;
	}

	public void setMopsSKOREADiff(Double mopsSKOREADiff) {
		this.mopsSKOREADiff = mopsSKOREADiff;
	}

	public Double getMopsSKOREAPrevValue() {
		return mopsSKOREAPrevValue;
	}

	public void setMopsSKOREAPrevValue(Double mopsSKOREAPrevValue) {
		this.mopsSKOREAPrevValue = mopsSKOREAPrevValue;
	}

	public Double getVlsfoSKOREADiff() {
		return vlsfoSKOREADiff;
	}

	public void setVlsfoSKOREADiff(Double vlsfoSKOREADiff) {
		this.vlsfoSKOREADiff = vlsfoSKOREADiff;
	}

	public Double getBiofuelSKOREADiff() {
		return biofuelSKOREADiff;
	}

	public void setBiofuelSKOREADiff(Double biofuelSKOREADiff) {
		this.biofuelSKOREADiff = biofuelSKOREADiff;
	}

	public Double getBiofuelucomeSKOREADiff() {
		return biofuelucomeSKOREADiff;
	}

	public void setBiofuelucomeSKOREADiff(Double biofuelucomeSKOREADiff) {
		this.biofuelucomeSKOREADiff = biofuelucomeSKOREADiff;
	}

	public Double getBiofuelfameSKOREADiff() {
		return biofuelfameSKOREADiff;
	}

	public void setBiofuelfameSKOREADiff(Double biofuelfameSKOREADiff) {
		this.biofuelfameSKOREADiff = biofuelfameSKOREADiff;
	}

	public Double getHsfoSKOREAW() {
		return hsfoSKOREAW;
	}

	public void setHsfoSKOREAW(Double hsfoSKOREAW) {
		this.hsfoSKOREAW = hsfoSKOREAW;
	}

	public Double getMgoSKOREAW() {
		return mgoSKOREAW;
	}

	public void setMgoSKOREAW(Double mgoSKOREAW) {
		this.mgoSKOREAW = mgoSKOREAW;
	}

	public Double getLsmgoSKOREAW() {
		return lsmgoSKOREAW;
	}

	public void setLsmgoSKOREAW(Double lsmgoSKOREAW) {
		this.lsmgoSKOREAW = lsmgoSKOREAW;
	}

	public Double getMopsSKOREAW() {
		return mopsSKOREAW;
	}

	public void setMopsSKOREAW(Double mopsSKOREAW) {
		this.mopsSKOREAW = mopsSKOREAW;
	}

	public Double getVlsfoSKOREAW() {
		return vlsfoSKOREAW;
	}

	public void setVlsfoSKOREAW(Double vlsfoSKOREAW) {
		this.vlsfoSKOREAW = vlsfoSKOREAW;
	}

	public Double getBiofuelSKOREAW() {
		return biofuelSKOREAW;
	}

	public void setBiofuelSKOREAW(Double biofuelSKOREAW) {
		this.biofuelSKOREAW = biofuelSKOREAW;
	}

	public Double getBiofuelucomeSKOREAW() {
		return biofuelucomeSKOREAW;
	}

	public void setBiofuelucomeSKOREAW(Double biofuelucomeSKOREAW) {
		this.biofuelucomeSKOREAW = biofuelucomeSKOREAW;
	}

	public Double getBiofuelfameSKOREAW() {
		return biofuelfameSKOREAW;
	}

	public void setBiofuelfameSKOREAW(Double biofuelfameSKOREAW) {
		this.biofuelfameSKOREAW = biofuelfameSKOREAW;
	}

	public Double getHsfoSKOREAWDiff() {
		return hsfoSKOREAWDiff;
	}

	public void setHsfoSKOREAWDiff(Double hsfoSKOREAWDiff) {
		this.hsfoSKOREAWDiff = hsfoSKOREAWDiff;
	}

	public Double getMgoSKOREAWDiff() {
		return mgoSKOREAWDiff;
	}

	public void setMgoSKOREAWDiff(Double mgoSKOREAWDiff) {
		this.mgoSKOREAWDiff = mgoSKOREAWDiff;
	}

	public Double getLsmgoSKOREAWDiff() {
		return lsmgoSKOREAWDiff;
	}

	public void setLsmgoSKOREAWDiff(Double lsmgoSKOREAWDiff) {
		this.lsmgoSKOREAWDiff = lsmgoSKOREAWDiff;
	}

	public Double getMopsSKOREAWDiff() {
		return mopsSKOREAWDiff;
	}

	public void setMopsSKOREAWDiff(Double mopsSKOREAWDiff) {
		this.mopsSKOREAWDiff = mopsSKOREAWDiff;
	}

	public Double getMopsSKOREAWPrevValue() {
		return mopsSKOREAWPrevValue;
	}

	public void setMopsSKOREAWPrevValue(Double mopsSKOREAWPrevValue) {
		this.mopsSKOREAWPrevValue = mopsSKOREAWPrevValue;
	}

	public Double getVlsfoSKOREAWDiff() {
		return vlsfoSKOREAWDiff;
	}

	public void setVlsfoSKOREAWDiff(Double vlsfoSKOREAWDiff) {
		this.vlsfoSKOREAWDiff = vlsfoSKOREAWDiff;
	}

	public Double getBiofuelSKOREAWDiff() {
		return biofuelSKOREAWDiff;
	}

	public void setBiofuelSKOREAWDiff(Double biofuelSKOREAWDiff) {
		this.biofuelSKOREAWDiff = biofuelSKOREAWDiff;
	}

	public Double getBiofuelucomeSKOREAWDiff() {
		return biofuelucomeSKOREAWDiff;
	}

	public void setBiofuelucomeSKOREAWDiff(Double biofuelucomeSKOREAWDiff) {
		this.biofuelucomeSKOREAWDiff = biofuelucomeSKOREAWDiff;
	}

	public Double getBiofuelfameSKOREAWDiff() {
		return biofuelfameSKOREAWDiff;
	}

	public void setBiofuelfameSKOREAWDiff(Double biofuelfameSKOREAWDiff) {
		this.biofuelfameSKOREAWDiff = biofuelfameSKOREAWDiff;
	}

	public Double getHsfoSHANKAI() {
		return hsfoSHANKAI;
	}

	public void setHsfoSHANKAI(Double hsfoSHANKAI) {
		this.hsfoSHANKAI = hsfoSHANKAI;
	}

	public Double getMgoSHANKAI() {
		return mgoSHANKAI;
	}

	public void setMgoSHANKAI(Double mgoSHANKAI) {
		this.mgoSHANKAI = mgoSHANKAI;
	}

	public Double getLsmgoSHANKAI() {
		return lsmgoSHANKAI;
	}

	public void setLsmgoSHANKAI(Double lsmgoSHANKAI) {
		this.lsmgoSHANKAI = lsmgoSHANKAI;
	}

	public Double getMopsSHANKAI() {
		return mopsSHANKAI;
	}

	public void setMopsSHANKAI(Double mopsSHANKAI) {
		this.mopsSHANKAI = mopsSHANKAI;
	}

	public Double getVlsfoSHANKAI() {
		return vlsfoSHANKAI;
	}

	public void setVlsfoSHANKAI(Double vlsfoSHANKAI) {
		this.vlsfoSHANKAI = vlsfoSHANKAI;
	}

	public Double getBiofuelSHANKAI() {
		return biofuelSHANKAI;
	}

	public void setBiofuelSHANKAI(Double biofuelSHANKAI) {
		this.biofuelSHANKAI = biofuelSHANKAI;
	}

	public Double getBiofuelucomeSHANKAI() {
		return biofuelucomeSHANKAI;
	}

	public void setBiofuelucomeSHANKAI(Double biofuelucomeSHANKAI) {
		this.biofuelucomeSHANKAI = biofuelucomeSHANKAI;
	}

	public Double getBiofuelfameSHANKAI() {
		return biofuelfameSHANKAI;
	}

	public void setBiofuelfameSHANKAI(Double biofuelfameSHANKAI) {
		this.biofuelfameSHANKAI = biofuelfameSHANKAI;
	}

	public Double getHsfoSHANKAIDiff() {
		return hsfoSHANKAIDiff;
	}

	public void setHsfoSHANKAIDiff(Double hsfoSHANKAIDiff) {
		this.hsfoSHANKAIDiff = hsfoSHANKAIDiff;
	}

	public Double getMgoSHANKAIDiff() {
		return mgoSHANKAIDiff;
	}

	public void setMgoSHANKAIDiff(Double mgoSHANKAIDiff) {
		this.mgoSHANKAIDiff = mgoSHANKAIDiff;
	}

	public Double getLsmgoSHANKAIDiff() {
		return lsmgoSHANKAIDiff;
	}

	public void setLsmgoSHANKAIDiff(Double lsmgoSHANKAIDiff) {
		this.lsmgoSHANKAIDiff = lsmgoSHANKAIDiff;
	}

	public Double getMopsSHANKAIDiff() {
		return mopsSHANKAIDiff;
	}

	public void setMopsSHANKAIDiff(Double mopsSHANKAIDiff) {
		this.mopsSHANKAIDiff = mopsSHANKAIDiff;
	}

	public Double getMopsSHANKAIPrevValue() {
		return mopsSHANKAIPrevValue;
	}

	public void setMopsSHANKAIPrevValue(Double mopsSHANKAIPrevValue) {
		this.mopsSHANKAIPrevValue = mopsSHANKAIPrevValue;
	}

	public Double getVlsfoSHANKAIDiff() {
		return vlsfoSHANKAIDiff;
	}

	public void setVlsfoSHANKAIDiff(Double vlsfoSHANKAIDiff) {
		this.vlsfoSHANKAIDiff = vlsfoSHANKAIDiff;
	}

	public Double getBiofuelSHANKAIDiff() {
		return biofuelSHANKAIDiff;
	}

	public void setBiofuelSHANKAIDiff(Double biofuelSHANKAIDiff) {
		this.biofuelSHANKAIDiff = biofuelSHANKAIDiff;
	}

	public Double getBiofuelucomeSHANKAIDiff() {
		return biofuelucomeSHANKAIDiff;
	}

	public void setBiofuelucomeSHANKAIDiff(Double biofuelucomeSHANKAIDiff) {
		this.biofuelucomeSHANKAIDiff = biofuelucomeSHANKAIDiff;
	}

	public Double getBiofuelfameSHANKAIDiff() {
		return biofuelfameSHANKAIDiff;
	}

	public void setBiofuelfameSHANKAIDiff(Double biofuelfameSHANKAIDiff) {
		this.biofuelfameSHANKAIDiff = biofuelfameSHANKAIDiff;
	}

	public Double getHsfoHONKON() {
		return hsfoHONKON;
	}

	public void setHsfoHONKON(Double hsfoHONKON) {
		this.hsfoHONKON = hsfoHONKON;
	}

	public Double getMgoHONKON() {
		return mgoHONKON;
	}

	public void setMgoHONKON(Double mgoHONKON) {
		this.mgoHONKON = mgoHONKON;
	}

	public Double getLsmgoHONKON() {
		return lsmgoHONKON;
	}

	public void setLsmgoHONKON(Double lsmgoHONKON) {
		this.lsmgoHONKON = lsmgoHONKON;
	}

	public Double getMopsHONKON() {
		return mopsHONKON;
	}

	public void setMopsHONKON(Double mopsHONKON) {
		this.mopsHONKON = mopsHONKON;
	}

	public Double getVlsfoHONKON() {
		return vlsfoHONKON;
	}

	public void setVlsfoHONKON(Double vlsfoHONKON) {
		this.vlsfoHONKON = vlsfoHONKON;
	}

	public Double getBiofuelHONKON() {
		return biofuelHONKON;
	}

	public void setBiofuelHONKON(Double biofuelHONKON) {
		this.biofuelHONKON = biofuelHONKON;
	}

	public Double getBiofuelucomeHONKON() {
		return biofuelucomeHONKON;
	}

	public void setBiofuelucomeHONKON(Double biofuelucomeHONKON) {
		this.biofuelucomeHONKON = biofuelucomeHONKON;
	}

	public Double getBiofuelfameHONKON() {
		return biofuelfameHONKON;
	}

	public void setBiofuelfameHONKON(Double biofuelfameHONKON) {
		this.biofuelfameHONKON = biofuelfameHONKON;
	}

	public Double getHsfoHONKONDiff() {
		return hsfoHONKONDiff;
	}

	public void setHsfoHONKONDiff(Double hsfoHONKONDiff) {
		this.hsfoHONKONDiff = hsfoHONKONDiff;
	}

	public Double getMgoHONKONDiff() {
		return mgoHONKONDiff;
	}

	public void setMgoHONKONDiff(Double mgoHONKONDiff) {
		this.mgoHONKONDiff = mgoHONKONDiff;
	}

	public Double getLsmgoHONKONDiff() {
		return lsmgoHONKONDiff;
	}

	public void setLsmgoHONKONDiff(Double lsmgoHONKONDiff) {
		this.lsmgoHONKONDiff = lsmgoHONKONDiff;
	}

	public Double getMopsHONKONDiff() {
		return mopsHONKONDiff;
	}

	public void setMopsHONKONDiff(Double mopsHONKONDiff) {
		this.mopsHONKONDiff = mopsHONKONDiff;
	}

	public Double getMopsHONKONPrevValue() {
		return mopsHONKONPrevValue;
	}

	public void setMopsHONKONPrevValue(Double mopsHONKONPrevValue) {
		this.mopsHONKONPrevValue = mopsHONKONPrevValue;
	}

	public Double getVlsfoHONKONDiff() {
		return vlsfoHONKONDiff;
	}

	public void setVlsfoHONKONDiff(Double vlsfoHONKONDiff) {
		this.vlsfoHONKONDiff = vlsfoHONKONDiff;
	}

	public Double getBiofuelHONKONDiff() {
		return biofuelHONKONDiff;
	}

	public void setBiofuelHONKONDiff(Double biofuelHONKONDiff) {
		this.biofuelHONKONDiff = biofuelHONKONDiff;
	}

	public Double getBiofuelucomeHONKONDiff() {
		return biofuelucomeHONKONDiff;
	}

	public void setBiofuelucomeHONKONDiff(Double biofuelucomeHONKONDiff) {
		this.biofuelucomeHONKONDiff = biofuelucomeHONKONDiff;
	}

	public Double getBiofuelfameHONKONDiff() {
		return biofuelfameHONKONDiff;
	}

	public void setBiofuelfameHONKONDiff(Double biofuelfameHONKONDiff) {
		this.biofuelfameHONKONDiff = biofuelfameHONKONDiff;
	}

	public Double getHsfoJAPAN() {
		return hsfoJAPAN;
	}

	public void setHsfoJAPAN(Double hsfoJAPAN) {
		this.hsfoJAPAN = hsfoJAPAN;
	}

	public Double getMgoJAPAN() {
		return mgoJAPAN;
	}

	public void setMgoJAPAN(Double mgoJAPAN) {
		this.mgoJAPAN = mgoJAPAN;
	}

	public Double getLsmgoJAPAN() {
		return lsmgoJAPAN;
	}

	public void setLsmgoJAPAN(Double lsmgoJAPAN) {
		this.lsmgoJAPAN = lsmgoJAPAN;
	}

	public Double getMopsJAPAN() {
		return mopsJAPAN;
	}

	public void setMopsJAPAN(Double mopsJAPAN) {
		this.mopsJAPAN = mopsJAPAN;
	}

	public Double getVlsfoJAPAN() {
		return vlsfoJAPAN;
	}

	public void setVlsfoJAPAN(Double vlsfoJAPAN) {
		this.vlsfoJAPAN = vlsfoJAPAN;
	}

	public Double getBiofuelJAPAN() {
		return biofuelJAPAN;
	}

	public void setBiofuelJAPAN(Double biofuelJAPAN) {
		this.biofuelJAPAN = biofuelJAPAN;
	}

	public Double getBiofuelucomeJAPAN() {
		return biofuelucomeJAPAN;
	}

	public void setBiofuelucomeJAPAN(Double biofuelucomeJAPAN) {
		this.biofuelucomeJAPAN = biofuelucomeJAPAN;
	}

	public Double getBiofuelfameJAPAN() {
		return biofuelfameJAPAN;
	}

	public void setBiofuelfameJAPAN(Double biofuelfameJAPAN) {
		this.biofuelfameJAPAN = biofuelfameJAPAN;
	}

	public Double getHsfoJAPANDiff() {
		return hsfoJAPANDiff;
	}

	public void setHsfoJAPANDiff(Double hsfoJAPANDiff) {
		this.hsfoJAPANDiff = hsfoJAPANDiff;
	}

	public Double getMgoJAPANDiff() {
		return mgoJAPANDiff;
	}

	public void setMgoJAPANDiff(Double mgoJAPANDiff) {
		this.mgoJAPANDiff = mgoJAPANDiff;
	}

	public Double getLsmgoJAPANDiff() {
		return lsmgoJAPANDiff;
	}

	public void setLsmgoJAPANDiff(Double lsmgoJAPANDiff) {
		this.lsmgoJAPANDiff = lsmgoJAPANDiff;
	}

	public Double getMopsJAPANDiff() {
		return mopsJAPANDiff;
	}

	public void setMopsJAPANDiff(Double mopsJAPANDiff) {
		this.mopsJAPANDiff = mopsJAPANDiff;
	}

	public Double getMopsJAPANPrevValue() {
		return mopsJAPANPrevValue;
	}

	public void setMopsJAPANPrevValue(Double mopsJAPANPrevValue) {
		this.mopsJAPANPrevValue = mopsJAPANPrevValue;
	}

	public Double getVlsfoJAPANDiff() {
		return vlsfoJAPANDiff;
	}

	public void setVlsfoJAPANDiff(Double vlsfoJAPANDiff) {
		this.vlsfoJAPANDiff = vlsfoJAPANDiff;
	}

	public Double getBiofuelJAPANDiff() {
		return biofuelJAPANDiff;
	}

	public void setBiofuelJAPANDiff(Double biofuelJAPANDiff) {
		this.biofuelJAPANDiff = biofuelJAPANDiff;
	}

	public Double getBiofuelucomeJAPANDiff() {
		return biofuelucomeJAPANDiff;
	}

	public void setBiofuelucomeJAPANDiff(Double biofuelucomeJAPANDiff) {
		this.biofuelucomeJAPANDiff = biofuelucomeJAPANDiff;
	}

	public Double getBiofuelfameJAPANDiff() {
		return biofuelfameJAPANDiff;
	}

	public void setBiofuelfameJAPANDiff(Double biofuelfameJAPANDiff) {
		this.biofuelfameJAPANDiff = biofuelfameJAPANDiff;
	}

	public Double getHsfoWJAPAN() {
		return hsfoWJAPAN;
	}

	public void setHsfoWJAPAN(Double hsfoWJAPAN) {
		this.hsfoWJAPAN = hsfoWJAPAN;
	}

	public Double getMgoWJAPAN() {
		return mgoWJAPAN;
	}

	public void setMgoWJAPAN(Double mgoWJAPAN) {
		this.mgoWJAPAN = mgoWJAPAN;
	}

	public Double getLsmgoWJAPAN() {
		return lsmgoWJAPAN;
	}

	public void setLsmgoWJAPAN(Double lsmgoWJAPAN) {
		this.lsmgoWJAPAN = lsmgoWJAPAN;
	}

	public Double getMopsWJAPAN() {
		return mopsWJAPAN;
	}

	public void setMopsWJAPAN(Double mopsWJAPAN) {
		this.mopsWJAPAN = mopsWJAPAN;
	}

	public Double getVlsfoWJAPAN() {
		return vlsfoWJAPAN;
	}

	public void setVlsfoWJAPAN(Double vlsfoWJAPAN) {
		this.vlsfoWJAPAN = vlsfoWJAPAN;
	}

	public Double getBiofuelWJAPAN() {
		return biofuelWJAPAN;
	}

	public void setBiofuelWJAPAN(Double biofuelWJAPAN) {
		this.biofuelWJAPAN = biofuelWJAPAN;
	}

	public Double getBiofuelucomeWJAPAN() {
		return biofuelucomeWJAPAN;
	}

	public void setBiofuelucomeWJAPAN(Double biofuelucomeWJAPAN) {
		this.biofuelucomeWJAPAN = biofuelucomeWJAPAN;
	}

	public Double getBiofuelfameWJAPAN() {
		return biofuelfameWJAPAN;
	}

	public void setBiofuelfameWJAPAN(Double biofuelfameWJAPAN) {
		this.biofuelfameWJAPAN = biofuelfameWJAPAN;
	}

	public Double getHsfoWJAPANDiff() {
		return hsfoWJAPANDiff;
	}

	public void setHsfoWJAPANDiff(Double hsfoWJAPANDiff) {
		this.hsfoWJAPANDiff = hsfoWJAPANDiff;
	}

	public Double getMgoWJAPANDiff() {
		return mgoWJAPANDiff;
	}

	public void setMgoWJAPANDiff(Double mgoWJAPANDiff) {
		this.mgoWJAPANDiff = mgoWJAPANDiff;
	}

	public Double getLsmgoWJAPANDiff() {
		return lsmgoWJAPANDiff;
	}

	public void setLsmgoWJAPANDiff(Double lsmgoWJAPANDiff) {
		this.lsmgoWJAPANDiff = lsmgoWJAPANDiff;
	}

	public Double getMopsWJAPANDiff() {
		return mopsWJAPANDiff;
	}

	public void setMopsWJAPANDiff(Double mopsWJAPANDiff) {
		this.mopsWJAPANDiff = mopsWJAPANDiff;
	}

	public Double getMopsWJAPANPrevValue() {
		return mopsWJAPANPrevValue;
	}

	public void setMopsWJAPANPrevValue(Double mopsWJAPANPrevValue) {
		this.mopsWJAPANPrevValue = mopsWJAPANPrevValue;
	}

	public Double getVlsfoWJAPANDiff() {
		return vlsfoWJAPANDiff;
	}

	public void setVlsfoWJAPANDiff(Double vlsfoWJAPANDiff) {
		this.vlsfoWJAPANDiff = vlsfoWJAPANDiff;
	}

	public Double getBiofuelWJAPANDiff() {
		return biofuelWJAPANDiff;
	}

	public void setBiofuelWJAPANDiff(Double biofuelWJAPANDiff) {
		this.biofuelWJAPANDiff = biofuelWJAPANDiff;
	}

	public Double getBiofuelucomeWJAPANDiff() {
		return biofuelucomeWJAPANDiff;
	}

	public void setBiofuelucomeWJAPANDiff(Double biofuelucomeWJAPANDiff) {
		this.biofuelucomeWJAPANDiff = biofuelucomeWJAPANDiff;
	}

	public Double getBiofuelfameWJAPANDiff() {
		return biofuelfameWJAPANDiff;
	}

	public void setBiofuelfameWJAPANDiff(Double biofuelfameWJAPANDiff) {
		this.biofuelfameWJAPANDiff = biofuelfameWJAPANDiff;
	}

	public Double getHsfoBUSAN() {
		return hsfoBUSAN;
	}

	public void setHsfoBUSAN(Double hsfoBUSAN) {
		this.hsfoBUSAN = hsfoBUSAN;
	}

	public Double getMgoBUSAN() {
		return mgoBUSAN;
	}

	public void setMgoBUSAN(Double mgoBUSAN) {
		this.mgoBUSAN = mgoBUSAN;
	}

	public Double getLsmgoBUSAN() {
		return lsmgoBUSAN;
	}

	public void setLsmgoBUSAN(Double lsmgoBUSAN) {
		this.lsmgoBUSAN = lsmgoBUSAN;
	}

	public Double getMopsBUSAN() {
		return mopsBUSAN;
	}

	public void setMopsBUSAN(Double mopsBUSAN) {
		this.mopsBUSAN = mopsBUSAN;
	}

	public Double getVlsfoBUSAN() {
		return vlsfoBUSAN;
	}

	public void setVlsfoBUSAN(Double vlsfoBUSAN) {
		this.vlsfoBUSAN = vlsfoBUSAN;
	}

	public Double getBiofuelBUSAN() {
		return biofuelBUSAN;
	}

	public void setBiofuelBUSAN(Double biofuelBUSAN) {
		this.biofuelBUSAN = biofuelBUSAN;
	}

	public Double getBiofuelucomeBUSAN() {
		return biofuelucomeBUSAN;
	}

	public void setBiofuelucomeBUSAN(Double biofuelucomeBUSAN) {
		this.biofuelucomeBUSAN = biofuelucomeBUSAN;
	}

	public Double getBiofuelfameBUSAN() {
		return biofuelfameBUSAN;
	}

	public void setBiofuelfameBUSAN(Double biofuelfameBUSAN) {
		this.biofuelfameBUSAN = biofuelfameBUSAN;
	}

	public Double getHsfoBUSANDiff() {
		return hsfoBUSANDiff;
	}

	public void setHsfoBUSANDiff(Double hsfoBUSANDiff) {
		this.hsfoBUSANDiff = hsfoBUSANDiff;
	}

	public Double getMgoBUSANDiff() {
		return mgoBUSANDiff;
	}

	public void setMgoBUSANDiff(Double mgoBUSANDiff) {
		this.mgoBUSANDiff = mgoBUSANDiff;
	}

	public Double getLsmgoBUSANDiff() {
		return lsmgoBUSANDiff;
	}

	public void setLsmgoBUSANDiff(Double lsmgoBUSANDiff) {
		this.lsmgoBUSANDiff = lsmgoBUSANDiff;
	}

	public Double getMopsBUSANDiff() {
		return mopsBUSANDiff;
	}

	public void setMopsBUSANDiff(Double mopsBUSANDiff) {
		this.mopsBUSANDiff = mopsBUSANDiff;
	}

	public Double getMopsBUSANPrevValue() {
		return mopsBUSANPrevValue;
	}

	public void setMopsBUSANPrevValue(Double mopsBUSANPrevValue) {
		this.mopsBUSANPrevValue = mopsBUSANPrevValue;
	}

	public Double getVlsfoBUSANDiff() {
		return vlsfoBUSANDiff;
	}

	public void setVlsfoBUSANDiff(Double vlsfoBUSANDiff) {
		this.vlsfoBUSANDiff = vlsfoBUSANDiff;
	}

	public Double getBiofuelBUSANDiff() {
		return biofuelBUSANDiff;
	}

	public void setBiofuelBUSANDiff(Double biofuelBUSANDiff) {
		this.biofuelBUSANDiff = biofuelBUSANDiff;
	}

	public Double getBiofuelucomeBUSANDiff() {
		return biofuelucomeBUSANDiff;
	}

	public void setBiofuelucomeBUSANDiff(Double biofuelucomeBUSANDiff) {
		this.biofuelucomeBUSANDiff = biofuelucomeBUSANDiff;
	}

	public Double getBiofuelfameBUSANDiff() {
		return biofuelfameBUSANDiff;
	}

	public void setBiofuelfameBUSANDiff(Double biofuelfameBUSANDiff) {
		this.biofuelfameBUSANDiff = biofuelfameBUSANDiff;
	}

	public Double getHsfoZHOUS() {
		return hsfoZHOUS;
	}

	public void setHsfoZHOUS(Double hsfoZHOUS) {
		this.hsfoZHOUS = hsfoZHOUS;
	}

	public Double getMgoZHOUS() {
		return mgoZHOUS;
	}

	public void setMgoZHOUS(Double mgoZHOUS) {
		this.mgoZHOUS = mgoZHOUS;
	}

	public Double getLsmgoZHOUS() {
		return lsmgoZHOUS;
	}

	public void setLsmgoZHOUS(Double lsmgoZHOUS) {
		this.lsmgoZHOUS = lsmgoZHOUS;
	}

	public Double getMopsZHOUS() {
		return mopsZHOUS;
	}

	public void setMopsZHOUS(Double mopsZHOUS) {
		this.mopsZHOUS = mopsZHOUS;
	}

	public Double getVlsfoZHOUS() {
		return vlsfoZHOUS;
	}

	public void setVlsfoZHOUS(Double vlsfoZHOUS) {
		this.vlsfoZHOUS = vlsfoZHOUS;
	}

	public Double getBiofuelZHOUS() {
		return biofuelZHOUS;
	}

	public void setBiofuelZHOUS(Double biofuelZHOUS) {
		this.biofuelZHOUS = biofuelZHOUS;
	}

	public Double getBiofuelucomeZHOUS() {
		return biofuelucomeZHOUS;
	}

	public void setBiofuelucomeZHOUS(Double biofuelucomeZHOUS) {
		this.biofuelucomeZHOUS = biofuelucomeZHOUS;
	}

	public Double getBiofuelfameZHOUS() {
		return biofuelfameZHOUS;
	}

	public void setBiofuelfameZHOUS(Double biofuelfameZHOUS) {
		this.biofuelfameZHOUS = biofuelfameZHOUS;
	}

	public Double getHsfoZHOUSDiff() {
		return hsfoZHOUSDiff;
	}

	public void setHsfoZHOUSDiff(Double hsfoZHOUSDiff) {
		this.hsfoZHOUSDiff = hsfoZHOUSDiff;
	}

	public Double getMgoZHOUSDiff() {
		return mgoZHOUSDiff;
	}

	public void setMgoZHOUSDiff(Double mgoZHOUSDiff) {
		this.mgoZHOUSDiff = mgoZHOUSDiff;
	}

	public Double getLsmgoZHOUSDiff() {
		return lsmgoZHOUSDiff;
	}

	public void setLsmgoZHOUSDiff(Double lsmgoZHOUSDiff) {
		this.lsmgoZHOUSDiff = lsmgoZHOUSDiff;
	}

	public Double getMopsZHOUSDiff() {
		return mopsZHOUSDiff;
	}

	public void setMopsZHOUSDiff(Double mopsZHOUSDiff) {
		this.mopsZHOUSDiff = mopsZHOUSDiff;
	}

	public Double getMopsZHOUSPrevValue() {
		return mopsZHOUSPrevValue;
	}

	public void setMopsZHOUSPrevValue(Double mopsZHOUSPrevValue) {
		this.mopsZHOUSPrevValue = mopsZHOUSPrevValue;
	}

	public Double getVlsfoZHOUSDiff() {
		return vlsfoZHOUSDiff;
	}

	public void setVlsfoZHOUSDiff(Double vlsfoZHOUSDiff) {
		this.vlsfoZHOUSDiff = vlsfoZHOUSDiff;
	}

	public Double getBiofuelZHOUSDiff() {
		return biofuelZHOUSDiff;
	}

	public void setBiofuelZHOUSDiff(Double biofuelZHOUSDiff) {
		this.biofuelZHOUSDiff = biofuelZHOUSDiff;
	}

	public Double getBiofuelucomeZHOUSDiff() {
		return biofuelucomeZHOUSDiff;
	}

	public void setBiofuelucomeZHOUSDiff(Double biofuelucomeZHOUSDiff) {
		this.biofuelucomeZHOUSDiff = biofuelucomeZHOUSDiff;
	}

	public Double getBiofuelfameZHOUSDiff() {
		return biofuelfameZHOUSDiff;
	}

	public void setBiofuelfameZHOUSDiff(Double biofuelfameZHOUSDiff) {
		this.biofuelfameZHOUSDiff = biofuelfameZHOUSDiff;
	}

	public Double getHsfoMELBON() {
		return hsfoMELBON;
	}

	public void setHsfoMELBON(Double hsfoMELBON) {
		this.hsfoMELBON = hsfoMELBON;
	}

	public Double getMgoMELBON() {
		return mgoMELBON;
	}

	public void setMgoMELBON(Double mgoMELBON) {
		this.mgoMELBON = mgoMELBON;
	}

	public Double getLsmgoMELBON() {
		return lsmgoMELBON;
	}

	public void setLsmgoMELBON(Double lsmgoMELBON) {
		this.lsmgoMELBON = lsmgoMELBON;
	}

	public Double getMopsMELBON() {
		return mopsMELBON;
	}

	public void setMopsMELBON(Double mopsMELBON) {
		this.mopsMELBON = mopsMELBON;
	}

	public Double getVlsfoMELBON() {
		return vlsfoMELBON;
	}

	public void setVlsfoMELBON(Double vlsfoMELBON) {
		this.vlsfoMELBON = vlsfoMELBON;
	}

	public Double getBiofuelMELBON() {
		return biofuelMELBON;
	}

	public void setBiofuelMELBON(Double biofuelMELBON) {
		this.biofuelMELBON = biofuelMELBON;
	}

	public Double getBiofuelucomeMELBON() {
		return biofuelucomeMELBON;
	}

	public void setBiofuelucomeMELBON(Double biofuelucomeMELBON) {
		this.biofuelucomeMELBON = biofuelucomeMELBON;
	}

	public Double getBiofuelfameMELBON() {
		return biofuelfameMELBON;
	}

	public void setBiofuelfameMELBON(Double biofuelfameMELBON) {
		this.biofuelfameMELBON = biofuelfameMELBON;
	}

	public Double getHsfoMELBONDiff() {
		return hsfoMELBONDiff;
	}

	public void setHsfoMELBONDiff(Double hsfoMELBONDiff) {
		this.hsfoMELBONDiff = hsfoMELBONDiff;
	}

	public Double getMgoMELBONDiff() {
		return mgoMELBONDiff;
	}

	public void setMgoMELBONDiff(Double mgoMELBONDiff) {
		this.mgoMELBONDiff = mgoMELBONDiff;
	}

	public Double getLsmgoMELBONDiff() {
		return lsmgoMELBONDiff;
	}

	public void setLsmgoMELBONDiff(Double lsmgoMELBONDiff) {
		this.lsmgoMELBONDiff = lsmgoMELBONDiff;
	}

	public Double getMopsMELBONDiff() {
		return mopsMELBONDiff;
	}

	public void setMopsMELBONDiff(Double mopsMELBONDiff) {
		this.mopsMELBONDiff = mopsMELBONDiff;
	}

	public Double getMopsMELBONPrevValue() {
		return mopsMELBONPrevValue;
	}

	public void setMopsMELBONPrevValue(Double mopsMELBONPrevValue) {
		this.mopsMELBONPrevValue = mopsMELBONPrevValue;
	}

	public Double getVlsfoMELBONDiff() {
		return vlsfoMELBONDiff;
	}

	public void setVlsfoMELBONDiff(Double vlsfoMELBONDiff) {
		this.vlsfoMELBONDiff = vlsfoMELBONDiff;
	}

	public Double getBiofuelMELBONDiff() {
		return biofuelMELBONDiff;
	}

	public void setBiofuelMELBONDiff(Double biofuelMELBONDiff) {
		this.biofuelMELBONDiff = biofuelMELBONDiff;
	}

	public Double getBiofuelucomeMELBONDiff() {
		return biofuelucomeMELBONDiff;
	}

	public void setBiofuelucomeMELBONDiff(Double biofuelucomeMELBONDiff) {
		this.biofuelucomeMELBONDiff = biofuelucomeMELBONDiff;
	}

	public Double getBiofuelfameMELBONDiff() {
		return biofuelfameMELBONDiff;
	}

	public void setBiofuelfameMELBONDiff(Double biofuelfameMELBONDiff) {
		this.biofuelfameMELBONDiff = biofuelfameMELBONDiff;
	}

	public Double getHsfoSYDNY() {
		return hsfoSYDNY;
	}

	public void setHsfoSYDNY(Double hsfoSYDNY) {
		this.hsfoSYDNY = hsfoSYDNY;
	}

	public Double getMgoSYDNY() {
		return mgoSYDNY;
	}

	public void setMgoSYDNY(Double mgoSYDNY) {
		this.mgoSYDNY = mgoSYDNY;
	}

	public Double getLsmgoSYDNY() {
		return lsmgoSYDNY;
	}

	public void setLsmgoSYDNY(Double lsmgoSYDNY) {
		this.lsmgoSYDNY = lsmgoSYDNY;
	}

	public Double getMopsSYDNY() {
		return mopsSYDNY;
	}

	public void setMopsSYDNY(Double mopsSYDNY) {
		this.mopsSYDNY = mopsSYDNY;
	}

	public Double getVlsfoSYDNY() {
		return vlsfoSYDNY;
	}

	public void setVlsfoSYDNY(Double vlsfoSYDNY) {
		this.vlsfoSYDNY = vlsfoSYDNY;
	}

	public Double getBiofuelSYDNY() {
		return biofuelSYDNY;
	}

	public void setBiofuelSYDNY(Double biofuelSYDNY) {
		this.biofuelSYDNY = biofuelSYDNY;
	}

	public Double getBiofuelucomeSYDNY() {
		return biofuelucomeSYDNY;
	}

	public void setBiofuelucomeSYDNY(Double biofuelucomeSYDNY) {
		this.biofuelucomeSYDNY = biofuelucomeSYDNY;
	}

	public Double getBiofuelfameSYDNY() {
		return biofuelfameSYDNY;
	}

	public void setBiofuelfameSYDNY(Double biofuelfameSYDNY) {
		this.biofuelfameSYDNY = biofuelfameSYDNY;
	}

	public Double getHsfoSYDNYDiff() {
		return hsfoSYDNYDiff;
	}

	public void setHsfoSYDNYDiff(Double hsfoSYDNYDiff) {
		this.hsfoSYDNYDiff = hsfoSYDNYDiff;
	}

	public Double getMgoSYDNYDiff() {
		return mgoSYDNYDiff;
	}

	public void setMgoSYDNYDiff(Double mgoSYDNYDiff) {
		this.mgoSYDNYDiff = mgoSYDNYDiff;
	}

	public Double getLsmgoSYDNYDiff() {
		return lsmgoSYDNYDiff;
	}

	public void setLsmgoSYDNYDiff(Double lsmgoSYDNYDiff) {
		this.lsmgoSYDNYDiff = lsmgoSYDNYDiff;
	}

	public Double getMopsSYDNYDiff() {
		return mopsSYDNYDiff;
	}

	public void setMopsSYDNYDiff(Double mopsSYDNYDiff) {
		this.mopsSYDNYDiff = mopsSYDNYDiff;
	}

	public Double getMopsSYDNYPrevValue() {
		return mopsSYDNYPrevValue;
	}

	public void setMopsSYDNYPrevValue(Double mopsSYDNYPrevValue) {
		this.mopsSYDNYPrevValue = mopsSYDNYPrevValue;
	}

	public Double getVlsfoSYDNYDiff() {
		return vlsfoSYDNYDiff;
	}

	public void setVlsfoSYDNYDiff(Double vlsfoSYDNYDiff) {
		this.vlsfoSYDNYDiff = vlsfoSYDNYDiff;
	}

	public Double getBiofuelSYDNYDiff() {
		return biofuelSYDNYDiff;
	}

	public void setBiofuelSYDNYDiff(Double biofuelSYDNYDiff) {
		this.biofuelSYDNYDiff = biofuelSYDNYDiff;
	}

	public Double getBiofuelucomeSYDNYDiff() {
		return biofuelucomeSYDNYDiff;
	}

	public void setBiofuelucomeSYDNYDiff(Double biofuelucomeSYDNYDiff) {
		this.biofuelucomeSYDNYDiff = biofuelucomeSYDNYDiff;
	}

	public Double getBiofuelfameSYDNYDiff() {
		return biofuelfameSYDNYDiff;
	}

	public void setBiofuelfameSYDNYDiff(Double biofuelfameSYDNYDiff) {
		this.biofuelfameSYDNYDiff = biofuelfameSYDNYDiff;
	}

	public String getYearPort() {
		return yearPort;
	}

	public void setYearPort(String yearPort) {
		this.yearPort = yearPort;
	}

	public String getBunkerTypePort() {
		return bunkerTypePort;
	}

	public void setBunkerTypePort(String bunkerTypePort) {
		this.bunkerTypePort = bunkerTypePort;
	}

	public String getPortYear() {
		return portYear;
	}

	public void setPortYear(String portYear) {
		this.portYear = portYear;
	}

	public Double getLowsulpharQtyInnsa() {
		return lowsulpharQtyInnsa;
	}

	public void setLowsulpharQtyInnsa(Double lowsulpharQtyInnsa) {
		this.lowsulpharQtyInnsa = lowsulpharQtyInnsa;
	}

	public Double getLowsulpharQtyLkcmb() {
		return lowsulpharQtyLkcmb;
	}

	public void setLowsulpharQtyLkcmb(Double lowsulpharQtyLkcmb) {
		this.lowsulpharQtyLkcmb = lowsulpharQtyLkcmb;
	}

	public Double getLowsulpharQtyEsalg() {
		return lowsulpharQtyEsalg;
	}

	public void setLowsulpharQtyEsalg(Double lowsulpharQtyEsalg) {
		this.lowsulpharQtyEsalg = lowsulpharQtyEsalg;
	}

	public Double getLowsulpharQtyGigib() {
		return lowsulpharQtyGigib;
	}

	public void setLowsulpharQtyGigib(Double lowsulpharQtyGigib) {
		this.lowsulpharQtyGigib = lowsulpharQtyGigib;
	}

	public String getFromDateFilter() {
		return fromDateFilter;
	}

	public void setFromDateFilter(String fromDateFilter) {
		this.fromDateFilter = fromDateFilter;
	}

	public String getToDateFilter() {
		return toDateFilter;
	}

	public void setToDateFilter(String toDateFilter) {
		this.toDateFilter = toDateFilter;
	}

	public Double getHsfoFUJ() {
		return hsfoFUJ;
	}

	public void setHsfoFUJ(Double hsfoFUJ) {
		this.hsfoFUJ = hsfoFUJ;
	}

	public Double getMgoFUJ() {
		return mgoFUJ;
	}

	public void setMgoFUJ(Double mgoFUJ) {
		this.mgoFUJ = mgoFUJ;
	}

	public Double getLsmgoFUJ() {
		return lsmgoFUJ;
	}

	public void setLsmgoFUJ(Double lsmgoFUJ) {
		this.lsmgoFUJ = lsmgoFUJ;
	}

	public Double getMopsFUJ() {
		return mopsFUJ;
	}

	public void setMopsFUJ(Double mopsFUJ) {
		this.mopsFUJ = mopsFUJ;
	}

	public Double getVlsfoFUJ() {
		return vlsfoFUJ;
	}

	public void setVlsfoFUJ(Double vlsfoFUJ) {
		this.vlsfoFUJ = vlsfoFUJ;
	}

	public Double getHsfoSIN() {
		return hsfoSIN;
	}

	public void setHsfoSIN(Double hsfoSIN) {
		this.hsfoSIN = hsfoSIN;
	}

	public Double getMgoSIN() {
		return mgoSIN;
	}

	public void setMgoSIN(Double mgoSIN) {
		this.mgoSIN = mgoSIN;
	}

	public Double getLsmgoSIN() {
		return lsmgoSIN;
	}

	public void setLsmgoSIN(Double lsmgoSIN) {
		this.lsmgoSIN = lsmgoSIN;
	}

	public Double getMopsSIN() {
		return mopsSIN;
	}

	public void setMopsSIN(Double mopsSIN) {
		this.mopsSIN = mopsSIN;
	}

	public Double getVlsfoSIN() {
		return vlsfoSIN;
	}

	public void setVlsfoSIN(Double vlsfoSIN) {
		this.vlsfoSIN = vlsfoSIN;
	}

	public Double getHsfoMUM() {
		return hsfoMUM;
	}

	public void setHsfoMUM(Double hsfoMUM) {
		this.hsfoMUM = hsfoMUM;
	}

	public Double getMgoMUM() {
		return mgoMUM;
	}

	public void setMgoMUM(Double mgoMUM) {
		this.mgoMUM = mgoMUM;
	}

	public Double getLsmgoMUM() {
		return lsmgoMUM;
	}

	public void setLsmgoMUM(Double lsmgoMUM) {
		this.lsmgoMUM = lsmgoMUM;
	}

	public Double getMopsMUM() {
		return mopsMUM;
	}

	public void setMopsMUM(Double mopsMUM) {
		this.mopsMUM = mopsMUM;
	}

	public Double getVlsfoMUM() {
		return vlsfoMUM;
	}

	public void setVlsfoMUM(Double vlsfoMUM) {
		this.vlsfoMUM = vlsfoMUM;
	}

	public Double getHsfoCOL() {
		return hsfoCOL;
	}

	public void setHsfoCOL(Double hsfoCOL) {
		this.hsfoCOL = hsfoCOL;
	}

	public Double getMgoCOL() {
		return mgoCOL;
	}

	public void setMgoCOL(Double mgoCOL) {
		this.mgoCOL = mgoCOL;
	}

	public Double getLsmgoCOL() {
		return lsmgoCOL;
	}

	public void setLsmgoCOL(Double lsmgoCOL) {
		this.lsmgoCOL = lsmgoCOL;
	}

	public Double getMopsCOL() {
		return mopsCOL;
	}

	public void setMopsCOL(Double mopsCOL) {
		this.mopsCOL = mopsCOL;
	}

	public Double getVlsfoCOL() {
		return vlsfoCOL;
	}

	public void setVlsfoCOL(Double vlsfoCOL) {
		this.vlsfoCOL = vlsfoCOL;
	}

	public Double getHsfoALG() {
		return hsfoALG;
	}

	public void setHsfoALG(Double hsfoALG) {
		this.hsfoALG = hsfoALG;
	}

	public Double getMgoALG() {
		return mgoALG;
	}

	public void setMgoALG(Double mgoALG) {
		this.mgoALG = mgoALG;
	}

	public Double getLsmgoALG() {
		return lsmgoALG;
	}

	public void setLsmgoALG(Double lsmgoALG) {
		this.lsmgoALG = lsmgoALG;
	}

	public Double getMopsALG() {
		return mopsALG;
	}

	public void setMopsALG(Double mopsALG) {
		this.mopsALG = mopsALG;
	}

	public Double getVlsfoALG() {
		return vlsfoALG;
	}

	public void setVlsfoALG(Double vlsfoALG) {
		this.vlsfoALG = vlsfoALG;
	}

	public Double getHsfoGIB() {
		return hsfoGIB;
	}

	public void setHsfoGIB(Double hsfoGIB) {
		this.hsfoGIB = hsfoGIB;
	}

	public Double getMgoGIB() {
		return mgoGIB;
	}

	public void setMgoGIB(Double mgoGIB) {
		this.mgoGIB = mgoGIB;
	}

	public Double getLsmgoGIB() {
		return lsmgoGIB;
	}

	public void setLsmgoGIB(Double lsmgoGIB) {
		this.lsmgoGIB = lsmgoGIB;
	}

	public Double getMopsGIB() {
		return mopsGIB;
	}

	public void setMopsGIB(Double mopsGIB) {
		this.mopsGIB = mopsGIB;
	}

	public Double getVlsfoGIB() {
		return vlsfoGIB;
	}

	public void setVlsfoGIB(Double vlsfoGIB) {
		this.vlsfoGIB = vlsfoGIB;
	}

	public Double getHsfoINC() {
		return hsfoINC;
	}

	public void setHsfoINC(Double hsfoINC) {
		this.hsfoINC = hsfoINC;
	}

	public Double getMgoINC() {
		return mgoINC;
	}

	public void setMgoINC(Double mgoINC) {
		this.mgoINC = mgoINC;
	}

	public Double getLsmgoINC() {
		return lsmgoINC;
	}

	public void setLsmgoINC(Double lsmgoINC) {
		this.lsmgoINC = lsmgoINC;
	}

	public Double getMopsINC() {
		return mopsINC;
	}

	public void setMopsINC(Double mopsINC) {
		this.mopsINC = mopsINC;
	}

	public Double getVlsfoINC() {
		return vlsfoINC;
	}

	public void setVlsfoINC(Double vlsfoINC) {
		this.vlsfoINC = vlsfoINC;
	}

	public String getNumber() {
		return number;
	}

	public void setNumber(String number) {
		this.number = number;
	}

	public String getToDatevlsfo() {
		return toDatevlsfo;
	}

	public void setToDatevlsfo(String toDatevlsfo) {
		this.toDatevlsfo = toDatevlsfo;
	}

	public String getFromdatevlsfo() {
		return fromdatevlsfo;
	}

	public void setFromdatevlsfo(String fromdatevlsfo) {
		this.fromdatevlsfo = fromdatevlsfo;
	}

	public String getToDate() {
		return toDate;
	}

	public void setToDate(String toDate) {
		this.toDate = toDate;
	}

	public String getBunkerType() {
		return bunkerType;
	}

	public void setBunkerType(String bunkerType) {
		this.bunkerType = bunkerType;
	}

	public String getSulphurmgodiffStatus() {
		return sulphurmgodiffStatus;
	}

	public void setSulphurmgodiffStatus(String sulphurmgodiffStatus) {
		this.sulphurmgodiffStatus = sulphurmgodiffStatus;
	}

	public String getMopssulphurdiffStatus() {
		return mopssulphurdiffStatus;
	}

	public void setMopssulphurdiffStatus(String mopssulphurdiffStatus) {
		this.mopssulphurdiffStatus = mopssulphurdiffStatus;
	}

	public String getGoppmsulphurdiffStatus() {
		return goppmsulphurdiffStatus;
	}

	public void setGoppmsulphurdiffStatus(String goppmsulphurdiffStatus) {
		this.goppmsulphurdiffStatus = goppmsulphurdiffStatus;
	}

	public String getMopssulphur() {
		return mopssulphur;
	}

	public void setMopssulphur(String mopssulphur) {
		this.mopssulphur = mopssulphur;
	}

	public String getSulphurmgo() {
		return sulphurmgo;
	}

	public void setSulphurmgo(String sulphurmgo) {
		this.sulphurmgo = sulphurmgo;
	}

	public String getGoppmsulphur() {
		return goppmsulphur;
	}

	public void setGoppmsulphur(String goppmsulphur) {
		this.goppmsulphur = goppmsulphur;
	}

	public String getMgohighsulphurdiffStatus() {
		return mgohighsulphurdiffStatus;
	}

	public void setMgohighsulphurdiffStatus(String mgohighsulphurdiffStatus) {
		this.mgohighsulphurdiffStatus = mgohighsulphurdiffStatus;
	}

	public String getMgohighsulphur() {
		return mgohighsulphur;
	}

	public void setMgohighsulphur(String mgohighsulphur) {
		this.mgohighsulphur = mgohighsulphur;
	}

	private String mgohighsulphur;

	public String getLowsulphurdiffStatus() {
		return lowsulphurdiffStatus;
	}

	public void setLowsulphurdiffStatus(String lowsulphurdiffStatus) {
		this.lowsulphurdiffStatus = lowsulphurdiffStatus;
	}

	public String getHighsulphurdiffStatus() {
		return highsulphurdiffStatus;
	}

	public void setHighsulphurdiffStatus(String highsulphurdiffStatus) {
		this.highsulphurdiffStatus = highsulphurdiffStatus;
	}

	public String getMgsulphurdiffStatus() {
		return mgsulphurdiffStatus;
	}

	public void setMgsulphurdiffStatus(String mgsulphurdiffStatus) {
		this.mgsulphurdiffStatus = mgsulphurdiffStatus;
	}

	public Double getLowsulpharQtyPsa() {
		return lowsulpharQtyPsa;
	}

	public void setLowsulpharQtyPsa(Double lowsulpharQtyPsa) {
		this.lowsulpharQtyPsa = lowsulpharQtyPsa;
	}

	public Double getLowsulpharQtyAefuj() {
		return lowsulpharQtyAefuj;
	}

	public void setLowsulpharQtyAefuj(Double lowsulpharQtyAefuj) {
		this.lowsulpharQtyAefuj = lowsulpharQtyAefuj;
	}

	public Double getAvgAefuj() {
		return avgAefuj;
	}

	public void setAvgAefuj(Double avgAefuj) {
		this.avgAefuj = avgAefuj;
	}

	public Double getAvgPsa() {
		return avgPsa;
	}

	public void setAvgPsa(Double avgPsa) {
		this.avgPsa = avgPsa;
	}

	public String getWeekno() {
		return weekno;
	}

	public void setWeekno(String weekno) {
		this.weekno = weekno;
	}

	public String getFromdate() {
		return fromdate;
	}

	public void setFromdate(String fromdate) {
		this.fromdate = fromdate;
	}

	public String getDaily() {
		return daily;
	}

	public void setDaily(String daily) {
		this.daily = daily;
	}

	public String getDate1() {
		return date1;
	}

	public void setDate1(String date1) {
		this.date1 = date1;
	}

	private boolean success;

	public boolean isSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public String getPort() {
		return port;
	}

	public void setPort(String port) {
		this.port = port;
	}

	public boolean isPortStatus() {
		return portStatus;
	}

	public void setPortStatus(boolean portStatus) {
		this.portStatus = portStatus;
	}

	public String getHighsulphur() {
		return highsulphur;
	}

	public void setHighsulphur(String highsulphur) {
		this.highsulphur = highsulphur;
	}

	public String getLowsulphur() {
		return lowsulphur;
	}

	public void setLowsulphur(String lowsulphur) {
		this.lowsulphur = lowsulphur;
	}

	public String getMgsulphur() {
		return mgsulphur;
	}

	public void setMgsulphur(String mgsulphur) {
		this.mgsulphur = mgsulphur;
	}

	public String getBunkerCode() {
		return bunkerCode;
	}

	public void setBunkerCode(String bunkerCode) {
		this.bunkerCode = bunkerCode;
	}

	public String getDiffStatus() {
		return diffStatus;
	}

	public void setDiffStatus(String diffStatus) {
		this.diffStatus = diffStatus;
	}
}
