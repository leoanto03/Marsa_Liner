package com.feedertech.operation.report.voyageCosting;

import java.util.List;

public class VoyageCosting{

	private static final long serialVersionUID = 1L;
	
	
	// pending WPR values
	
	private String sector;
	private String voyage;
	private String onhireDate;
	private String commencement;
	private String completion;
	private String offhireDate;
	private String offhireEndDate;
	private String proformaDays;
	private String actualDays;
	private String variance;
	private String offHiredays;
	private String fohsProforma;
	private String fohsActual;
	private String goProforma;
	private String goActual;
	private String golsProforma;
	private String golsActual;
	private String fovlsProforma;
	private String fovlsActual;
	private String speedProforma;
	private String speedActual;
	private String offDeductProforma;
	private String offDeductActual;
	private String grt;
	private String foSea;
	private String nrt;
	private String goSea;
	private String foPort;
	private String remark;
	private String portRotation;
	private String review;
	private String command;
	private String vesselId;
	private String rvcRegenDate;
	private String reviewHOD;
	private String commandHOD;
	private String reviewCapt;
	private String commandCapt;
	private String hodStatus;
	private String captStatus;
	private double qty = 0.0;
	private double rate = 0.0; 
	private double proformaCost;
	private double bunkerRate;
	private double performed;
	private Integer proformavs;
	private Integer actualvs; 
	private String sector_id;
	private String vesselName;
 	private String port_rotation;
 	private String completiondate;
 	private String commencedate;
 	private double voyageCost;
 	private double proformaVS;
 	private double actualVS;
 	private String createdBy;
 	private String createdDate;
 	private String hodReviewBy;
 	private String capReviewBy;
 	private String approveStatus;
 	private String rvcVoyageApproveBy;
 	private String approveDate;
 	
 	
	 
	 

	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	public String getPort_rotation() {
		return port_rotation;
	}

	public void setPort_rotation(String port_rotation) {
		this.port_rotation = port_rotation;
	}

	public String getCompletiondate() {
		return completiondate;
	}

	public void setCompletiondate(String completiondate) {
		this.completiondate = completiondate;
	}

	public String getCommencedate() {
		return commencedate;
	}

	public void setCommencedate(String commencedate) {
		this.commencedate = commencedate;
	}

	public double getVoyageCost() {
		return voyageCost;
	}

	public void setVoyageCost(double voyageCost) {
		this.voyageCost = voyageCost;
	}

	public double getProformaVS() {
		return proformaVS;
	}

	public void setProformaVS(double proformaVS) {
		this.proformaVS = proformaVS;
	}

	public double getActualVS() {
		return actualVS;
	}

	public void setActualVS(double actualVS) {
		this.actualVS = actualVS;
	}

	public String getSector_id() {
		return sector_id;
	}

	public void setSector_id(String sector_id) {
		this.sector_id = sector_id;
	}

	public double getPerformed() {
		return performed;
	}

	public void setPerformed(double performed) {
		this.performed = performed;
	}

	public Integer getProformavs() {
		return proformavs;
	}

	public void setProformavs(Integer proformavs) {
		this.proformavs = proformavs;
	}

	public Integer getActualvs() {
		return actualvs;
	}

	public void setActualvs(Integer actualvs) {
		this.actualvs = actualvs;
	}

	public double getProformaCost() {
		return proformaCost;
	}

	public void setProformaCost(double proformaCost) {
		this.proformaCost = proformaCost;
	}

	public double getBunkerRate() {
		return bunkerRate;
	}

	public void setBunkerRate(double bunkerRate) {
		this.bunkerRate = bunkerRate;
	}

	public double getQty() {
		return qty;
	}

	public void setQty(double qty) {
		this.qty = qty;
	}

	public double getRate() {
		return rate;
	}

	public void setRate(double rate) {
		this.rate = rate;
	}

	public String getReviewHOD() {
		return reviewHOD;
	}

	public void setReviewHOD(String reviewHOD) {
		this.reviewHOD = reviewHOD;
	}

	public String getCommandHOD() {
		return commandHOD;
	}

	public void setCommandHOD(String commandHOD) {
		this.commandHOD = commandHOD;
	}

	public String getReviewCapt() {
		return reviewCapt;
	}

	public void setReviewCapt(String reviewCapt) {
		this.reviewCapt = reviewCapt;
	}

	public String getCommandCapt() {
		return commandCapt;
	}

	public void setCommandCapt(String commandCapt) {
		this.commandCapt = commandCapt;
	}

	public String getHodStatus() {
		return hodStatus;
	}

	public void setHodStatus(String hodStatus) {
		this.hodStatus = hodStatus;
	}

	public String getCaptStatus() {
		return captStatus;
	}

	public void setCaptStatus(String captStatus) {
		this.captStatus = captStatus;
	}

	public String getRvcRegenDate() {
		return rvcRegenDate;
	}

	public void setRvcRegenDate(String rvcRegenDate) {
		this.rvcRegenDate = rvcRegenDate;
	}

	public String getPortRotation() {
		return portRotation;
	}

	public void setPortRotation(String portRotation) {
		this.portRotation = portRotation;
	}

	public String getReview() {
		return review;
	}

	public void setReview(String review) {
		this.review = review;
	}

	public String getCommand() {
		return command;
	}

	public void setCommand(String command) {
		this.command = command;
	}

	public String getVesselId() {
		return vesselId;
	}

	public void setVesselId(String vesselId) {
		this.vesselId = vesselId;
	}

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	private Double actual;


	public Double getActual() {
		return actual;
	}

	public void setActual(Double actual) {
		this.actual = actual;
	}

	public Double getProforma() {
		return proforma;
	}

	public void setProforma(Double proforma) {
		this.proforma = proforma;
	}

	public Double getDifference() {
		return difference;
	}

	public void setDifference(Double difference) {
		this.difference = difference;
	}

	private Double proforma;
	private Double difference;

	public String getFoPort() {
		return foPort;
	}

	public void setFoPort(String foPort) {
		this.foPort = foPort;
	}

	private String voa;
	private String goPort;
	private String charterRate;
	private String charterProforma;
	private String charterActual;
	private String charterOffHireProforma;
	private String charterOffHireActual;
	private String openFohs;
	private String openGo;
	private String openGols;
	private String openFovls;
	private String supplyFohs;
	private String supplyGo;
	private String supplyGols;
	private String supplyFovls;
	private String closeFohs;
	private String closeGo;
	private String closeGols;
	private String closeFovls;
	private String clProforma;
	private String clActual;
	private String awrpProforma;
	private String awrpActual;
	private String ewriProforma;
	private String ewriActual;
	private String krProforma;
	private String krActual;
	private String lohProforma;
	private String lohActual;
	private String armProforma;
	private String armActual;
	private String miscProforma;
	private String miscActual;
	private String cveProforma;
	private String cveActual;
	private String ssrProforma;
	private String ssrActual;
	private String loa;
	
	
	
	
	// end pending WPR vlaues

	public String getLoa() {
		return loa;
	}

	public void setLoa(String loa) {
		this.loa = loa;
	}

	public String getSector() {
		return sector;
	}

	public void setSector(String sector) {
		this.sector = sector;
	}

	public String getVoyage() {
		return voyage;
	}

	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}

	public String getOnhireDate() {
		return onhireDate;
	}

	public void setOnhireDate(String onhireDate) {
		this.onhireDate = onhireDate;
	}

	public String getCommencement() {
		return commencement;
	}

	public void setCommencement(String commencement) {
		this.commencement = commencement;
	}

	public String getCompletion() {
		return completion;
	}

	public void setCompletion(String completion) {
		this.completion = completion;
	}

	public String getOffhireDate() {
		return offhireDate;
	}

	public void setOffhireDate(String offhireDate) {
		this.offhireDate = offhireDate;
	}

	public String getOffhireEndDate() {
		return offhireEndDate;
	}

	public void setOffhireEndDate(String offhireEndDate) {
		this.offhireEndDate = offhireEndDate;
	}

	public String getProformaDays() {
		return proformaDays;
	}

	public void setProformaDays(String proformaDays) {
		this.proformaDays = proformaDays;
	}

	public String getActualDays() {
		return actualDays;
	}

	public void setActualDays(String actualDays) {
		this.actualDays = actualDays;
	}

	public String getVariance() {
		return variance;
	}

	public void setVariance(String variance) {
		this.variance = variance;
	}

	public String getOffHiredays() {
		return offHiredays;
	}

	public void setOffHiredays(String offHiredays) {
		this.offHiredays = offHiredays;
	}

	public String getFohsProforma() {
		return fohsProforma;
	}

	public void setFohsProforma(String fohsProforma) {
		this.fohsProforma = fohsProforma;
	}

	public String getFohsActual() {
		return fohsActual;
	}

	public void setFohsActual(String fohsActual) {
		this.fohsActual = fohsActual;
	}

	public String getGoProforma() {
		return goProforma;
	}

	public void setGoProforma(String goProforma) {
		this.goProforma = goProforma;
	}

	public String getGoActual() {
		return goActual;
	}

	public void setGoActual(String goActual) {
		this.goActual = goActual;
	}

	public String getGolsProforma() {
		return golsProforma;
	}

	public void setGolsProforma(String golsProforma) {
		this.golsProforma = golsProforma;
	}

	public String getGolsActual() {
		return golsActual;
	}

	public void setGolsActual(String golsActual) {
		this.golsActual = golsActual;
	}

	public String getFovlsProforma() {
		return fovlsProforma;
	}

	public void setFovlsProforma(String fovlsProforma) {
		this.fovlsProforma = fovlsProforma;
	}

	public String getFovlsActual() {
		return fovlsActual;
	}

	public void setFovlsActual(String fovlsActual) {
		this.fovlsActual = fovlsActual;
	}

	public String getSpeedProforma() {
		return speedProforma;
	}

	public void setSpeedProforma(String speedProforma) {
		this.speedProforma = speedProforma;
	}

	public String getSpeedActual() {
		return speedActual;
	}

	public void setSpeedActual(String speedActual) {
		this.speedActual = speedActual;
	}

	public String getOffDeductProforma() {
		return offDeductProforma;
	}

	public void setOffDeductProforma(String offDeductProforma) {
		this.offDeductProforma = offDeductProforma;
	}

	public String getOffDeductActual() {
		return offDeductActual;
	}

	public void setOffDeductActual(String offDeductActual) {
		this.offDeductActual = offDeductActual;
	}

	public String getGrt() {
		return grt;
	}

	public void setGrt(String grt) {
		this.grt = grt;
	}

	public String getFoSea() {
		return foSea;
	}

	public void setFoSea(String foSea) {
		this.foSea = foSea;
	}

	public String getNrt() {
		return nrt;
	}

	public void setNrt(String nrt) {
		this.nrt = nrt;
	}

	public String getGoSea() {
		return goSea;
	}

	public void setGoSea(String goSea) {
		this.goSea = goSea;
	}

	public String getVoa() {
		return voa;
	}

	public void setVoa(String voa) {
		this.voa = voa;
	}

	public String getGoPort() {
		return goPort;
	}

	public void setGoPort(String goPort) {
		this.goPort = goPort;
	}

	public String getCharterRate() {
		return charterRate;
	}

	public void setCharterRate(String charterRate) {
		this.charterRate = charterRate;
	}

	public String getCharterProforma() {
		return charterProforma;
	}

	public void setCharterProforma(String charterProforma) {
		this.charterProforma = charterProforma;
	}

	public String getCharterActual() {
		return charterActual;
	}

	public void setCharterActual(String charterActual) {
		this.charterActual = charterActual;
	}

	public String getCharterOffHireProforma() {
		return charterOffHireProforma;
	}

	public void setCharterOffHireProforma(String charterOffHireProforma) {
		this.charterOffHireProforma = charterOffHireProforma;
	}

	public String getCharterOffHireActual() {
		return charterOffHireActual;
	}

	public void setCharterOffHireActual(String charterOffHireActual) {
		this.charterOffHireActual = charterOffHireActual;
	}

	public String getOpenFohs() {
		return openFohs;
	}

	public void setOpenFohs(String openFohs) {
		this.openFohs = openFohs;
	}

	public String getOpenGo() {
		return openGo;
	}

	public void setOpenGo(String openGo) {
		this.openGo = openGo;
	}

	public String getOpenGols() {
		return openGols;
	}

	public void setOpenGols(String openGols) {
		this.openGols = openGols;
	}

	public String getOpenFovls() {
		return openFovls;
	}

	public void setOpenFovls(String openFovls) {
		this.openFovls = openFovls;
	}

	public String getSupplyFohs() {
		return supplyFohs;
	}

	public void setSupplyFohs(String supplyFohs) {
		this.supplyFohs = supplyFohs;
	}

	public String getSupplyGo() {
		return supplyGo;
	}

	public void setSupplyGo(String supplyGo) {
		this.supplyGo = supplyGo;
	}

	public String getSupplyGols() {
		return supplyGols;
	}

	public void setSupplyGols(String supplyGols) {
		this.supplyGols = supplyGols;
	}

	public String getSupplyFovls() {
		return supplyFovls;
	}

	public void setSupplyFovls(String supplyFovls) {
		this.supplyFovls = supplyFovls;
	}

	public String getCloseFohs() {
		return closeFohs;
	}

	public void setCloseFohs(String closeFohs) {
		this.closeFohs = closeFohs;
	}

	public String getCloseGo() {
		return closeGo;
	}

	public void setCloseGo(String closeGo) {
		this.closeGo = closeGo;
	}

	public String getCloseGols() {
		return closeGols;
	}

	public void setCloseGols(String closeGols) {
		this.closeGols = closeGols;
	}

	public String getCloseFovls() {
		return closeFovls;
	}

	public void setCloseFovls(String closeFovls) {
		this.closeFovls = closeFovls;
	}

	public String getClProforma() {
		return clProforma;
	}

	public void setClProforma(String clProforma) {
		this.clProforma = clProforma;
	}

	public String getClActual() {
		return clActual;
	}

	public void setClActual(String clActual) {
		this.clActual = clActual;
	}

	public String getAwrpProforma() {
		return awrpProforma;
	}

	public void setAwrpProforma(String awrpProforma) {
		this.awrpProforma = awrpProforma;
	}

	public String getAwrpActual() {
		return awrpActual;
	}

	public void setAwrpActual(String awrpActual) {
		this.awrpActual = awrpActual;
	}

	public String getEwriProforma() {
		return ewriProforma;
	}

	public void setEwriProforma(String ewriProforma) {
		this.ewriProforma = ewriProforma;
	}

	public String getEwriActual() {
		return ewriActual;
	}

	public void setEwriActual(String ewriActual) {
		this.ewriActual = ewriActual;
	}

	public String getKrProforma() {
		return krProforma;
	}

	public void setKrProforma(String krProforma) {
		this.krProforma = krProforma;
	}

	public String getKrActual() {
		return krActual;
	}

	public void setKrActual(String krActual) {
		this.krActual = krActual;
	}

	public String getLohProforma() {
		return lohProforma;
	}

	public void setLohProforma(String lohProforma) {
		this.lohProforma = lohProforma;
	}

	public String getLohActual() {
		return lohActual;
	}

	public void setLohActual(String lohActual) {
		this.lohActual = lohActual;
	}

	public String getArmProforma() {
		return armProforma;
	}

	public void setArmProforma(String armProforma) {
		this.armProforma = armProforma;
	}

	public String getArmActual() {
		return armActual;
	}

	public void setArmActual(String armActual) {
		this.armActual = armActual;
	}

	public String getMiscProforma() {
		return miscProforma;
	}

	public void setMiscProforma(String miscProforma) {
		this.miscProforma = miscProforma;
	}

	public String getMiscActual() {
		return miscActual;
	}

	public void setMiscActual(String miscActual) {
		this.miscActual = miscActual;
	}

	public String getCveProforma() {
		return cveProforma;
	}

	public void setCveProforma(String cveProforma) {
		this.cveProforma = cveProforma;
	}

	public String getCveActual() {
		return cveActual;
	}

	public void setCveActual(String cveActual) {
		this.cveActual = cveActual;
	}

	public String getSsrProforma() {
		return ssrProforma;
	}

	public void setSsrProforma(String ssrProforma) {
		this.ssrProforma = ssrProforma;
	}

	public String getSsrActual() {
		return ssrActual;
	}

	public void setSsrActual(String ssrActual) {
		this.ssrActual = ssrActual;
	}

	private String id;
	private String text;
	private String vessel;
	private String voyageNo;
	private String port;
	private String vessel_arrived_harbour;
	private String berthed;
	private String lashing;
	private List<VoyageCosting> terminalStevedore;
	private List<VoyageCosting> summaryList;
	public List<VoyageCosting> getSummaryList() {
		return summaryList;
	}

	public void setSummaryList(List<VoyageCosting> summaryList) {
		this.summaryList = summaryList;
	}

	public String getLashing() {
		return lashing;
	}

	public void setLashing(String lashing) {
		this.lashing = lashing;
	}

	private String DEPARTURE_DT;
	private String hatch_cover_moves;
	private String GEAR_BOX;
	private String no_of_tugs;
	private Double tugs_For_Sailing;
	private Double LOAD_TONS;
	private Double DISCHARGE_TONS;
	private Double AMT_USD;
	private Double EXG_RATE;
	private Double LIGHT_DUES;
	private Double LIGHT_DUES_CARGO;
	private String OHTER_INFO;
	private String REMARKS;
	private String description;
	private String costType;
	private Integer additionalCharge;
	
	
	private String pol;
	private Double m20c;
	private Double m40c;
	private Double m45c;
	private Double d20c;
	private Double d40c;
	private Double d45c;
	private Double r20c;
	private Double r40c;
	private Double oog20c;
	private Double oog40c;
	private Double imco_20c;
	private Double imco_40c;
	private Double flexi_20c;
	private Double flexi_40c;
	private Double di20c;
	private Double di40c;
	
	private Double m20r;
	private Double m40r;
	private Double m45r;
	private Double d20r;
	private Double d40r;
	private Double d45r;
	private Double r20r;
	private Double r40r;
	private Double oog20r;
	private Double oog40r;
	private Double imco_20r;
	private Double imco_40r;
	private Double flexi_20r;
	private Double flexi_40r;
	private Double di20r;
	private Double di40r;
	
	private Double m20;
	private Double m40;
	private Double m45;
	private Double d20;
	private Double d40;
	private Double d45;
	private Double r20;
	private Double r40;
	private Double oog20;
	private Double oog40;
	private Double imco_20;
	private Double imco_40;
	private Double flexi_20;
	private Double flexi_40;
	private Double di20;
	private Double di40;
	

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

	public String getVessel() {
		return vessel;
	}

	public void setVessel(String vessel) {
		this.vessel = vessel;
	}

	public String getVoyageNo() {
		return voyageNo;
	}

	public void setVoyageNo(String voyageNo) {
		this.voyageNo = voyageNo;
	}

	public String getPort() {
		return port;
	}

	public void setPort(String port) {
		this.port = port;
	}

	public String getVessel_arrived_harbour() {
		return vessel_arrived_harbour;
	}

	public void setVessel_arrived_harbour(String vessel_arrived_harbour) {
		this.vessel_arrived_harbour = vessel_arrived_harbour;
	}

	public String getBerthed() {
		return berthed;
	}

	public void setBerthed(String berthed) {
		this.berthed = berthed;
	}

	public String getDEPARTURE_DT() {
		return DEPARTURE_DT;
	}

	public void setDEPARTURE_DT(String dEPARTURE_DT) {
		DEPARTURE_DT = dEPARTURE_DT;
	}

	public String getHatch_cover_moves() {
		return hatch_cover_moves;
	}

	public void setHatch_cover_moves(String hatch_cover_moves) {
		this.hatch_cover_moves = hatch_cover_moves;
	}

	public String getGEAR_BOX() {
		return GEAR_BOX;
	}

	public void setGEAR_BOX(String gEAR_BOX) {
		GEAR_BOX = gEAR_BOX;
	}

	public String getNo_of_tugs() {
		return no_of_tugs;
	}

	public void setNo_of_tugs(String no_of_tugs) {
		this.no_of_tugs = no_of_tugs;
	}

	public Double getTugs_For_Sailing() {
		return tugs_For_Sailing;
	}

	public void setTugs_For_Sailing(Double tugs_For_Sailing) {
		this.tugs_For_Sailing = tugs_For_Sailing;
	}

	public Double getLOAD_TONS() {
		return LOAD_TONS;
	}

	public void setLOAD_TONS(Double lOAD_TONS) {
		LOAD_TONS = lOAD_TONS;
	}

	public Double getDISCHARGE_TONS() {
		return DISCHARGE_TONS;
	}

	public void setDISCHARGE_TONS(Double dISCHARGE_TONS) {
		DISCHARGE_TONS = dISCHARGE_TONS;
	}

	public Double getAMT_USD() {
		return AMT_USD;
	}

	public void setAMT_USD(Double aMT_USD) {
		AMT_USD = aMT_USD;
	}

	public Double getEXG_RATE() {
		return EXG_RATE;
	}

	public void setEXG_RATE(Double eXG_RATE) {
		EXG_RATE = eXG_RATE;
	}

	public Double getLIGHT_DUES() {
		return LIGHT_DUES;
	}

	public void setLIGHT_DUES(Double lIGHT_DUES) {
		LIGHT_DUES = lIGHT_DUES;
	}

	public Double getLIGHT_DUES_CARGO() {
		return LIGHT_DUES_CARGO;
	}

	public void setLIGHT_DUES_CARGO(Double lIGHT_DUES_CARGO) {
		LIGHT_DUES_CARGO = lIGHT_DUES_CARGO;
	}

	public String getOHTER_INFO() {
		return OHTER_INFO;
	}

	public void setOHTER_INFO(String oHTER_INFO) {
		OHTER_INFO = oHTER_INFO;
	}

	public String getREMARKS() {
		return REMARKS;
	}

	public void setREMARKS(String rEMARKS) {
		REMARKS = rEMARKS;
	}
	
	

	//changes by patrick 
		
		private Double	m20cnt;
		private Double	m20rate;
		private Double	m20amt;
		private Double	m40cnt;
		private Double	m40rate;
		private Double	m40amt;
		private Double	m45cnt;
		private Double	m45rate;
		private Double	m45amt;
		private Double	d20cnt;
		private Double	d20rate;
		private Double	d20amt;
		private Double	d40cnt;
		private Double	d40rate;
		private Double	d40amt;
		private Double	d45cnt;
		private Double	d45rate;
		private Double	d45amt;
		private Double	r20cnt;
		private Double	r20rate;
		private Double	r20amt;
		private Double	r40cnt;
		private Double	r40rate;
		private Double	r40amt;
		private Double	oog20cnt;
		private Double	oog20rate;
		private Double	oog20amt;
		private Double	oog40cnt;
		private Double	oog40rate;
		private Double	oog40amt;
		private Double	imco_20cnt;
		private Double	imco_20rate;
		private Double	imco20amt;
		private Double	imco_40cnt;
		private Double	imco_40rate;
		private Double	imco40amt;
		private Double	flexi_20cnt;
		private Double	flexi_20rate;
		private Double	flexi20amt;
		private Double	flexi_40cnt;
		private Double	flexi_40rate;
		private Double	flexi40amt;
		private Double	di20cnt;
		private Double	di20rate;
		private Double	di20amt;
		private Double	di40cnt;
		private Double	di40rate;
		private Double	di40amt;
		private String total;
		private Double total1;
		private String loadType;
		
		
		public Double getTotal1() {
			return total1;
		}

		public void setTotal1(Double total1) {
			this.total1 = total1;
		}

		public Double getM20cnt() {
			return m20cnt;
		}

		public void setM20cnt(Double m20cnt) {
			this.m20cnt = m20cnt;
		}

		public Double getM20rate() {
			return m20rate;
		}

		public void setM20rate(Double m20rate) {
			this.m20rate = m20rate;
		}

		public Double getM20amt() {
			return m20amt;
		}

		public void setM20amt(Double m20amt) {
			this.m20amt = m20amt;
		}

		public Double getM40cnt() {
			return m40cnt;
		}

		public void setM40cnt(Double m40cnt) {
			this.m40cnt = m40cnt;
		}

		public Double getM40rate() {
			return m40rate;
		}

		public void setM40rate(Double m40rate) {
			this.m40rate = m40rate;
		}

		public Double getM40amt() {
			return m40amt;
		}

		public void setM40amt(Double m40amt) {
			this.m40amt = m40amt;
		}

		public Double getM45cnt() {
			return m45cnt;
		}

		public void setM45cnt(Double m45cnt) {
			this.m45cnt = m45cnt;
		}

		public Double getM45rate() {
			return m45rate;
		}

		public void setM45rate(Double m45rate) {
			this.m45rate = m45rate;
		}

		public Double getM45amt() {
			return m45amt;
		}

		public void setM45amt(Double m45amt) {
			this.m45amt = m45amt;
		}

		public Double getD20cnt() {
			return d20cnt;
		}

		public void setD20cnt(Double d20cnt) {
			this.d20cnt = d20cnt;
		}

		public Double getD20rate() {
			return d20rate;
		}

		public void setD20rate(Double d20rate) {
			this.d20rate = d20rate;
		}

		public Double getD20amt() {
			return d20amt;
		}

		public void setD20amt(Double d20amt) {
			this.d20amt = d20amt;
		}

		public Double getD40cnt() {
			return d40cnt;
		}

		public void setD40cnt(Double d40cnt) {
			this.d40cnt = d40cnt;
		}

		public Double getD40rate() {
			return d40rate;
		}

		public void setD40rate(Double d40rate) {
			this.d40rate = d40rate;
		}

		public Double getD40amt() {
			return d40amt;
		}

		public void setD40amt(Double d40amt) {
			this.d40amt = d40amt;
		}

		public Double getD45cnt() {
			return d45cnt;
		}

		public void setD45cnt(Double d45cnt) {
			this.d45cnt = d45cnt;
		}

		public Double getD45rate() {
			return d45rate;
		}

		public void setD45rate(Double d45rate) {
			this.d45rate = d45rate;
		}

		public Double getD45amt() {
			return d45amt;
		}

		public void setD45amt(Double d45amt) {
			this.d45amt = d45amt;
		}

		public Double getR20cnt() {
			return r20cnt;
		}

		public void setR20cnt(Double r20cnt) {
			this.r20cnt = r20cnt;
		}

		public Double getR20rate() {
			return r20rate;
		}

		public void setR20rate(Double r20rate) {
			this.r20rate = r20rate;
		}

		public Double getR20amt() {
			return r20amt;
		}

		public void setR20amt(Double r20amt) {
			this.r20amt = r20amt;
		}

		public Double getR40cnt() {
			return r40cnt;
		}

		public void setR40cnt(Double r40cnt) {
			this.r40cnt = r40cnt;
		}

		public Double getR40rate() {
			return r40rate;
		}

		public void setR40rate(Double r40rate) {
			this.r40rate = r40rate;
		}

		public Double getR40amt() {
			return r40amt;
		}

		public void setR40amt(Double r40amt) {
			this.r40amt = r40amt;
		}

		public Double getOog20cnt() {
			return oog20cnt;
		}

		public void setOog20cnt(Double oog20cnt) {
			this.oog20cnt = oog20cnt;
		}

		public Double getOog20rate() {
			return oog20rate;
		}

		public void setOog20rate(Double oog20rate) {
			this.oog20rate = oog20rate;
		}

		public Double getOog20amt() {
			return oog20amt;
		}

		public void setOog20amt(Double oog20amt) {
			this.oog20amt = oog20amt;
		}

		public Double getOog40cnt() {
			return oog40cnt;
		}

		public void setOog40cnt(Double oog40cnt) {
			this.oog40cnt = oog40cnt;
		}

		public Double getOog40rate() {
			return oog40rate;
		}

		public void setOog40rate(Double oog40rate) {
			this.oog40rate = oog40rate;
		}

		public Double getOog40amt() {
			return oog40amt;
		}

		public void setOog40amt(Double oog40amt) {
			this.oog40amt = oog40amt;
		}

		public Double getImco_20cnt() {
			return imco_20cnt;
		}

		public void setImco_20cnt(Double imco_20cnt) {
			this.imco_20cnt = imco_20cnt;
		}

		public Double getImco_20rate() {
			return imco_20rate;
		}

		public void setImco_20rate(Double imco_20rate) {
			this.imco_20rate = imco_20rate;
		}

		public Double getImco20amt() {
			return imco20amt;
		}

		public void setImco20amt(Double imco20amt) {
			this.imco20amt = imco20amt;
		}

		public Double getImco_40cnt() {
			return imco_40cnt;
		}

		public void setImco_40cnt(Double imco_40cnt) {
			this.imco_40cnt = imco_40cnt;
		}

		public Double getImco_40rate() {
			return imco_40rate;
		}

		public void setImco_40rate(Double imco_40rate) {
			this.imco_40rate = imco_40rate;
		}

		public Double getImco40amt() {
			return imco40amt;
		}

		public void setImco40amt(Double imco40amt) {
			this.imco40amt = imco40amt;
		}

		public Double getFlexi_20cnt() {
			return flexi_20cnt;
		}

		public void setFlexi_20cnt(Double flexi_20cnt) {
			this.flexi_20cnt = flexi_20cnt;
		}

		public Double getFlexi_20rate() {
			return flexi_20rate;
		}

		public void setFlexi_20rate(Double flexi_20rate) {
			this.flexi_20rate = flexi_20rate;
		}

		public Double getFlexi20amt() {
			return flexi20amt;
		}

		public void setFlexi20amt(Double flexi20amt) {
			this.flexi20amt = flexi20amt;
		}

		public Double getFlexi_40cnt() {
			return flexi_40cnt;
		}

		public void setFlexi_40cnt(Double flexi_40cnt) {
			this.flexi_40cnt = flexi_40cnt;
		}

		public Double getFlexi_40rate() {
			return flexi_40rate;
		}

		public void setFlexi_40rate(Double flexi_40rate) {
			this.flexi_40rate = flexi_40rate;
		}

		public Double getFlexi40amt() {
			return flexi40amt;
		}

		public void setFlexi40amt(Double flexi40amt) {
			this.flexi40amt = flexi40amt;
		}

		public Double getDi20cnt() {
			return di20cnt;
		}

		public void setDi20cnt(Double di20cnt) {
			this.di20cnt = di20cnt;
		}

		public Double getDi20rate() {
			return di20rate;
		}

		public void setDi20rate(Double di20rate) {
			this.di20rate = di20rate;
		}

		public Double getDi20amt() {
			return di20amt;
		}

		public void setDi20amt(Double di20amt) {
			this.di20amt = di20amt;
		}

		public Double getDi40cnt() {
			return di40cnt;
		}

		public void setDi40cnt(Double di40cnt) {
			this.di40cnt = di40cnt;
		}

		public Double getDi40rate() {
			return di40rate;
		}

		public void setDi40rate(Double di40rate) {
			this.di40rate = di40rate;
		}

		public Double getDi40amt() {
			return di40amt;
		}

		public void setDi40amt(Double di40amt) {
			this.di40amt = di40amt;
		}

		public String getTotal() {
			return total;
		}

		public void setTotal(String total) {
			this.total = total;
		}
			
	public String getLoadType() {
			return loadType;
		}

		public void setLoadType(String loadType) {
			this.loadType = loadType;
		}

	public String getPol() {
		return pol;
	}

	public void setPol(String pol) {
		this.pol = pol;
	}

	public Double getM20c() {
		return m20c;
	}

	public void setM20c(Double m20c) {
		this.m20c = m20c;
	}

	public Double getM40c() {
		return m40c;
	}

	public void setM40c(Double m40c) {
		this.m40c = m40c;
	}

	public Double getM45c() {
		return m45c;
	}

	public void setM45c(Double m45c) {
		this.m45c = m45c;
	}

	public Double getD20c() {
		return d20c;
	}

	public void setD20c(Double d20c) {
		this.d20c = d20c;
	}

	public Double getD40c() {
		return d40c;
	}

	public void setD40c(Double d40c) {
		this.d40c = d40c;
	}

	public Double getD45c() {
		return d45c;
	}

	public void setD45c(Double d45c) {
		this.d45c = d45c;
	}

	public Double getR20c() {
		return r20c;
	}

	public void setR20c(Double r20c) {
		this.r20c = r20c;
	}

	public Double getR40c() {
		return r40c;
	}

	public void setR40c(Double r40c) {
		this.r40c = r40c;
	}

	public Double getOog20c() {
		return oog20c;
	}

	public void setOog20c(Double oog20c) {
		this.oog20c = oog20c;
	}

	public Double getOog40c() {
		return oog40c;
	}

	public void setOog40c(Double oog40c) {
		this.oog40c = oog40c;
	}

	public Double getImco_20c() {
		return imco_20c;
	}

	public void setImco_20c(Double imco_20c) {
		this.imco_20c = imco_20c;
	}

	public Double getImco_40c() {
		return imco_40c;
	}

	public void setImco_40c(Double imco_40c) {
		this.imco_40c = imco_40c;
	}

	public Double getFlexi_20c() {
		return flexi_20c;
	}

	public void setFlexi_20c(Double flexi_20c) {
		this.flexi_20c = flexi_20c;
	}

	public Double getFlexi_40c() {
		return flexi_40c;
	}

	public void setFlexi_40c(Double flexi_40c) {
		this.flexi_40c = flexi_40c;
	}

	public Double getDi20c() {
		return di20c;
	}

	public void setDi20c(Double di20c) {
		this.di20c = di20c;
	}

	public Double getDi40c() {
		return di40c;
	}

	public void setDi40c(Double di40c) {
		this.di40c = di40c;
	}

	public Double getM20r() {
		return m20r;
	}

	public void setM20r(Double m20r) {
		this.m20r = m20r;
	}

	public Double getM40r() {
		return m40r;
	}

	public void setM40r(Double m40r) {
		this.m40r = m40r;
	}

	public Double getM45r() {
		return m45r;
	}

	public void setM45r(Double m45r) {
		this.m45r = m45r;
	}

	public Double getD20r() {
		return d20r;
	}

	public void setD20r(Double d20r) {
		this.d20r = d20r;
	}

	public Double getD40r() {
		return d40r;
	}

	public void setD40r(Double d40r) {
		this.d40r = d40r;
	}

	public Double getD45r() {
		return d45r;
	}

	public void setD45r(Double d45r) {
		this.d45r = d45r;
	}

	public Double getR20r() {
		return r20r;
	}

	public void setR20r(Double r20r) {
		this.r20r = r20r;
	}

	public Double getR40r() {
		return r40r;
	}

	public void setR40r(Double r40r) {
		this.r40r = r40r;
	}

	public Double getOog20r() {
		return oog20r;
	}

	public void setOog20r(Double oog20r) {
		this.oog20r = oog20r;
	}

	public Double getOog40r() {
		return oog40r;
	}

	public void setOog40r(Double oog40r) {
		this.oog40r = oog40r;
	}

	public Double getImco_20r() {
		return imco_20r;
	}

	public void setImco_20r(Double imco_20r) {
		this.imco_20r = imco_20r;
	}

	public Double getImco_40r() {
		return imco_40r;
	}

	public void setImco_40r(Double imco_40r) {
		this.imco_40r = imco_40r;
	}

	public Double getFlexi_20r() {
		return flexi_20r;
	}

	public void setFlexi_20r(Double flexi_20r) {
		this.flexi_20r = flexi_20r;
	}

	public Double getFlexi_40r() {
		return flexi_40r;
	}

	public void setFlexi_40r(Double flexi_40r) {
		this.flexi_40r = flexi_40r;
	}

	public Double getDi20r() {
		return di20r;
	}

	public void setDi20r(Double di20r) {
		this.di20r = di20r;
	}

	public Double getDi40r() {
		return di40r;
	}

	public void setDi40r(Double di40r) {
		this.di40r = di40r;
	}

	public Double getM20() {
		return m20;
	}

	public void setM20(Double m20) {
		this.m20 = m20;
	}

	public Double getM40() {
		return m40;
	}

	public void setM40(Double m40) {
		this.m40 = m40;
	}

	public Double getM45() {
		return m45;
	}

	public void setM45(Double m45) {
		this.m45 = m45;
	}

	public Double getD20() {
		return d20;
	}

	public void setD20(Double d20) {
		this.d20 = d20;
	}

	public Double getD40() {
		return d40;
	}

	public void setD40(Double d40) {
		this.d40 = d40;
	}

	public Double getD45() {
		return d45;
	}

	public void setD45(Double d45) {
		this.d45 = d45;
	}

	public Double getR20() {
		return r20;
	}

	public void setR20(Double r20) {
		this.r20 = r20;
	}

	public Double getR40() {
		return r40;
	}

	public void setR40(Double r40) {
		this.r40 = r40;
	}

	public Double getOog20() {
		return oog20;
	}

	public void setOog20(Double oog20) {
		this.oog20 = oog20;
	}

	public Double getOog40() {
		return oog40;
	}

	public void setOog40(Double oog40) {
		this.oog40 = oog40;
	}

	public Double getImco_20() {
		return imco_20;
	}

	public void setImco_20(Double imco_20) {
		this.imco_20 = imco_20;
	}

	public Double getImco_40() {
		return imco_40;
	}

	public void setImco_40(Double imco_40) {
		this.imco_40 = imco_40;
	}

	public Double getFlexi_20() {
		return flexi_20;
	}

	public void setFlexi_20(Double flexi_20) {
		this.flexi_20 = flexi_20;
	}

	public Double getFlexi_40() {
		return flexi_40;
	}

	public void setFlexi_40(Double flexi_40) {
		this.flexi_40 = flexi_40;
	}

	public Double getDi20() {
		return di20;
	}

	public void setDi20(Double di20) {
		this.di20 = di20;
	}

	public Double getDi40() {
		return di40;
	}

	public void setDi40(Double di40) {
		this.di40 = di40;
	}

	public List<VoyageCosting> getTerminalStevedore() {
		return terminalStevedore;
	}

	public void setTerminalStevedore(List<VoyageCosting> terminalStevedore) {
		this.terminalStevedore = terminalStevedore;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getCostType() {
		return costType;
	}

	public void setCostType(String costType) {
		this.costType = costType;
	}

	public Integer getAdditionalCharge() {
		return additionalCharge;
	}

	public void setAdditionalCharge(Integer additionalCharge) {
		this.additionalCharge = additionalCharge;
	}
	
	
	// added for port performance value 
	
	private String voyage_id;
	private String from_port_id	;
	private String vessel_sailed;	
	private String unberthed;	
	private String pob;	
	private String berth_no;	
	private Integer port_stay;	
	private Double port_dues;	
	private Double agency_charges;	
	private Double mis_cost;	
	private Integer total_moves;	
	private Integer port_sequence;	
	private Integer hours;	
	private Integer no_of_cranes;	
	private Integer loading_moves;	
	private Double agency_tariff;	
	private Double port_tariff;	
	private String thc_status;
	private Double thccost;	
	private Integer tsthc;	
	private Double ipastevedoringcos;
	private Double thcCostPsa;	
	
	

	
	public Double getThcCostPsa() {
		return thcCostPsa;
	}

	public void setThcCostPsa(Double thcCostPsa) {
		this.thcCostPsa = thcCostPsa;
	}

	public String getThc_status() {
		return thc_status;
	}

	public void setThc_status(String thc_status) {
		this.thc_status = thc_status;
	}

	public String getVoyage_id() {
		return voyage_id;
	}

	public void setVoyage_id(String voyage_id) {
		this.voyage_id = voyage_id;
	}

	public String getFrom_port_id() {
		return from_port_id;
	}

	public void setFrom_port_id(String from_port_id) {
		this.from_port_id = from_port_id;
	}

	public String getVessel_sailed() {
		return vessel_sailed;
	}

	public void setVessel_sailed(String vessel_sailed) {
		this.vessel_sailed = vessel_sailed;
	}

	public String getUnberthed() {
		return unberthed;
	}

	public void setUnberthed(String unberthed) {
		this.unberthed = unberthed;
	}

	public String getPob() {
		return pob;
	}

	public void setPob(String pob) {
		this.pob = pob;
	}

	public String getBerth_no() {
		return berth_no;
	}

	public void setBerth_no(String berth_no) {
		this.berth_no = berth_no;
	}

	public Integer getPort_stay() {
		return port_stay;
	}

	public void setPort_stay(Integer port_stay) {
		this.port_stay = port_stay;
	}

	public Double getPort_dues() {
		return port_dues;
	}

	public void setPort_dues(Double port_dues) {
		this.port_dues = port_dues;
	}

	public Double getAgency_charges() {
		return agency_charges;
	}

	public void setAgency_charges(Double agency_charges) {
		this.agency_charges = agency_charges;
	}

	public Double getMis_cost() {
		return mis_cost;
	}

	public void setMis_cost(Double mis_cost) {
		this.mis_cost = mis_cost;
	}

	public Integer getTotal_moves() {
		return total_moves;
	}

	public void setTotal_moves(Integer total_moves) {
		this.total_moves = total_moves;
	}

	public Integer getPort_sequence() {
		return port_sequence;
	}

	public void setPort_sequence(Integer port_sequence) {
		this.port_sequence = port_sequence;
	}

	public Integer getHours() {
		return hours;
	}

	public void setHours(Integer hours) {
		this.hours = hours;
	}

	public Integer getNo_of_cranes() {
		return no_of_cranes;
	}

	public void setNo_of_cranes(Integer no_of_cranes) {
		this.no_of_cranes = no_of_cranes;
	}

	public Integer getLoading_moves() {
		return loading_moves;
	}

	public void setLoading_moves(Integer loading_moves) {
		this.loading_moves = loading_moves;
	}

	public Double getAgency_tariff() {
		return agency_tariff;
	}

	public void setAgency_tariff(Double agency_tariff) {
		this.agency_tariff = agency_tariff;
	}

	public Double getPort_tariff() {
		return port_tariff;
	}

	public void setPort_tariff(Double port_tariff) {
		this.port_tariff = port_tariff;
	}

	public Double getThccost() {
		return thccost;
	}

	public void setThccost(Double thccost) {
		this.thccost = thccost;
	}

	public Integer getTsthc() {
		return tsthc;
	}

	public void setTsthc(Integer tsthc) {
		this.tsthc = tsthc;
	}

	public Double getIpastevedoringcos() {
		return ipastevedoringcos;
	}

	public void setIpastevedoringcos(Double ipastevedoringcos) {
		this.ipastevedoringcos = ipastevedoringcos;
	}
	
	
	
	// end  added for port performance value 
	
	private String voyageCode;
	private String portCode;
	private String agenctCostStatus;
	private String portCostStatus;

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

	public String getAgenctCostStatus() {
		return agenctCostStatus;
	}

	public void setAgenctCostStatus(String agenctCostStatus) {
		this.agenctCostStatus = agenctCostStatus;
	}

	public String getPortCostStatus() {
		return portCostStatus;
	}

	public void setPortCostStatus(String portCostStatus) {
		this.portCostStatus = portCostStatus;
	}
	
	private double ProformabunkerCost;
	private double bunkerCost;
	
	public double getProformabunkerCost() {
		return ProformabunkerCost;
	}

	public void setProformabunkerCost(double proformabunkerCost) {
		ProformabunkerCost = proformabunkerCost;
	}

	public double getBunkerCost() {
		return bunkerCost;
	}

	public void setBunkerCost(double bunkerCost) {
		this.bunkerCost = bunkerCost;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public String getHodReviewBy() {
		return hodReviewBy;
	}

	public void setHodReviewBy(String hodReviewBy) {
		this.hodReviewBy = hodReviewBy;
	}

	public String getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(String createdDate) {
		this.createdDate = createdDate;
	}

	public String getCapReviewBy() {
		return capReviewBy;
	}

	public void setCapReviewBy(String capReviewBy) {
		this.capReviewBy = capReviewBy;
	}

	public String getApproveStatus() {
		return approveStatus;
	}

	public void setApproveStatus(String approveStatus) {
		this.approveStatus = approveStatus;
	}

	public String getRvcVoyageApproveBy() {
		return rvcVoyageApproveBy;
	}

	public void setRvcVoyageApproveBy(String rvcVoyageApproveBy) {
		this.rvcVoyageApproveBy = rvcVoyageApproveBy;
	}

	public String getApproveDate() {
		return approveDate;
	}

	public void setApproveDate(String approveDate) {
		this.approveDate = approveDate;
	}

}