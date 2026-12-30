package com.feedertech.commercial.bunkerPlatt;

public class BunkerPlattsBeanEurope {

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
		
	private Double hsfoALG = 0.0;
	private Double mgoALG = 0.0;
	private Double lsmgoALG = 0.0;
	private Double mopsALG = 0.0;
	private Double vlsfoALG = 0.0;
	private Double biofuelALG = 0.0;
	private Double biofuelucomeALG = 0.0;
	private Double biofuelfameALG = 0.0;
	
	private Double hsfoALGDiff = 0.0;
	private Double mgoALGDiff = 0.0;
	private Double lsmgoALGDiff = 0.0;
	private Double mopsALGDiff = 0.0;
	private Double mopsALGPrevValue = 0.0;
	private Double vlsfoALGDiff = 0.0;
	private Double biofuelALGDiff = 0.0;
	private Double biofuelucomeALGDiff = 0.0;
	private Double biofuelfameALGDiff = 0.0;
	
	private Double hsfoGIB = 0.0;
	private Double mgoGIB = 0.0;
	private Double lsmgoGIB = 0.0;
	private Double mopsGIB = 0.0;
	private Double vlsfoGIB = 0.0;
	private Double biofuelGIB = 0.0;
	private Double biofuelucomeGIB = 0.0;
	private Double biofuelfameGIB = 0.0;
	
	private Double hsfoGIBDiff = 0.0;
	private Double mgoGIBDiff = 0.0;
	private Double lsmgoGIBDiff = 0.0;
	private Double mopsGIBDiff = 0.0;
	private Double mopsGIBPrevValue = 0.0;
	private Double vlsfoGIBDiff = 0.0;
	private Double biofuelGIBDiff = 0.0;
	private Double biofuelucomeGIBDiff = 0.0;
	private Double biofuelfameGIBDiff = 0.0;
	
	private Double hsfoANTWER = 0.0;
	private Double mgoANTWER = 0.0;
	private Double lsmgoANTWER = 0.0;
	private Double mopsANTWER = 0.0;
	private Double vlsfoANTWER = 0.0;
	private Double biofuelANTWER = 0.0;
	private Double biofuelucomeANTWER = 0.0;
	private Double biofuelfameANTWER = 0.0;
	
	private Double hsfoANTWERDiff = 0.0;
	private Double mgoANTWERDiff = 0.0;
	private Double lsmgoANTWERDiff = 0.0;
	private Double mopsANTWERDiff = 0.0;
	private Double mopsANTWERPrevValue = 0.0;
	private Double vlsfoANTWERDiff = 0.0;
	private Double biofuelANTWERDiff = 0.0;
	private Double biofuelucomeANTWERDiff = 0.0;
	private Double biofuelfameANTWERDiff = 0.0;
	
	private Double hsfoDUNKI = 0.0;
	private Double mgoDUNKI = 0.0;
	private Double lsmgoDUNKI = 0.0;
	private Double mopsDUNKI = 0.0;
	private Double vlsfoDUNKI = 0.0;
	private Double biofuelDUNKI = 0.0;
	private Double biofuelucomeDUNKI = 0.0;
	private Double biofuelfameDUNKI = 0.0;
	
	private Double hsfoDUNKIDiff = 0.0;
	private Double mgoDUNKIDiff = 0.0;
	private Double lsmgoDUNKIDiff = 0.0;
	private Double mopsDUNKIDiff = 0.0;
	private Double mopsDUNKIPrevValue = 0.0;
	private Double vlsfoDUNKIDiff = 0.0;
	private Double biofuelDUNKIDiff = 0.0;
	private Double biofuelucomeDUNKIDiff = 0.0;
	private Double biofuelfameDUNKIDiff = 0.0;
	
	private Double hsfoDURB = 0.0;
	private Double mgoDURB = 0.0;
	private Double lsmgoDURB = 0.0;
	private Double mopsDURB = 0.0;
	private Double vlsfoDURB = 0.0;
	private Double biofuelDURB = 0.0;
	private Double biofuelucomeDURB = 0.0;
	private Double biofuelfameDURB = 0.0;
	
	private Double hsfoDURBDiff = 0.0;
	private Double mgoDURBDiff = 0.0;
	private Double lsmgoDURBDiff = 0.0;
	private Double mopsDURBDiff = 0.0;
	private Double mopsDURBPrevValue = 0.0;
	private Double vlsfoDURBDiff = 0.0;
	private Double biofuelDURBDiff = 0.0;
	private Double biofuelucomeDURBDiff = 0.0;
	private Double biofuelfameDURBDiff = 0.0;
	
	private Double hsfoGOTHEN = 0.0;
	private Double mgoGOTHEN = 0.0;
	private Double lsmgoGOTHEN = 0.0;
	private Double mopsGOTHEN = 0.0;
	private Double vlsfoGOTHEN = 0.0;
	private Double biofuelGOTHEN = 0.0;
	private Double biofuelucomeGOTHEN = 0.0;
	private Double biofuelfameGOTHEN = 0.0;
	
	private Double hsfoGOTHENDiff = 0.0;
	private Double mgoGOTHENDiff = 0.0;
	private Double lsmgoGOTHENDiff = 0.0;
	private Double mopsGOTHENDiff = 0.0;
	private Double mopsGOTHENPrevValue = 0.0;
	private Double vlsfoGOTHENDiff = 0.0;
	private Double biofuelGOTHENDiff = 0.0;
	private Double biofuelucomeGOTHENDiff = 0.0;
	private Double biofuelfameGOTHENDiff = 0.0;
	
	private Double hsfoGDANSK = 0.0;
	private Double mgoGDANSK = 0.0;
	private Double lsmgoGDANSK = 0.0;
	private Double mopsGDANSK = 0.0;
	private Double vlsfoGDANSK = 0.0;
	private Double biofuelGDANSK = 0.0;
	private Double biofuelucomeGDANSK = 0.0;
	private Double biofuelfameGDANSK = 0.0;
	
	private Double hsfoGDANSKDiff = 0.0;
	private Double mgoGDANSKDiff = 0.0;
	private Double lsmgoGDANSKDiff = 0.0;
	private Double mopsGDANSKDiff = 0.0;
	private Double mopsGDANSKPrevValue = 0.0;
	private Double vlsfoGDANSKDiff = 0.0;
	private Double biofuelGDANSKDiff = 0.0;
	private Double biofuelucomeGDANSKDiff = 0.0;
	private Double biofuelfameGDANSKDiff = 0.0;
	
	private Double hsfoHAMBU = 0.0;
	private Double mgoHAMBU = 0.0;
	private Double lsmgoHAMBU = 0.0;
	private Double mopsHAMBU = 0.0;
	private Double vlsfoHAMBU = 0.0;
	private Double biofuelHAMBU = 0.0;
	private Double biofuelucomeHAMBU = 0.0;
	private Double biofuelfameHAMBU = 0.0;
	
	private Double hsfoHAMBUDiff = 0.0;
	private Double mgoHAMBUDiff = 0.0;
	private Double lsmgoHAMBUDiff = 0.0;
	private Double mopsHAMBUDiff = 0.0;
	private Double mopsHAMBUPrevValue = 0.0;
	private Double vlsfoHAMBUDiff = 0.0;
	private Double biofuelHAMBUDiff = 0.0;
	private Double biofuelucomeHAMBUDiff = 0.0;
	private Double biofuelfameHAMBUDiff = 0.0;
	
	private Double hsfoISTAN = 0.0;
	private Double mgoISTAN = 0.0;
	private Double lsmgoISTAN = 0.0;
	private Double mopsISTAN = 0.0;
	private Double vlsfoISTAN = 0.0;
	private Double biofuelISTAN = 0.0;
	private Double biofuelucomeISTAN = 0.0;
	private Double biofuelfameISTAN = 0.0;
	
	private Double hsfoISTANDiff = 0.0;
	private Double mgoISTANDiff = 0.0;
	private Double lsmgoISTANDiff = 0.0;
	private Double mopsISTANDiff = 0.0;
	private Double mopsISTANPrevValue = 0.0;
	private Double vlsfoISTANDiff = 0.0;
	private Double biofuelISTANDiff = 0.0;
	private Double biofuelucomeISTANDiff = 0.0;
	private Double biofuelfameISTANDiff = 0.0;
	
	private Double hsfoLASPAL = 0.0;
	private Double mgoLASPAL = 0.0;
	private Double lsmgoLASPAL = 0.0;
	private Double mopsLASPAL = 0.0;
	private Double vlsfoLASPAL = 0.0;
	private Double biofuelLASPAL = 0.0;
	private Double biofuelucomeLASPAL = 0.0;
	private Double biofuelfameLASPAL = 0.0;
	
	private Double hsfoLASPALDiff = 0.0;
	private Double mgoLASPALDiff = 0.0;
	private Double lsmgoLASPALDiff = 0.0;
	private Double mopsLASPALDiff = 0.0;
	private Double mopsLASPALPrevValue = 0.0;
	private Double vlsfoLASPALDiff = 0.0;
	private Double biofuelLASPALDiff = 0.0;
	private Double biofuelucomeLASPALDiff = 0.0;
	private Double biofuelfameLASPALDiff = 0.0;
	
	private Double hsfoLISBON = 0.0;
	private Double mgoLISBON = 0.0;
	private Double lsmgoLISBON = 0.0;
	private Double mopsLISBON = 0.0;
	private Double vlsfoLISBON = 0.0;
	private Double biofuelLISBON = 0.0;
	private Double biofuelucomeLISBON = 0.0;
	private Double biofuelfameLISBON = 0.0;
	
	private Double hsfoLISBONDiff = 0.0;
	private Double mgoLISBONDiff = 0.0;
	private Double lsmgoLISBONDiff = 0.0;
	private Double mopsLISBONDiff = 0.0;
	private Double mopsLISBONPrevValue = 0.0;
	private Double vlsfoLISBONDiff = 0.0;
	private Double biofuelLISBONDiff = 0.0;
	private Double biofuelucomeLISBONDiff = 0.0;
	private Double biofuelfameLISBONDiff = 0.0;
	
	private Double hsfoLOME = 0.0;
	private Double mgoLOME = 0.0;
	private Double lsmgoLOME = 0.0;
	private Double mopsLOME = 0.0;
	private Double vlsfoLOME = 0.0;
	private Double biofuelLOME = 0.0;
	private Double biofuelucomeLOME = 0.0;
	private Double biofuelfameLOME = 0.0;
	
	private Double hsfoLOMEDiff = 0.0;
	private Double mgoLOMEDiff = 0.0;
	private Double lsmgoLOMEDiff = 0.0;
	private Double mopsLOMEDiff = 0.0;
	private Double mopsLOMEPrevValue = 0.0;
	private Double vlsfoLOMEDiff = 0.0;
	private Double biofuelLOMEDiff = 0.0;
	private Double biofuelucomeLOMEDiff = 0.0;
	private Double biofuelfameLOMEDiff = 0.0;
	
	private Double hsfoMALTA = 0.0;
	private Double mgoMALTA = 0.0;
	private Double lsmgoMALTA = 0.0;
	private Double mopsMALTA = 0.0;
	private Double vlsfoMALTA = 0.0;
	private Double biofuelMALTA = 0.0;
	private Double biofuelucomeMALTA = 0.0;
	private Double biofuelfameMALTA = 0.0;
	
	private Double hsfoMALTADiff = 0.0;
	private Double mgoMALTADiff = 0.0;
	private Double lsmgoMALTADiff = 0.0;
	private Double mopsMALTADiff = 0.0;
	private Double mopsMALTAPrevValue = 0.0;
	private Double vlsfoMALTADiff = 0.0;
	private Double biofuelMALTADiff = 0.0;
	private Double biofuelucomeMALTADiff = 0.0;
	private Double biofuelfameMALTADiff = 0.0;
	
	private Double hsfoPIRAE = 0.0;
	private Double mgoPIRAE = 0.0;
	private Double lsmgoPIRAE = 0.0;
	private Double mopsPIRAE = 0.0;
	private Double vlsfoPIRAE = 0.0;
	private Double biofuelPIRAE = 0.0;
	private Double biofuelucomePIRAE = 0.0;
	private Double biofuelfamePIRAE = 0.0;
	
	private Double hsfoPIRAEDiff = 0.0;
	private Double mgoPIRAEDiff = 0.0;
	private Double lsmgoPIRAEDiff = 0.0;
	private Double mopsPIRAEDiff = 0.0;
	private Double mopsPIRAEPrevValue = 0.0;
	private Double vlsfoPIRAEDiff = 0.0;
	private Double biofuelPIRAEDiff = 0.0;
	private Double biofuelucomePIRAEDiff = 0.0;
	private Double biofuelfamePIRAEDiff = 0.0;
	
	private Double hsfoROTT = 0.0;
	private Double mgoROTT = 0.0;
	private Double lsmgoROTT = 0.0;
	private Double mopsROTT = 0.0;
	private Double vlsfoROTT = 0.0;
	private Double biofuelROTT = 0.0;
	private Double biofuelucomeROTT = 0.0;
	private Double biofuelfameROTT = 0.0;
	
	private Double hsfoROTTDiff = 0.0;
	private Double mgoROTTDiff = 0.0;
	private Double lsmgoROTTDiff = 0.0;
	private Double mopsROTTDiff = 0.0;
	private Double mopsROTTPrevValue = 0.0;
	private Double vlsfoROTTDiff = 0.0;
	private Double biofuelROTTDiff = 0.0;
	private Double biofuelucomeROTTDiff = 0.0;
	private Double biofuelfameROTTDiff = 0.0;
	
	private Double hsfoPETERS = 0.0;
	private Double mgoPETERS = 0.0;
	private Double lsmgoPETERS = 0.0;
	private Double mopsPETERS = 0.0;
	private Double vlsfoPETERS = 0.0;
	private Double biofuelPETERS = 0.0;
	private Double biofuelucomePETERS = 0.0;
	private Double biofuelfamePETERS = 0.0;
	
	private Double hsfoPETERSDiff = 0.0;
	private Double mgoPETERSDiff = 0.0;
	private Double lsmgoPETERSDiff = 0.0;
	private Double mopsPETERSDiff = 0.0;
	private Double mopsPETERSPrevValue = 0.0;
	private Double vlsfoPETERSDiff = 0.0;
	private Double biofuelPETERSDiff = 0.0;
	private Double biofuelucomePETERSDiff = 0.0;
	private Double biofuelfamePETERSDiff = 0.0;
	
	private Double hsfoFOBMED = 0.0;
	private Double mgoFOBMED = 0.0;
	private Double lsmgoFOBMED = 0.0;
	private Double mopsFOBMED = 0.0;
	private Double vlsfoFOBMED = 0.0;
	private Double biofuelFOBMED = 0.0;
	private Double biofuelucomeFOBMED = 0.0;
	private Double biofuelfameFOBMED = 0.0;
	
	private Double hsfoFOBMEDDiff = 0.0;
	private Double mgoFOBMEDDiff = 0.0;
	private Double lsmgoFOBMEDDiff = 0.0;
	private Double mopsFOBMEDDiff = 0.0;
	private Double mopsFOBMEDPrevValue = 0.0;
	private Double vlsfoFOBMEDDiff = 0.0;
	private Double biofuelFOBMEDDiff = 0.0;
	private Double biofuelucomeFOBMEDDiff = 0.0;
	private Double biofuelfameFOBMEDDiff = 0.0;
	
	
	
	public Double getHsfoFOBMED() {
		return hsfoFOBMED;
	}

	public void setHsfoFOBMED(Double hsfoFOBMED) {
		this.hsfoFOBMED = hsfoFOBMED;
	}

	public Double getMgoFOBMED() {
		return mgoFOBMED;
	}

	public void setMgoFOBMED(Double mgoFOBMED) {
		this.mgoFOBMED = mgoFOBMED;
	}

	public Double getLsmgoFOBMED() {
		return lsmgoFOBMED;
	}

	public void setLsmgoFOBMED(Double lsmgoFOBMED) {
		this.lsmgoFOBMED = lsmgoFOBMED;
	}

	public Double getMopsFOBMED() {
		return mopsFOBMED;
	}

	public void setMopsFOBMED(Double mopsFOBMED) {
		this.mopsFOBMED = mopsFOBMED;
	}

	public Double getVlsfoFOBMED() {
		return vlsfoFOBMED;
	}

	public void setVlsfoFOBMED(Double vlsfoFOBMED) {
		this.vlsfoFOBMED = vlsfoFOBMED;
	}

	public Double getBiofuelFOBMED() {
		return biofuelFOBMED;
	}

	public void setBiofuelFOBMED(Double biofuelFOBMED) {
		this.biofuelFOBMED = biofuelFOBMED;
	}

	public Double getBiofuelucomeFOBMED() {
		return biofuelucomeFOBMED;
	}

	public void setBiofuelucomeFOBMED(Double biofuelucomeFOBMED) {
		this.biofuelucomeFOBMED = biofuelucomeFOBMED;
	}

	public Double getBiofuelfameFOBMED() {
		return biofuelfameFOBMED;
	}

	public void setBiofuelfameFOBMED(Double biofuelfameFOBMED) {
		this.biofuelfameFOBMED = biofuelfameFOBMED;
	}

	public Double getHsfoFOBMEDDiff() {
		return hsfoFOBMEDDiff;
	}

	public void setHsfoFOBMEDDiff(Double hsfoFOBMEDDiff) {
		this.hsfoFOBMEDDiff = hsfoFOBMEDDiff;
	}

	public Double getMgoFOBMEDDiff() {
		return mgoFOBMEDDiff;
	}

	public void setMgoFOBMEDDiff(Double mgoFOBMEDDiff) {
		this.mgoFOBMEDDiff = mgoFOBMEDDiff;
	}

	public Double getLsmgoFOBMEDDiff() {
		return lsmgoFOBMEDDiff;
	}

	public void setLsmgoFOBMEDDiff(Double lsmgoFOBMEDDiff) {
		this.lsmgoFOBMEDDiff = lsmgoFOBMEDDiff;
	}

	public Double getMopsFOBMEDDiff() {
		return mopsFOBMEDDiff;
	}

	public void setMopsFOBMEDDiff(Double mopsFOBMEDDiff) {
		this.mopsFOBMEDDiff = mopsFOBMEDDiff;
	}

	public Double getMopsFOBMEDPrevValue() {
		return mopsFOBMEDPrevValue;
	}

	public void setMopsFOBMEDPrevValue(Double mopsFOBMEDPrevValue) {
		this.mopsFOBMEDPrevValue = mopsFOBMEDPrevValue;
	}

	public Double getVlsfoFOBMEDDiff() {
		return vlsfoFOBMEDDiff;
	}

	public void setVlsfoFOBMEDDiff(Double vlsfoFOBMEDDiff) {
		this.vlsfoFOBMEDDiff = vlsfoFOBMEDDiff;
	}

	public Double getBiofuelFOBMEDDiff() {
		return biofuelFOBMEDDiff;
	}

	public void setBiofuelFOBMEDDiff(Double biofuelFOBMEDDiff) {
		this.biofuelFOBMEDDiff = biofuelFOBMEDDiff;
	}

	public Double getBiofuelucomeFOBMEDDiff() {
		return biofuelucomeFOBMEDDiff;
	}

	public void setBiofuelucomeFOBMEDDiff(Double biofuelucomeFOBMEDDiff) {
		this.biofuelucomeFOBMEDDiff = biofuelucomeFOBMEDDiff;
	}

	public Double getBiofuelfameFOBMEDDiff() {
		return biofuelfameFOBMEDDiff;
	}

	public void setBiofuelfameFOBMEDDiff(Double biofuelfameFOBMEDDiff) {
		this.biofuelfameFOBMEDDiff = biofuelfameFOBMEDDiff;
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

	public Double getHsfoANTWER() {
		return hsfoANTWER;
	}

	public void setHsfoANTWER(Double hsfoANTWER) {
		this.hsfoANTWER = hsfoANTWER;
	}

	public Double getMgoANTWER() {
		return mgoANTWER;
	}

	public void setMgoANTWER(Double mgoANTWER) {
		this.mgoANTWER = mgoANTWER;
	}

	public Double getLsmgoANTWER() {
		return lsmgoANTWER;
	}

	public void setLsmgoANTWER(Double lsmgoANTWER) {
		this.lsmgoANTWER = lsmgoANTWER;
	}

	public Double getMopsANTWER() {
		return mopsANTWER;
	}

	public void setMopsANTWER(Double mopsANTWER) {
		this.mopsANTWER = mopsANTWER;
	}

	public Double getVlsfoANTWER() {
		return vlsfoANTWER;
	}

	public void setVlsfoANTWER(Double vlsfoANTWER) {
		this.vlsfoANTWER = vlsfoANTWER;
	}

	public Double getBiofuelANTWER() {
		return biofuelANTWER;
	}

	public void setBiofuelANTWER(Double biofuelANTWER) {
		this.biofuelANTWER = biofuelANTWER;
	}

	public Double getBiofuelucomeANTWER() {
		return biofuelucomeANTWER;
	}

	public void setBiofuelucomeANTWER(Double biofuelucomeANTWER) {
		this.biofuelucomeANTWER = biofuelucomeANTWER;
	}

	public Double getBiofuelfameANTWER() {
		return biofuelfameANTWER;
	}

	public void setBiofuelfameANTWER(Double biofuelfameANTWER) {
		this.biofuelfameANTWER = biofuelfameANTWER;
	}

	public Double getHsfoANTWERDiff() {
		return hsfoANTWERDiff;
	}

	public void setHsfoANTWERDiff(Double hsfoANTWERDiff) {
		this.hsfoANTWERDiff = hsfoANTWERDiff;
	}

	public Double getMgoANTWERDiff() {
		return mgoANTWERDiff;
	}

	public void setMgoANTWERDiff(Double mgoANTWERDiff) {
		this.mgoANTWERDiff = mgoANTWERDiff;
	}

	public Double getLsmgoANTWERDiff() {
		return lsmgoANTWERDiff;
	}

	public void setLsmgoANTWERDiff(Double lsmgoANTWERDiff) {
		this.lsmgoANTWERDiff = lsmgoANTWERDiff;
	}

	public Double getMopsANTWERDiff() {
		return mopsANTWERDiff;
	}

	public void setMopsANTWERDiff(Double mopsANTWERDiff) {
		this.mopsANTWERDiff = mopsANTWERDiff;
	}

	public Double getMopsANTWERPrevValue() {
		return mopsANTWERPrevValue;
	}

	public void setMopsANTWERPrevValue(Double mopsANTWERPrevValue) {
		this.mopsANTWERPrevValue = mopsANTWERPrevValue;
	}

	public Double getVlsfoANTWERDiff() {
		return vlsfoANTWERDiff;
	}

	public void setVlsfoANTWERDiff(Double vlsfoANTWERDiff) {
		this.vlsfoANTWERDiff = vlsfoANTWERDiff;
	}

	public Double getBiofuelANTWERDiff() {
		return biofuelANTWERDiff;
	}

	public void setBiofuelANTWERDiff(Double biofuelANTWERDiff) {
		this.biofuelANTWERDiff = biofuelANTWERDiff;
	}

	public Double getBiofuelucomeANTWERDiff() {
		return biofuelucomeANTWERDiff;
	}

	public void setBiofuelucomeANTWERDiff(Double biofuelucomeANTWERDiff) {
		this.biofuelucomeANTWERDiff = biofuelucomeANTWERDiff;
	}

	public Double getBiofuelfameANTWERDiff() {
		return biofuelfameANTWERDiff;
	}

	public void setBiofuelfameANTWERDiff(Double biofuelfameANTWERDiff) {
		this.biofuelfameANTWERDiff = biofuelfameANTWERDiff;
	}

	public Double getHsfoDUNKI() {
		return hsfoDUNKI;
	}

	public void setHsfoDUNKI(Double hsfoDUNKI) {
		this.hsfoDUNKI = hsfoDUNKI;
	}

	public Double getMgoDUNKI() {
		return mgoDUNKI;
	}

	public void setMgoDUNKI(Double mgoDUNKI) {
		this.mgoDUNKI = mgoDUNKI;
	}

	public Double getLsmgoDUNKI() {
		return lsmgoDUNKI;
	}

	public void setLsmgoDUNKI(Double lsmgoDUNKI) {
		this.lsmgoDUNKI = lsmgoDUNKI;
	}

	public Double getMopsDUNKI() {
		return mopsDUNKI;
	}

	public void setMopsDUNKI(Double mopsDUNKI) {
		this.mopsDUNKI = mopsDUNKI;
	}

	public Double getVlsfoDUNKI() {
		return vlsfoDUNKI;
	}

	public void setVlsfoDUNKI(Double vlsfoDUNKI) {
		this.vlsfoDUNKI = vlsfoDUNKI;
	}

	public Double getBiofuelDUNKI() {
		return biofuelDUNKI;
	}

	public void setBiofuelDUNKI(Double biofuelDUNKI) {
		this.biofuelDUNKI = biofuelDUNKI;
	}

	public Double getBiofuelucomeDUNKI() {
		return biofuelucomeDUNKI;
	}

	public void setBiofuelucomeDUNKI(Double biofuelucomeDUNKI) {
		this.biofuelucomeDUNKI = biofuelucomeDUNKI;
	}

	public Double getBiofuelfameDUNKI() {
		return biofuelfameDUNKI;
	}

	public void setBiofuelfameDUNKI(Double biofuelfameDUNKI) {
		this.biofuelfameDUNKI = biofuelfameDUNKI;
	}

	public Double getHsfoDUNKIDiff() {
		return hsfoDUNKIDiff;
	}

	public void setHsfoDUNKIDiff(Double hsfoDUNKIDiff) {
		this.hsfoDUNKIDiff = hsfoDUNKIDiff;
	}

	public Double getMgoDUNKIDiff() {
		return mgoDUNKIDiff;
	}

	public void setMgoDUNKIDiff(Double mgoDUNKIDiff) {
		this.mgoDUNKIDiff = mgoDUNKIDiff;
	}

	public Double getLsmgoDUNKIDiff() {
		return lsmgoDUNKIDiff;
	}

	public void setLsmgoDUNKIDiff(Double lsmgoDUNKIDiff) {
		this.lsmgoDUNKIDiff = lsmgoDUNKIDiff;
	}

	public Double getMopsDUNKIDiff() {
		return mopsDUNKIDiff;
	}

	public void setMopsDUNKIDiff(Double mopsDUNKIDiff) {
		this.mopsDUNKIDiff = mopsDUNKIDiff;
	}

	public Double getMopsDUNKIPrevValue() {
		return mopsDUNKIPrevValue;
	}

	public void setMopsDUNKIPrevValue(Double mopsDUNKIPrevValue) {
		this.mopsDUNKIPrevValue = mopsDUNKIPrevValue;
	}

	public Double getVlsfoDUNKIDiff() {
		return vlsfoDUNKIDiff;
	}

	public void setVlsfoDUNKIDiff(Double vlsfoDUNKIDiff) {
		this.vlsfoDUNKIDiff = vlsfoDUNKIDiff;
	}

	public Double getBiofuelDUNKIDiff() {
		return biofuelDUNKIDiff;
	}

	public void setBiofuelDUNKIDiff(Double biofuelDUNKIDiff) {
		this.biofuelDUNKIDiff = biofuelDUNKIDiff;
	}

	public Double getBiofuelucomeDUNKIDiff() {
		return biofuelucomeDUNKIDiff;
	}

	public void setBiofuelucomeDUNKIDiff(Double biofuelucomeDUNKIDiff) {
		this.biofuelucomeDUNKIDiff = biofuelucomeDUNKIDiff;
	}

	public Double getBiofuelfameDUNKIDiff() {
		return biofuelfameDUNKIDiff;
	}

	public void setBiofuelfameDUNKIDiff(Double biofuelfameDUNKIDiff) {
		this.biofuelfameDUNKIDiff = biofuelfameDUNKIDiff;
	}

	public Double getHsfoDURB() {
		return hsfoDURB;
	}

	public void setHsfoDURB(Double hsfoDURB) {
		this.hsfoDURB = hsfoDURB;
	}

	public Double getMgoDURB() {
		return mgoDURB;
	}

	public void setMgoDURB(Double mgoDURB) {
		this.mgoDURB = mgoDURB;
	}

	public Double getLsmgoDURB() {
		return lsmgoDURB;
	}

	public void setLsmgoDURB(Double lsmgoDURB) {
		this.lsmgoDURB = lsmgoDURB;
	}

	public Double getMopsDURB() {
		return mopsDURB;
	}

	public void setMopsDURB(Double mopsDURB) {
		this.mopsDURB = mopsDURB;
	}

	public Double getVlsfoDURB() {
		return vlsfoDURB;
	}

	public void setVlsfoDURB(Double vlsfoDURB) {
		this.vlsfoDURB = vlsfoDURB;
	}

	public Double getBiofuelDURB() {
		return biofuelDURB;
	}

	public void setBiofuelDURB(Double biofuelDURB) {
		this.biofuelDURB = biofuelDURB;
	}

	public Double getBiofuelucomeDURB() {
		return biofuelucomeDURB;
	}

	public void setBiofuelucomeDURB(Double biofuelucomeDURB) {
		this.biofuelucomeDURB = biofuelucomeDURB;
	}

	public Double getBiofuelfameDURB() {
		return biofuelfameDURB;
	}

	public void setBiofuelfameDURB(Double biofuelfameDURB) {
		this.biofuelfameDURB = biofuelfameDURB;
	}

	public Double getHsfoDURBDiff() {
		return hsfoDURBDiff;
	}

	public void setHsfoDURBDiff(Double hsfoDURBDiff) {
		this.hsfoDURBDiff = hsfoDURBDiff;
	}

	public Double getMgoDURBDiff() {
		return mgoDURBDiff;
	}

	public void setMgoDURBDiff(Double mgoDURBDiff) {
		this.mgoDURBDiff = mgoDURBDiff;
	}

	public Double getLsmgoDURBDiff() {
		return lsmgoDURBDiff;
	}

	public void setLsmgoDURBDiff(Double lsmgoDURBDiff) {
		this.lsmgoDURBDiff = lsmgoDURBDiff;
	}

	public Double getMopsDURBDiff() {
		return mopsDURBDiff;
	}

	public void setMopsDURBDiff(Double mopsDURBDiff) {
		this.mopsDURBDiff = mopsDURBDiff;
	}

	public Double getMopsDURBPrevValue() {
		return mopsDURBPrevValue;
	}

	public void setMopsDURBPrevValue(Double mopsDURBPrevValue) {
		this.mopsDURBPrevValue = mopsDURBPrevValue;
	}

	public Double getVlsfoDURBDiff() {
		return vlsfoDURBDiff;
	}

	public void setVlsfoDURBDiff(Double vlsfoDURBDiff) {
		this.vlsfoDURBDiff = vlsfoDURBDiff;
	}

	public Double getBiofuelDURBDiff() {
		return biofuelDURBDiff;
	}

	public void setBiofuelDURBDiff(Double biofuelDURBDiff) {
		this.biofuelDURBDiff = biofuelDURBDiff;
	}

	public Double getBiofuelucomeDURBDiff() {
		return biofuelucomeDURBDiff;
	}

	public void setBiofuelucomeDURBDiff(Double biofuelucomeDURBDiff) {
		this.biofuelucomeDURBDiff = biofuelucomeDURBDiff;
	}

	public Double getBiofuelfameDURBDiff() {
		return biofuelfameDURBDiff;
	}

	public void setBiofuelfameDURBDiff(Double biofuelfameDURBDiff) {
		this.biofuelfameDURBDiff = biofuelfameDURBDiff;
	}

	public Double getHsfoGOTHEN() {
		return hsfoGOTHEN;
	}

	public void setHsfoGOTHEN(Double hsfoGOTHEN) {
		this.hsfoGOTHEN = hsfoGOTHEN;
	}

	public Double getMgoGOTHEN() {
		return mgoGOTHEN;
	}

	public void setMgoGOTHEN(Double mgoGOTHEN) {
		this.mgoGOTHEN = mgoGOTHEN;
	}

	public Double getLsmgoGOTHEN() {
		return lsmgoGOTHEN;
	}

	public void setLsmgoGOTHEN(Double lsmgoGOTHEN) {
		this.lsmgoGOTHEN = lsmgoGOTHEN;
	}

	public Double getMopsGOTHEN() {
		return mopsGOTHEN;
	}

	public void setMopsGOTHEN(Double mopsGOTHEN) {
		this.mopsGOTHEN = mopsGOTHEN;
	}

	public Double getVlsfoGOTHEN() {
		return vlsfoGOTHEN;
	}

	public void setVlsfoGOTHEN(Double vlsfoGOTHEN) {
		this.vlsfoGOTHEN = vlsfoGOTHEN;
	}

	public Double getBiofuelGOTHEN() {
		return biofuelGOTHEN;
	}

	public void setBiofuelGOTHEN(Double biofuelGOTHEN) {
		this.biofuelGOTHEN = biofuelGOTHEN;
	}

	public Double getBiofuelucomeGOTHEN() {
		return biofuelucomeGOTHEN;
	}

	public void setBiofuelucomeGOTHEN(Double biofuelucomeGOTHEN) {
		this.biofuelucomeGOTHEN = biofuelucomeGOTHEN;
	}

	public Double getBiofuelfameGOTHEN() {
		return biofuelfameGOTHEN;
	}

	public void setBiofuelfameGOTHEN(Double biofuelfameGOTHEN) {
		this.biofuelfameGOTHEN = biofuelfameGOTHEN;
	}

	public Double getHsfoGOTHENDiff() {
		return hsfoGOTHENDiff;
	}

	public void setHsfoGOTHENDiff(Double hsfoGOTHENDiff) {
		this.hsfoGOTHENDiff = hsfoGOTHENDiff;
	}

	public Double getMgoGOTHENDiff() {
		return mgoGOTHENDiff;
	}

	public void setMgoGOTHENDiff(Double mgoGOTHENDiff) {
		this.mgoGOTHENDiff = mgoGOTHENDiff;
	}

	public Double getLsmgoGOTHENDiff() {
		return lsmgoGOTHENDiff;
	}

	public void setLsmgoGOTHENDiff(Double lsmgoGOTHENDiff) {
		this.lsmgoGOTHENDiff = lsmgoGOTHENDiff;
	}

	public Double getMopsGOTHENDiff() {
		return mopsGOTHENDiff;
	}

	public void setMopsGOTHENDiff(Double mopsGOTHENDiff) {
		this.mopsGOTHENDiff = mopsGOTHENDiff;
	}

	public Double getMopsGOTHENPrevValue() {
		return mopsGOTHENPrevValue;
	}

	public void setMopsGOTHENPrevValue(Double mopsGOTHENPrevValue) {
		this.mopsGOTHENPrevValue = mopsGOTHENPrevValue;
	}

	public Double getVlsfoGOTHENDiff() {
		return vlsfoGOTHENDiff;
	}

	public void setVlsfoGOTHENDiff(Double vlsfoGOTHENDiff) {
		this.vlsfoGOTHENDiff = vlsfoGOTHENDiff;
	}

	public Double getBiofuelGOTHENDiff() {
		return biofuelGOTHENDiff;
	}

	public void setBiofuelGOTHENDiff(Double biofuelGOTHENDiff) {
		this.biofuelGOTHENDiff = biofuelGOTHENDiff;
	}

	public Double getBiofuelucomeGOTHENDiff() {
		return biofuelucomeGOTHENDiff;
	}

	public void setBiofuelucomeGOTHENDiff(Double biofuelucomeGOTHENDiff) {
		this.biofuelucomeGOTHENDiff = biofuelucomeGOTHENDiff;
	}

	public Double getBiofuelfameGOTHENDiff() {
		return biofuelfameGOTHENDiff;
	}

	public void setBiofuelfameGOTHENDiff(Double biofuelfameGOTHENDiff) {
		this.biofuelfameGOTHENDiff = biofuelfameGOTHENDiff;
	}

	public Double getHsfoGDANSK() {
		return hsfoGDANSK;
	}

	public void setHsfoGDANSK(Double hsfoGDANSK) {
		this.hsfoGDANSK = hsfoGDANSK;
	}

	public Double getMgoGDANSK() {
		return mgoGDANSK;
	}

	public void setMgoGDANSK(Double mgoGDANSK) {
		this.mgoGDANSK = mgoGDANSK;
	}

	public Double getLsmgoGDANSK() {
		return lsmgoGDANSK;
	}

	public void setLsmgoGDANSK(Double lsmgoGDANSK) {
		this.lsmgoGDANSK = lsmgoGDANSK;
	}

	public Double getMopsGDANSK() {
		return mopsGDANSK;
	}

	public void setMopsGDANSK(Double mopsGDANSK) {
		this.mopsGDANSK = mopsGDANSK;
	}

	public Double getVlsfoGDANSK() {
		return vlsfoGDANSK;
	}

	public void setVlsfoGDANSK(Double vlsfoGDANSK) {
		this.vlsfoGDANSK = vlsfoGDANSK;
	}

	public Double getBiofuelGDANSK() {
		return biofuelGDANSK;
	}

	public void setBiofuelGDANSK(Double biofuelGDANSK) {
		this.biofuelGDANSK = biofuelGDANSK;
	}

	public Double getBiofuelucomeGDANSK() {
		return biofuelucomeGDANSK;
	}

	public void setBiofuelucomeGDANSK(Double biofuelucomeGDANSK) {
		this.biofuelucomeGDANSK = biofuelucomeGDANSK;
	}

	public Double getBiofuelfameGDANSK() {
		return biofuelfameGDANSK;
	}

	public void setBiofuelfameGDANSK(Double biofuelfameGDANSK) {
		this.biofuelfameGDANSK = biofuelfameGDANSK;
	}

	public Double getHsfoGDANSKDiff() {
		return hsfoGDANSKDiff;
	}

	public void setHsfoGDANSKDiff(Double hsfoGDANSKDiff) {
		this.hsfoGDANSKDiff = hsfoGDANSKDiff;
	}

	public Double getMgoGDANSKDiff() {
		return mgoGDANSKDiff;
	}

	public void setMgoGDANSKDiff(Double mgoGDANSKDiff) {
		this.mgoGDANSKDiff = mgoGDANSKDiff;
	}

	public Double getLsmgoGDANSKDiff() {
		return lsmgoGDANSKDiff;
	}

	public void setLsmgoGDANSKDiff(Double lsmgoGDANSKDiff) {
		this.lsmgoGDANSKDiff = lsmgoGDANSKDiff;
	}

	public Double getMopsGDANSKDiff() {
		return mopsGDANSKDiff;
	}

	public void setMopsGDANSKDiff(Double mopsGDANSKDiff) {
		this.mopsGDANSKDiff = mopsGDANSKDiff;
	}

	public Double getMopsGDANSKPrevValue() {
		return mopsGDANSKPrevValue;
	}

	public void setMopsGDANSKPrevValue(Double mopsGDANSKPrevValue) {
		this.mopsGDANSKPrevValue = mopsGDANSKPrevValue;
	}

	public Double getVlsfoGDANSKDiff() {
		return vlsfoGDANSKDiff;
	}

	public void setVlsfoGDANSKDiff(Double vlsfoGDANSKDiff) {
		this.vlsfoGDANSKDiff = vlsfoGDANSKDiff;
	}

	public Double getBiofuelGDANSKDiff() {
		return biofuelGDANSKDiff;
	}

	public void setBiofuelGDANSKDiff(Double biofuelGDANSKDiff) {
		this.biofuelGDANSKDiff = biofuelGDANSKDiff;
	}

	public Double getBiofuelucomeGDANSKDiff() {
		return biofuelucomeGDANSKDiff;
	}

	public void setBiofuelucomeGDANSKDiff(Double biofuelucomeGDANSKDiff) {
		this.biofuelucomeGDANSKDiff = biofuelucomeGDANSKDiff;
	}

	public Double getBiofuelfameGDANSKDiff() {
		return biofuelfameGDANSKDiff;
	}

	public void setBiofuelfameGDANSKDiff(Double biofuelfameGDANSKDiff) {
		this.biofuelfameGDANSKDiff = biofuelfameGDANSKDiff;
	}

	public Double getHsfoHAMBU() {
		return hsfoHAMBU;
	}

	public void setHsfoHAMBU(Double hsfoHAMBU) {
		this.hsfoHAMBU = hsfoHAMBU;
	}

	public Double getMgoHAMBU() {
		return mgoHAMBU;
	}

	public void setMgoHAMBU(Double mgoHAMBU) {
		this.mgoHAMBU = mgoHAMBU;
	}

	public Double getLsmgoHAMBU() {
		return lsmgoHAMBU;
	}

	public void setLsmgoHAMBU(Double lsmgoHAMBU) {
		this.lsmgoHAMBU = lsmgoHAMBU;
	}

	public Double getMopsHAMBU() {
		return mopsHAMBU;
	}

	public void setMopsHAMBU(Double mopsHAMBU) {
		this.mopsHAMBU = mopsHAMBU;
	}

	public Double getVlsfoHAMBU() {
		return vlsfoHAMBU;
	}

	public void setVlsfoHAMBU(Double vlsfoHAMBU) {
		this.vlsfoHAMBU = vlsfoHAMBU;
	}

	public Double getBiofuelHAMBU() {
		return biofuelHAMBU;
	}

	public void setBiofuelHAMBU(Double biofuelHAMBU) {
		this.biofuelHAMBU = biofuelHAMBU;
	}

	public Double getBiofuelucomeHAMBU() {
		return biofuelucomeHAMBU;
	}

	public void setBiofuelucomeHAMBU(Double biofuelucomeHAMBU) {
		this.biofuelucomeHAMBU = biofuelucomeHAMBU;
	}

	public Double getBiofuelfameHAMBU() {
		return biofuelfameHAMBU;
	}

	public void setBiofuelfameHAMBU(Double biofuelfameHAMBU) {
		this.biofuelfameHAMBU = biofuelfameHAMBU;
	}

	public Double getHsfoHAMBUDiff() {
		return hsfoHAMBUDiff;
	}

	public void setHsfoHAMBUDiff(Double hsfoHAMBUDiff) {
		this.hsfoHAMBUDiff = hsfoHAMBUDiff;
	}

	public Double getMgoHAMBUDiff() {
		return mgoHAMBUDiff;
	}

	public void setMgoHAMBUDiff(Double mgoHAMBUDiff) {
		this.mgoHAMBUDiff = mgoHAMBUDiff;
	}

	public Double getLsmgoHAMBUDiff() {
		return lsmgoHAMBUDiff;
	}

	public void setLsmgoHAMBUDiff(Double lsmgoHAMBUDiff) {
		this.lsmgoHAMBUDiff = lsmgoHAMBUDiff;
	}

	public Double getMopsHAMBUDiff() {
		return mopsHAMBUDiff;
	}

	public void setMopsHAMBUDiff(Double mopsHAMBUDiff) {
		this.mopsHAMBUDiff = mopsHAMBUDiff;
	}

	public Double getMopsHAMBUPrevValue() {
		return mopsHAMBUPrevValue;
	}

	public void setMopsHAMBUPrevValue(Double mopsHAMBUPrevValue) {
		this.mopsHAMBUPrevValue = mopsHAMBUPrevValue;
	}

	public Double getVlsfoHAMBUDiff() {
		return vlsfoHAMBUDiff;
	}

	public void setVlsfoHAMBUDiff(Double vlsfoHAMBUDiff) {
		this.vlsfoHAMBUDiff = vlsfoHAMBUDiff;
	}

	public Double getBiofuelHAMBUDiff() {
		return biofuelHAMBUDiff;
	}

	public void setBiofuelHAMBUDiff(Double biofuelHAMBUDiff) {
		this.biofuelHAMBUDiff = biofuelHAMBUDiff;
	}

	public Double getBiofuelucomeHAMBUDiff() {
		return biofuelucomeHAMBUDiff;
	}

	public void setBiofuelucomeHAMBUDiff(Double biofuelucomeHAMBUDiff) {
		this.biofuelucomeHAMBUDiff = biofuelucomeHAMBUDiff;
	}

	public Double getBiofuelfameHAMBUDiff() {
		return biofuelfameHAMBUDiff;
	}

	public void setBiofuelfameHAMBUDiff(Double biofuelfameHAMBUDiff) {
		this.biofuelfameHAMBUDiff = biofuelfameHAMBUDiff;
	}

	public Double getHsfoISTAN() {
		return hsfoISTAN;
	}

	public void setHsfoISTAN(Double hsfoISTAN) {
		this.hsfoISTAN = hsfoISTAN;
	}

	public Double getMgoISTAN() {
		return mgoISTAN;
	}

	public void setMgoISTAN(Double mgoISTAN) {
		this.mgoISTAN = mgoISTAN;
	}

	public Double getLsmgoISTAN() {
		return lsmgoISTAN;
	}

	public void setLsmgoISTAN(Double lsmgoISTAN) {
		this.lsmgoISTAN = lsmgoISTAN;
	}

	public Double getMopsISTAN() {
		return mopsISTAN;
	}

	public void setMopsISTAN(Double mopsISTAN) {
		this.mopsISTAN = mopsISTAN;
	}

	public Double getVlsfoISTAN() {
		return vlsfoISTAN;
	}

	public void setVlsfoISTAN(Double vlsfoISTAN) {
		this.vlsfoISTAN = vlsfoISTAN;
	}

	public Double getBiofuelISTAN() {
		return biofuelISTAN;
	}

	public void setBiofuelISTAN(Double biofuelISTAN) {
		this.biofuelISTAN = biofuelISTAN;
	}

	public Double getBiofuelucomeISTAN() {
		return biofuelucomeISTAN;
	}

	public void setBiofuelucomeISTAN(Double biofuelucomeISTAN) {
		this.biofuelucomeISTAN = biofuelucomeISTAN;
	}

	public Double getBiofuelfameISTAN() {
		return biofuelfameISTAN;
	}

	public void setBiofuelfameISTAN(Double biofuelfameISTAN) {
		this.biofuelfameISTAN = biofuelfameISTAN;
	}

	public Double getHsfoISTANDiff() {
		return hsfoISTANDiff;
	}

	public void setHsfoISTANDiff(Double hsfoISTANDiff) {
		this.hsfoISTANDiff = hsfoISTANDiff;
	}

	public Double getMgoISTANDiff() {
		return mgoISTANDiff;
	}

	public void setMgoISTANDiff(Double mgoISTANDiff) {
		this.mgoISTANDiff = mgoISTANDiff;
	}

	public Double getLsmgoISTANDiff() {
		return lsmgoISTANDiff;
	}

	public void setLsmgoISTANDiff(Double lsmgoISTANDiff) {
		this.lsmgoISTANDiff = lsmgoISTANDiff;
	}

	public Double getMopsISTANDiff() {
		return mopsISTANDiff;
	}

	public void setMopsISTANDiff(Double mopsISTANDiff) {
		this.mopsISTANDiff = mopsISTANDiff;
	}

	public Double getMopsISTANPrevValue() {
		return mopsISTANPrevValue;
	}

	public void setMopsISTANPrevValue(Double mopsISTANPrevValue) {
		this.mopsISTANPrevValue = mopsISTANPrevValue;
	}

	public Double getVlsfoISTANDiff() {
		return vlsfoISTANDiff;
	}

	public void setVlsfoISTANDiff(Double vlsfoISTANDiff) {
		this.vlsfoISTANDiff = vlsfoISTANDiff;
	}

	public Double getBiofuelISTANDiff() {
		return biofuelISTANDiff;
	}

	public void setBiofuelISTANDiff(Double biofuelISTANDiff) {
		this.biofuelISTANDiff = biofuelISTANDiff;
	}

	public Double getBiofuelucomeISTANDiff() {
		return biofuelucomeISTANDiff;
	}

	public void setBiofuelucomeISTANDiff(Double biofuelucomeISTANDiff) {
		this.biofuelucomeISTANDiff = biofuelucomeISTANDiff;
	}

	public Double getBiofuelfameISTANDiff() {
		return biofuelfameISTANDiff;
	}

	public void setBiofuelfameISTANDiff(Double biofuelfameISTANDiff) {
		this.biofuelfameISTANDiff = biofuelfameISTANDiff;
	}

	public Double getHsfoLASPAL() {
		return hsfoLASPAL;
	}

	public void setHsfoLASPAL(Double hsfoLASPAL) {
		this.hsfoLASPAL = hsfoLASPAL;
	}

	public Double getMgoLASPAL() {
		return mgoLASPAL;
	}

	public void setMgoLASPAL(Double mgoLASPAL) {
		this.mgoLASPAL = mgoLASPAL;
	}

	public Double getLsmgoLASPAL() {
		return lsmgoLASPAL;
	}

	public void setLsmgoLASPAL(Double lsmgoLASPAL) {
		this.lsmgoLASPAL = lsmgoLASPAL;
	}

	public Double getMopsLASPAL() {
		return mopsLASPAL;
	}

	public void setMopsLASPAL(Double mopsLASPAL) {
		this.mopsLASPAL = mopsLASPAL;
	}

	public Double getVlsfoLASPAL() {
		return vlsfoLASPAL;
	}

	public void setVlsfoLASPAL(Double vlsfoLASPAL) {
		this.vlsfoLASPAL = vlsfoLASPAL;
	}

	public Double getBiofuelLASPAL() {
		return biofuelLASPAL;
	}

	public void setBiofuelLASPAL(Double biofuelLASPAL) {
		this.biofuelLASPAL = biofuelLASPAL;
	}

	public Double getBiofuelucomeLASPAL() {
		return biofuelucomeLASPAL;
	}

	public void setBiofuelucomeLASPAL(Double biofuelucomeLASPAL) {
		this.biofuelucomeLASPAL = biofuelucomeLASPAL;
	}

	public Double getBiofuelfameLASPAL() {
		return biofuelfameLASPAL;
	}

	public void setBiofuelfameLASPAL(Double biofuelfameLASPAL) {
		this.biofuelfameLASPAL = biofuelfameLASPAL;
	}

	public Double getHsfoLASPALDiff() {
		return hsfoLASPALDiff;
	}

	public void setHsfoLASPALDiff(Double hsfoLASPALDiff) {
		this.hsfoLASPALDiff = hsfoLASPALDiff;
	}

	public Double getMgoLASPALDiff() {
		return mgoLASPALDiff;
	}

	public void setMgoLASPALDiff(Double mgoLASPALDiff) {
		this.mgoLASPALDiff = mgoLASPALDiff;
	}

	public Double getLsmgoLASPALDiff() {
		return lsmgoLASPALDiff;
	}

	public void setLsmgoLASPALDiff(Double lsmgoLASPALDiff) {
		this.lsmgoLASPALDiff = lsmgoLASPALDiff;
	}

	public Double getMopsLASPALDiff() {
		return mopsLASPALDiff;
	}

	public void setMopsLASPALDiff(Double mopsLASPALDiff) {
		this.mopsLASPALDiff = mopsLASPALDiff;
	}

	public Double getMopsLASPALPrevValue() {
		return mopsLASPALPrevValue;
	}

	public void setMopsLASPALPrevValue(Double mopsLASPALPrevValue) {
		this.mopsLASPALPrevValue = mopsLASPALPrevValue;
	}

	public Double getVlsfoLASPALDiff() {
		return vlsfoLASPALDiff;
	}

	public void setVlsfoLASPALDiff(Double vlsfoLASPALDiff) {
		this.vlsfoLASPALDiff = vlsfoLASPALDiff;
	}

	public Double getBiofuelLASPALDiff() {
		return biofuelLASPALDiff;
	}

	public void setBiofuelLASPALDiff(Double biofuelLASPALDiff) {
		this.biofuelLASPALDiff = biofuelLASPALDiff;
	}

	public Double getBiofuelucomeLASPALDiff() {
		return biofuelucomeLASPALDiff;
	}

	public void setBiofuelucomeLASPALDiff(Double biofuelucomeLASPALDiff) {
		this.biofuelucomeLASPALDiff = biofuelucomeLASPALDiff;
	}

	public Double getBiofuelfameLASPALDiff() {
		return biofuelfameLASPALDiff;
	}

	public void setBiofuelfameLASPALDiff(Double biofuelfameLASPALDiff) {
		this.biofuelfameLASPALDiff = biofuelfameLASPALDiff;
	}

	public Double getHsfoLISBON() {
		return hsfoLISBON;
	}

	public void setHsfoLISBON(Double hsfoLISBON) {
		this.hsfoLISBON = hsfoLISBON;
	}

	public Double getMgoLISBON() {
		return mgoLISBON;
	}

	public void setMgoLISBON(Double mgoLISBON) {
		this.mgoLISBON = mgoLISBON;
	}

	public Double getLsmgoLISBON() {
		return lsmgoLISBON;
	}

	public void setLsmgoLISBON(Double lsmgoLISBON) {
		this.lsmgoLISBON = lsmgoLISBON;
	}

	public Double getMopsLISBON() {
		return mopsLISBON;
	}

	public void setMopsLISBON(Double mopsLISBON) {
		this.mopsLISBON = mopsLISBON;
	}

	public Double getVlsfoLISBON() {
		return vlsfoLISBON;
	}

	public void setVlsfoLISBON(Double vlsfoLISBON) {
		this.vlsfoLISBON = vlsfoLISBON;
	}

	public Double getBiofuelLISBON() {
		return biofuelLISBON;
	}

	public void setBiofuelLISBON(Double biofuelLISBON) {
		this.biofuelLISBON = biofuelLISBON;
	}

	public Double getBiofuelucomeLISBON() {
		return biofuelucomeLISBON;
	}

	public void setBiofuelucomeLISBON(Double biofuelucomeLISBON) {
		this.biofuelucomeLISBON = biofuelucomeLISBON;
	}

	public Double getBiofuelfameLISBON() {
		return biofuelfameLISBON;
	}

	public void setBiofuelfameLISBON(Double biofuelfameLISBON) {
		this.biofuelfameLISBON = biofuelfameLISBON;
	}

	public Double getHsfoLISBONDiff() {
		return hsfoLISBONDiff;
	}

	public void setHsfoLISBONDiff(Double hsfoLISBONDiff) {
		this.hsfoLISBONDiff = hsfoLISBONDiff;
	}

	public Double getMgoLISBONDiff() {
		return mgoLISBONDiff;
	}

	public void setMgoLISBONDiff(Double mgoLISBONDiff) {
		this.mgoLISBONDiff = mgoLISBONDiff;
	}

	public Double getLsmgoLISBONDiff() {
		return lsmgoLISBONDiff;
	}

	public void setLsmgoLISBONDiff(Double lsmgoLISBONDiff) {
		this.lsmgoLISBONDiff = lsmgoLISBONDiff;
	}

	public Double getMopsLISBONDiff() {
		return mopsLISBONDiff;
	}

	public void setMopsLISBONDiff(Double mopsLISBONDiff) {
		this.mopsLISBONDiff = mopsLISBONDiff;
	}

	public Double getMopsLISBONPrevValue() {
		return mopsLISBONPrevValue;
	}

	public void setMopsLISBONPrevValue(Double mopsLISBONPrevValue) {
		this.mopsLISBONPrevValue = mopsLISBONPrevValue;
	}

	public Double getVlsfoLISBONDiff() {
		return vlsfoLISBONDiff;
	}

	public void setVlsfoLISBONDiff(Double vlsfoLISBONDiff) {
		this.vlsfoLISBONDiff = vlsfoLISBONDiff;
	}

	public Double getBiofuelLISBONDiff() {
		return biofuelLISBONDiff;
	}

	public void setBiofuelLISBONDiff(Double biofuelLISBONDiff) {
		this.biofuelLISBONDiff = biofuelLISBONDiff;
	}

	public Double getBiofuelucomeLISBONDiff() {
		return biofuelucomeLISBONDiff;
	}

	public void setBiofuelucomeLISBONDiff(Double biofuelucomeLISBONDiff) {
		this.biofuelucomeLISBONDiff = biofuelucomeLISBONDiff;
	}

	public Double getBiofuelfameLISBONDiff() {
		return biofuelfameLISBONDiff;
	}

	public void setBiofuelfameLISBONDiff(Double biofuelfameLISBONDiff) {
		this.biofuelfameLISBONDiff = biofuelfameLISBONDiff;
	}

	public Double getHsfoLOME() {
		return hsfoLOME;
	}

	public void setHsfoLOME(Double hsfoLOME) {
		this.hsfoLOME = hsfoLOME;
	}

	public Double getMgoLOME() {
		return mgoLOME;
	}

	public void setMgoLOME(Double mgoLOME) {
		this.mgoLOME = mgoLOME;
	}

	public Double getLsmgoLOME() {
		return lsmgoLOME;
	}

	public void setLsmgoLOME(Double lsmgoLOME) {
		this.lsmgoLOME = lsmgoLOME;
	}

	public Double getMopsLOME() {
		return mopsLOME;
	}

	public void setMopsLOME(Double mopsLOME) {
		this.mopsLOME = mopsLOME;
	}

	public Double getVlsfoLOME() {
		return vlsfoLOME;
	}

	public void setVlsfoLOME(Double vlsfoLOME) {
		this.vlsfoLOME = vlsfoLOME;
	}

	public Double getBiofuelLOME() {
		return biofuelLOME;
	}

	public void setBiofuelLOME(Double biofuelLOME) {
		this.biofuelLOME = biofuelLOME;
	}

	public Double getBiofuelucomeLOME() {
		return biofuelucomeLOME;
	}

	public void setBiofuelucomeLOME(Double biofuelucomeLOME) {
		this.biofuelucomeLOME = biofuelucomeLOME;
	}

	public Double getBiofuelfameLOME() {
		return biofuelfameLOME;
	}

	public void setBiofuelfameLOME(Double biofuelfameLOME) {
		this.biofuelfameLOME = biofuelfameLOME;
	}

	public Double getHsfoLOMEDiff() {
		return hsfoLOMEDiff;
	}

	public void setHsfoLOMEDiff(Double hsfoLOMEDiff) {
		this.hsfoLOMEDiff = hsfoLOMEDiff;
	}

	public Double getMgoLOMEDiff() {
		return mgoLOMEDiff;
	}

	public void setMgoLOMEDiff(Double mgoLOMEDiff) {
		this.mgoLOMEDiff = mgoLOMEDiff;
	}

	public Double getLsmgoLOMEDiff() {
		return lsmgoLOMEDiff;
	}

	public void setLsmgoLOMEDiff(Double lsmgoLOMEDiff) {
		this.lsmgoLOMEDiff = lsmgoLOMEDiff;
	}

	public Double getMopsLOMEDiff() {
		return mopsLOMEDiff;
	}

	public void setMopsLOMEDiff(Double mopsLOMEDiff) {
		this.mopsLOMEDiff = mopsLOMEDiff;
	}

	public Double getMopsLOMEPrevValue() {
		return mopsLOMEPrevValue;
	}

	public void setMopsLOMEPrevValue(Double mopsLOMEPrevValue) {
		this.mopsLOMEPrevValue = mopsLOMEPrevValue;
	}

	public Double getVlsfoLOMEDiff() {
		return vlsfoLOMEDiff;
	}

	public void setVlsfoLOMEDiff(Double vlsfoLOMEDiff) {
		this.vlsfoLOMEDiff = vlsfoLOMEDiff;
	}

	public Double getBiofuelLOMEDiff() {
		return biofuelLOMEDiff;
	}

	public void setBiofuelLOMEDiff(Double biofuelLOMEDiff) {
		this.biofuelLOMEDiff = biofuelLOMEDiff;
	}

	public Double getBiofuelucomeLOMEDiff() {
		return biofuelucomeLOMEDiff;
	}

	public void setBiofuelucomeLOMEDiff(Double biofuelucomeLOMEDiff) {
		this.biofuelucomeLOMEDiff = biofuelucomeLOMEDiff;
	}

	public Double getBiofuelfameLOMEDiff() {
		return biofuelfameLOMEDiff;
	}

	public void setBiofuelfameLOMEDiff(Double biofuelfameLOMEDiff) {
		this.biofuelfameLOMEDiff = biofuelfameLOMEDiff;
	}

	public Double getHsfoMALTA() {
		return hsfoMALTA;
	}

	public void setHsfoMALTA(Double hsfoMALTA) {
		this.hsfoMALTA = hsfoMALTA;
	}

	public Double getMgoMALTA() {
		return mgoMALTA;
	}

	public void setMgoMALTA(Double mgoMALTA) {
		this.mgoMALTA = mgoMALTA;
	}

	public Double getLsmgoMALTA() {
		return lsmgoMALTA;
	}

	public void setLsmgoMALTA(Double lsmgoMALTA) {
		this.lsmgoMALTA = lsmgoMALTA;
	}

	public Double getMopsMALTA() {
		return mopsMALTA;
	}

	public void setMopsMALTA(Double mopsMALTA) {
		this.mopsMALTA = mopsMALTA;
	}

	public Double getVlsfoMALTA() {
		return vlsfoMALTA;
	}

	public void setVlsfoMALTA(Double vlsfoMALTA) {
		this.vlsfoMALTA = vlsfoMALTA;
	}

	public Double getBiofuelMALTA() {
		return biofuelMALTA;
	}

	public void setBiofuelMALTA(Double biofuelMALTA) {
		this.biofuelMALTA = biofuelMALTA;
	}

	public Double getBiofuelucomeMALTA() {
		return biofuelucomeMALTA;
	}

	public void setBiofuelucomeMALTA(Double biofuelucomeMALTA) {
		this.biofuelucomeMALTA = biofuelucomeMALTA;
	}

	public Double getBiofuelfameMALTA() {
		return biofuelfameMALTA;
	}

	public void setBiofuelfameMALTA(Double biofuelfameMALTA) {
		this.biofuelfameMALTA = biofuelfameMALTA;
	}

	public Double getHsfoMALTADiff() {
		return hsfoMALTADiff;
	}

	public void setHsfoMALTADiff(Double hsfoMALTADiff) {
		this.hsfoMALTADiff = hsfoMALTADiff;
	}

	public Double getMgoMALTADiff() {
		return mgoMALTADiff;
	}

	public void setMgoMALTADiff(Double mgoMALTADiff) {
		this.mgoMALTADiff = mgoMALTADiff;
	}

	public Double getLsmgoMALTADiff() {
		return lsmgoMALTADiff;
	}

	public void setLsmgoMALTADiff(Double lsmgoMALTADiff) {
		this.lsmgoMALTADiff = lsmgoMALTADiff;
	}

	public Double getMopsMALTADiff() {
		return mopsMALTADiff;
	}

	public void setMopsMALTADiff(Double mopsMALTADiff) {
		this.mopsMALTADiff = mopsMALTADiff;
	}

	public Double getMopsMALTAPrevValue() {
		return mopsMALTAPrevValue;
	}

	public void setMopsMALTAPrevValue(Double mopsMALTAPrevValue) {
		this.mopsMALTAPrevValue = mopsMALTAPrevValue;
	}

	public Double getVlsfoMALTADiff() {
		return vlsfoMALTADiff;
	}

	public void setVlsfoMALTADiff(Double vlsfoMALTADiff) {
		this.vlsfoMALTADiff = vlsfoMALTADiff;
	}

	public Double getBiofuelMALTADiff() {
		return biofuelMALTADiff;
	}

	public void setBiofuelMALTADiff(Double biofuelMALTADiff) {
		this.biofuelMALTADiff = biofuelMALTADiff;
	}

	public Double getBiofuelucomeMALTADiff() {
		return biofuelucomeMALTADiff;
	}

	public void setBiofuelucomeMALTADiff(Double biofuelucomeMALTADiff) {
		this.biofuelucomeMALTADiff = biofuelucomeMALTADiff;
	}

	public Double getBiofuelfameMALTADiff() {
		return biofuelfameMALTADiff;
	}

	public void setBiofuelfameMALTADiff(Double biofuelfameMALTADiff) {
		this.biofuelfameMALTADiff = biofuelfameMALTADiff;
	}

	public Double getHsfoPIRAE() {
		return hsfoPIRAE;
	}

	public void setHsfoPIRAE(Double hsfoPIRAE) {
		this.hsfoPIRAE = hsfoPIRAE;
	}

	public Double getMgoPIRAE() {
		return mgoPIRAE;
	}

	public void setMgoPIRAE(Double mgoPIRAE) {
		this.mgoPIRAE = mgoPIRAE;
	}

	public Double getLsmgoPIRAE() {
		return lsmgoPIRAE;
	}

	public void setLsmgoPIRAE(Double lsmgoPIRAE) {
		this.lsmgoPIRAE = lsmgoPIRAE;
	}

	public Double getMopsPIRAE() {
		return mopsPIRAE;
	}

	public void setMopsPIRAE(Double mopsPIRAE) {
		this.mopsPIRAE = mopsPIRAE;
	}

	public Double getVlsfoPIRAE() {
		return vlsfoPIRAE;
	}

	public void setVlsfoPIRAE(Double vlsfoPIRAE) {
		this.vlsfoPIRAE = vlsfoPIRAE;
	}

	public Double getBiofuelPIRAE() {
		return biofuelPIRAE;
	}

	public void setBiofuelPIRAE(Double biofuelPIRAE) {
		this.biofuelPIRAE = biofuelPIRAE;
	}

	public Double getBiofuelucomePIRAE() {
		return biofuelucomePIRAE;
	}

	public void setBiofuelucomePIRAE(Double biofuelucomePIRAE) {
		this.biofuelucomePIRAE = biofuelucomePIRAE;
	}

	public Double getBiofuelfamePIRAE() {
		return biofuelfamePIRAE;
	}

	public void setBiofuelfamePIRAE(Double biofuelfamePIRAE) {
		this.biofuelfamePIRAE = biofuelfamePIRAE;
	}

	public Double getHsfoPIRAEDiff() {
		return hsfoPIRAEDiff;
	}

	public void setHsfoPIRAEDiff(Double hsfoPIRAEDiff) {
		this.hsfoPIRAEDiff = hsfoPIRAEDiff;
	}

	public Double getMgoPIRAEDiff() {
		return mgoPIRAEDiff;
	}

	public void setMgoPIRAEDiff(Double mgoPIRAEDiff) {
		this.mgoPIRAEDiff = mgoPIRAEDiff;
	}

	public Double getLsmgoPIRAEDiff() {
		return lsmgoPIRAEDiff;
	}

	public void setLsmgoPIRAEDiff(Double lsmgoPIRAEDiff) {
		this.lsmgoPIRAEDiff = lsmgoPIRAEDiff;
	}

	public Double getMopsPIRAEDiff() {
		return mopsPIRAEDiff;
	}

	public void setMopsPIRAEDiff(Double mopsPIRAEDiff) {
		this.mopsPIRAEDiff = mopsPIRAEDiff;
	}

	public Double getMopsPIRAEPrevValue() {
		return mopsPIRAEPrevValue;
	}

	public void setMopsPIRAEPrevValue(Double mopsPIRAEPrevValue) {
		this.mopsPIRAEPrevValue = mopsPIRAEPrevValue;
	}

	public Double getVlsfoPIRAEDiff() {
		return vlsfoPIRAEDiff;
	}

	public void setVlsfoPIRAEDiff(Double vlsfoPIRAEDiff) {
		this.vlsfoPIRAEDiff = vlsfoPIRAEDiff;
	}

	public Double getBiofuelPIRAEDiff() {
		return biofuelPIRAEDiff;
	}

	public void setBiofuelPIRAEDiff(Double biofuelPIRAEDiff) {
		this.biofuelPIRAEDiff = biofuelPIRAEDiff;
	}

	public Double getBiofuelucomePIRAEDiff() {
		return biofuelucomePIRAEDiff;
	}

	public void setBiofuelucomePIRAEDiff(Double biofuelucomePIRAEDiff) {
		this.biofuelucomePIRAEDiff = biofuelucomePIRAEDiff;
	}

	public Double getBiofuelfamePIRAEDiff() {
		return biofuelfamePIRAEDiff;
	}

	public void setBiofuelfamePIRAEDiff(Double biofuelfamePIRAEDiff) {
		this.biofuelfamePIRAEDiff = biofuelfamePIRAEDiff;
	}

	public Double getHsfoROTT() {
		return hsfoROTT;
	}

	public void setHsfoROTT(Double hsfoROTT) {
		this.hsfoROTT = hsfoROTT;
	}

	public Double getMgoROTT() {
		return mgoROTT;
	}

	public void setMgoROTT(Double mgoROTT) {
		this.mgoROTT = mgoROTT;
	}

	public Double getLsmgoROTT() {
		return lsmgoROTT;
	}

	public void setLsmgoROTT(Double lsmgoROTT) {
		this.lsmgoROTT = lsmgoROTT;
	}

	public Double getMopsROTT() {
		return mopsROTT;
	}

	public void setMopsROTT(Double mopsROTT) {
		this.mopsROTT = mopsROTT;
	}

	public Double getVlsfoROTT() {
		return vlsfoROTT;
	}

	public void setVlsfoROTT(Double vlsfoROTT) {
		this.vlsfoROTT = vlsfoROTT;
	}

	public Double getBiofuelROTT() {
		return biofuelROTT;
	}

	public void setBiofuelROTT(Double biofuelROTT) {
		this.biofuelROTT = biofuelROTT;
	}

	public Double getBiofuelucomeROTT() {
		return biofuelucomeROTT;
	}

	public void setBiofuelucomeROTT(Double biofuelucomeROTT) {
		this.biofuelucomeROTT = biofuelucomeROTT;
	}

	public Double getBiofuelfameROTT() {
		return biofuelfameROTT;
	}

	public void setBiofuelfameROTT(Double biofuelfameROTT) {
		this.biofuelfameROTT = biofuelfameROTT;
	}

	public Double getHsfoROTTDiff() {
		return hsfoROTTDiff;
	}

	public void setHsfoROTTDiff(Double hsfoROTTDiff) {
		this.hsfoROTTDiff = hsfoROTTDiff;
	}

	public Double getMgoROTTDiff() {
		return mgoROTTDiff;
	}

	public void setMgoROTTDiff(Double mgoROTTDiff) {
		this.mgoROTTDiff = mgoROTTDiff;
	}

	public Double getLsmgoROTTDiff() {
		return lsmgoROTTDiff;
	}

	public void setLsmgoROTTDiff(Double lsmgoROTTDiff) {
		this.lsmgoROTTDiff = lsmgoROTTDiff;
	}

	public Double getMopsROTTDiff() {
		return mopsROTTDiff;
	}

	public void setMopsROTTDiff(Double mopsROTTDiff) {
		this.mopsROTTDiff = mopsROTTDiff;
	}

	public Double getMopsROTTPrevValue() {
		return mopsROTTPrevValue;
	}

	public void setMopsROTTPrevValue(Double mopsROTTPrevValue) {
		this.mopsROTTPrevValue = mopsROTTPrevValue;
	}

	public Double getVlsfoROTTDiff() {
		return vlsfoROTTDiff;
	}

	public void setVlsfoROTTDiff(Double vlsfoROTTDiff) {
		this.vlsfoROTTDiff = vlsfoROTTDiff;
	}

	public Double getBiofuelROTTDiff() {
		return biofuelROTTDiff;
	}

	public void setBiofuelROTTDiff(Double biofuelROTTDiff) {
		this.biofuelROTTDiff = biofuelROTTDiff;
	}

	public Double getBiofuelucomeROTTDiff() {
		return biofuelucomeROTTDiff;
	}

	public void setBiofuelucomeROTTDiff(Double biofuelucomeROTTDiff) {
		this.biofuelucomeROTTDiff = biofuelucomeROTTDiff;
	}

	public Double getBiofuelfameROTTDiff() {
		return biofuelfameROTTDiff;
	}

	public void setBiofuelfameROTTDiff(Double biofuelfameROTTDiff) {
		this.biofuelfameROTTDiff = biofuelfameROTTDiff;
	}

	public Double getHsfoPETERS() {
		return hsfoPETERS;
	}

	public void setHsfoPETERS(Double hsfoPETERS) {
		this.hsfoPETERS = hsfoPETERS;
	}

	public Double getMgoPETERS() {
		return mgoPETERS;
	}

	public void setMgoPETERS(Double mgoPETERS) {
		this.mgoPETERS = mgoPETERS;
	}

	public Double getLsmgoPETERS() {
		return lsmgoPETERS;
	}

	public void setLsmgoPETERS(Double lsmgoPETERS) {
		this.lsmgoPETERS = lsmgoPETERS;
	}

	public Double getMopsPETERS() {
		return mopsPETERS;
	}

	public void setMopsPETERS(Double mopsPETERS) {
		this.mopsPETERS = mopsPETERS;
	}

	public Double getVlsfoPETERS() {
		return vlsfoPETERS;
	}

	public void setVlsfoPETERS(Double vlsfoPETERS) {
		this.vlsfoPETERS = vlsfoPETERS;
	}

	public Double getBiofuelPETERS() {
		return biofuelPETERS;
	}

	public void setBiofuelPETERS(Double biofuelPETERS) {
		this.biofuelPETERS = biofuelPETERS;
	}

	public Double getBiofuelucomePETERS() {
		return biofuelucomePETERS;
	}

	public void setBiofuelucomePETERS(Double biofuelucomePETERS) {
		this.biofuelucomePETERS = biofuelucomePETERS;
	}

	public Double getBiofuelfamePETERS() {
		return biofuelfamePETERS;
	}

	public void setBiofuelfamePETERS(Double biofuelfamePETERS) {
		this.biofuelfamePETERS = biofuelfamePETERS;
	}

	public Double getHsfoPETERSDiff() {
		return hsfoPETERSDiff;
	}

	public void setHsfoPETERSDiff(Double hsfoPETERSDiff) {
		this.hsfoPETERSDiff = hsfoPETERSDiff;
	}

	public Double getMgoPETERSDiff() {
		return mgoPETERSDiff;
	}

	public void setMgoPETERSDiff(Double mgoPETERSDiff) {
		this.mgoPETERSDiff = mgoPETERSDiff;
	}

	public Double getLsmgoPETERSDiff() {
		return lsmgoPETERSDiff;
	}

	public void setLsmgoPETERSDiff(Double lsmgoPETERSDiff) {
		this.lsmgoPETERSDiff = lsmgoPETERSDiff;
	}

	public Double getMopsPETERSDiff() {
		return mopsPETERSDiff;
	}

	public void setMopsPETERSDiff(Double mopsPETERSDiff) {
		this.mopsPETERSDiff = mopsPETERSDiff;
	}

	public Double getMopsPETERSPrevValue() {
		return mopsPETERSPrevValue;
	}

	public void setMopsPETERSPrevValue(Double mopsPETERSPrevValue) {
		this.mopsPETERSPrevValue = mopsPETERSPrevValue;
	}

	public Double getVlsfoPETERSDiff() {
		return vlsfoPETERSDiff;
	}

	public void setVlsfoPETERSDiff(Double vlsfoPETERSDiff) {
		this.vlsfoPETERSDiff = vlsfoPETERSDiff;
	}

	public Double getBiofuelPETERSDiff() {
		return biofuelPETERSDiff;
	}

	public void setBiofuelPETERSDiff(Double biofuelPETERSDiff) {
		this.biofuelPETERSDiff = biofuelPETERSDiff;
	}

	public Double getBiofuelucomePETERSDiff() {
		return biofuelucomePETERSDiff;
	}

	public void setBiofuelucomePETERSDiff(Double biofuelucomePETERSDiff) {
		this.biofuelucomePETERSDiff = biofuelucomePETERSDiff;
	}

	public Double getBiofuelfamePETERSDiff() {
		return biofuelfamePETERSDiff;
	}

	public void setBiofuelfamePETERSDiff(Double biofuelfamePETERSDiff) {
		this.biofuelfamePETERSDiff = biofuelfamePETERSDiff;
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
