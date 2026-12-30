package com.feedertech.operations.report.voyagecostingfullsummary;

/**
 * UI-only DTO for the Costing Summary tab on the merged Voyage Financial
 * Report screen. Carries every section that the standalone Voyage Costing
 * Excel export's first sheet shows, structured for direct JSP binding.
 *
 * NOT shared with the existing Excel writer or the existing
 * {@code VoyageFinancialReportBean} - this is a brand-new DTO so the
 * existing setup stays untouched (per the requirement: additive only).
 *
 * Section sub-beans are static inner classes so the whole DTO ships as one
 * file. They are still serialised correctly by Jackson because they're
 * {@code public static}.
 */
public class VoyageCostingFullSummaryBean {

    // ============================================================
    // Header (mirrors the small block at the top of the Excel sheet)
    // ============================================================
    private String voyage;
    private String vessel;
    private String vesselCode;
    private String sector;
    private String activity;
    private String operatedBy;
    private String rvcGeneratedDate;
    private String rvcLastGeneratedDate;
    private String completionDateByUser;

    // ============================================================
    // Sections
    // ============================================================
    private StatementFactsSummary statementFacts;
    private RvDaysSummary         rvDaysDetails;
    private CharterHireSection    charterHire;
    private BunkerCostSection     bunkerCost;
    private OperationalOverheadSection operationalOverhead;
    private BunkerStockSection    bunkerStock;
    private VesselParticularsSection vesselParticulars;

    // ============================================================
    // Section sub-beans
    // ============================================================

    /** Statement of Facts block (rows on the left side of the Excel sheet). */
    public static class StatementFactsSummary {
        private String onHire;
        private String commencement;
        private String completion;
        private String offHire;
        private String offHireEnd;
        private String totalOffHireDays;

        public String getOnHire()              { return onHire; }
        public void   setOnHire(String v)      { this.onHire = v; }
        public String getCommencement()        { return commencement; }
        public void   setCommencement(String v){ this.commencement = v; }
        public String getCompletion()          { return completion; }
        public void   setCompletion(String v)  { this.completion = v; }
        public String getOffHire()             { return offHire; }
        public void   setOffHire(String v)     { this.offHire = v; }
        public String getOffHireEnd()          { return offHireEnd; }
        public void   setOffHireEnd(String v)  { this.offHireEnd = v; }
        public String getTotalOffHireDays()    { return totalOffHireDays; }
        public void   setTotalOffHireDays(String v) { this.totalOffHireDays = v; }
    }

    /** R/V Days (Proforma vs Actuals + Off Hire breakdown, displayed text-form). */
    public static class RvDaysSummary {
        private String proforma;     // e.g. "24 Days 0 Hrs 0 Mins"
        private String actuals;      // e.g. "27 Days 2 Hrs 0 Mins"
        private String variance;     // e.g. "-3days -2 hours 0 minutes"
        private String offHireDays;  // e.g. "0 Weeks 0 Days 0 Hours 0 Minutes"
        private Double proformaDays; // numeric representations (used for math elsewhere)
        private Double actualsDays;
        private String rvDaysFormatted;

        public String getProforma()             { return proforma; }
        public void   setProforma(String v)     { this.proforma = v; }
        public String getActuals()              { return actuals; }
        public void   setActuals(String v)      { this.actuals = v; }
        public String getVariance()             { return variance; }
        public void   setVariance(String v)     { this.variance = v; }
        public String getOffHireDays()          { return offHireDays; }
        public void   setOffHireDays(String v)  { this.offHireDays = v; }
        public Double getProformaDays()         { return proformaDays; }
        public void   setProformaDays(Double v) { this.proformaDays = v; }
        public Double getActualsDays()          { return actualsDays; }
        public void   setActualsDays(Double v)  { this.actualsDays = v; }
        public String getRvDaysFormatted()      { return rvDaysFormatted; }
        public void   setRvDaysFormatted(String v) { this.rvDaysFormatted = v; }
    }

    /** Generic row used by Charter Hire, Bunker Cost, Operational Overhead. */
    public static class CostRow {
        private String label;
        private Double perDay;     // Charter Hire only - null for other sections
        private Double proforma;
        private Double actuals;
        private Double variance;   // Pre-computed = proforma - actuals

        public CostRow() {}
        public CostRow(String label) { this.label = label; }

        public String getLabel()             { return label; }
        public void   setLabel(String v)     { this.label = v; }
        public Double getPerDay()            { return perDay; }
        public void   setPerDay(Double v)    { this.perDay = v; }
        public Double getProforma()          { return proforma; }
        public void   setProforma(Double v)  { this.proforma = v; }
        public Double getActuals()           { return actuals; }
        public void   setActuals(Double v)   { this.actuals = v; }
        public Double getVariance()          { return variance; }
        public void   setVariance(Double v)  { this.variance = v; }
    }

    /** Charter Hire Cost block. */
    public static class CharterHireSection {
        private CostRow charterHire;        // "Charter Hire" with Per Day
        private CostRow offHireDeductions;  // "Off Hire Deductions"
        private CostRow netCharterHire;     // "Net Charter Hire"

        public CostRow getCharterHire()                { return charterHire; }
        public void    setCharterHire(CostRow v)       { this.charterHire = v; }
        public CostRow getOffHireDeductions()          { return offHireDeductions; }
        public void    setOffHireDeductions(CostRow v) { this.offHireDeductions = v; }
        public CostRow getNetCharterHire()             { return netCharterHire; }
        public void    setNetCharterHire(CostRow v)    { this.netCharterHire = v; }
    }

    /** Bunker Cost block (per-fuel rows + special deduction rows + net). */
    public static class BunkerCostSection {
        private CostRow foHs;                // FO(HS) Bunker Cost
        private CostRow go;                  // GO Bunker Cost
        private CostRow goLs;                // GO(LS) Bunker Cost
        private CostRow foVls;               // FO(VLS) Bunker Cost
        private CostRow speedUpDeductions;
        private CostRow offHireDeductions;
        private CostRow netBunkerCost;

        public CostRow getFoHs()                       { return foHs; }
        public void    setFoHs(CostRow v)              { this.foHs = v; }
        public CostRow getGo()                         { return go; }
        public void    setGo(CostRow v)                { this.go = v; }
        public CostRow getGoLs()                       { return goLs; }
        public void    setGoLs(CostRow v)              { this.goLs = v; }
        public CostRow getFoVls()                      { return foVls; }
        public void    setFoVls(CostRow v)             { this.foVls = v; }
        public CostRow getSpeedUpDeductions()          { return speedUpDeductions; }
        public void    setSpeedUpDeductions(CostRow v) { this.speedUpDeductions = v; }
        public CostRow getOffHireDeductions()          { return offHireDeductions; }
        public void    setOffHireDeductions(CostRow v) { this.offHireDeductions = v; }
        public CostRow getNetBunkerCost()              { return netBunkerCost; }
        public void    setNetBunkerCost(CostRow v)     { this.netBunkerCost = v; }
    }

    /**
     * Operational Overhead block. Mirrors the right-side block in the Excel
     * with two sub-totals (Insurance + Other) and a final Net Operational Cost.
     */
    public static class OperationalOverheadSection {
        // Insurance & AWRP group
        private CostRow charterersLiabilityCover;
        private CostRow awrp;
        private CostRow ewri;
        private CostRow kr;
        private CostRow loh;
        private CostRow armedGuards;
        private CostRow crewBonus;
        private CostRow insuranceTotal;
        // Misc / CVE / SSR group
        private CostRow miscellaneous;
        private CostRow cveCharges;
        private CostRow ssrCost;
        private CostRow reeferAllocationAllowance;
        private CostRow miscTotal;
        // Combined
        private CostRow netOperationalCost;

        public CostRow getCharterersLiabilityCover()             { return charterersLiabilityCover; }
        public void    setCharterersLiabilityCover(CostRow v)    { this.charterersLiabilityCover = v; }
        public CostRow getAwrp()                                 { return awrp; }
        public void    setAwrp(CostRow v)                        { this.awrp = v; }
        public CostRow getEwri()                                 { return ewri; }
        public void    setEwri(CostRow v)                        { this.ewri = v; }
        public CostRow getKr()                                   { return kr; }
        public void    setKr(CostRow v)                          { this.kr = v; }
        public CostRow getLoh()                                  { return loh; }
        public void    setLoh(CostRow v)                         { this.loh = v; }
        public CostRow getArmedGuards()                          { return armedGuards; }
        public void    setArmedGuards(CostRow v)                 { this.armedGuards = v; }
        public CostRow getCrewBonus()                            { return crewBonus; }
        public void    setCrewBonus(CostRow v)                   { this.crewBonus = v; }
        public CostRow getInsuranceTotal()                       { return insuranceTotal; }
        public void    setInsuranceTotal(CostRow v)              { this.insuranceTotal = v; }
        public CostRow getMiscellaneous()                        { return miscellaneous; }
        public void    setMiscellaneous(CostRow v)               { this.miscellaneous = v; }
        public CostRow getCveCharges()                           { return cveCharges; }
        public void    setCveCharges(CostRow v)                  { this.cveCharges = v; }
        public CostRow getSsrCost()                              { return ssrCost; }
        public void    setSsrCost(CostRow v)                     { this.ssrCost = v; }
        public CostRow getReeferAllocationAllowance()            { return reeferAllocationAllowance; }
        public void    setReeferAllocationAllowance(CostRow v)   { this.reeferAllocationAllowance = v; }
        public CostRow getMiscTotal()                            { return miscTotal; }
        public void    setMiscTotal(CostRow v)                   { this.miscTotal = v; }
        public CostRow getNetOperationalCost()                   { return netOperationalCost; }
        public void    setNetOperationalCost(CostRow v)          { this.netOperationalCost = v; }
    }

    /** Stock numbers per fuel type (Opening, Supplied, Closing, Consumption). */
    public static class FuelStock {
        private Double opening;
        private Double supplied;
        private Double closing;
        private Double consumption;

        public Double getOpening()           { return opening; }
        public void   setOpening(Double v)   { this.opening = v; }
        public Double getSupplied()          { return supplied; }
        public void   setSupplied(Double v)  { this.supplied = v; }
        public Double getClosing()           { return closing; }
        public void   setClosing(Double v)   { this.closing = v; }
        public Double getConsumption()       { return consumption; }
        public void   setConsumption(Double v) { this.consumption = v; }
    }

    /** Bunker Stock block - 4 fuel types x 4 stock fields. */
    public static class BunkerStockSection {
        private FuelStock foHs;
        private FuelStock go;
        private FuelStock goLs;
        private FuelStock foVls;

        public FuelStock getFoHs()              { return foHs; }
        public void      setFoHs(FuelStock v)   { this.foHs = v; }
        public FuelStock getGo()                { return go; }
        public void      setGo(FuelStock v)     { this.go = v; }
        public FuelStock getGoLs()              { return goLs; }
        public void      setGoLs(FuelStock v)   { this.goLs = v; }
        public FuelStock getFoVls()             { return foVls; }
        public void      setFoVls(FuelStock v)  { this.foVls = v; }
    }

    /** Vessel Particulars block (right-side of Bunker Stock block in Excel). */
    public static class VesselParticularsSection {
        private Double vesselCapacity;
        private Double vesselCapacityAt14;
        private Double grt;
        private Double nrt;
        private Double loa;
        private Double voa;
        private String foType;          // FO TYPE (e.g. "VLS")
        private String goType;          // GO TYPE
        private String foAtSea;
        private String goAtSea;
        private String foInPort;
        private String goInPort;

        public Double getVesselCapacity()           { return vesselCapacity; }
        public void   setVesselCapacity(Double v)   { this.vesselCapacity = v; }
        public Double getVesselCapacityAt14()       { return vesselCapacityAt14; }
        public void   setVesselCapacityAt14(Double v){ this.vesselCapacityAt14 = v; }
        public Double getGrt()                      { return grt; }
        public void   setGrt(Double v)              { this.grt = v; }
        public Double getNrt()                      { return nrt; }
        public void   setNrt(Double v)              { this.nrt = v; }
        public Double getLoa()                      { return loa; }
        public void   setLoa(Double v)              { this.loa = v; }
        public Double getVoa()                      { return voa; }
        public void   setVoa(Double v)              { this.voa = v; }
        public String getFoType()                   { return foType; }
        public void   setFoType(String v)           { this.foType = v; }
        public String getGoType()                   { return goType; }
        public void   setGoType(String v)           { this.goType = v; }
        public String getFoAtSea()                  { return foAtSea; }
        public void   setFoAtSea(String v)          { this.foAtSea = v; }
        public String getGoAtSea()                  { return goAtSea; }
        public void   setGoAtSea(String v)          { this.goAtSea = v; }
        public String getFoInPort()                 { return foInPort; }
        public void   setFoInPort(String v)         { this.foInPort = v; }
        public String getGoInPort()                 { return goInPort; }
        public void   setGoInPort(String v)         { this.goInPort = v; }
    }

    // ============================================================
    // Root-level getters / setters
    // ============================================================

    public String getVoyage()                       { return voyage; }
    public void   setVoyage(String v)               { this.voyage = v; }
    public String getVessel()                       { return vessel; }
    public void   setVessel(String v)               { this.vessel = v; }
    public String getVesselCode()                   { return vesselCode; }
    public void   setVesselCode(String v)           { this.vesselCode = v; }
    public String getSector()                       { return sector; }
    public void   setSector(String v)               { this.sector = v; }
    public String getActivity()                     { return activity; }
    public void   setActivity(String v)             { this.activity = v; }
    public String getOperatedBy()                   { return operatedBy; }
    public void   setOperatedBy(String v)           { this.operatedBy = v; }
    public String getRvcGeneratedDate()             { return rvcGeneratedDate; }
    public void   setRvcGeneratedDate(String v)     { this.rvcGeneratedDate = v; }
    public String getRvcLastGeneratedDate()         { return rvcLastGeneratedDate; }
    public void   setRvcLastGeneratedDate(String v) { this.rvcLastGeneratedDate = v; }
    public String getCompletionDateByUser()         { return completionDateByUser; }
    public void   setCompletionDateByUser(String v) { this.completionDateByUser = v; }

    public StatementFactsSummary getStatementFacts()     { return statementFacts; }
    public void setStatementFacts(StatementFactsSummary v){ this.statementFacts = v; }
    public RvDaysSummary getRvDaysDetails()              { return rvDaysDetails; }
    public void setRvDaysDetails(RvDaysSummary v)        { this.rvDaysDetails = v; }
    public CharterHireSection getCharterHire()           { return charterHire; }
    public void setCharterHire(CharterHireSection v)     { this.charterHire = v; }
    public BunkerCostSection getBunkerCost()             { return bunkerCost; }
    public void setBunkerCost(BunkerCostSection v)       { this.bunkerCost = v; }
    public OperationalOverheadSection getOperationalOverhead()        { return operationalOverhead; }
    public void setOperationalOverhead(OperationalOverheadSection v)  { this.operationalOverhead = v; }
    public BunkerStockSection getBunkerStock()           { return bunkerStock; }
    public void setBunkerStock(BunkerStockSection v)     { this.bunkerStock = v; }
    public VesselParticularsSection getVesselParticulars()        { return vesselParticulars; }
    public void setVesselParticulars(VesselParticularsSection v)  { this.vesselParticulars = v; }
}
