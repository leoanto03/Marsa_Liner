package com.feedertech.commercial.bunkerconsumption;

/**
 * Lightweight carrier for the "Opening Balance As On ..." row at the
 * top of the report. Populated by the DAO from GET_OPENING_BALANCE -
 * the latest closing ROB just before the report's :fromDate.
 *
 * Kept separate from the row bean so the row bean's per-row balance
 * columns stay intact and we don't conflate "leg balance" with
 * "opening balance" downstream.
 */
public class BunkerConsumptionOpeningBalanceBean {

    /** dd-MM-yyyy HH:mm of the prior closing event (function format). */
    private String openingDate;
    private Double openingFo;
    private Double openingDo;

    public String getOpeningDate()         { return openingDate; }
    public void   setOpeningDate(String v) { this.openingDate = v; }

    public Double getOpeningFo()           { return openingFo; }
    public void   setOpeningFo(Double v)   { this.openingFo = v; }

    public Double getOpeningDo()           { return openingDo; }
    public void   setOpeningDo(Double v)   { this.openingDo = v; }
}
