package com.feedertech.commercial.bunkerPlatt;

public class BunkerPlattsBeanAmerica {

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
		
	private Double hsfoLOSANG = 0.0;
	private Double mgoLOSANG = 0.0;
	private Double lsmgoLOSANG = 0.0;
	private Double mopsLOSANG = 0.0;
	private Double vlsfoLOSANG = 0.0;
	private Double biofuelLOSANG = 0.0;
	private Double biofuelucomeLOSANG = 0.0;
	private Double biofuelfameLOSANG = 0.0;
	
	private Double hsfoLOSANGDiff = 0.0;
	private Double mgoLOSANGDiff = 0.0;
	private Double lsmgoLOSANGDiff = 0.0;
	private Double mopsLOSANGDiff = 0.0;
	private Double mopsLOSANGPrevValue = 0.0;
	private Double vlsfoLOSANGDiff = 0.0;
	private Double biofuelLOSANGDiff = 0.0;
	private Double biofuelucomeLOSANGDiff = 0.0;
	private Double biofuelfameLOSANGDiff = 0.0;

	private Double hsfoSANFRAN = 0.0;
	private Double mgoSANFRAN = 0.0;
	private Double lsmgoSANFRAN = 0.0;
	private Double mopsSANFRAN = 0.0;
	private Double vlsfoSANFRAN = 0.0;
	private Double biofuelSANFRAN = 0.0;
	private Double biofuelucomeSANFRAN = 0.0;
	private Double biofuelfameSANFRAN = 0.0;
	
	private Double hsfoSANFRANDiff = 0.0;
	private Double mgoSANFRANDiff = 0.0;
	private Double lsmgoSANFRANDiff = 0.0;
	private Double mopsSANFRANDiff = 0.0;
	private Double mopsSANFRANPrevValue = 0.0;
	private Double vlsfoSANFRANDiff = 0.0;
	private Double biofuelSANFRANDiff = 0.0;
	private Double biofuelucomeSANFRANDiff = 0.0;
	private Double biofuelfameSANFRANDiff = 0.0;

	private Double hsfoNEWYOR = 0.0;
	private Double mgoNEWYOR = 0.0;
	private Double lsmgoNEWYOR = 0.0;
	private Double mopsNEWYOR = 0.0;
	private Double vlsfoNEWYOR = 0.0;
	private Double biofuelNEWYOR = 0.0;
	private Double biofuelucomeNEWYOR = 0.0;
	private Double biofuelfameNEWYOR = 0.0;
	
	private Double hsfoNEWYORDiff = 0.0;
	private Double mgoNEWYORDiff = 0.0;
	private Double lsmgoNEWYORDiff = 0.0;
	private Double mopsNEWYORDiff = 0.0;
	private Double mopsNEWYORPrevValue = 0.0;
	private Double vlsfoNEWYORDiff = 0.0;
	private Double biofuelNEWYORDiff = 0.0;
	private Double biofuelucomeNEWYORDiff = 0.0;
	private Double biofuelfameNEWYORDiff = 0.0;

	private Double hsfoBUENOS = 0.0;
	private Double mgoBUENOS = 0.0;
	private Double lsmgoBUENOS = 0.0;
	private Double mopsBUENOS = 0.0;
	private Double vlsfoBUENOS = 0.0;
	private Double biofuelBUENOS = 0.0;
	private Double biofuelucomeBUENOS = 0.0;
	private Double biofuelfameBUENOS = 0.0;
	
	private Double hsfoBUENOSDiff = 0.0;
	private Double mgoBUENOSDiff = 0.0;
	private Double lsmgoBUENOSDiff = 0.0;
	private Double mopsBUENOSDiff = 0.0;
	private Double mopsBUENOSPrevValue = 0.0;
	private Double vlsfoBUENOSDiff = 0.0;
	private Double biofuelBUENOSDiff = 0.0;
	private Double biofuelucomeBUENOSDiff = 0.0;
	private Double biofuelfameBUENOSDiff = 0.0;

	private Double hsfoCALLAO = 0.0;
	private Double mgoCALLAO = 0.0;
	private Double lsmgoCALLAO = 0.0;
	private Double mopsCALLAO = 0.0;
	private Double vlsfoCALLAO = 0.0;
	private Double biofuelCALLAO = 0.0;
	private Double biofuelucomeCALLAO = 0.0;
	private Double biofuelfameCALLAO = 0.0;
	
	private Double hsfoCALLAODiff = 0.0;
	private Double mgoCALLAODiff = 0.0;
	private Double lsmgoCALLAODiff = 0.0;
	private Double mopsCALLAODiff = 0.0;
	private Double mopsCALLAOPrevValue = 0.0;
	private Double vlsfoCALLAODiff = 0.0;
	private Double biofuelCALLAODiff = 0.0;
	private Double biofuelucomeCALLAODiff = 0.0;
	private Double biofuelfameCALLAODiff = 0.0;

	private Double hsfoCARTA = 0.0;
	private Double mgoCARTA = 0.0;
	private Double lsmgoCARTA = 0.0;
	private Double mopsCARTA = 0.0;
	private Double vlsfoCARTA = 0.0;
	private Double biofuelCARTA = 0.0;
	private Double biofuelucomeCARTA = 0.0;
	private Double biofuelfameCARTA = 0.0;
	
	private Double hsfoCARTADiff = 0.0;
	private Double mgoCARTADiff = 0.0;
	private Double lsmgoCARTADiff = 0.0;
	private Double mopsCARTADiff = 0.0;
	private Double mopsCARTAPrevValue = 0.0;
	private Double vlsfoCARTADiff = 0.0;
	private Double biofuelCARTADiff = 0.0;
	private Double biofuelucomeCARTADiff = 0.0;
	private Double biofuelfameCARTADiff = 0.0;

	private Double hsfoCHARL = 0.0;
	private Double mgoCHARL = 0.0;
	private Double lsmgoCHARL = 0.0;
	private Double mopsCHARL = 0.0;
	private Double vlsfoCHARL = 0.0;
	private Double biofuelCHARL = 0.0;
	private Double biofuelucomeCHARL = 0.0;
	private Double biofuelfameCHARL = 0.0;
	
	private Double hsfoCHARLDiff = 0.0;
	private Double mgoCHARLDiff = 0.0;
	private Double lsmgoCHARLDiff = 0.0;
	private Double mopsCHARLDiff = 0.0;
	private Double mopsCHARLPrevValue = 0.0;
	private Double vlsfoCHARLDiff = 0.0;
	private Double biofuelCHARLDiff = 0.0;
	private Double biofuelucomeCHARLDiff = 0.0;
	private Double biofuelfameCHARLDiff = 0.0;

	private Double hsfoGUAYA = 0.0;
	private Double mgoGUAYA = 0.0;
	private Double lsmgoGUAYA = 0.0;
	private Double mopsGUAYA = 0.0;
	private Double vlsfoGUAYA = 0.0;
	private Double biofuelGUAYA = 0.0;
	private Double biofuelucomeGUAYA = 0.0;
	private Double biofuelfameGUAYA = 0.0;
	
	private Double hsfoGUAYADiff = 0.0;
	private Double mgoGUAYADiff = 0.0;
	private Double lsmgoGUAYADiff = 0.0;
	private Double mopsGUAYADiff = 0.0;
	private Double mopsGUAYAPrevValue = 0.0;
	private Double vlsfoGUAYADiff = 0.0;
	private Double biofuelGUAYADiff = 0.0;
	private Double biofuelucomeGUAYADiff = 0.0;
	private Double biofuelfameGUAYADiff = 0.0;

	private Double hsfoHOUSTON = 0.0;
	private Double mgoHOUSTON = 0.0;
	private Double lsmgoHOUSTON = 0.0;
	private Double mopsHOUSTON = 0.0;
	private Double vlsfoHOUSTON = 0.0;
	private Double biofuelHOUSTON = 0.0;
	private Double biofuelucomeHOUSTON = 0.0;
	private Double biofuelfameHOUSTON = 0.0;
	
	private Double hsfoHOUSTONDiff = 0.0;
	private Double mgoHOUSTONDiff = 0.0;
	private Double lsmgoHOUSTONDiff = 0.0;
	private Double mopsHOUSTONDiff = 0.0;
	private Double mopsHOUSTONPrevValue = 0.0;
	private Double vlsfoHOUSTONDiff = 0.0;
	private Double biofuelHOUSTONDiff = 0.0;
	private Double biofuelucomeHOUSTONDiff = 0.0;
	private Double biofuelfameHOUSTONDiff = 0.0;

	private Double hsfoLIBERT = 0.0;
	private Double mgoLIBERT = 0.0;
	private Double lsmgoLIBERT = 0.0;
	private Double mopsLIBERT = 0.0;
	private Double vlsfoLIBERT = 0.0;
	private Double biofuelLIBERT = 0.0;
	private Double biofuelucomeLIBERT = 0.0;
	private Double biofuelfameLIBERT = 0.0;
	
	private Double hsfoLIBERTDiff = 0.0;
	private Double mgoLIBERTDiff = 0.0;
	private Double lsmgoLIBERTDiff = 0.0;
	private Double mopsLIBERTDiff = 0.0;
	private Double mopsLIBERTPrevValue = 0.0;
	private Double vlsfoLIBERTDiff = 0.0;
	private Double biofuelLIBERTDiff = 0.0;
	private Double biofuelucomeLIBERTDiff = 0.0;
	private Double biofuelfameLIBERTDiff = 0.0;

	private Double hsfoMONTE = 0.0;
	private Double mgoMONTE = 0.0;
	private Double lsmgoMONTE = 0.0;
	private Double mopsMONTE = 0.0;
	private Double vlsfoMONTE = 0.0;
	private Double biofuelMONTE = 0.0;
	private Double biofuelucomeMONTE = 0.0;
	private Double biofuelfameMONTE = 0.0;
	
	private Double hsfoMONTEDiff = 0.0;
	private Double mgoMONTEDiff = 0.0;
	private Double lsmgoMONTEDiff = 0.0;
	private Double mopsMONTEDiff = 0.0;
	private Double mopsMONTEPrevValue = 0.0;
	private Double vlsfoMONTEDiff = 0.0;
	private Double biofuelMONTEDiff = 0.0;
	private Double biofuelucomeMONTEDiff = 0.0;
	private Double biofuelfameMONTEDiff = 0.0;

	private Double hsfoMONTR = 0.0;
	private Double mgoMONTR = 0.0;
	private Double lsmgoMONTR = 0.0;
	private Double mopsMONTR = 0.0;
	private Double vlsfoMONTR = 0.0;
	private Double biofuelMONTR = 0.0;
	private Double biofuelucomeMONTR = 0.0;
	private Double biofuelfameMONTR = 0.0;
	
	private Double hsfoMONTRDiff = 0.0;
	private Double mgoMONTRDiff = 0.0;
	private Double lsmgoMONTRDiff = 0.0;
	private Double mopsMONTRDiff = 0.0;
	private Double mopsMONTRPrevValue = 0.0;
	private Double vlsfoMONTRDiff = 0.0;
	private Double biofuelMONTRDiff = 0.0;
	private Double biofuelucomeMONTRDiff = 0.0;
	private Double biofuelfameMONTRDiff = 0.0;

	private Double hsfoNEWORL = 0.0;
	private Double mgoNEWORL = 0.0;
	private Double lsmgoNEWORL = 0.0;
	private Double mopsNEWORL = 0.0;
	private Double vlsfoNEWORL = 0.0;
	private Double biofuelNEWORL = 0.0;
	private Double biofuelucomeNEWORL = 0.0;
	private Double biofuelfameNEWORL = 0.0;
	
	private Double hsfoNEWORLDiff = 0.0;
	private Double mgoNEWORLDiff = 0.0;
	private Double lsmgoNEWORLDiff = 0.0;
	private Double mopsNEWORLDiff = 0.0;
	private Double mopsNEWORLPrevValue = 0.0;
	private Double vlsfoNEWORLDiff = 0.0;
	private Double biofuelNEWORLDiff = 0.0;
	private Double biofuelucomeNEWORLDiff = 0.0;
	private Double biofuelfameNEWORLDiff = 0.0;

	private Double hsfoNORFOLK = 0.0;
	private Double mgoNORFOLK = 0.0;
	private Double lsmgoNORFOLK = 0.0;
	private Double mopsNORFOLK = 0.0;
	private Double vlsfoNORFOLK = 0.0;
	private Double biofuelNORFOLK = 0.0;
	private Double biofuelucomeNORFOLK = 0.0;
	private Double biofuelfameNORFOLK = 0.0;
	
	private Double hsfoNORFOLKDiff = 0.0;
	private Double mgoNORFOLKDiff = 0.0;
	private Double lsmgoNORFOLKDiff = 0.0;
	private Double mopsNORFOLKDiff = 0.0;
	private Double mopsNORFOLKPrevValue = 0.0;
	private Double vlsfoNORFOLKDiff = 0.0;
	private Double biofuelNORFOLKDiff = 0.0;
	private Double biofuelucomeNORFOLKDiff = 0.0;
	private Double biofuelfameNORFOLKDiff = 0.0;

	private Double hsfoPHILA = 0.0;
	private Double mgoPHILA = 0.0;
	private Double lsmgoPHILA = 0.0;
	private Double mopsPHILA = 0.0;
	private Double vlsfoPHILA = 0.0;
	private Double biofuelPHILA = 0.0;
	private Double biofuelucomePHILA = 0.0;
	private Double biofuelfamePHILA = 0.0;
	
	private Double hsfoPHILADiff = 0.0;
	private Double mgoPHILADiff = 0.0;
	private Double lsmgoPHILADiff = 0.0;
	private Double mopsPHILADiff = 0.0;
	private Double mopsPHILAPrevValue = 0.0;
	private Double vlsfoPHILADiff = 0.0;
	private Double biofuelPHILADiff = 0.0;
	private Double biofuelucomePHILADiff = 0.0;
	private Double biofuelfamePHILADiff = 0.0;

	private Double hsfoSANTOS = 0.0;
	private Double mgoSANTOS = 0.0;
	private Double lsmgoSANTOS = 0.0;
	private Double mopsSANTOS = 0.0;
	private Double vlsfoSANTOS = 0.0;
	private Double biofuelSANTOS = 0.0;
	private Double biofuelucomeSANTOS = 0.0;
	private Double biofuelfameSANTOS = 0.0;
	
	private Double hsfoSANTOSDiff = 0.0;
	private Double mgoSANTOSDiff = 0.0;
	private Double lsmgoSANTOSDiff = 0.0;
	private Double mopsSANTOSDiff = 0.0;
	private Double mopsSANTOSPrevValue = 0.0;
	private Double vlsfoSANTOSDiff = 0.0;
	private Double biofuelSANTOSDiff = 0.0;
	private Double biofuelucomeSANTOSDiff = 0.0;
	private Double biofuelfameSANTOSDiff = 0.0;

	private Double hsfoSEATTL = 0.0;
	private Double mgoSEATTL = 0.0;
	private Double lsmgoSEATTL = 0.0;
	private Double mopsSEATTL = 0.0;
	private Double vlsfoSEATTL = 0.0;
	private Double biofuelSEATTL = 0.0;
	private Double biofuelucomeSEATTL = 0.0;
	private Double biofuelfameSEATTL = 0.0;
	
	private Double hsfoSEATTLDiff = 0.0;
	private Double mgoSEATTLDiff = 0.0;
	private Double lsmgoSEATTLDiff = 0.0;
	private Double mopsSEATTLDiff = 0.0;
	private Double mopsSEATTLPrevValue = 0.0;
	private Double vlsfoSEATTLDiff = 0.0;
	private Double biofuelSEATTLDiff = 0.0;
	private Double biofuelucomeSEATTLDiff = 0.0;
	private Double biofuelfameSEATTLDiff = 0.0;

	private Double hsfoVANCOU = 0.0;
	private Double mgoVANCOU = 0.0;
	private Double lsmgoVANCOU = 0.0;
	private Double mopsVANCOU = 0.0;
	private Double vlsfoVANCOU = 0.0;
	private Double biofuelVANCOU = 0.0;
	private Double biofuelucomeVANCOU = 0.0;
	private Double biofuelfameVANCOU = 0.0;
	
	private Double hsfoVANCOUDiff = 0.0;
	private Double mgoVANCOUDiff = 0.0;
	private Double lsmgoVANCOUDiff = 0.0;
	private Double mopsVANCOUDiff = 0.0;
	private Double mopsVANCOUPrevValue = 0.0;
	private Double vlsfoVANCOUDiff = 0.0;
	private Double biofuelVANCOUDiff = 0.0;
	private Double biofuelucomeVANCOUDiff = 0.0;
	private Double biofuelfameVANCOUDiff = 0.0;

	private Double hsfoVALPAR = 0.0;
	private Double mgoVALPAR = 0.0;
	private Double lsmgoVALPAR = 0.0;
	private Double mopsVALPAR = 0.0;
	private Double vlsfoVALPAR = 0.0;
	private Double biofuelVALPAR = 0.0;
	private Double biofuelucomeVALPAR = 0.0;
	private Double biofuelfameVALPAR = 0.0;
	
	private Double hsfoVALPARDiff = 0.0;
	private Double mgoVALPARDiff = 0.0;
	private Double lsmgoVALPARDiff = 0.0;
	private Double mopsVALPARDiff = 0.0;
	private Double mopsVALPARPrevValue = 0.0;
	private Double vlsfoVALPARDiff = 0.0;
	private Double biofuelVALPARDiff = 0.0;
	private Double biofuelucomeVALPARDiff = 0.0;
	private Double biofuelfameVALPARDiff = 0.0;
	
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

	public String getNumber() {
		return number;
	}

	public void setNumber(String number) {
		this.number = number;
	}

	public Double getHsfoLOSANG() {
		return hsfoLOSANG;
	}

	public void setHsfoLOSANG(Double hsfoLOSANG) {
		this.hsfoLOSANG = hsfoLOSANG;
	}

	public Double getMgoLOSANG() {
		return mgoLOSANG;
	}

	public void setMgoLOSANG(Double mgoLOSANG) {
		this.mgoLOSANG = mgoLOSANG;
	}

	public Double getLsmgoLOSANG() {
		return lsmgoLOSANG;
	}

	public void setLsmgoLOSANG(Double lsmgoLOSANG) {
		this.lsmgoLOSANG = lsmgoLOSANG;
	}

	public Double getMopsLOSANG() {
		return mopsLOSANG;
	}

	public void setMopsLOSANG(Double mopsLOSANG) {
		this.mopsLOSANG = mopsLOSANG;
	}

	public Double getVlsfoLOSANG() {
		return vlsfoLOSANG;
	}

	public void setVlsfoLOSANG(Double vlsfoLOSANG) {
		this.vlsfoLOSANG = vlsfoLOSANG;
	}

	public Double getBiofuelLOSANG() {
		return biofuelLOSANG;
	}

	public void setBiofuelLOSANG(Double biofuelLOSANG) {
		this.biofuelLOSANG = biofuelLOSANG;
	}

	public Double getBiofuelucomeLOSANG() {
		return biofuelucomeLOSANG;
	}

	public void setBiofuelucomeLOSANG(Double biofuelucomeLOSANG) {
		this.biofuelucomeLOSANG = biofuelucomeLOSANG;
	}

	public Double getBiofuelfameLOSANG() {
		return biofuelfameLOSANG;
	}

	public void setBiofuelfameLOSANG(Double biofuelfameLOSANG) {
		this.biofuelfameLOSANG = biofuelfameLOSANG;
	}

	public Double getHsfoLOSANGDiff() {
		return hsfoLOSANGDiff;
	}

	public void setHsfoLOSANGDiff(Double hsfoLOSANGDiff) {
		this.hsfoLOSANGDiff = hsfoLOSANGDiff;
	}

	public Double getMgoLOSANGDiff() {
		return mgoLOSANGDiff;
	}

	public void setMgoLOSANGDiff(Double mgoLOSANGDiff) {
		this.mgoLOSANGDiff = mgoLOSANGDiff;
	}

	public Double getLsmgoLOSANGDiff() {
		return lsmgoLOSANGDiff;
	}

	public void setLsmgoLOSANGDiff(Double lsmgoLOSANGDiff) {
		this.lsmgoLOSANGDiff = lsmgoLOSANGDiff;
	}

	public Double getMopsLOSANGDiff() {
		return mopsLOSANGDiff;
	}

	public void setMopsLOSANGDiff(Double mopsLOSANGDiff) {
		this.mopsLOSANGDiff = mopsLOSANGDiff;
	}

	public Double getMopsLOSANGPrevValue() {
		return mopsLOSANGPrevValue;
	}

	public void setMopsLOSANGPrevValue(Double mopsLOSANGPrevValue) {
		this.mopsLOSANGPrevValue = mopsLOSANGPrevValue;
	}

	public Double getVlsfoLOSANGDiff() {
		return vlsfoLOSANGDiff;
	}

	public void setVlsfoLOSANGDiff(Double vlsfoLOSANGDiff) {
		this.vlsfoLOSANGDiff = vlsfoLOSANGDiff;
	}

	public Double getBiofuelLOSANGDiff() {
		return biofuelLOSANGDiff;
	}

	public void setBiofuelLOSANGDiff(Double biofuelLOSANGDiff) {
		this.biofuelLOSANGDiff = biofuelLOSANGDiff;
	}

	public Double getBiofuelucomeLOSANGDiff() {
		return biofuelucomeLOSANGDiff;
	}

	public void setBiofuelucomeLOSANGDiff(Double biofuelucomeLOSANGDiff) {
		this.biofuelucomeLOSANGDiff = biofuelucomeLOSANGDiff;
	}

	public Double getBiofuelfameLOSANGDiff() {
		return biofuelfameLOSANGDiff;
	}

	public void setBiofuelfameLOSANGDiff(Double biofuelfameLOSANGDiff) {
		this.biofuelfameLOSANGDiff = biofuelfameLOSANGDiff;
	}

	public Double getHsfoSANFRAN() {
		return hsfoSANFRAN;
	}

	public void setHsfoSANFRAN(Double hsfoSANFRAN) {
		this.hsfoSANFRAN = hsfoSANFRAN;
	}

	public Double getMgoSANFRAN() {
		return mgoSANFRAN;
	}

	public void setMgoSANFRAN(Double mgoSANFRAN) {
		this.mgoSANFRAN = mgoSANFRAN;
	}

	public Double getLsmgoSANFRAN() {
		return lsmgoSANFRAN;
	}

	public void setLsmgoSANFRAN(Double lsmgoSANFRAN) {
		this.lsmgoSANFRAN = lsmgoSANFRAN;
	}

	public Double getMopsSANFRAN() {
		return mopsSANFRAN;
	}

	public void setMopsSANFRAN(Double mopsSANFRAN) {
		this.mopsSANFRAN = mopsSANFRAN;
	}

	public Double getVlsfoSANFRAN() {
		return vlsfoSANFRAN;
	}

	public void setVlsfoSANFRAN(Double vlsfoSANFRAN) {
		this.vlsfoSANFRAN = vlsfoSANFRAN;
	}

	public Double getBiofuelSANFRAN() {
		return biofuelSANFRAN;
	}

	public void setBiofuelSANFRAN(Double biofuelSANFRAN) {
		this.biofuelSANFRAN = biofuelSANFRAN;
	}

	public Double getBiofuelucomeSANFRAN() {
		return biofuelucomeSANFRAN;
	}

	public void setBiofuelucomeSANFRAN(Double biofuelucomeSANFRAN) {
		this.biofuelucomeSANFRAN = biofuelucomeSANFRAN;
	}

	public Double getBiofuelfameSANFRAN() {
		return biofuelfameSANFRAN;
	}

	public void setBiofuelfameSANFRAN(Double biofuelfameSANFRAN) {
		this.biofuelfameSANFRAN = biofuelfameSANFRAN;
	}

	public Double getHsfoSANFRANDiff() {
		return hsfoSANFRANDiff;
	}

	public void setHsfoSANFRANDiff(Double hsfoSANFRANDiff) {
		this.hsfoSANFRANDiff = hsfoSANFRANDiff;
	}

	public Double getMgoSANFRANDiff() {
		return mgoSANFRANDiff;
	}

	public void setMgoSANFRANDiff(Double mgoSANFRANDiff) {
		this.mgoSANFRANDiff = mgoSANFRANDiff;
	}

	public Double getLsmgoSANFRANDiff() {
		return lsmgoSANFRANDiff;
	}

	public void setLsmgoSANFRANDiff(Double lsmgoSANFRANDiff) {
		this.lsmgoSANFRANDiff = lsmgoSANFRANDiff;
	}

	public Double getMopsSANFRANDiff() {
		return mopsSANFRANDiff;
	}

	public void setMopsSANFRANDiff(Double mopsSANFRANDiff) {
		this.mopsSANFRANDiff = mopsSANFRANDiff;
	}

	public Double getMopsSANFRANPrevValue() {
		return mopsSANFRANPrevValue;
	}

	public void setMopsSANFRANPrevValue(Double mopsSANFRANPrevValue) {
		this.mopsSANFRANPrevValue = mopsSANFRANPrevValue;
	}

	public Double getVlsfoSANFRANDiff() {
		return vlsfoSANFRANDiff;
	}

	public void setVlsfoSANFRANDiff(Double vlsfoSANFRANDiff) {
		this.vlsfoSANFRANDiff = vlsfoSANFRANDiff;
	}

	public Double getBiofuelSANFRANDiff() {
		return biofuelSANFRANDiff;
	}

	public void setBiofuelSANFRANDiff(Double biofuelSANFRANDiff) {
		this.biofuelSANFRANDiff = biofuelSANFRANDiff;
	}

	public Double getBiofuelucomeSANFRANDiff() {
		return biofuelucomeSANFRANDiff;
	}

	public void setBiofuelucomeSANFRANDiff(Double biofuelucomeSANFRANDiff) {
		this.biofuelucomeSANFRANDiff = biofuelucomeSANFRANDiff;
	}

	public Double getBiofuelfameSANFRANDiff() {
		return biofuelfameSANFRANDiff;
	}

	public void setBiofuelfameSANFRANDiff(Double biofuelfameSANFRANDiff) {
		this.biofuelfameSANFRANDiff = biofuelfameSANFRANDiff;
	}

	public Double getHsfoNEWYOR() {
		return hsfoNEWYOR;
	}

	public void setHsfoNEWYOR(Double hsfoNEWYOR) {
		this.hsfoNEWYOR = hsfoNEWYOR;
	}

	public Double getMgoNEWYOR() {
		return mgoNEWYOR;
	}

	public void setMgoNEWYOR(Double mgoNEWYOR) {
		this.mgoNEWYOR = mgoNEWYOR;
	}

	public Double getLsmgoNEWYOR() {
		return lsmgoNEWYOR;
	}

	public void setLsmgoNEWYOR(Double lsmgoNEWYOR) {
		this.lsmgoNEWYOR = lsmgoNEWYOR;
	}

	public Double getMopsNEWYOR() {
		return mopsNEWYOR;
	}

	public void setMopsNEWYOR(Double mopsNEWYOR) {
		this.mopsNEWYOR = mopsNEWYOR;
	}

	public Double getVlsfoNEWYOR() {
		return vlsfoNEWYOR;
	}

	public void setVlsfoNEWYOR(Double vlsfoNEWYOR) {
		this.vlsfoNEWYOR = vlsfoNEWYOR;
	}

	public Double getBiofuelNEWYOR() {
		return biofuelNEWYOR;
	}

	public void setBiofuelNEWYOR(Double biofuelNEWYOR) {
		this.biofuelNEWYOR = biofuelNEWYOR;
	}

	public Double getBiofuelucomeNEWYOR() {
		return biofuelucomeNEWYOR;
	}

	public void setBiofuelucomeNEWYOR(Double biofuelucomeNEWYOR) {
		this.biofuelucomeNEWYOR = biofuelucomeNEWYOR;
	}

	public Double getBiofuelfameNEWYOR() {
		return biofuelfameNEWYOR;
	}

	public void setBiofuelfameNEWYOR(Double biofuelfameNEWYOR) {
		this.biofuelfameNEWYOR = biofuelfameNEWYOR;
	}

	public Double getHsfoNEWYORDiff() {
		return hsfoNEWYORDiff;
	}

	public void setHsfoNEWYORDiff(Double hsfoNEWYORDiff) {
		this.hsfoNEWYORDiff = hsfoNEWYORDiff;
	}

	public Double getMgoNEWYORDiff() {
		return mgoNEWYORDiff;
	}

	public void setMgoNEWYORDiff(Double mgoNEWYORDiff) {
		this.mgoNEWYORDiff = mgoNEWYORDiff;
	}

	public Double getLsmgoNEWYORDiff() {
		return lsmgoNEWYORDiff;
	}

	public void setLsmgoNEWYORDiff(Double lsmgoNEWYORDiff) {
		this.lsmgoNEWYORDiff = lsmgoNEWYORDiff;
	}

	public Double getMopsNEWYORDiff() {
		return mopsNEWYORDiff;
	}

	public void setMopsNEWYORDiff(Double mopsNEWYORDiff) {
		this.mopsNEWYORDiff = mopsNEWYORDiff;
	}

	public Double getMopsNEWYORPrevValue() {
		return mopsNEWYORPrevValue;
	}

	public void setMopsNEWYORPrevValue(Double mopsNEWYORPrevValue) {
		this.mopsNEWYORPrevValue = mopsNEWYORPrevValue;
	}

	public Double getVlsfoNEWYORDiff() {
		return vlsfoNEWYORDiff;
	}

	public void setVlsfoNEWYORDiff(Double vlsfoNEWYORDiff) {
		this.vlsfoNEWYORDiff = vlsfoNEWYORDiff;
	}

	public Double getBiofuelNEWYORDiff() {
		return biofuelNEWYORDiff;
	}

	public void setBiofuelNEWYORDiff(Double biofuelNEWYORDiff) {
		this.biofuelNEWYORDiff = biofuelNEWYORDiff;
	}

	public Double getBiofuelucomeNEWYORDiff() {
		return biofuelucomeNEWYORDiff;
	}

	public void setBiofuelucomeNEWYORDiff(Double biofuelucomeNEWYORDiff) {
		this.biofuelucomeNEWYORDiff = biofuelucomeNEWYORDiff;
	}

	public Double getBiofuelfameNEWYORDiff() {
		return biofuelfameNEWYORDiff;
	}

	public void setBiofuelfameNEWYORDiff(Double biofuelfameNEWYORDiff) {
		this.biofuelfameNEWYORDiff = biofuelfameNEWYORDiff;
	}

	public Double getHsfoBUENOS() {
		return hsfoBUENOS;
	}

	public void setHsfoBUENOS(Double hsfoBUENOS) {
		this.hsfoBUENOS = hsfoBUENOS;
	}

	public Double getMgoBUENOS() {
		return mgoBUENOS;
	}

	public void setMgoBUENOS(Double mgoBUENOS) {
		this.mgoBUENOS = mgoBUENOS;
	}

	public Double getLsmgoBUENOS() {
		return lsmgoBUENOS;
	}

	public void setLsmgoBUENOS(Double lsmgoBUENOS) {
		this.lsmgoBUENOS = lsmgoBUENOS;
	}

	public Double getMopsBUENOS() {
		return mopsBUENOS;
	}

	public void setMopsBUENOS(Double mopsBUENOS) {
		this.mopsBUENOS = mopsBUENOS;
	}

	public Double getVlsfoBUENOS() {
		return vlsfoBUENOS;
	}

	public void setVlsfoBUENOS(Double vlsfoBUENOS) {
		this.vlsfoBUENOS = vlsfoBUENOS;
	}

	public Double getBiofuelBUENOS() {
		return biofuelBUENOS;
	}

	public void setBiofuelBUENOS(Double biofuelBUENOS) {
		this.biofuelBUENOS = biofuelBUENOS;
	}

	public Double getBiofuelucomeBUENOS() {
		return biofuelucomeBUENOS;
	}

	public void setBiofuelucomeBUENOS(Double biofuelucomeBUENOS) {
		this.biofuelucomeBUENOS = biofuelucomeBUENOS;
	}

	public Double getBiofuelfameBUENOS() {
		return biofuelfameBUENOS;
	}

	public void setBiofuelfameBUENOS(Double biofuelfameBUENOS) {
		this.biofuelfameBUENOS = biofuelfameBUENOS;
	}

	public Double getHsfoBUENOSDiff() {
		return hsfoBUENOSDiff;
	}

	public void setHsfoBUENOSDiff(Double hsfoBUENOSDiff) {
		this.hsfoBUENOSDiff = hsfoBUENOSDiff;
	}

	public Double getMgoBUENOSDiff() {
		return mgoBUENOSDiff;
	}

	public void setMgoBUENOSDiff(Double mgoBUENOSDiff) {
		this.mgoBUENOSDiff = mgoBUENOSDiff;
	}

	public Double getLsmgoBUENOSDiff() {
		return lsmgoBUENOSDiff;
	}

	public void setLsmgoBUENOSDiff(Double lsmgoBUENOSDiff) {
		this.lsmgoBUENOSDiff = lsmgoBUENOSDiff;
	}

	public Double getMopsBUENOSDiff() {
		return mopsBUENOSDiff;
	}

	public void setMopsBUENOSDiff(Double mopsBUENOSDiff) {
		this.mopsBUENOSDiff = mopsBUENOSDiff;
	}

	public Double getMopsBUENOSPrevValue() {
		return mopsBUENOSPrevValue;
	}

	public void setMopsBUENOSPrevValue(Double mopsBUENOSPrevValue) {
		this.mopsBUENOSPrevValue = mopsBUENOSPrevValue;
	}

	public Double getVlsfoBUENOSDiff() {
		return vlsfoBUENOSDiff;
	}

	public void setVlsfoBUENOSDiff(Double vlsfoBUENOSDiff) {
		this.vlsfoBUENOSDiff = vlsfoBUENOSDiff;
	}

	public Double getBiofuelBUENOSDiff() {
		return biofuelBUENOSDiff;
	}

	public void setBiofuelBUENOSDiff(Double biofuelBUENOSDiff) {
		this.biofuelBUENOSDiff = biofuelBUENOSDiff;
	}

	public Double getBiofuelucomeBUENOSDiff() {
		return biofuelucomeBUENOSDiff;
	}

	public void setBiofuelucomeBUENOSDiff(Double biofuelucomeBUENOSDiff) {
		this.biofuelucomeBUENOSDiff = biofuelucomeBUENOSDiff;
	}

	public Double getBiofuelfameBUENOSDiff() {
		return biofuelfameBUENOSDiff;
	}

	public void setBiofuelfameBUENOSDiff(Double biofuelfameBUENOSDiff) {
		this.biofuelfameBUENOSDiff = biofuelfameBUENOSDiff;
	}

	public Double getHsfoCALLAO() {
		return hsfoCALLAO;
	}

	public void setHsfoCALLAO(Double hsfoCALLAO) {
		this.hsfoCALLAO = hsfoCALLAO;
	}

	public Double getMgoCALLAO() {
		return mgoCALLAO;
	}

	public void setMgoCALLAO(Double mgoCALLAO) {
		this.mgoCALLAO = mgoCALLAO;
	}

	public Double getLsmgoCALLAO() {
		return lsmgoCALLAO;
	}

	public void setLsmgoCALLAO(Double lsmgoCALLAO) {
		this.lsmgoCALLAO = lsmgoCALLAO;
	}

	public Double getMopsCALLAO() {
		return mopsCALLAO;
	}

	public void setMopsCALLAO(Double mopsCALLAO) {
		this.mopsCALLAO = mopsCALLAO;
	}

	public Double getVlsfoCALLAO() {
		return vlsfoCALLAO;
	}

	public void setVlsfoCALLAO(Double vlsfoCALLAO) {
		this.vlsfoCALLAO = vlsfoCALLAO;
	}

	public Double getBiofuelCALLAO() {
		return biofuelCALLAO;
	}

	public void setBiofuelCALLAO(Double biofuelCALLAO) {
		this.biofuelCALLAO = biofuelCALLAO;
	}

	public Double getBiofuelucomeCALLAO() {
		return biofuelucomeCALLAO;
	}

	public void setBiofuelucomeCALLAO(Double biofuelucomeCALLAO) {
		this.biofuelucomeCALLAO = biofuelucomeCALLAO;
	}

	public Double getBiofuelfameCALLAO() {
		return biofuelfameCALLAO;
	}

	public void setBiofuelfameCALLAO(Double biofuelfameCALLAO) {
		this.biofuelfameCALLAO = biofuelfameCALLAO;
	}

	public Double getHsfoCALLAODiff() {
		return hsfoCALLAODiff;
	}

	public void setHsfoCALLAODiff(Double hsfoCALLAODiff) {
		this.hsfoCALLAODiff = hsfoCALLAODiff;
	}

	public Double getMgoCALLAODiff() {
		return mgoCALLAODiff;
	}

	public void setMgoCALLAODiff(Double mgoCALLAODiff) {
		this.mgoCALLAODiff = mgoCALLAODiff;
	}

	public Double getLsmgoCALLAODiff() {
		return lsmgoCALLAODiff;
	}

	public void setLsmgoCALLAODiff(Double lsmgoCALLAODiff) {
		this.lsmgoCALLAODiff = lsmgoCALLAODiff;
	}

	public Double getMopsCALLAODiff() {
		return mopsCALLAODiff;
	}

	public void setMopsCALLAODiff(Double mopsCALLAODiff) {
		this.mopsCALLAODiff = mopsCALLAODiff;
	}

	public Double getMopsCALLAOPrevValue() {
		return mopsCALLAOPrevValue;
	}

	public void setMopsCALLAOPrevValue(Double mopsCALLAOPrevValue) {
		this.mopsCALLAOPrevValue = mopsCALLAOPrevValue;
	}

	public Double getVlsfoCALLAODiff() {
		return vlsfoCALLAODiff;
	}

	public void setVlsfoCALLAODiff(Double vlsfoCALLAODiff) {
		this.vlsfoCALLAODiff = vlsfoCALLAODiff;
	}

	public Double getBiofuelCALLAODiff() {
		return biofuelCALLAODiff;
	}

	public void setBiofuelCALLAODiff(Double biofuelCALLAODiff) {
		this.biofuelCALLAODiff = biofuelCALLAODiff;
	}

	public Double getBiofuelucomeCALLAODiff() {
		return biofuelucomeCALLAODiff;
	}

	public void setBiofuelucomeCALLAODiff(Double biofuelucomeCALLAODiff) {
		this.biofuelucomeCALLAODiff = biofuelucomeCALLAODiff;
	}

	public Double getBiofuelfameCALLAODiff() {
		return biofuelfameCALLAODiff;
	}

	public void setBiofuelfameCALLAODiff(Double biofuelfameCALLAODiff) {
		this.biofuelfameCALLAODiff = biofuelfameCALLAODiff;
	}

	public Double getHsfoCARTA() {
		return hsfoCARTA;
	}

	public void setHsfoCARTA(Double hsfoCARTA) {
		this.hsfoCARTA = hsfoCARTA;
	}

	public Double getMgoCARTA() {
		return mgoCARTA;
	}

	public void setMgoCARTA(Double mgoCARTA) {
		this.mgoCARTA = mgoCARTA;
	}

	public Double getLsmgoCARTA() {
		return lsmgoCARTA;
	}

	public void setLsmgoCARTA(Double lsmgoCARTA) {
		this.lsmgoCARTA = lsmgoCARTA;
	}

	public Double getMopsCARTA() {
		return mopsCARTA;
	}

	public void setMopsCARTA(Double mopsCARTA) {
		this.mopsCARTA = mopsCARTA;
	}

	public Double getVlsfoCARTA() {
		return vlsfoCARTA;
	}

	public void setVlsfoCARTA(Double vlsfoCARTA) {
		this.vlsfoCARTA = vlsfoCARTA;
	}

	public Double getBiofuelCARTA() {
		return biofuelCARTA;
	}

	public void setBiofuelCARTA(Double biofuelCARTA) {
		this.biofuelCARTA = biofuelCARTA;
	}

	public Double getBiofuelucomeCARTA() {
		return biofuelucomeCARTA;
	}

	public void setBiofuelucomeCARTA(Double biofuelucomeCARTA) {
		this.biofuelucomeCARTA = biofuelucomeCARTA;
	}

	public Double getBiofuelfameCARTA() {
		return biofuelfameCARTA;
	}

	public void setBiofuelfameCARTA(Double biofuelfameCARTA) {
		this.biofuelfameCARTA = biofuelfameCARTA;
	}

	public Double getHsfoCARTADiff() {
		return hsfoCARTADiff;
	}

	public void setHsfoCARTADiff(Double hsfoCARTADiff) {
		this.hsfoCARTADiff = hsfoCARTADiff;
	}

	public Double getMgoCARTADiff() {
		return mgoCARTADiff;
	}

	public void setMgoCARTADiff(Double mgoCARTADiff) {
		this.mgoCARTADiff = mgoCARTADiff;
	}

	public Double getLsmgoCARTADiff() {
		return lsmgoCARTADiff;
	}

	public void setLsmgoCARTADiff(Double lsmgoCARTADiff) {
		this.lsmgoCARTADiff = lsmgoCARTADiff;
	}

	public Double getMopsCARTADiff() {
		return mopsCARTADiff;
	}

	public void setMopsCARTADiff(Double mopsCARTADiff) {
		this.mopsCARTADiff = mopsCARTADiff;
	}

	public Double getMopsCARTAPrevValue() {
		return mopsCARTAPrevValue;
	}

	public void setMopsCARTAPrevValue(Double mopsCARTAPrevValue) {
		this.mopsCARTAPrevValue = mopsCARTAPrevValue;
	}

	public Double getVlsfoCARTADiff() {
		return vlsfoCARTADiff;
	}

	public void setVlsfoCARTADiff(Double vlsfoCARTADiff) {
		this.vlsfoCARTADiff = vlsfoCARTADiff;
	}

	public Double getBiofuelCARTADiff() {
		return biofuelCARTADiff;
	}

	public void setBiofuelCARTADiff(Double biofuelCARTADiff) {
		this.biofuelCARTADiff = biofuelCARTADiff;
	}

	public Double getBiofuelucomeCARTADiff() {
		return biofuelucomeCARTADiff;
	}

	public void setBiofuelucomeCARTADiff(Double biofuelucomeCARTADiff) {
		this.biofuelucomeCARTADiff = biofuelucomeCARTADiff;
	}

	public Double getBiofuelfameCARTADiff() {
		return biofuelfameCARTADiff;
	}

	public void setBiofuelfameCARTADiff(Double biofuelfameCARTADiff) {
		this.biofuelfameCARTADiff = biofuelfameCARTADiff;
	}

	public Double getHsfoCHARL() {
		return hsfoCHARL;
	}

	public void setHsfoCHARL(Double hsfoCHARL) {
		this.hsfoCHARL = hsfoCHARL;
	}

	public Double getMgoCHARL() {
		return mgoCHARL;
	}

	public void setMgoCHARL(Double mgoCHARL) {
		this.mgoCHARL = mgoCHARL;
	}

	public Double getLsmgoCHARL() {
		return lsmgoCHARL;
	}

	public void setLsmgoCHARL(Double lsmgoCHARL) {
		this.lsmgoCHARL = lsmgoCHARL;
	}

	public Double getMopsCHARL() {
		return mopsCHARL;
	}

	public void setMopsCHARL(Double mopsCHARL) {
		this.mopsCHARL = mopsCHARL;
	}

	public Double getVlsfoCHARL() {
		return vlsfoCHARL;
	}

	public void setVlsfoCHARL(Double vlsfoCHARL) {
		this.vlsfoCHARL = vlsfoCHARL;
	}

	public Double getBiofuelCHARL() {
		return biofuelCHARL;
	}

	public void setBiofuelCHARL(Double biofuelCHARL) {
		this.biofuelCHARL = biofuelCHARL;
	}

	public Double getBiofuelucomeCHARL() {
		return biofuelucomeCHARL;
	}

	public void setBiofuelucomeCHARL(Double biofuelucomeCHARL) {
		this.biofuelucomeCHARL = biofuelucomeCHARL;
	}

	public Double getBiofuelfameCHARL() {
		return biofuelfameCHARL;
	}

	public void setBiofuelfameCHARL(Double biofuelfameCHARL) {
		this.biofuelfameCHARL = biofuelfameCHARL;
	}

	public Double getHsfoCHARLDiff() {
		return hsfoCHARLDiff;
	}

	public void setHsfoCHARLDiff(Double hsfoCHARLDiff) {
		this.hsfoCHARLDiff = hsfoCHARLDiff;
	}

	public Double getMgoCHARLDiff() {
		return mgoCHARLDiff;
	}

	public void setMgoCHARLDiff(Double mgoCHARLDiff) {
		this.mgoCHARLDiff = mgoCHARLDiff;
	}

	public Double getLsmgoCHARLDiff() {
		return lsmgoCHARLDiff;
	}

	public void setLsmgoCHARLDiff(Double lsmgoCHARLDiff) {
		this.lsmgoCHARLDiff = lsmgoCHARLDiff;
	}

	public Double getMopsCHARLDiff() {
		return mopsCHARLDiff;
	}

	public void setMopsCHARLDiff(Double mopsCHARLDiff) {
		this.mopsCHARLDiff = mopsCHARLDiff;
	}

	public Double getMopsCHARLPrevValue() {
		return mopsCHARLPrevValue;
	}

	public void setMopsCHARLPrevValue(Double mopsCHARLPrevValue) {
		this.mopsCHARLPrevValue = mopsCHARLPrevValue;
	}

	public Double getVlsfoCHARLDiff() {
		return vlsfoCHARLDiff;
	}

	public void setVlsfoCHARLDiff(Double vlsfoCHARLDiff) {
		this.vlsfoCHARLDiff = vlsfoCHARLDiff;
	}

	public Double getBiofuelCHARLDiff() {
		return biofuelCHARLDiff;
	}

	public void setBiofuelCHARLDiff(Double biofuelCHARLDiff) {
		this.biofuelCHARLDiff = biofuelCHARLDiff;
	}

	public Double getBiofuelucomeCHARLDiff() {
		return biofuelucomeCHARLDiff;
	}

	public void setBiofuelucomeCHARLDiff(Double biofuelucomeCHARLDiff) {
		this.biofuelucomeCHARLDiff = biofuelucomeCHARLDiff;
	}

	public Double getBiofuelfameCHARLDiff() {
		return biofuelfameCHARLDiff;
	}

	public void setBiofuelfameCHARLDiff(Double biofuelfameCHARLDiff) {
		this.biofuelfameCHARLDiff = biofuelfameCHARLDiff;
	}

	public Double getHsfoGUAYA() {
		return hsfoGUAYA;
	}

	public void setHsfoGUAYA(Double hsfoGUAYA) {
		this.hsfoGUAYA = hsfoGUAYA;
	}

	public Double getMgoGUAYA() {
		return mgoGUAYA;
	}

	public void setMgoGUAYA(Double mgoGUAYA) {
		this.mgoGUAYA = mgoGUAYA;
	}

	public Double getLsmgoGUAYA() {
		return lsmgoGUAYA;
	}

	public void setLsmgoGUAYA(Double lsmgoGUAYA) {
		this.lsmgoGUAYA = lsmgoGUAYA;
	}

	public Double getMopsGUAYA() {
		return mopsGUAYA;
	}

	public void setMopsGUAYA(Double mopsGUAYA) {
		this.mopsGUAYA = mopsGUAYA;
	}

	public Double getVlsfoGUAYA() {
		return vlsfoGUAYA;
	}

	public void setVlsfoGUAYA(Double vlsfoGUAYA) {
		this.vlsfoGUAYA = vlsfoGUAYA;
	}

	public Double getBiofuelGUAYA() {
		return biofuelGUAYA;
	}

	public void setBiofuelGUAYA(Double biofuelGUAYA) {
		this.biofuelGUAYA = biofuelGUAYA;
	}

	public Double getBiofuelucomeGUAYA() {
		return biofuelucomeGUAYA;
	}

	public void setBiofuelucomeGUAYA(Double biofuelucomeGUAYA) {
		this.biofuelucomeGUAYA = biofuelucomeGUAYA;
	}

	public Double getBiofuelfameGUAYA() {
		return biofuelfameGUAYA;
	}

	public void setBiofuelfameGUAYA(Double biofuelfameGUAYA) {
		this.biofuelfameGUAYA = biofuelfameGUAYA;
	}

	public Double getHsfoGUAYADiff() {
		return hsfoGUAYADiff;
	}

	public void setHsfoGUAYADiff(Double hsfoGUAYADiff) {
		this.hsfoGUAYADiff = hsfoGUAYADiff;
	}

	public Double getMgoGUAYADiff() {
		return mgoGUAYADiff;
	}

	public void setMgoGUAYADiff(Double mgoGUAYADiff) {
		this.mgoGUAYADiff = mgoGUAYADiff;
	}

	public Double getLsmgoGUAYADiff() {
		return lsmgoGUAYADiff;
	}

	public void setLsmgoGUAYADiff(Double lsmgoGUAYADiff) {
		this.lsmgoGUAYADiff = lsmgoGUAYADiff;
	}

	public Double getMopsGUAYADiff() {
		return mopsGUAYADiff;
	}

	public void setMopsGUAYADiff(Double mopsGUAYADiff) {
		this.mopsGUAYADiff = mopsGUAYADiff;
	}

	public Double getMopsGUAYAPrevValue() {
		return mopsGUAYAPrevValue;
	}

	public void setMopsGUAYAPrevValue(Double mopsGUAYAPrevValue) {
		this.mopsGUAYAPrevValue = mopsGUAYAPrevValue;
	}

	public Double getVlsfoGUAYADiff() {
		return vlsfoGUAYADiff;
	}

	public void setVlsfoGUAYADiff(Double vlsfoGUAYADiff) {
		this.vlsfoGUAYADiff = vlsfoGUAYADiff;
	}

	public Double getBiofuelGUAYADiff() {
		return biofuelGUAYADiff;
	}

	public void setBiofuelGUAYADiff(Double biofuelGUAYADiff) {
		this.biofuelGUAYADiff = biofuelGUAYADiff;
	}

	public Double getBiofuelucomeGUAYADiff() {
		return biofuelucomeGUAYADiff;
	}

	public void setBiofuelucomeGUAYADiff(Double biofuelucomeGUAYADiff) {
		this.biofuelucomeGUAYADiff = biofuelucomeGUAYADiff;
	}

	public Double getBiofuelfameGUAYADiff() {
		return biofuelfameGUAYADiff;
	}

	public void setBiofuelfameGUAYADiff(Double biofuelfameGUAYADiff) {
		this.biofuelfameGUAYADiff = biofuelfameGUAYADiff;
	}

	public Double getHsfoHOUSTON() {
		return hsfoHOUSTON;
	}

	public void setHsfoHOUSTON(Double hsfoHOUSTON) {
		this.hsfoHOUSTON = hsfoHOUSTON;
	}

	public Double getMgoHOUSTON() {
		return mgoHOUSTON;
	}

	public void setMgoHOUSTON(Double mgoHOUSTON) {
		this.mgoHOUSTON = mgoHOUSTON;
	}

	public Double getLsmgoHOUSTON() {
		return lsmgoHOUSTON;
	}

	public void setLsmgoHOUSTON(Double lsmgoHOUSTON) {
		this.lsmgoHOUSTON = lsmgoHOUSTON;
	}

	public Double getMopsHOUSTON() {
		return mopsHOUSTON;
	}

	public void setMopsHOUSTON(Double mopsHOUSTON) {
		this.mopsHOUSTON = mopsHOUSTON;
	}

	public Double getVlsfoHOUSTON() {
		return vlsfoHOUSTON;
	}

	public void setVlsfoHOUSTON(Double vlsfoHOUSTON) {
		this.vlsfoHOUSTON = vlsfoHOUSTON;
	}

	public Double getBiofuelHOUSTON() {
		return biofuelHOUSTON;
	}

	public void setBiofuelHOUSTON(Double biofuelHOUSTON) {
		this.biofuelHOUSTON = biofuelHOUSTON;
	}

	public Double getBiofuelucomeHOUSTON() {
		return biofuelucomeHOUSTON;
	}

	public void setBiofuelucomeHOUSTON(Double biofuelucomeHOUSTON) {
		this.biofuelucomeHOUSTON = biofuelucomeHOUSTON;
	}

	public Double getBiofuelfameHOUSTON() {
		return biofuelfameHOUSTON;
	}

	public void setBiofuelfameHOUSTON(Double biofuelfameHOUSTON) {
		this.biofuelfameHOUSTON = biofuelfameHOUSTON;
	}

	public Double getHsfoHOUSTONDiff() {
		return hsfoHOUSTONDiff;
	}

	public void setHsfoHOUSTONDiff(Double hsfoHOUSTONDiff) {
		this.hsfoHOUSTONDiff = hsfoHOUSTONDiff;
	}

	public Double getMgoHOUSTONDiff() {
		return mgoHOUSTONDiff;
	}

	public void setMgoHOUSTONDiff(Double mgoHOUSTONDiff) {
		this.mgoHOUSTONDiff = mgoHOUSTONDiff;
	}

	public Double getLsmgoHOUSTONDiff() {
		return lsmgoHOUSTONDiff;
	}

	public void setLsmgoHOUSTONDiff(Double lsmgoHOUSTONDiff) {
		this.lsmgoHOUSTONDiff = lsmgoHOUSTONDiff;
	}

	public Double getMopsHOUSTONDiff() {
		return mopsHOUSTONDiff;
	}

	public void setMopsHOUSTONDiff(Double mopsHOUSTONDiff) {
		this.mopsHOUSTONDiff = mopsHOUSTONDiff;
	}

	public Double getMopsHOUSTONPrevValue() {
		return mopsHOUSTONPrevValue;
	}

	public void setMopsHOUSTONPrevValue(Double mopsHOUSTONPrevValue) {
		this.mopsHOUSTONPrevValue = mopsHOUSTONPrevValue;
	}

	public Double getVlsfoHOUSTONDiff() {
		return vlsfoHOUSTONDiff;
	}

	public void setVlsfoHOUSTONDiff(Double vlsfoHOUSTONDiff) {
		this.vlsfoHOUSTONDiff = vlsfoHOUSTONDiff;
	}

	public Double getBiofuelHOUSTONDiff() {
		return biofuelHOUSTONDiff;
	}

	public void setBiofuelHOUSTONDiff(Double biofuelHOUSTONDiff) {
		this.biofuelHOUSTONDiff = biofuelHOUSTONDiff;
	}

	public Double getBiofuelucomeHOUSTONDiff() {
		return biofuelucomeHOUSTONDiff;
	}

	public void setBiofuelucomeHOUSTONDiff(Double biofuelucomeHOUSTONDiff) {
		this.biofuelucomeHOUSTONDiff = biofuelucomeHOUSTONDiff;
	}

	public Double getBiofuelfameHOUSTONDiff() {
		return biofuelfameHOUSTONDiff;
	}

	public void setBiofuelfameHOUSTONDiff(Double biofuelfameHOUSTONDiff) {
		this.biofuelfameHOUSTONDiff = biofuelfameHOUSTONDiff;
	}

	public Double getHsfoLIBERT() {
		return hsfoLIBERT;
	}

	public void setHsfoLIBERT(Double hsfoLIBERT) {
		this.hsfoLIBERT = hsfoLIBERT;
	}

	public Double getMgoLIBERT() {
		return mgoLIBERT;
	}

	public void setMgoLIBERT(Double mgoLIBERT) {
		this.mgoLIBERT = mgoLIBERT;
	}

	public Double getLsmgoLIBERT() {
		return lsmgoLIBERT;
	}

	public void setLsmgoLIBERT(Double lsmgoLIBERT) {
		this.lsmgoLIBERT = lsmgoLIBERT;
	}

	public Double getMopsLIBERT() {
		return mopsLIBERT;
	}

	public void setMopsLIBERT(Double mopsLIBERT) {
		this.mopsLIBERT = mopsLIBERT;
	}

	public Double getVlsfoLIBERT() {
		return vlsfoLIBERT;
	}

	public void setVlsfoLIBERT(Double vlsfoLIBERT) {
		this.vlsfoLIBERT = vlsfoLIBERT;
	}

	public Double getBiofuelLIBERT() {
		return biofuelLIBERT;
	}

	public void setBiofuelLIBERT(Double biofuelLIBERT) {
		this.biofuelLIBERT = biofuelLIBERT;
	}

	public Double getBiofuelucomeLIBERT() {
		return biofuelucomeLIBERT;
	}

	public void setBiofuelucomeLIBERT(Double biofuelucomeLIBERT) {
		this.biofuelucomeLIBERT = biofuelucomeLIBERT;
	}

	public Double getBiofuelfameLIBERT() {
		return biofuelfameLIBERT;
	}

	public void setBiofuelfameLIBERT(Double biofuelfameLIBERT) {
		this.biofuelfameLIBERT = biofuelfameLIBERT;
	}

	public Double getHsfoLIBERTDiff() {
		return hsfoLIBERTDiff;
	}

	public void setHsfoLIBERTDiff(Double hsfoLIBERTDiff) {
		this.hsfoLIBERTDiff = hsfoLIBERTDiff;
	}

	public Double getMgoLIBERTDiff() {
		return mgoLIBERTDiff;
	}

	public void setMgoLIBERTDiff(Double mgoLIBERTDiff) {
		this.mgoLIBERTDiff = mgoLIBERTDiff;
	}

	public Double getLsmgoLIBERTDiff() {
		return lsmgoLIBERTDiff;
	}

	public void setLsmgoLIBERTDiff(Double lsmgoLIBERTDiff) {
		this.lsmgoLIBERTDiff = lsmgoLIBERTDiff;
	}

	public Double getMopsLIBERTDiff() {
		return mopsLIBERTDiff;
	}

	public void setMopsLIBERTDiff(Double mopsLIBERTDiff) {
		this.mopsLIBERTDiff = mopsLIBERTDiff;
	}

	public Double getMopsLIBERTPrevValue() {
		return mopsLIBERTPrevValue;
	}

	public void setMopsLIBERTPrevValue(Double mopsLIBERTPrevValue) {
		this.mopsLIBERTPrevValue = mopsLIBERTPrevValue;
	}

	public Double getVlsfoLIBERTDiff() {
		return vlsfoLIBERTDiff;
	}

	public void setVlsfoLIBERTDiff(Double vlsfoLIBERTDiff) {
		this.vlsfoLIBERTDiff = vlsfoLIBERTDiff;
	}

	public Double getBiofuelLIBERTDiff() {
		return biofuelLIBERTDiff;
	}

	public void setBiofuelLIBERTDiff(Double biofuelLIBERTDiff) {
		this.biofuelLIBERTDiff = biofuelLIBERTDiff;
	}

	public Double getBiofuelucomeLIBERTDiff() {
		return biofuelucomeLIBERTDiff;
	}

	public void setBiofuelucomeLIBERTDiff(Double biofuelucomeLIBERTDiff) {
		this.biofuelucomeLIBERTDiff = biofuelucomeLIBERTDiff;
	}

	public Double getBiofuelfameLIBERTDiff() {
		return biofuelfameLIBERTDiff;
	}

	public void setBiofuelfameLIBERTDiff(Double biofuelfameLIBERTDiff) {
		this.biofuelfameLIBERTDiff = biofuelfameLIBERTDiff;
	}

	public Double getHsfoMONTE() {
		return hsfoMONTE;
	}

	public void setHsfoMONTE(Double hsfoMONTE) {
		this.hsfoMONTE = hsfoMONTE;
	}

	public Double getMgoMONTE() {
		return mgoMONTE;
	}

	public void setMgoMONTE(Double mgoMONTE) {
		this.mgoMONTE = mgoMONTE;
	}

	public Double getLsmgoMONTE() {
		return lsmgoMONTE;
	}

	public void setLsmgoMONTE(Double lsmgoMONTE) {
		this.lsmgoMONTE = lsmgoMONTE;
	}

	public Double getMopsMONTE() {
		return mopsMONTE;
	}

	public void setMopsMONTE(Double mopsMONTE) {
		this.mopsMONTE = mopsMONTE;
	}

	public Double getVlsfoMONTE() {
		return vlsfoMONTE;
	}

	public void setVlsfoMONTE(Double vlsfoMONTE) {
		this.vlsfoMONTE = vlsfoMONTE;
	}

	public Double getBiofuelMONTE() {
		return biofuelMONTE;
	}

	public void setBiofuelMONTE(Double biofuelMONTE) {
		this.biofuelMONTE = biofuelMONTE;
	}

	public Double getBiofuelucomeMONTE() {
		return biofuelucomeMONTE;
	}

	public void setBiofuelucomeMONTE(Double biofuelucomeMONTE) {
		this.biofuelucomeMONTE = biofuelucomeMONTE;
	}

	public Double getBiofuelfameMONTE() {
		return biofuelfameMONTE;
	}

	public void setBiofuelfameMONTE(Double biofuelfameMONTE) {
		this.biofuelfameMONTE = biofuelfameMONTE;
	}

	public Double getHsfoMONTEDiff() {
		return hsfoMONTEDiff;
	}

	public void setHsfoMONTEDiff(Double hsfoMONTEDiff) {
		this.hsfoMONTEDiff = hsfoMONTEDiff;
	}

	public Double getMgoMONTEDiff() {
		return mgoMONTEDiff;
	}

	public void setMgoMONTEDiff(Double mgoMONTEDiff) {
		this.mgoMONTEDiff = mgoMONTEDiff;
	}

	public Double getLsmgoMONTEDiff() {
		return lsmgoMONTEDiff;
	}

	public void setLsmgoMONTEDiff(Double lsmgoMONTEDiff) {
		this.lsmgoMONTEDiff = lsmgoMONTEDiff;
	}

	public Double getMopsMONTEDiff() {
		return mopsMONTEDiff;
	}

	public void setMopsMONTEDiff(Double mopsMONTEDiff) {
		this.mopsMONTEDiff = mopsMONTEDiff;
	}

	public Double getMopsMONTEPrevValue() {
		return mopsMONTEPrevValue;
	}

	public void setMopsMONTEPrevValue(Double mopsMONTEPrevValue) {
		this.mopsMONTEPrevValue = mopsMONTEPrevValue;
	}

	public Double getVlsfoMONTEDiff() {
		return vlsfoMONTEDiff;
	}

	public void setVlsfoMONTEDiff(Double vlsfoMONTEDiff) {
		this.vlsfoMONTEDiff = vlsfoMONTEDiff;
	}

	public Double getBiofuelMONTEDiff() {
		return biofuelMONTEDiff;
	}

	public void setBiofuelMONTEDiff(Double biofuelMONTEDiff) {
		this.biofuelMONTEDiff = biofuelMONTEDiff;
	}

	public Double getBiofuelucomeMONTEDiff() {
		return biofuelucomeMONTEDiff;
	}

	public void setBiofuelucomeMONTEDiff(Double biofuelucomeMONTEDiff) {
		this.biofuelucomeMONTEDiff = biofuelucomeMONTEDiff;
	}

	public Double getBiofuelfameMONTEDiff() {
		return biofuelfameMONTEDiff;
	}

	public void setBiofuelfameMONTEDiff(Double biofuelfameMONTEDiff) {
		this.biofuelfameMONTEDiff = biofuelfameMONTEDiff;
	}

	public Double getHsfoMONTR() {
		return hsfoMONTR;
	}

	public void setHsfoMONTR(Double hsfoMONTR) {
		this.hsfoMONTR = hsfoMONTR;
	}

	public Double getMgoMONTR() {
		return mgoMONTR;
	}

	public void setMgoMONTR(Double mgoMONTR) {
		this.mgoMONTR = mgoMONTR;
	}

	public Double getLsmgoMONTR() {
		return lsmgoMONTR;
	}

	public void setLsmgoMONTR(Double lsmgoMONTR) {
		this.lsmgoMONTR = lsmgoMONTR;
	}

	public Double getMopsMONTR() {
		return mopsMONTR;
	}

	public void setMopsMONTR(Double mopsMONTR) {
		this.mopsMONTR = mopsMONTR;
	}

	public Double getVlsfoMONTR() {
		return vlsfoMONTR;
	}

	public void setVlsfoMONTR(Double vlsfoMONTR) {
		this.vlsfoMONTR = vlsfoMONTR;
	}

	public Double getBiofuelMONTR() {
		return biofuelMONTR;
	}

	public void setBiofuelMONTR(Double biofuelMONTR) {
		this.biofuelMONTR = biofuelMONTR;
	}

	public Double getBiofuelucomeMONTR() {
		return biofuelucomeMONTR;
	}

	public void setBiofuelucomeMONTR(Double biofuelucomeMONTR) {
		this.biofuelucomeMONTR = biofuelucomeMONTR;
	}

	public Double getBiofuelfameMONTR() {
		return biofuelfameMONTR;
	}

	public void setBiofuelfameMONTR(Double biofuelfameMONTR) {
		this.biofuelfameMONTR = biofuelfameMONTR;
	}

	public Double getHsfoMONTRDiff() {
		return hsfoMONTRDiff;
	}

	public void setHsfoMONTRDiff(Double hsfoMONTRDiff) {
		this.hsfoMONTRDiff = hsfoMONTRDiff;
	}

	public Double getMgoMONTRDiff() {
		return mgoMONTRDiff;
	}

	public void setMgoMONTRDiff(Double mgoMONTRDiff) {
		this.mgoMONTRDiff = mgoMONTRDiff;
	}

	public Double getLsmgoMONTRDiff() {
		return lsmgoMONTRDiff;
	}

	public void setLsmgoMONTRDiff(Double lsmgoMONTRDiff) {
		this.lsmgoMONTRDiff = lsmgoMONTRDiff;
	}

	public Double getMopsMONTRDiff() {
		return mopsMONTRDiff;
	}

	public void setMopsMONTRDiff(Double mopsMONTRDiff) {
		this.mopsMONTRDiff = mopsMONTRDiff;
	}

	public Double getMopsMONTRPrevValue() {
		return mopsMONTRPrevValue;
	}

	public void setMopsMONTRPrevValue(Double mopsMONTRPrevValue) {
		this.mopsMONTRPrevValue = mopsMONTRPrevValue;
	}

	public Double getVlsfoMONTRDiff() {
		return vlsfoMONTRDiff;
	}

	public void setVlsfoMONTRDiff(Double vlsfoMONTRDiff) {
		this.vlsfoMONTRDiff = vlsfoMONTRDiff;
	}

	public Double getBiofuelMONTRDiff() {
		return biofuelMONTRDiff;
	}

	public void setBiofuelMONTRDiff(Double biofuelMONTRDiff) {
		this.biofuelMONTRDiff = biofuelMONTRDiff;
	}

	public Double getBiofuelucomeMONTRDiff() {
		return biofuelucomeMONTRDiff;
	}

	public void setBiofuelucomeMONTRDiff(Double biofuelucomeMONTRDiff) {
		this.biofuelucomeMONTRDiff = biofuelucomeMONTRDiff;
	}

	public Double getBiofuelfameMONTRDiff() {
		return biofuelfameMONTRDiff;
	}

	public void setBiofuelfameMONTRDiff(Double biofuelfameMONTRDiff) {
		this.biofuelfameMONTRDiff = biofuelfameMONTRDiff;
	}

	public Double getHsfoNEWORL() {
		return hsfoNEWORL;
	}

	public void setHsfoNEWORL(Double hsfoNEWORL) {
		this.hsfoNEWORL = hsfoNEWORL;
	}

	public Double getMgoNEWORL() {
		return mgoNEWORL;
	}

	public void setMgoNEWORL(Double mgoNEWORL) {
		this.mgoNEWORL = mgoNEWORL;
	}

	public Double getLsmgoNEWORL() {
		return lsmgoNEWORL;
	}

	public void setLsmgoNEWORL(Double lsmgoNEWORL) {
		this.lsmgoNEWORL = lsmgoNEWORL;
	}

	public Double getMopsNEWORL() {
		return mopsNEWORL;
	}

	public void setMopsNEWORL(Double mopsNEWORL) {
		this.mopsNEWORL = mopsNEWORL;
	}

	public Double getVlsfoNEWORL() {
		return vlsfoNEWORL;
	}

	public void setVlsfoNEWORL(Double vlsfoNEWORL) {
		this.vlsfoNEWORL = vlsfoNEWORL;
	}

	public Double getBiofuelNEWORL() {
		return biofuelNEWORL;
	}

	public void setBiofuelNEWORL(Double biofuelNEWORL) {
		this.biofuelNEWORL = biofuelNEWORL;
	}

	public Double getBiofuelucomeNEWORL() {
		return biofuelucomeNEWORL;
	}

	public void setBiofuelucomeNEWORL(Double biofuelucomeNEWORL) {
		this.biofuelucomeNEWORL = biofuelucomeNEWORL;
	}

	public Double getBiofuelfameNEWORL() {
		return biofuelfameNEWORL;
	}

	public void setBiofuelfameNEWORL(Double biofuelfameNEWORL) {
		this.biofuelfameNEWORL = biofuelfameNEWORL;
	}

	public Double getHsfoNEWORLDiff() {
		return hsfoNEWORLDiff;
	}

	public void setHsfoNEWORLDiff(Double hsfoNEWORLDiff) {
		this.hsfoNEWORLDiff = hsfoNEWORLDiff;
	}

	public Double getMgoNEWORLDiff() {
		return mgoNEWORLDiff;
	}

	public void setMgoNEWORLDiff(Double mgoNEWORLDiff) {
		this.mgoNEWORLDiff = mgoNEWORLDiff;
	}

	public Double getLsmgoNEWORLDiff() {
		return lsmgoNEWORLDiff;
	}

	public void setLsmgoNEWORLDiff(Double lsmgoNEWORLDiff) {
		this.lsmgoNEWORLDiff = lsmgoNEWORLDiff;
	}

	public Double getMopsNEWORLDiff() {
		return mopsNEWORLDiff;
	}

	public void setMopsNEWORLDiff(Double mopsNEWORLDiff) {
		this.mopsNEWORLDiff = mopsNEWORLDiff;
	}

	public Double getMopsNEWORLPrevValue() {
		return mopsNEWORLPrevValue;
	}

	public void setMopsNEWORLPrevValue(Double mopsNEWORLPrevValue) {
		this.mopsNEWORLPrevValue = mopsNEWORLPrevValue;
	}

	public Double getVlsfoNEWORLDiff() {
		return vlsfoNEWORLDiff;
	}

	public void setVlsfoNEWORLDiff(Double vlsfoNEWORLDiff) {
		this.vlsfoNEWORLDiff = vlsfoNEWORLDiff;
	}

	public Double getBiofuelNEWORLDiff() {
		return biofuelNEWORLDiff;
	}

	public void setBiofuelNEWORLDiff(Double biofuelNEWORLDiff) {
		this.biofuelNEWORLDiff = biofuelNEWORLDiff;
	}

	public Double getBiofuelucomeNEWORLDiff() {
		return biofuelucomeNEWORLDiff;
	}

	public void setBiofuelucomeNEWORLDiff(Double biofuelucomeNEWORLDiff) {
		this.biofuelucomeNEWORLDiff = biofuelucomeNEWORLDiff;
	}

	public Double getBiofuelfameNEWORLDiff() {
		return biofuelfameNEWORLDiff;
	}

	public void setBiofuelfameNEWORLDiff(Double biofuelfameNEWORLDiff) {
		this.biofuelfameNEWORLDiff = biofuelfameNEWORLDiff;
	}

	public Double getHsfoNORFOLK() {
		return hsfoNORFOLK;
	}

	public void setHsfoNORFOLK(Double hsfoNORFOLK) {
		this.hsfoNORFOLK = hsfoNORFOLK;
	}

	public Double getMgoNORFOLK() {
		return mgoNORFOLK;
	}

	public void setMgoNORFOLK(Double mgoNORFOLK) {
		this.mgoNORFOLK = mgoNORFOLK;
	}

	public Double getLsmgoNORFOLK() {
		return lsmgoNORFOLK;
	}

	public void setLsmgoNORFOLK(Double lsmgoNORFOLK) {
		this.lsmgoNORFOLK = lsmgoNORFOLK;
	}

	public Double getMopsNORFOLK() {
		return mopsNORFOLK;
	}

	public void setMopsNORFOLK(Double mopsNORFOLK) {
		this.mopsNORFOLK = mopsNORFOLK;
	}

	public Double getVlsfoNORFOLK() {
		return vlsfoNORFOLK;
	}

	public void setVlsfoNORFOLK(Double vlsfoNORFOLK) {
		this.vlsfoNORFOLK = vlsfoNORFOLK;
	}

	public Double getBiofuelNORFOLK() {
		return biofuelNORFOLK;
	}

	public void setBiofuelNORFOLK(Double biofuelNORFOLK) {
		this.biofuelNORFOLK = biofuelNORFOLK;
	}

	public Double getBiofuelucomeNORFOLK() {
		return biofuelucomeNORFOLK;
	}

	public void setBiofuelucomeNORFOLK(Double biofuelucomeNORFOLK) {
		this.biofuelucomeNORFOLK = biofuelucomeNORFOLK;
	}

	public Double getBiofuelfameNORFOLK() {
		return biofuelfameNORFOLK;
	}

	public void setBiofuelfameNORFOLK(Double biofuelfameNORFOLK) {
		this.biofuelfameNORFOLK = biofuelfameNORFOLK;
	}

	public Double getHsfoNORFOLKDiff() {
		return hsfoNORFOLKDiff;
	}

	public void setHsfoNORFOLKDiff(Double hsfoNORFOLKDiff) {
		this.hsfoNORFOLKDiff = hsfoNORFOLKDiff;
	}

	public Double getMgoNORFOLKDiff() {
		return mgoNORFOLKDiff;
	}

	public void setMgoNORFOLKDiff(Double mgoNORFOLKDiff) {
		this.mgoNORFOLKDiff = mgoNORFOLKDiff;
	}

	public Double getLsmgoNORFOLKDiff() {
		return lsmgoNORFOLKDiff;
	}

	public void setLsmgoNORFOLKDiff(Double lsmgoNORFOLKDiff) {
		this.lsmgoNORFOLKDiff = lsmgoNORFOLKDiff;
	}

	public Double getMopsNORFOLKDiff() {
		return mopsNORFOLKDiff;
	}

	public void setMopsNORFOLKDiff(Double mopsNORFOLKDiff) {
		this.mopsNORFOLKDiff = mopsNORFOLKDiff;
	}

	public Double getMopsNORFOLKPrevValue() {
		return mopsNORFOLKPrevValue;
	}

	public void setMopsNORFOLKPrevValue(Double mopsNORFOLKPrevValue) {
		this.mopsNORFOLKPrevValue = mopsNORFOLKPrevValue;
	}

	public Double getVlsfoNORFOLKDiff() {
		return vlsfoNORFOLKDiff;
	}

	public void setVlsfoNORFOLKDiff(Double vlsfoNORFOLKDiff) {
		this.vlsfoNORFOLKDiff = vlsfoNORFOLKDiff;
	}

	public Double getBiofuelNORFOLKDiff() {
		return biofuelNORFOLKDiff;
	}

	public void setBiofuelNORFOLKDiff(Double biofuelNORFOLKDiff) {
		this.biofuelNORFOLKDiff = biofuelNORFOLKDiff;
	}

	public Double getBiofuelucomeNORFOLKDiff() {
		return biofuelucomeNORFOLKDiff;
	}

	public void setBiofuelucomeNORFOLKDiff(Double biofuelucomeNORFOLKDiff) {
		this.biofuelucomeNORFOLKDiff = biofuelucomeNORFOLKDiff;
	}

	public Double getBiofuelfameNORFOLKDiff() {
		return biofuelfameNORFOLKDiff;
	}

	public void setBiofuelfameNORFOLKDiff(Double biofuelfameNORFOLKDiff) {
		this.biofuelfameNORFOLKDiff = biofuelfameNORFOLKDiff;
	}

	public Double getHsfoPHILA() {
		return hsfoPHILA;
	}

	public void setHsfoPHILA(Double hsfoPHILA) {
		this.hsfoPHILA = hsfoPHILA;
	}

	public Double getMgoPHILA() {
		return mgoPHILA;
	}

	public void setMgoPHILA(Double mgoPHILA) {
		this.mgoPHILA = mgoPHILA;
	}

	public Double getLsmgoPHILA() {
		return lsmgoPHILA;
	}

	public void setLsmgoPHILA(Double lsmgoPHILA) {
		this.lsmgoPHILA = lsmgoPHILA;
	}

	public Double getMopsPHILA() {
		return mopsPHILA;
	}

	public void setMopsPHILA(Double mopsPHILA) {
		this.mopsPHILA = mopsPHILA;
	}

	public Double getVlsfoPHILA() {
		return vlsfoPHILA;
	}

	public void setVlsfoPHILA(Double vlsfoPHILA) {
		this.vlsfoPHILA = vlsfoPHILA;
	}

	public Double getBiofuelPHILA() {
		return biofuelPHILA;
	}

	public void setBiofuelPHILA(Double biofuelPHILA) {
		this.biofuelPHILA = biofuelPHILA;
	}

	public Double getBiofuelucomePHILA() {
		return biofuelucomePHILA;
	}

	public void setBiofuelucomePHILA(Double biofuelucomePHILA) {
		this.biofuelucomePHILA = biofuelucomePHILA;
	}

	public Double getBiofuelfamePHILA() {
		return biofuelfamePHILA;
	}

	public void setBiofuelfamePHILA(Double biofuelfamePHILA) {
		this.biofuelfamePHILA = biofuelfamePHILA;
	}

	public Double getHsfoPHILADiff() {
		return hsfoPHILADiff;
	}

	public void setHsfoPHILADiff(Double hsfoPHILADiff) {
		this.hsfoPHILADiff = hsfoPHILADiff;
	}

	public Double getMgoPHILADiff() {
		return mgoPHILADiff;
	}

	public void setMgoPHILADiff(Double mgoPHILADiff) {
		this.mgoPHILADiff = mgoPHILADiff;
	}

	public Double getLsmgoPHILADiff() {
		return lsmgoPHILADiff;
	}

	public void setLsmgoPHILADiff(Double lsmgoPHILADiff) {
		this.lsmgoPHILADiff = lsmgoPHILADiff;
	}

	public Double getMopsPHILADiff() {
		return mopsPHILADiff;
	}

	public void setMopsPHILADiff(Double mopsPHILADiff) {
		this.mopsPHILADiff = mopsPHILADiff;
	}

	public Double getMopsPHILAPrevValue() {
		return mopsPHILAPrevValue;
	}

	public void setMopsPHILAPrevValue(Double mopsPHILAPrevValue) {
		this.mopsPHILAPrevValue = mopsPHILAPrevValue;
	}

	public Double getVlsfoPHILADiff() {
		return vlsfoPHILADiff;
	}

	public void setVlsfoPHILADiff(Double vlsfoPHILADiff) {
		this.vlsfoPHILADiff = vlsfoPHILADiff;
	}

	public Double getBiofuelPHILADiff() {
		return biofuelPHILADiff;
	}

	public void setBiofuelPHILADiff(Double biofuelPHILADiff) {
		this.biofuelPHILADiff = biofuelPHILADiff;
	}

	public Double getBiofuelucomePHILADiff() {
		return biofuelucomePHILADiff;
	}

	public void setBiofuelucomePHILADiff(Double biofuelucomePHILADiff) {
		this.biofuelucomePHILADiff = biofuelucomePHILADiff;
	}

	public Double getBiofuelfamePHILADiff() {
		return biofuelfamePHILADiff;
	}

	public void setBiofuelfamePHILADiff(Double biofuelfamePHILADiff) {
		this.biofuelfamePHILADiff = biofuelfamePHILADiff;
	}

	public Double getHsfoSANTOS() {
		return hsfoSANTOS;
	}

	public void setHsfoSANTOS(Double hsfoSANTOS) {
		this.hsfoSANTOS = hsfoSANTOS;
	}

	public Double getMgoSANTOS() {
		return mgoSANTOS;
	}

	public void setMgoSANTOS(Double mgoSANTOS) {
		this.mgoSANTOS = mgoSANTOS;
	}

	public Double getLsmgoSANTOS() {
		return lsmgoSANTOS;
	}

	public void setLsmgoSANTOS(Double lsmgoSANTOS) {
		this.lsmgoSANTOS = lsmgoSANTOS;
	}

	public Double getMopsSANTOS() {
		return mopsSANTOS;
	}

	public void setMopsSANTOS(Double mopsSANTOS) {
		this.mopsSANTOS = mopsSANTOS;
	}

	public Double getVlsfoSANTOS() {
		return vlsfoSANTOS;
	}

	public void setVlsfoSANTOS(Double vlsfoSANTOS) {
		this.vlsfoSANTOS = vlsfoSANTOS;
	}

	public Double getBiofuelSANTOS() {
		return biofuelSANTOS;
	}

	public void setBiofuelSANTOS(Double biofuelSANTOS) {
		this.biofuelSANTOS = biofuelSANTOS;
	}

	public Double getBiofuelucomeSANTOS() {
		return biofuelucomeSANTOS;
	}

	public void setBiofuelucomeSANTOS(Double biofuelucomeSANTOS) {
		this.biofuelucomeSANTOS = biofuelucomeSANTOS;
	}

	public Double getBiofuelfameSANTOS() {
		return biofuelfameSANTOS;
	}

	public void setBiofuelfameSANTOS(Double biofuelfameSANTOS) {
		this.biofuelfameSANTOS = biofuelfameSANTOS;
	}

	public Double getHsfoSANTOSDiff() {
		return hsfoSANTOSDiff;
	}

	public void setHsfoSANTOSDiff(Double hsfoSANTOSDiff) {
		this.hsfoSANTOSDiff = hsfoSANTOSDiff;
	}

	public Double getMgoSANTOSDiff() {
		return mgoSANTOSDiff;
	}

	public void setMgoSANTOSDiff(Double mgoSANTOSDiff) {
		this.mgoSANTOSDiff = mgoSANTOSDiff;
	}

	public Double getLsmgoSANTOSDiff() {
		return lsmgoSANTOSDiff;
	}

	public void setLsmgoSANTOSDiff(Double lsmgoSANTOSDiff) {
		this.lsmgoSANTOSDiff = lsmgoSANTOSDiff;
	}

	public Double getMopsSANTOSDiff() {
		return mopsSANTOSDiff;
	}

	public void setMopsSANTOSDiff(Double mopsSANTOSDiff) {
		this.mopsSANTOSDiff = mopsSANTOSDiff;
	}

	public Double getMopsSANTOSPrevValue() {
		return mopsSANTOSPrevValue;
	}

	public void setMopsSANTOSPrevValue(Double mopsSANTOSPrevValue) {
		this.mopsSANTOSPrevValue = mopsSANTOSPrevValue;
	}

	public Double getVlsfoSANTOSDiff() {
		return vlsfoSANTOSDiff;
	}

	public void setVlsfoSANTOSDiff(Double vlsfoSANTOSDiff) {
		this.vlsfoSANTOSDiff = vlsfoSANTOSDiff;
	}

	public Double getBiofuelSANTOSDiff() {
		return biofuelSANTOSDiff;
	}

	public void setBiofuelSANTOSDiff(Double biofuelSANTOSDiff) {
		this.biofuelSANTOSDiff = biofuelSANTOSDiff;
	}

	public Double getBiofuelucomeSANTOSDiff() {
		return biofuelucomeSANTOSDiff;
	}

	public void setBiofuelucomeSANTOSDiff(Double biofuelucomeSANTOSDiff) {
		this.biofuelucomeSANTOSDiff = biofuelucomeSANTOSDiff;
	}

	public Double getBiofuelfameSANTOSDiff() {
		return biofuelfameSANTOSDiff;
	}

	public void setBiofuelfameSANTOSDiff(Double biofuelfameSANTOSDiff) {
		this.biofuelfameSANTOSDiff = biofuelfameSANTOSDiff;
	}

	public Double getHsfoSEATTL() {
		return hsfoSEATTL;
	}

	public void setHsfoSEATTL(Double hsfoSEATTL) {
		this.hsfoSEATTL = hsfoSEATTL;
	}

	public Double getMgoSEATTL() {
		return mgoSEATTL;
	}

	public void setMgoSEATTL(Double mgoSEATTL) {
		this.mgoSEATTL = mgoSEATTL;
	}

	public Double getLsmgoSEATTL() {
		return lsmgoSEATTL;
	}

	public void setLsmgoSEATTL(Double lsmgoSEATTL) {
		this.lsmgoSEATTL = lsmgoSEATTL;
	}

	public Double getMopsSEATTL() {
		return mopsSEATTL;
	}

	public void setMopsSEATTL(Double mopsSEATTL) {
		this.mopsSEATTL = mopsSEATTL;
	}

	public Double getVlsfoSEATTL() {
		return vlsfoSEATTL;
	}

	public void setVlsfoSEATTL(Double vlsfoSEATTL) {
		this.vlsfoSEATTL = vlsfoSEATTL;
	}

	public Double getBiofuelSEATTL() {
		return biofuelSEATTL;
	}

	public void setBiofuelSEATTL(Double biofuelSEATTL) {
		this.biofuelSEATTL = biofuelSEATTL;
	}

	public Double getBiofuelucomeSEATTL() {
		return biofuelucomeSEATTL;
	}

	public void setBiofuelucomeSEATTL(Double biofuelucomeSEATTL) {
		this.biofuelucomeSEATTL = biofuelucomeSEATTL;
	}

	public Double getBiofuelfameSEATTL() {
		return biofuelfameSEATTL;
	}

	public void setBiofuelfameSEATTL(Double biofuelfameSEATTL) {
		this.biofuelfameSEATTL = biofuelfameSEATTL;
	}

	public Double getHsfoSEATTLDiff() {
		return hsfoSEATTLDiff;
	}

	public void setHsfoSEATTLDiff(Double hsfoSEATTLDiff) {
		this.hsfoSEATTLDiff = hsfoSEATTLDiff;
	}

	public Double getMgoSEATTLDiff() {
		return mgoSEATTLDiff;
	}

	public void setMgoSEATTLDiff(Double mgoSEATTLDiff) {
		this.mgoSEATTLDiff = mgoSEATTLDiff;
	}

	public Double getLsmgoSEATTLDiff() {
		return lsmgoSEATTLDiff;
	}

	public void setLsmgoSEATTLDiff(Double lsmgoSEATTLDiff) {
		this.lsmgoSEATTLDiff = lsmgoSEATTLDiff;
	}

	public Double getMopsSEATTLDiff() {
		return mopsSEATTLDiff;
	}

	public void setMopsSEATTLDiff(Double mopsSEATTLDiff) {
		this.mopsSEATTLDiff = mopsSEATTLDiff;
	}

	public Double getMopsSEATTLPrevValue() {
		return mopsSEATTLPrevValue;
	}

	public void setMopsSEATTLPrevValue(Double mopsSEATTLPrevValue) {
		this.mopsSEATTLPrevValue = mopsSEATTLPrevValue;
	}

	public Double getVlsfoSEATTLDiff() {
		return vlsfoSEATTLDiff;
	}

	public void setVlsfoSEATTLDiff(Double vlsfoSEATTLDiff) {
		this.vlsfoSEATTLDiff = vlsfoSEATTLDiff;
	}

	public Double getBiofuelSEATTLDiff() {
		return biofuelSEATTLDiff;
	}

	public void setBiofuelSEATTLDiff(Double biofuelSEATTLDiff) {
		this.biofuelSEATTLDiff = biofuelSEATTLDiff;
	}

	public Double getBiofuelucomeSEATTLDiff() {
		return biofuelucomeSEATTLDiff;
	}

	public void setBiofuelucomeSEATTLDiff(Double biofuelucomeSEATTLDiff) {
		this.biofuelucomeSEATTLDiff = biofuelucomeSEATTLDiff;
	}

	public Double getBiofuelfameSEATTLDiff() {
		return biofuelfameSEATTLDiff;
	}

	public void setBiofuelfameSEATTLDiff(Double biofuelfameSEATTLDiff) {
		this.biofuelfameSEATTLDiff = biofuelfameSEATTLDiff;
	}

	public Double getHsfoVANCOU() {
		return hsfoVANCOU;
	}

	public void setHsfoVANCOU(Double hsfoVANCOU) {
		this.hsfoVANCOU = hsfoVANCOU;
	}

	public Double getMgoVANCOU() {
		return mgoVANCOU;
	}

	public void setMgoVANCOU(Double mgoVANCOU) {
		this.mgoVANCOU = mgoVANCOU;
	}

	public Double getLsmgoVANCOU() {
		return lsmgoVANCOU;
	}

	public void setLsmgoVANCOU(Double lsmgoVANCOU) {
		this.lsmgoVANCOU = lsmgoVANCOU;
	}

	public Double getMopsVANCOU() {
		return mopsVANCOU;
	}

	public void setMopsVANCOU(Double mopsVANCOU) {
		this.mopsVANCOU = mopsVANCOU;
	}

	public Double getVlsfoVANCOU() {
		return vlsfoVANCOU;
	}

	public void setVlsfoVANCOU(Double vlsfoVANCOU) {
		this.vlsfoVANCOU = vlsfoVANCOU;
	}

	public Double getBiofuelVANCOU() {
		return biofuelVANCOU;
	}

	public void setBiofuelVANCOU(Double biofuelVANCOU) {
		this.biofuelVANCOU = biofuelVANCOU;
	}

	public Double getBiofuelucomeVANCOU() {
		return biofuelucomeVANCOU;
	}

	public void setBiofuelucomeVANCOU(Double biofuelucomeVANCOU) {
		this.biofuelucomeVANCOU = biofuelucomeVANCOU;
	}

	public Double getBiofuelfameVANCOU() {
		return biofuelfameVANCOU;
	}

	public void setBiofuelfameVANCOU(Double biofuelfameVANCOU) {
		this.biofuelfameVANCOU = biofuelfameVANCOU;
	}

	public Double getHsfoVANCOUDiff() {
		return hsfoVANCOUDiff;
	}

	public void setHsfoVANCOUDiff(Double hsfoVANCOUDiff) {
		this.hsfoVANCOUDiff = hsfoVANCOUDiff;
	}

	public Double getMgoVANCOUDiff() {
		return mgoVANCOUDiff;
	}

	public void setMgoVANCOUDiff(Double mgoVANCOUDiff) {
		this.mgoVANCOUDiff = mgoVANCOUDiff;
	}

	public Double getLsmgoVANCOUDiff() {
		return lsmgoVANCOUDiff;
	}

	public void setLsmgoVANCOUDiff(Double lsmgoVANCOUDiff) {
		this.lsmgoVANCOUDiff = lsmgoVANCOUDiff;
	}

	public Double getMopsVANCOUDiff() {
		return mopsVANCOUDiff;
	}

	public void setMopsVANCOUDiff(Double mopsVANCOUDiff) {
		this.mopsVANCOUDiff = mopsVANCOUDiff;
	}

	public Double getMopsVANCOUPrevValue() {
		return mopsVANCOUPrevValue;
	}

	public void setMopsVANCOUPrevValue(Double mopsVANCOUPrevValue) {
		this.mopsVANCOUPrevValue = mopsVANCOUPrevValue;
	}

	public Double getVlsfoVANCOUDiff() {
		return vlsfoVANCOUDiff;
	}

	public void setVlsfoVANCOUDiff(Double vlsfoVANCOUDiff) {
		this.vlsfoVANCOUDiff = vlsfoVANCOUDiff;
	}

	public Double getBiofuelVANCOUDiff() {
		return biofuelVANCOUDiff;
	}

	public void setBiofuelVANCOUDiff(Double biofuelVANCOUDiff) {
		this.biofuelVANCOUDiff = biofuelVANCOUDiff;
	}

	public Double getBiofuelucomeVANCOUDiff() {
		return biofuelucomeVANCOUDiff;
	}

	public void setBiofuelucomeVANCOUDiff(Double biofuelucomeVANCOUDiff) {
		this.biofuelucomeVANCOUDiff = biofuelucomeVANCOUDiff;
	}

	public Double getBiofuelfameVANCOUDiff() {
		return biofuelfameVANCOUDiff;
	}

	public void setBiofuelfameVANCOUDiff(Double biofuelfameVANCOUDiff) {
		this.biofuelfameVANCOUDiff = biofuelfameVANCOUDiff;
	}

	public Double getHsfoVALPAR() {
		return hsfoVALPAR;
	}

	public void setHsfoVALPAR(Double hsfoVALPAR) {
		this.hsfoVALPAR = hsfoVALPAR;
	}

	public Double getMgoVALPAR() {
		return mgoVALPAR;
	}

	public void setMgoVALPAR(Double mgoVALPAR) {
		this.mgoVALPAR = mgoVALPAR;
	}

	public Double getLsmgoVALPAR() {
		return lsmgoVALPAR;
	}

	public void setLsmgoVALPAR(Double lsmgoVALPAR) {
		this.lsmgoVALPAR = lsmgoVALPAR;
	}

	public Double getMopsVALPAR() {
		return mopsVALPAR;
	}

	public void setMopsVALPAR(Double mopsVALPAR) {
		this.mopsVALPAR = mopsVALPAR;
	}

	public Double getVlsfoVALPAR() {
		return vlsfoVALPAR;
	}

	public void setVlsfoVALPAR(Double vlsfoVALPAR) {
		this.vlsfoVALPAR = vlsfoVALPAR;
	}

	public Double getBiofuelVALPAR() {
		return biofuelVALPAR;
	}

	public void setBiofuelVALPAR(Double biofuelVALPAR) {
		this.biofuelVALPAR = biofuelVALPAR;
	}

	public Double getBiofuelucomeVALPAR() {
		return biofuelucomeVALPAR;
	}

	public void setBiofuelucomeVALPAR(Double biofuelucomeVALPAR) {
		this.biofuelucomeVALPAR = biofuelucomeVALPAR;
	}

	public Double getBiofuelfameVALPAR() {
		return biofuelfameVALPAR;
	}

	public void setBiofuelfameVALPAR(Double biofuelfameVALPAR) {
		this.biofuelfameVALPAR = biofuelfameVALPAR;
	}

	public Double getHsfoVALPARDiff() {
		return hsfoVALPARDiff;
	}

	public void setHsfoVALPARDiff(Double hsfoVALPARDiff) {
		this.hsfoVALPARDiff = hsfoVALPARDiff;
	}

	public Double getMgoVALPARDiff() {
		return mgoVALPARDiff;
	}

	public void setMgoVALPARDiff(Double mgoVALPARDiff) {
		this.mgoVALPARDiff = mgoVALPARDiff;
	}

	public Double getLsmgoVALPARDiff() {
		return lsmgoVALPARDiff;
	}

	public void setLsmgoVALPARDiff(Double lsmgoVALPARDiff) {
		this.lsmgoVALPARDiff = lsmgoVALPARDiff;
	}

	public Double getMopsVALPARDiff() {
		return mopsVALPARDiff;
	}

	public void setMopsVALPARDiff(Double mopsVALPARDiff) {
		this.mopsVALPARDiff = mopsVALPARDiff;
	}

	public Double getMopsVALPARPrevValue() {
		return mopsVALPARPrevValue;
	}

	public void setMopsVALPARPrevValue(Double mopsVALPARPrevValue) {
		this.mopsVALPARPrevValue = mopsVALPARPrevValue;
	}

	public Double getVlsfoVALPARDiff() {
		return vlsfoVALPARDiff;
	}

	public void setVlsfoVALPARDiff(Double vlsfoVALPARDiff) {
		this.vlsfoVALPARDiff = vlsfoVALPARDiff;
	}

	public Double getBiofuelVALPARDiff() {
		return biofuelVALPARDiff;
	}

	public void setBiofuelVALPARDiff(Double biofuelVALPARDiff) {
		this.biofuelVALPARDiff = biofuelVALPARDiff;
	}

	public Double getBiofuelucomeVALPARDiff() {
		return biofuelucomeVALPARDiff;
	}

	public void setBiofuelucomeVALPARDiff(Double biofuelucomeVALPARDiff) {
		this.biofuelucomeVALPARDiff = biofuelucomeVALPARDiff;
	}

	public Double getBiofuelfameVALPARDiff() {
		return biofuelfameVALPARDiff;
	}

	public void setBiofuelfameVALPARDiff(Double biofuelfameVALPARDiff) {
		this.biofuelfameVALPARDiff = biofuelfameVALPARDiff;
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
