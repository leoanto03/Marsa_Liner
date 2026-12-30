<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%--
    MIS Report — Finance > Reports > MIS Report (form F3855)

    Styling lives in webapp/css/mis-report.css, registered in BOTH
    webapp/views/layout/styles.jsp and Gruntfile.js. No inline CSS or JS here.
    Controller: webapp/js/app/reports/finance/misReportCtrl.js, lazy-loaded by
    the state app.reports.finance.misReport in webapp/js/app/reports/reports.js.

    2026-10-09: added the View option — every MIS sheet now renders on screen as
    a tab (client requirement 1), plus the Month filter (10), the Vessel/Voyage
    list with Port Calls TDR / Invoice / Cost status (11, 12, 14, 15, 16) and the
    Voyage Profitability tab with its own voyage selector.
--%>

<!-- Loading overlay -->
<div class="mis-loading-overlay" ng-class="{show: loading}">
    <div class="mis-loading-box">
        <div class="mis-spinner"></div>
        <p>{{ loadingText }}</p>
    </div>
</div>

<div class="container-fluid">

    <%-- ================= Filters ================= --%>
    <div class="mis-panel">

        <div class="mis-title">
            <i class="fa fa-bar-chart"></i>&nbsp; MIS Report
        </div>

        <div class="row">

            <!-- Company -->
            <div class="col-md-3">
                <div class="form-group">
                    <label class="form-label-mis">
                        Company <span class="required-star">*</span>
                    </label>
                    <select class="form-control" ng-model="filter.companyCode"
                            ng-change="onCompanyChange()"
                            ng-options="c.id as c.text for c in companyList">
                        <option value="">-- Select Company --</option>
                    </select>
                    <div class="error-msg" ng-show="err.company">Please select a company.</div>
                </div>
            </div>

            <%-- From / To Date follow the General Ledger screen's convention:
                 a bootstrap datetimepicker bound to the wrapping div, with the
                 model holding a plain DD/MM/YYYY string — which is already the
                 format every MIS query wants, so nothing is converted. --%>

            <!-- From Date -->
            <div class="col-md-3">
                <div class="form-group">
                    <label class="form-label-mis">
                        From Date <span class="required-star">*</span>
                    </label>
                    <div class="input-group input-append date" id="mis_fromDate">
                        <input type="text" class="form-control" placeholder="dd/mm/yyyy"
                               ng-model="filter.fromDate" ng-change="onRangeChange()"
                               name="fromDate" id="misFromDate">
                        <span class="input-group-addon add-on">
                            <span class="glyphicon glyphicon-calendar"></span>
                        </span>
                    </div>
                    <div class="error-msg" ng-show="err.fromDate">Please select a valid From Date.</div>
                </div>
            </div>

            <!-- To Date -->
            <div class="col-md-3">
                <div class="form-group">
                    <label class="form-label-mis">
                        To Date <span class="required-star">*</span>
                    </label>
                    <div class="input-group input-append date" id="mis_toDate">
                        <input type="text" class="form-control" placeholder="dd/mm/yyyy"
                               ng-model="filter.toDate" ng-change="onRangeChange()"
                               name="toDate" id="misToDate">
                        <span class="input-group-addon add-on">
                            <span class="glyphicon glyphicon-calendar"></span>
                        </span>
                    </div>
                    <div class="error-msg" ng-show="err.toDate">Please select a valid To Date.</div>
                </div>
            </div>

            <%-- Month filter: narrows the Vessel/Voyage list to the vessels that
                 sailed in that month (client requirement 10). --%>
            <div class="col-md-3">
                <div class="form-group">
                    <label class="form-label-mis">Month</label>
                    <select class="form-control" ng-model="filter.month"
                            ng-change="loadVesselVoyage()"
                            ng-options="m.month_text as m.sailing_month_label for m in monthList">
                        <option value="">-- All months in range --</option>
                    </select>
                </div>
            </div>

        </div><%-- /.row --%>

        <div class="mis-btn-group">
            <button class="btn btn-success" ng-click="misView()">
                <i class="fa fa-eye"></i> View
            </button>
            <button class="btn btn-primary" ng-click="misExport('excel')">
                <i class="fa fa-file-excel-o"></i> Excel Export
            </button>
            <button class="btn btn-danger" ng-click="misExport('pdf')">
                <i class="fa fa-file-pdf-o"></i> PDF Export
            </button>
            <button class="btn btn-info" ng-click="misReset()">
                <i class="fa fa-refresh"></i> Reset
            </button>
        </div>

    </div><%-- /.mis-panel --%>

    <%-- ============ Vessel/Voyage list + statuses ============ --%>
    <div class="mis-panel" ng-if="viewed">

        <div class="mis-vv-head">
            Vessel/Voyage
            <small class="text-muted" ng-if="filter.month">&nbsp;&mdash; {{ monthLabel() }}</small>
        </div>

        <table class="mis-grid">
            <thead>
                <tr>
                    <th>Vessel/Voyage</th>
                    <th>Sailing Month</th>
                    <th class="ctr">Port Calls</th>
                    <th>Port Calls - TDR Status</th>
                    <th>Invoice Status</th>
                    <th>Cost Status</th>
                    <th>All Completed</th>
                </tr>
            </thead>
            <tbody>
                <tr ng-repeat="v in vesselVoyage" class="mis-vv-row"
                    ng-class="{active: sel.voyage.voyage_code === v.voyage_code}"
                    ng-click="selectVoyage(v)">
                    <td>
                        <strong>{{ v.vessel_name }}</strong>
                        <%-- the IMR cycle, shown for the main vessel and for every
                             third-party vessel sharing that cycle --%>
                        <span class="mis-cycle" ng-if="v.cycle">{{ v.cycle }}</span>
                        <span class="mis-status-note">{{ v.voyage_code }} &middot; {{ v.sector_name }}</span>
                        <%-- third-party voyages folded into this cycle; their TDR and
                             Invoice counts are already included in this row --%>
                        <span class="mis-combined" ng-if="v.combined_voyages"
                              title="Third-party voyages combined into this cycle. TDR and Invoice totals include them; Cost, Port Calls and Rotation are this voyage's own.">
                            + {{ v.combined_voyages }}
                        </span>
                    </td>
                    <td>{{ v.sailing_month_label }}</td>
                    <td class="ctr">
                        {{ v.port_calls }}
                        <a href class="mis-rot-link" ng-if="v.port_rotation"
                           ng-click="toggleRotation(v, $event)"
                           title="{{ v.port_rotation }}">Rotation</a>
                        <span class="mis-rot" ng-if="v.showRotation">{{ v.port_rotation }}</span>
                    </td>
                    <td>
                        <span class="mis-status"
                              ng-class="statusClass(v.tdr_status)">{{ v.tdr_status }}</span>
                        <span class="mis-status-note">{{ v.tdr_approved }}/{{ v.tdr_total }} loadings approved</span>
                    </td>
                    <td>
                        <span class="mis-status"
                              ng-class="statusClass(v.invoice_status)">{{ v.invoice_status }}</span>
                        <span class="mis-status-note">{{ v.bl_invoiced }}/{{ v.bl_total }} BLs invoiced</span>
                        <%-- which ones, and which are still outstanding --%>
                        <a href class="mis-rot-link" ng-if="v.bl_total"
                           ng-click="openBls(v, $event)"
                           title="List the BLs behind this count">View BLs</a>
                    </td>
                    <td>
                        <span class="mis-status"
                              ng-class="statusClass(v.cost_status)">{{ v.cost_status }}</span>
                        <span class="mis-status-note">{{ v.cost_remark }}</span>
                    </td>
                    <td class="text-center">
                        <i class="fa mis-all-done"
                           ng-class="v.all_completed ? 'fa-check-circle' : 'fa-minus'"></i>
                    </td>
                </tr>
            </tbody>
        </table>

        <div class="mis-empty" ng-if="!vesselVoyage.length">
            No vessel/voyage found for the selected company, range and month.
            <br />A voyage that has not worked any port yet is not listed.
        </div>
    </div>

    <%-- ===================== Sheet tabs ===================== --%>
    <div class="mis-panel mis-tabs" ng-if="viewed">

        <ul class="nav nav-tabs nav-justified">
            <li ng-repeat="t in tabs" ng-class="{active: activeTab === t.id}">
                <a href ng-click="setTab(t.id)">{{ t.label }}</a>
            </li>
        </ul>

        <div class="mis-tab-body">

            <%-- ---- Tabs 1..6: the six fixed sheets, rendered generically ---- --%>
            <div ng-if="activeTab <= 6">

                <div class="mis-sheet-head" ng-if="sheet">
                    {{ sheet.title }}
                    <small>{{ sheet.company }} &middot; for the period ended {{ sheet.toDate }}</small>
                </div>

                <table class="mis-grid" ng-if="sheet">
                    <thead>
                        <tr>
                            <th ng-repeat="c in sheet.columns"
                                ng-class="{num: c.type === 'num'}">{{ c.label }}</th>
                        </tr>
                    </thead>
                    <tbody>
                        <%-- a vessel line on sheet 1 drills down to its voyages --%>
                        <tr ng-repeat="row in sheet.rows" class="mis-{{ row._style }}"
                            ng-class="{'mis-drill': isVesselLine(row)}"
                            ng-click="openVesselVoyages(row)">
                            <td ng-if="isBand(row)" colspan="{{ sheet.columns.length }}">
                                {{ row.particulars }}
                            </td>
                            <td ng-repeat="c in sheet.columns" ng-if="!isBand(row)"
                                ng-class="{num: c.type === 'num', neg: c.type === 'num' && row[c.key] < 0}">
                                <span ng-if="c.type === 'num'">{{ fmtNum(row[c.key]) }}</span>
                                <span ng-if="c.type !== 'num'">{{ row[c.key] }}</span>
                            </td>
                        </tr>
                    </tbody>
                </table>

                <%-- PG-3 carries a second block: voyages per vessel per month --%>
                <div ng-if="sheet.vesselRows">
                    <div class="mis-sheet-head" style="margin-top:18px">Voyage Information</div>
                    <table class="mis-grid">
                        <thead>
                            <tr>
                                <th ng-repeat="c in sheet.columns"
                                    ng-class="{num: c.type === 'num'}">{{ c.label }}</th>
                            </tr>
                        </thead>
                        <tbody>
                            <tr ng-repeat="row in sheet.vesselRows" class="mis-{{ row._style }}">
                                <td ng-repeat="c in sheet.columns"
                                    ng-class="{num: c.type === 'num'}">
                                    <span ng-if="c.type === 'num'">{{ fmtNum(row[c.key]) }}</span>
                                    <span ng-if="c.type !== 'num'">{{ row[c.key] }}</span>
                                </td>
                            </tr>
                        </tbody>
                    </table>
                </div>

                <div class="mis-empty" ng-if="sheet && !sheet.rows.length">
                    No data for the selected company and period.
                </div>
            </div>

            <%-- ---- Tab 7: Voyage Profitability, one voyage at a time ---- --%>
            <div ng-if="activeTab === 7">

                <div class="row">
                    <div class="col-md-6">
                        <div class="form-group">
                            <label class="form-label-mis">Vessel/Voyage</label>
                            <%-- sel.voyage, not selectedVoyage: this select sits inside
                                 an ng-if, whose child scope would otherwise shadow a bare
                                 scope property and strand the controller's copy at null --%>
                            <select class="form-control" ng-model="sel.voyage"
                                    ng-change="loadVoyageProfitability()"
                                    ng-options="v as (v.vessel_name + ' — ' + v.voyage_code) for v in vesselVoyage">
                                <option value="">-- Select Vessel/Voyage --</option>
                            </select>
                        </div>
                    </div>
                </div>

                <div ng-if="voyProf">
                    <div class="mis-sheet-head">
                        Voyage Profitability
                        <span class="mis-cycle" ng-if="voyProf.cycle">{{ voyProf.cycle }}</span>
                        <small>{{ voyProf.vesselCode }} &middot; {{ voyProf.voyageCode }}</small>
                        <%-- a cycle is reported as one row in the list above, so tab 7
                             reports every voyage that row combines --%>
                        <small ng-if="voyProf.voyagesCovered.length > 1">
                            Covers {{ voyProf.voyagesCovered.length }} voyages:
                            {{ voyProf.voyagesCovered.join(', ') }}
                        </small>
                        <%-- Unbounded by date, as the function name says. Since
                             2026-10-23 sheet 1 buckets a voyage by voyage rather than by
                             ledger date, so these figures now agree with it and with
                             PG-4 whenever the voyage falls in the selected range. --%>
                        <small class="mis-scope-note">
                            Whole voyage to date &mdash; the date filter above does not
                            apply to this tab. Sheet 1 and PG-4 report the same figures,
                            in the voyage&rsquo;s own month.
                        </small>
                    </div>

                    <table class="mis-grid">
                        <thead>
                            <tr>
                                <th class="num">Sl.No</th>
                                <%-- serial within the voyage, shown only when a cycle
                                     puts several voyages in one list --%>
                                <th class="num" ng-if="multiVoyage()">Voyage Sl.</th>
                                <th>Voucher No</th>
                                <th>Voucher Dt</th>
                                <th>Customer</th>
                                <th>Supplier</th>
                                <th>Vessel</th>
                                <th>Voyage</th>
                                <th class="num">Income (USD)</th>
                                <th class="num">Income (AED)</th>
                                <th class="num">Expense (USD)</th>
                                <th class="num">Expense (AED)</th>
                            </tr>
                        </thead>
                        <tbody>
                            <%-- _first rules off the start of each voyage in a cycle --%>
                            <tr ng-repeat="r in voyProf.rows" class="mis-{{ r._style }}"
                                ng-class="{'mis-voy-start': r._first && multiVoyage()}">
                                <td class="num">{{ r.sl_no }}</td>
                                <td class="num mis-sl-voy" ng-if="multiVoyage()">{{ r.sl_voy }}</td>
                                <%-- opens the transaction itself, same helper the main
                                     Voyage Profitability Report uses --%>
                                <td>
                                    <a href class="mis-doclink" ng-if="r.voucher_no"
                                       ng-click="openVoucher(r.voucher_no)"
                                       title="Open {{ r.voucher_no }}">
                                        <i class="fa fa-file-text-o" aria-hidden="true"></i>
                                        {{ r.voucher_no }}
                                    </a>
                                    <span ng-if="!r.voucher_no">-</span>
                                </td>
                                <td>{{ r.voucher_dt }}</td>
                                <td>{{ r.customer }}</td>
                                <td>{{ r.supplier }}</td>
                                <td>{{ r.vessel_code }}</td>
                                <td>{{ r.voyage_code }}</td>
                                <td class="num">{{ fmtNum(r.income_usd) }}</td>
                                <td class="num">{{ fmtNum(r.income_aed) }}</td>
                                <td class="num">{{ fmtNum(r.expense_usd) }}</td>
                                <td class="num">{{ fmtNum(r.expense_aed) }}</td>
                            </tr>
                            <tr class="mis-total">
                                <td ng-attr-colspan="{{ multiVoyage() ? 8 : 7 }}">TOTAL</td>
                                <td class="num">{{ fmtNum(voyProf.totals.income_usd) }}</td>
                                <td class="num">{{ fmtNum(voyProf.totals.income_aed) }}</td>
                                <td class="num">{{ fmtNum(voyProf.totals.expense_usd) }}</td>
                                <td class="num">{{ fmtNum(voyProf.totals.expense_aed) }}</td>
                            </tr>
                            <tr class="mis-total">
                                <td ng-attr-colspan="{{ multiVoyage() ? 8 : 7 }}">NET PROFIT/LOSS</td>
                                <td class="num" ng-class="{neg: voyProf.totals.net_usd < 0}">
                                    {{ fmtNum(voyProf.totals.net_usd) }}</td>
                                <td class="num" ng-class="{neg: voyProf.totals.net_aed < 0}">
                                    {{ fmtNum(voyProf.totals.net_aed) }}</td>
                                <td class="num">-</td>
                                <td class="num">-</td>
                            </tr>
                        </tbody>
                    </table>

                    <div ng-if="voyProf.voyageInfo">
                        <div class="mis-sheet-head" style="margin-top:18px">Voyage Details</div>
                        <table class="mis-grid">
                            <tbody>
                                <tr class="mis-section"><td>Voyage Route</td>
                                    <td>{{ voyProf.voyageInfo.voyage_route }}</td></tr>
                                <tr><td>Sailing Date</td>
                                    <td>{{ voyProf.voyageInfo.sailing_date }}</td></tr>
                                <tr><td>Voyage Total Days</td>
                                    <td>{{ voyProf.voyageInfo.voyage_total_days }}</td></tr>
                                <tr><td>Total TEUs Loaded</td>
                                    <td>{{ voyProf.voyageInfo.total_teus_loaded }}
                                        (FULL: {{ voyProf.voyageInfo.full }},
                                         EMPTY: {{ voyProf.voyageInfo.empty }})</td></tr>
                                <tr><td>Bunker Consumption</td>
                                    <td>FO - {{ voyProf.voyageInfo.bunker_fo }}
                                        &nbsp; DO - {{ voyProf.voyageInfo.bunker_do }}</td></tr>
                            </tbody>
                        </table>
                    </div>
                </div>

                <div class="mis-empty" ng-if="!sel.voyage">
                    Select a Vessel/Voyage above, or click a row in the Vessel/Voyage list.
                </div>
            </div>

        </div><%-- /.mis-tab-body --%>

        <%-- =================================================================
             Invoice Status drill-down: the BLs behind one row's count.

             Pending first within each voyage, so what is outstanding is at the
             top of the list rather than hidden among the settled ones.
             ================================================================= --%>
        <div class="mis-modal-overlay" ng-if="blPopup" ng-click="closeBlPopup()">
            <div class="mis-modal mis-modal-wide" ng-click="$event.stopPropagation()">

                <div class="mis-modal-head">
                    <span class="mis-modal-title">{{ blPopup.vessel }}
                        <span class="mis-cycle" ng-if="blPopup.cycle">{{ blPopup.cycle }}</span>
                    </span>
                    <span class="mis-modal-sub">{{ blPopup.voyage }}
                        <span ng-if="!blPopup.loading">&middot;
                            {{ blPopup.invoiced }} of {{ blPopup.total }} BLs invoiced,
                            {{ blPopup.pending }} pending</span>
                    </span>
                    <a href class="mis-modal-x" ng-click="closeBlPopup()"
                       title="Close">&times;</a>
                </div>

                <div class="mis-modal-body">
                    <label class="mis-only-pending" ng-if="!blPopup.loading && blPopup.pending">
                        <input type="checkbox" ng-model="blPopup.onlyPending" />
                        Show pending only
                    </label>

                    <table class="mis-grid" ng-if="!blPopup.loading">
                        <thead>
                            <tr>
                                <th>#</th>
                                <th>BL No</th>
                                <th>BL Date</th>
                                <th>POL</th>
                                <th>POD</th>
                                <th>Voyage</th>
                                <th>Invoice No</th>
                                <th>Status</th>
                            </tr>
                        </thead>
                        <tbody>
                            <tr ng-repeat="b in blPopup.rows
                                           | filter:(blPopup.onlyPending ? {is_pending: true} : '')">
                                <td class="ctr">{{ $index + 1 }}</td>
                                <td>{{ b.bl_no }}</td>
                                <td>{{ b.bl_date }}</td>
                                <td>{{ b.pol }}</td>
                                <td>{{ b.pod }}</td>
                                <td>{{ b.voyage_id }}</td>
                                <td>{{ b.invoice_no || '-' }}</td>
                                <td><span class="mis-status"
                                          ng-class="blClass(b.status)">{{ b.status }}</span></td>
                            </tr>
                        </tbody>
                    </table>

                    <div class="mis-empty" ng-if="blPopup.loading">Loading BLs&hellip;</div>
                    <div class="mis-empty" ng-if="!blPopup.loading && !blPopup.rows.length">
                        No approved loading has raised a BL on this voyage yet.
                    </div>
                </div>
            </div>
        </div>

        <%-- =================================================================
             Sheet 1 drill-down: the voyages behind one vessel line.

             A plain overlay rather than a Bootstrap modal, so it needs no
             extra JS dependency and behaves the same as the loading overlay
             already on this screen. The footer repeats the vessel line's own
             AED / US $ so the figures can be seen to add up.
             ================================================================= --%>
        <div class="mis-modal-overlay" ng-if="voyPopup" ng-click="closeVoyPopup()">
            <div class="mis-modal" ng-click="$event.stopPropagation()">

                <div class="mis-modal-head">
                    <span class="mis-modal-title">{{ voyPopup.vessel }}</span>
                    <span class="mis-modal-sub">{{ voyPopup.heading }}
                        &middot; for the period ended {{ sheet.toDate }}</span>
                    <a href class="mis-modal-x" ng-click="closeVoyPopup()"
                       title="Close">&times;</a>
                </div>

                <div class="mis-modal-body">
                    <table class="mis-grid">
                        <thead>
                            <tr>
                                <th>#</th>
                                <th>Voyage</th>
                                <th class="num">AED</th>
                                <th class="num">US $</th>
                            </tr>
                        </thead>
                        <tbody>
                            <tr ng-repeat="v in voyPopup.rows">
                                <td class="ctr">{{ $index + 1 }}</td>
                                <td>{{ v.voyage_code }}</td>
                                <td class="num" ng-class="{neg: v.aed < 0}">{{ fmtNum(v.aed) }}</td>
                                <td class="num" ng-class="{neg: v.usd < 0}">{{ fmtNum(v.usd) }}</td>
                            </tr>
                            <tr class="mis-total" ng-if="voyPopup.rows.length">
                                <td></td>
                                <td>Total &mdash; {{ voyPopup.vessel }}</td>
                                <td class="num">{{ fmtNum(voyPopup.aed) }}</td>
                                <td class="num">{{ fmtNum(voyPopup.usd) }}</td>
                            </tr>
                        </tbody>
                    </table>

                    <div class="mis-empty" ng-if="!voyPopup.rows.length">
                        {{ voyPopup.empty }}
                    </div>
                </div>
            </div>
        </div>
    </div><%-- /.mis-tabs --%>

</div><%-- /.container-fluid --%>
