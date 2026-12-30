
package com.feedertech.operations.voyage.preVoyageEstimation;

public class VoyageEstimationHeaderBean {

	private String voyageEstId;
	private String vesselCode;
	/* list screen only - the vessel's full name and the service the voyage runs on */
	private String vesselName;
	private String serviceCode;
	private String serviceName;
    private String voyageNo;

	public String getVesselName() {
		return vesselName;
	}
	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}
	public String getServiceCode() {
		return serviceCode;
	}
	public void setServiceCode(String serviceCode) {
		this.serviceCode = serviceCode;
	}
	public String getServiceName() {
		return serviceName;
	}
	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}
    private String poc;
    private double rvdays;
    private double charter_hire;
    private double eff_teu;
    private double eff_teu_weight;
    
    // Bunker Manual Inputs
    private double vlsoSea;
    private double vlsoPort;
    private double vlsoPrice;
    private double mgoSea;
    private double mgoPort;
    private double mgoPrice;
    
    // GP & Slot Cost Manual Inputs
    private double gp1;
    private double rvSlotCost1;
    private double gp2;
    private double rvSlotCost2;
    private double gp3;
    private double rvSlotCost3;
    private double gp4;
    private double rvSlotCost4;
    private double gp5;
    private double rvSlotCost5;

    // OWN / JV / SLOT_SWAP
    private String serviceType;

    // Voyage remarks, one box per team
    private String salesRemarks;
    private String tradeRemarks;
    private String opsRemarks;

    // P&L - Actuals as the screen showed it at the last save (list page)
    private Double actPl;

    // versions: 0 = original, 1..n = copies shown as "voyage (n)"; one Final per voyage.
    // Read only - save / update never write them, Duplicate and Finalize do.
    private int versionNo;
    private boolean finalVersion;
    private String finalizedBy;
    private String finalizedDate;

    // list / header only - the voyage behind the estimate
    private String voyageDate;
    private String voyageMonth;
    private String voyageStatus;
    private Double fcPl;

    // List summary (04-Dec-2026) - read by GET_LIST only, never saved. The actual cost
    // lines reuse actPortChargeTotal / actBunkerCost / actEwri / actMisc / actOtherCharge /
    // actTtlHire / actRvdays below.
    private double fcPortCharge;
    private double fcBunker;
    private double fcHire;
    private double fcRevenue;
    private double fcTeu;
    private double fcTon;
    private double actRevenue;
    private double actTeu;
    private double actTon;
    private int ledgerRows;     // 0 = nothing posted in the ledger for the voyage yet
    private int blCount;        // approved loadings found for the voyage

    // the business's "COMPLETED VOY" sheet layout on the list (07-Dec-2026) - read only,
    // except the management review fields, saved by /mgmtReview
    private double fcBunkerFo;
    private double fcBunkerDo;
    private double actBunkerFo;
    private double actBunkerDo;
    private String actPoc;
    private String voyStartDate;
    private String completionDate;
    private String completedMonth;
    private String mgmtReviewStatus;
    private String mgmtRemarks;
    private String mgmtReviewedBy;
    private String mgmtReviewedDate;

    // Final Manual Charges
    private double otherCharge;
    private double ewri;            // its own line since 02-Nov-2026 (was inside otherCharge)
    private double misc;            // its own line since 12-Nov-2026
    private double roundOffCost;

    // Actuals - keyed by the user once the voyage has sailed
    private double actRvdays;
    private double actVlsoSea;
    private double actVlsoPort;
    private double actVlsoPrice;
    private double actMgoSea;
    private double actMgoPort;
    private double actMgoPrice;
    private double actOtherCharge;
    private double actEwri;
    private double actMisc;
    private double actRoundOffCost;

    // Export only - the actual figures exactly as the screen shows them (Voyage Costing
    // where the voyage is costed), so the workbook matches the screen. Never saved.
    private double actVlsoCons;
    private double actMgoCons;
    private double actBunkerCost;
    private double actTtlHire;
    private double actPortChargeTotal;
    private double actCreditNote;

	private String createdDate;
    private String createdBy;

    public double getActRvdays() {
		return actRvdays;
	}
	public void setActRvdays(double actRvdays) {
		this.actRvdays = actRvdays;
	}
	public double getActVlsoSea() {
		return actVlsoSea;
	}
	public void setActVlsoSea(double actVlsoSea) {
		this.actVlsoSea = actVlsoSea;
	}
	public double getActVlsoPort() {
		return actVlsoPort;
	}
	public void setActVlsoPort(double actVlsoPort) {
		this.actVlsoPort = actVlsoPort;
	}
	public double getActVlsoPrice() {
		return actVlsoPrice;
	}
	public void setActVlsoPrice(double actVlsoPrice) {
		this.actVlsoPrice = actVlsoPrice;
	}
	public double getActMgoSea() {
		return actMgoSea;
	}
	public void setActMgoSea(double actMgoSea) {
		this.actMgoSea = actMgoSea;
	}
	public double getActMgoPort() {
		return actMgoPort;
	}
	public void setActMgoPort(double actMgoPort) {
		this.actMgoPort = actMgoPort;
	}
	public double getActMgoPrice() {
		return actMgoPrice;
	}
	public void setActMgoPrice(double actMgoPrice) {
		this.actMgoPrice = actMgoPrice;
	}
	public double getActOtherCharge() {
		return actOtherCharge;
	}
	public void setActOtherCharge(double actOtherCharge) {
		this.actOtherCharge = actOtherCharge;
	}
	public double getActRoundOffCost() {
		return actRoundOffCost;
	}
	public void setActRoundOffCost(double actRoundOffCost) {
		this.actRoundOffCost = actRoundOffCost;
	}
	public double getActVlsoCons() {
		return actVlsoCons;
	}
	public void setActVlsoCons(double actVlsoCons) {
		this.actVlsoCons = actVlsoCons;
	}
	public double getActMgoCons() {
		return actMgoCons;
	}
	public void setActMgoCons(double actMgoCons) {
		this.actMgoCons = actMgoCons;
	}
	public double getActBunkerCost() {
		return actBunkerCost;
	}
	public void setActBunkerCost(double actBunkerCost) {
		this.actBunkerCost = actBunkerCost;
	}
	public double getActTtlHire() {
		return actTtlHire;
	}
	public void setActTtlHire(double actTtlHire) {
		this.actTtlHire = actTtlHire;
	}
    
 // This holds the raw JSONB string from DB
    
    private String matrixJson;
    
	public String getMatrixJson() {
		return matrixJson;
	}
	public void setMatrixJson(String matrixJson) {
		this.matrixJson = matrixJson;
	}
    
    public String getCreatedDate() {
		return createdDate;
	}
	public void setCreatedDate(String createdDate) {
		this.createdDate = createdDate;
	}
	public String getCreatedBy() {
		return createdBy;
	}
	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	
	public String getVesselCode() {
		return vesselCode;
	}
	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}
	public String getVoyageNo() {
		return voyageNo;
	}
	public void setVoyageNo(String voyageNo) {
		this.voyageNo = voyageNo;
	}
	public String getPoc() {
		return poc;
	}
	public void setPoc(String poc) {
		this.poc = poc;
	}
	public double getRvdays() {
		return rvdays;
	}
	public void setRvdays(double rvdays) {
		this.rvdays = rvdays;
	}
	public double getCharter_hire() {
		return charter_hire;
	}
	public void setCharter_hire(double charter_hire) {
		this.charter_hire = charter_hire;
	}
	public double getEff_teu() {
		return eff_teu;
	}
	public void setEff_teu(double eff_teu) {
		this.eff_teu = eff_teu;
	}
	public double getEff_teu_weight() {
		return eff_teu_weight;
	}
	public void setEff_teu_weight(double eff_teu_weight) {
		this.eff_teu_weight = eff_teu_weight;
	}
	public double getVlsoSea() {
		return vlsoSea;
	}
	public void setVlsoSea(double vlsoSea) {
		this.vlsoSea = vlsoSea;
	}
	public double getVlsoPort() {
		return vlsoPort;
	}
	public void setVlsoPort(double vlsoPort) {
		this.vlsoPort = vlsoPort;
	}
	public double getVlsoPrice() {
		return vlsoPrice;
	}
	public void setVlsoPrice(double vlsoPrice) {
		this.vlsoPrice = vlsoPrice;
	}
	public double getMgoSea() {
		return mgoSea;
	}
	public void setMgoSea(double mgoSea) {
		this.mgoSea = mgoSea;
	}
	public double getMgoPort() {
		return mgoPort;
	}
	public void setMgoPort(double mgoPort) {
		this.mgoPort = mgoPort;
	}
	public double getMgoPrice() {
		return mgoPrice;
	}
	public void setMgoPrice(double mgoPrice) {
		this.mgoPrice = mgoPrice;
	}
	public double getGp1() {
		return gp1;
	}
	public void setGp1(double gp1) {
		this.gp1 = gp1;
	}
	public double getRvSlotCost1() {
		return rvSlotCost1;
	}
	public void setRvSlotCost1(double rvSlotCost1) {
		this.rvSlotCost1 = rvSlotCost1;
	}
	public double getGp2() {
		return gp2;
	}
	public void setGp2(double gp2) {
		this.gp2 = gp2;
	}
	public double getRvSlotCost2() {
		return rvSlotCost2;
	}
	public void setRvSlotCost2(double rvSlotCost2) {
		this.rvSlotCost2 = rvSlotCost2;
	}
	public double getGp3() {
		return gp3;
	}
	public void setGp3(double gp3) {
		this.gp3 = gp3;
	}
	public double getRvSlotCost3() {
		return rvSlotCost3;
	}
	public void setRvSlotCost3(double rvSlotCost3) {
		this.rvSlotCost3 = rvSlotCost3;
	}
	public double getEwri() {
		return ewri;
	}
	public void setEwri(double ewri) {
		this.ewri = ewri;
	}
	public double getActEwri() {
		return actEwri;
	}
	public void setActEwri(double actEwri) {
		this.actEwri = actEwri;
	}
	public double getMisc() {
		return misc;
	}
	public void setMisc(double misc) {
		this.misc = misc;
	}
	public double getActMisc() {
		return actMisc;
	}
	public void setActMisc(double actMisc) {
		this.actMisc = actMisc;
	}
	public double getOtherCharge() {
		return otherCharge;
	}
	public void setOtherCharge(double otherCharge) {
		this.otherCharge = otherCharge;
	}
	public double getRoundOffCost() {
		return roundOffCost;
	}
	public void setRoundOffCost(double roundOffCost) {
		this.roundOffCost = roundOffCost;
	}
	public String getVoyageEstId() {
		return voyageEstId;
	}
	public void setVoyageEstId(String voyageEstId) {
		this.voyageEstId = voyageEstId;
	}
	public int getVersionNo() {
		return versionNo;
	}
	public void setVersionNo(int versionNo) {
		this.versionNo = versionNo;
	}
	public boolean isFinalVersion() {
		return finalVersion;
	}
	public void setFinalVersion(boolean finalVersion) {
		this.finalVersion = finalVersion;
	}
	public String getFinalizedBy() {
		return finalizedBy;
	}
	public void setFinalizedBy(String finalizedBy) {
		this.finalizedBy = finalizedBy;
	}
	public String getFinalizedDate() {
		return finalizedDate;
	}
	public void setFinalizedDate(String finalizedDate) {
		this.finalizedDate = finalizedDate;
	}
	public double getGp4() {
		return gp4;
	}
	public void setGp4(double gp4) {
		this.gp4 = gp4;
	}
	public double getRvSlotCost4() {
		return rvSlotCost4;
	}
	public void setRvSlotCost4(double rvSlotCost4) {
		this.rvSlotCost4 = rvSlotCost4;
	}
	public double getGp5() {
		return gp5;
	}
	public void setGp5(double gp5) {
		this.gp5 = gp5;
	}
	public double getRvSlotCost5() {
		return rvSlotCost5;
	}
	public void setRvSlotCost5(double rvSlotCost5) {
		this.rvSlotCost5 = rvSlotCost5;
	}
	public String getServiceType() {
		return serviceType;
	}
	public void setServiceType(String serviceType) {
		this.serviceType = serviceType;
	}
	public String getSalesRemarks() {
		return salesRemarks;
	}
	public void setSalesRemarks(String salesRemarks) {
		this.salesRemarks = salesRemarks;
	}
	public String getTradeRemarks() {
		return tradeRemarks;
	}
	public void setTradeRemarks(String tradeRemarks) {
		this.tradeRemarks = tradeRemarks;
	}
	public String getOpsRemarks() {
		return opsRemarks;
	}
	public void setOpsRemarks(String opsRemarks) {
		this.opsRemarks = opsRemarks;
	}
	public Double getActPl() {
		return actPl;
	}
	public void setActPl(Double actPl) {
		this.actPl = actPl;
	}
	public String getVoyageDate() {
		return voyageDate;
	}
	public void setVoyageDate(String voyageDate) {
		this.voyageDate = voyageDate;
	}
	public String getVoyageMonth() {
		return voyageMonth;
	}
	public void setVoyageMonth(String voyageMonth) {
		this.voyageMonth = voyageMonth;
	}
	public String getVoyageStatus() {
		return voyageStatus;
	}
	public void setVoyageStatus(String voyageStatus) {
		this.voyageStatus = voyageStatus;
	}
	public Double getFcPl() {
		return fcPl;
	}
	public void setFcPl(Double fcPl) {
		this.fcPl = fcPl;
	}
	public double getFcPortCharge() {
		return fcPortCharge;
	}
	public void setFcPortCharge(double fcPortCharge) {
		this.fcPortCharge = fcPortCharge;
	}
	public double getFcBunker() {
		return fcBunker;
	}
	public void setFcBunker(double fcBunker) {
		this.fcBunker = fcBunker;
	}
	public double getFcHire() {
		return fcHire;
	}
	public void setFcHire(double fcHire) {
		this.fcHire = fcHire;
	}
	public double getFcRevenue() {
		return fcRevenue;
	}
	public void setFcRevenue(double fcRevenue) {
		this.fcRevenue = fcRevenue;
	}
	public double getFcTeu() {
		return fcTeu;
	}
	public void setFcTeu(double fcTeu) {
		this.fcTeu = fcTeu;
	}
	public double getFcTon() {
		return fcTon;
	}
	public void setFcTon(double fcTon) {
		this.fcTon = fcTon;
	}
	public double getActRevenue() {
		return actRevenue;
	}
	public void setActRevenue(double actRevenue) {
		this.actRevenue = actRevenue;
	}
	public double getActTeu() {
		return actTeu;
	}
	public void setActTeu(double actTeu) {
		this.actTeu = actTeu;
	}
	public double getActTon() {
		return actTon;
	}
	public void setActTon(double actTon) {
		this.actTon = actTon;
	}
	public int getLedgerRows() {
		return ledgerRows;
	}
	public void setLedgerRows(int ledgerRows) {
		this.ledgerRows = ledgerRows;
	}
	public int getBlCount() {
		return blCount;
	}
	public void setBlCount(int blCount) {
		this.blCount = blCount;
	}
	public double getFcBunkerFo() {
		return fcBunkerFo;
	}
	public void setFcBunkerFo(double fcBunkerFo) {
		this.fcBunkerFo = fcBunkerFo;
	}
	public double getFcBunkerDo() {
		return fcBunkerDo;
	}
	public void setFcBunkerDo(double fcBunkerDo) {
		this.fcBunkerDo = fcBunkerDo;
	}
	public double getActBunkerFo() {
		return actBunkerFo;
	}
	public void setActBunkerFo(double actBunkerFo) {
		this.actBunkerFo = actBunkerFo;
	}
	public double getActBunkerDo() {
		return actBunkerDo;
	}
	public void setActBunkerDo(double actBunkerDo) {
		this.actBunkerDo = actBunkerDo;
	}
	public String getActPoc() {
		return actPoc;
	}
	public void setActPoc(String actPoc) {
		this.actPoc = actPoc;
	}
	public String getVoyStartDate() {
		return voyStartDate;
	}
	public void setVoyStartDate(String voyStartDate) {
		this.voyStartDate = voyStartDate;
	}
	public String getCompletionDate() {
		return completionDate;
	}
	public void setCompletionDate(String completionDate) {
		this.completionDate = completionDate;
	}
	public String getCompletedMonth() {
		return completedMonth;
	}
	public void setCompletedMonth(String completedMonth) {
		this.completedMonth = completedMonth;
	}
	public String getMgmtReviewStatus() {
		return mgmtReviewStatus;
	}
	public void setMgmtReviewStatus(String mgmtReviewStatus) {
		this.mgmtReviewStatus = mgmtReviewStatus;
	}
	public String getMgmtRemarks() {
		return mgmtRemarks;
	}
	public void setMgmtRemarks(String mgmtRemarks) {
		this.mgmtRemarks = mgmtRemarks;
	}
	public String getMgmtReviewedBy() {
		return mgmtReviewedBy;
	}
	public void setMgmtReviewedBy(String mgmtReviewedBy) {
		this.mgmtReviewedBy = mgmtReviewedBy;
	}
	public String getMgmtReviewedDate() {
		return mgmtReviewedDate;
	}
	public void setMgmtReviewedDate(String mgmtReviewedDate) {
		this.mgmtReviewedDate = mgmtReviewedDate;
	}
	public double getActPortChargeTotal() {
		return actPortChargeTotal;
	}
	public void setActPortChargeTotal(double actPortChargeTotal) {
		this.actPortChargeTotal = actPortChargeTotal;
	}
	public double getActCreditNote() {
		return actCreditNote;
	}
	public void setActCreditNote(double actCreditNote) {
		this.actCreditNote = actCreditNote;
	}

	
	
}
