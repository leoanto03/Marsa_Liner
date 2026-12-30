package com.feedertech.commercial.bunkerconsumption;

/**
 * One row in the voyage drill-down grid - mirrors the second
 * screenshot (Parameter / Date / Time / Supply MT / ROB MT /
 * Consumption MT).
 *
 * The "parameter" label is derived in the DAO from the underlying
 * function flags:
 *     supply_fo > 0 || supply_do > 0  -> "Bunker Supply"
 *     flag_bunker_consumption = true  -> "ARRIVAL / EOSP {port}"
 *     otherwise                       -> "DEPARTURE / COSP {port}"
 *
 * Per-leg consumption is derived in Java from the rolling ROB
 * (prev_rob + supply - rob). The list / range function already
 * does the same calculation; we replicate it here so the detail
 * dialog can stand alone on the same single-voyage function call.
 */
public class BunkerConsumptionVoyageDetailLegBean {

    private Integer slNo;
    private String  parameter;
    private String  port;
    private String  date;
    private String  time;
    private Double  supplyFo;
    private Double  supplyDo;
    private Double  robFo;
    private Double  robDo;
    private Double  consumptionFo;
    private Double  consumptionDo;

    public Integer getSlNo()                { return slNo; }
    public void    setSlNo(Integer v)       { this.slNo = v; }

    public String  getParameter()           { return parameter; }
    public void    setParameter(String v)   { this.parameter = v; }

    public String  getPort()                { return port; }
    public void    setPort(String v)        { this.port = v; }

    public String  getDate()                { return date; }
    public void    setDate(String v)        { this.date = v; }

    public String  getTime()                { return time; }
    public void    setTime(String v)        { this.time = v; }

    public Double  getSupplyFo()            { return supplyFo; }
    public void    setSupplyFo(Double v)    { this.supplyFo = v; }

    public Double  getSupplyDo()            { return supplyDo; }
    public void    setSupplyDo(Double v)    { this.supplyDo = v; }

    public Double  getRobFo()               { return robFo; }
    public void    setRobFo(Double v)       { this.robFo = v; }

    public Double  getRobDo()               { return robDo; }
    public void    setRobDo(Double v)       { this.robDo = v; }

    public Double  getConsumptionFo()       { return consumptionFo; }
    public void    setConsumptionFo(Double v){ this.consumptionFo = v; }

    public Double  getConsumptionDo()       { return consumptionDo; }
    public void    setConsumptionDo(Double v){ this.consumptionDo = v; }
}
