package com.feedertech.commercial.bunkerconsumption;

/**
 * One row of the Bunker Consumption Report. Field names mirror the JSP
 * bindings exactly (item.vesselName, item.supplyFo, etc.) so no template
 * adjustments are needed beyond the existing markup.
 *
 * Numeric fields are Doubles (nullable) so empty cells render blank
 * rather than as "0" when no data is present.
 */
public class BunkerConsumptionReportRowBean {

    private String vesselName;
    private String voyage;
    private String date;            // dd/mm/yyyy split off arrival_departure_dt
    private String time;            // hh:mi  split off arrival_departure_dt
    private String type;            // "BUNKER SUPPLY" / "BUNKER CONSUMPTION"

    private Double supplyFo;
    private Double supplyRateFo;
    private Double supplyDo;
    private Double supplyRateDo;

    private Double consFo;
    private Double consDo;

    private Double balanceFo;
    private Double balanceDo;

    private String expenseVoucher;  // bunker JV(s) from estimates_dtl
    private String pinv;            // purchase invoice no from po_bunker_supplied

    public String getVesselName()           { return vesselName; }
    public void   setVesselName(String v)   { this.vesselName = v; }
    public String getVoyage()               { return voyage; }
    public void   setVoyage(String v)       { this.voyage = v; }
    public String getDate()                 { return date; }
    public void   setDate(String v)         { this.date = v; }
    public String getTime()                 { return time; }
    public void   setTime(String v)         { this.time = v; }
    public String getType()                 { return type; }
    public void   setType(String v)         { this.type = v; }

    public Double getSupplyFo()             { return supplyFo; }
    public void   setSupplyFo(Double v)     { this.supplyFo = v; }
    public Double getSupplyRateFo()         { return supplyRateFo; }
    public void   setSupplyRateFo(Double v) { this.supplyRateFo = v; }
    public Double getSupplyDo()             { return supplyDo; }
    public void   setSupplyDo(Double v)     { this.supplyDo = v; }
    public Double getSupplyRateDo()         { return supplyRateDo; }
    public void   setSupplyRateDo(Double v) { this.supplyRateDo = v; }

    public Double getConsFo()               { return consFo; }
    public void   setConsFo(Double v)       { this.consFo = v; }
    public Double getConsDo()               { return consDo; }
    public void   setConsDo(Double v)       { this.consDo = v; }

    public Double getBalanceFo()            { return balanceFo; }
    public void   setBalanceFo(Double v)    { this.balanceFo = v; }
    public Double getBalanceDo()            { return balanceDo; }
    public void   setBalanceDo(Double v)    { this.balanceDo = v; }

    public String getExpenseVoucher()       { return expenseVoucher; }
    public void   setExpenseVoucher(String v){ this.expenseVoucher = v; }

    public String getPinv()                 { return pinv; }
    public void   setPinv(String v)         { this.pinv = v; }
}
