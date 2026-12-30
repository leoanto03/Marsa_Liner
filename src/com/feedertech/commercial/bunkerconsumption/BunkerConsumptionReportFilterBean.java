package com.feedertech.commercial.bunkerconsumption;

/**
 * Inbound filter for the Bunker Consumption Report screen.
 * All four fields are mandatory per the screen's UX rules; the controller
 * rejects requests where any are blank.
 *
 * Date strings come from the screen's jQuery datepicker as "dd/mm/yyyy"
 * and are parsed in the DAO layer.
 */
public class BunkerConsumptionReportFilterBean {

    private String company;     // company_code
    private String vessel;      // vessel_code
    private String fromDate;    // dd/mm/yyyy
    private String toDate;      // dd/mm/yyyy

    public String getCompany()              { return company; }
    public void   setCompany(String v)      { this.company = v; }
    public String getVessel()               { return vessel; }
    public void   setVessel(String v)       { this.vessel = v; }
    public String getFromDate()             { return fromDate; }
    public void   setFromDate(String v)     { this.fromDate = v; }
    public String getToDate()               { return toDate; }
    public void   setToDate(String v)       { this.toDate = v; }
}
