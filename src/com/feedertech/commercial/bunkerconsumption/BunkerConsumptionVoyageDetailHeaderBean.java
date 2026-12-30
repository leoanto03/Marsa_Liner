package com.feedertech.commercial.bunkerconsumption;

/**
 * Header strip for the voyage drill-down (mirrors the top of the
 * second screenshot the user shared: Vessel Name / Voyage No /
 * Vessel Type / Company / Port / Leg / Voyage Date).
 *
 * "leg" reuses sector_name as the closest equivalent the schema
 * exposes (the screenshot's E/W leg field isn't a column on voyage
 * or sector_master - the sector code itself encodes the lane).
 */
public class BunkerConsumptionVoyageDetailHeaderBean {

    private String voyageId;
    private String vesselName;
    private String vesselType;
    private String companyName;
    private String port;
    private String leg;
    private String voyageDate;

    public String getVoyageId()             { return voyageId; }
    public void   setVoyageId(String v)     { this.voyageId = v; }

    public String getVesselName()           { return vesselName; }
    public void   setVesselName(String v)   { this.vesselName = v; }

    public String getVesselType()           { return vesselType; }
    public void   setVesselType(String v)   { this.vesselType = v; }

    public String getCompanyName()          { return companyName; }
    public void   setCompanyName(String v)  { this.companyName = v; }

    public String getPort()                 { return port; }
    public void   setPort(String v)         { this.port = v; }

    public String getLeg()                  { return leg; }
    public void   setLeg(String v)          { this.leg = v; }

    public String getVoyageDate()           { return voyageDate; }
    public void   setVoyageDate(String v)   { this.voyageDate = v; }
}
