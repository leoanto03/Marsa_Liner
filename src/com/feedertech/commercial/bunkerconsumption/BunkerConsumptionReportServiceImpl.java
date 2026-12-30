package com.feedertech.commercial.bunkerconsumption;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Thin pass-through service for the Bunker Consumption Report screen.
 * Wraps the DAO output in a uniform response envelope so the Angular
 * controller's existing {@code response.success} / {@code response.reportList}
 * pattern keeps working without further frontend rewrites.
 *
 * Read-only - no transactions write data.
 */
@Service("bunkerConsumptionReportService")
@Transactional(readOnly = true)
public class BunkerConsumptionReportServiceImpl implements BunkerConsumptionReportService {

    @Autowired
    private BunkerConsumptionReportDAO dao;

    @Override
    public BunkerConsumptionReportResponseBean getList(BunkerConsumptionReportFilterBean filter) {
        BunkerConsumptionReportResponseBean res = new BunkerConsumptionReportResponseBean();
        try {
            List<BunkerConsumptionReportRowBean> rows = dao.getBunkerConsumptionReport(filter);
            res.setReportList(rows);

            // Opening balance: closing ROB of the most recent leg event that
            // happened BEFORE the report's :fromDate, for the same
            // vessel/company. Null result -> first ever voyage in window;
            // surface blanks so the "Opening Balance As On ..." row reads
            // gracefully ("Opening Balance As On  - / -").
            BunkerConsumptionOpeningBalanceBean ob = dao.getOpeningBalance(filter);
            if (ob == null) {
                res.setOpeningBalanceDate("");
                res.setOpeningFo(0.0);
                res.setOpeningDo(0.0);
            } else {
                res.setOpeningBalanceDate(ob.getOpeningDate() == null ? "" : ob.getOpeningDate());
                res.setOpeningFo(ob.getOpeningFo() == null ? 0.0 : ob.getOpeningFo());
                res.setOpeningDo(ob.getOpeningDo() == null ? 0.0 : ob.getOpeningDo());
            }
            res.setSuccess(true);
        } catch (Exception e) {
            res.setSuccess(false);
            res.setMessage("Error fetching bunker consumption report");
        }
        return res;
    }

    @Override
    public BunkerConsumptionReportResponseBean getVoyageDetail(String voyageId) {
        BunkerConsumptionReportResponseBean res = new BunkerConsumptionReportResponseBean();
        try {
            res.setDetailHeader(dao.getVoyageDetailHeader(voyageId));
            res.setDetailLegs  (dao.getVoyageDetailLegs(voyageId));
            res.setSuccess(true);
        } catch (Exception e) {
            res.setSuccess(false);
            res.setMessage("Error fetching voyage detail");
        }
        return res;
    }

    @Override
    public BunkerConsumptionReportResponseBean getCompanyList() {
        BunkerConsumptionReportResponseBean res = new BunkerConsumptionReportResponseBean();
        try {
            res.setCompanyList(dao.getCompanyList());
            res.setSuccess(true);
        } catch (Exception e) {
            res.setSuccess(false);
            res.setMessage("Error fetching company list");
        }
        return res;
    }

    @Override
    public BunkerConsumptionReportResponseBean getVesselList() {
        BunkerConsumptionReportResponseBean res = new BunkerConsumptionReportResponseBean();
        try {
            res.setVesselList(dao.getVesselList());
            res.setSuccess(true);
        } catch (Exception e) {
            res.setSuccess(false);
            res.setMessage("Error fetching vessel list");
        }
        return res;
    }
}
