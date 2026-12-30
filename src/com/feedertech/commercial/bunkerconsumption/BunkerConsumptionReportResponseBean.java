package com.feedertech.commercial.bunkerconsumption;

import java.util.ArrayList;
import java.util.List;

import com.feedertech.common.model.SelectivityBean;

/**
 * Response shape for both the list endpoint and the dropdown endpoints.
 *
 * The list endpoint populates: success, message, reportList,
 * openingBalanceDate, openingFo, openingDo (the JSP shows an "Opening
 * Balance As On ..." row above the data rows; opening balance is left
 * blank for now and can be wired up as a follow-up task per the user's
 * "fine tune later" agreement).
 *
 * The dropdown endpoints populate: success, message, companyList /
 * vesselList - used by the screen's <selectivity> widgets.
 */
public class BunkerConsumptionReportResponseBean {

    private boolean success;
    private String  message;

    // List endpoint fields
    private List<BunkerConsumptionReportRowBean> reportList = new ArrayList<>();
    private String  openingBalanceDate;
    private Double  openingFo;
    private Double  openingDo;

    // Dropdown endpoint fields
    private List<SelectivityBean> companyList = new ArrayList<>();
    private List<SelectivityBean> vesselList  = new ArrayList<>();

    // Voyage detail (drill-down) endpoint fields
    private BunkerConsumptionVoyageDetailHeaderBean detailHeader;
    private List<BunkerConsumptionVoyageDetailLegBean> detailLegs = new ArrayList<>();

    public boolean isSuccess()              { return success; }
    public void    setSuccess(boolean v)    { this.success = v; }
    public String  getMessage()             { return message; }
    public void    setMessage(String v)     { this.message = v; }

    public List<BunkerConsumptionReportRowBean> getReportList()        { return reportList; }
    public void setReportList(List<BunkerConsumptionReportRowBean> v) { this.reportList = v; }

    public String  getOpeningBalanceDate()       { return openingBalanceDate; }
    public void    setOpeningBalanceDate(String v){ this.openingBalanceDate = v; }
    public Double  getOpeningFo()                { return openingFo; }
    public void    setOpeningFo(Double v)        { this.openingFo = v; }
    public Double  getOpeningDo()                { return openingDo; }
    public void    setOpeningDo(Double v)        { this.openingDo = v; }

    public List<SelectivityBean> getCompanyList()        { return companyList; }
    public void setCompanyList(List<SelectivityBean> v)  { this.companyList = v; }
    public List<SelectivityBean> getVesselList()         { return vesselList; }
    public void setVesselList(List<SelectivityBean> v)   { this.vesselList = v; }

    public BunkerConsumptionVoyageDetailHeaderBean getDetailHeader()           { return detailHeader; }
    public void setDetailHeader(BunkerConsumptionVoyageDetailHeaderBean v)     { this.detailHeader = v; }

    public List<BunkerConsumptionVoyageDetailLegBean> getDetailLegs()          { return detailLegs; }
    public void setDetailLegs(List<BunkerConsumptionVoyageDetailLegBean> v)    { this.detailLegs = v; }
}
