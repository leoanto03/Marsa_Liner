'use strict';
/**
 * misReportCtrl.js — MIS Report
 * Module path : Finance > Reports > MIS Report   (form F3855)
 * State       : app.reports.finance.misReport    (webapp/js/app/reports/reports.js)
 * Backend     : com.feedertech.reports.finance.MisReport.MisReportController
 * Styling     : webapp/css/mis-report.css
 *
 * 2026-10-09 — rewritten as a real Angular controller.
 *   Previously this file only held global functions and the `app.controller(...)`
 *   wrapper was commented out, while the state still declared
 *   controller: 'MisReportController'. The screen is now a proper controller so
 *   the tabbed View can bind to scope.
 *
 *   Added: the View option, with every MIS sheet as a tab (requirement 1); the
 *   Month filter (10); the Vessel/Voyage list with Port Calls TDR / Invoice /
 *   Cost status (11, 12, 14, 15, 16); and a Voyage Profitability tab carrying
 *   its own voyage selector instead of the workbook's FS PG-7..n sheets.
 *
 *   Tabs load lazily — a full MIS export already issues dozens of queries, so
 *   fetching all seven tabs up front would make View needlessly slow.
 *
 * Dates: the native date inputs give YYYY-MM-DD; the backend wants DD/MM/YYYY.
 */
app.controller('MisReportController', function ($scope, $http, $log, $timeout, utilsService) {

    /* ── context path, as the export has always derived it ─────────────── */
    function baseUrl() {
        if (typeof window._appCtx === 'string') { return window._appCtx; }
        if (typeof window.contextPath === 'string') { return window.contextPath; }
        var p = window.location.pathname;
        var i = p.indexOf('/', 1);
        return i > 0 ? p.substring(0, i) : '';
    }

    var API = baseUrl() + '/reports/finance/misReport';

    /* ── scope state ──────────────────────────────────────────────────── */
    // fromDate / toDate hold plain DD/MM/YYYY strings, same as the General
    // Ledger screen. Empty is '' — there is no Date object involved any more.
    $scope.filter      = { companyCode: '', fromDate: '', toDate: '', month: '' };
    $scope.err         = {};
    $scope.companyList = [];
    $scope.monthList   = [];
    $scope.vesselVoyage = [];
    /*
     * The selected voyage lives on an OBJECT, not straight on the scope, and
     * the template binds sel.voyage rather than selectedVoyage.
     *
     * Tab 7 is wrapped in ng-if, which creates a child scope. ng-model on a
     * bare scope property writes to THAT child scope, shadowing the
     * controller's own property from then on: the dropdown would set the
     * child's copy while loadVoyageProfitability() read the controller's
     * (still null) and returned early, and clicking a row in the Vessel/Voyage
     * list set the controller's copy while the tab kept rendering the child's.
     * Either way the details never appeared. Writing through sel.* resolves the
     * object by prototype lookup and mutates the one object both scopes share.
     */
    $scope.sel = { voyage: null };
    $scope.sheet       = null;
    // sheet 1 drill-down: every voyage behind every vessel line, fetched once
    // with the sheet; and the popup currently open over it, if any
    $scope.plVoyages   = [];
    $scope.voyPopup    = null;
    // the BLs behind one row's Invoice Status count, when that link is open
    $scope.blPopup     = null;
    $scope.voyProf     = null;
    $scope.viewed      = false;
    $scope.loading     = false;
    $scope.loadingText = 'Please wait…';
    $scope.activeTab   = 1;

    $scope.tabs = [
        { id: 1, label: '1. Monthly P&L' },
        { id: 2, label: '2. Comparative P&L PG-2' },
        { id: 3, label: '3. Comparative P&L PG-3' },
        { id: 4, label: '4. Notes PG-4' },
        { id: 5, label: '5. Notes PG-5' },
        { id: 6, label: '6. Notes PG-6' },
        { id: 7, label: '7. Voyage Profitability' }
    ];

    /* ── helpers ──────────────────────────────────────────────────────── */

    /**
     * -> DD/MM/YYYY, which is what every MIS query expects.
     *
     * Since the 2026-10-13 switch to the General Ledger screen's datetimepicker
     * the model already holds a DD/MM/YYYY string, so this is normally a
     * passthrough. The other two branches are kept deliberately:
     *
     *  - Date      : AngularJS binds <input type="date"> to a Date object, and
     *                that is what broke the screen on first use — the Date was
     *                serialised into the query string as ISO and Postgres
     *                rejected it with `date/time field value out of range:
     *                "2025-12-31T18:30:00.000Z"`. Local date parts on purpose:
     *                the Date is midnight *local*, so in IST toISOString() would
     *                move 01-Jan back to 31-Dec and shift the sailing month.
     *  - YYYY-MM-DD: what a native date input yields, in case one comes back.
     */
    function toDmy(v) {
        if (!v) { return ''; }
        if (v instanceof Date) {
            if (isNaN(v.getTime())) { return ''; }
            return pad(v.getDate()) + '/' + pad(v.getMonth() + 1) + '/' + v.getFullYear();
        }
        var s = String(v).trim();
        if (/^\d{2}\/\d{2}\/\d{4}$/.test(s)) { return s; }               // already DD/MM/YYYY
        var p = s.split('-');
        return p.length === 3 ? p[2] + '/' + p[1] + '/' + p[0] : s;      // YYYY-MM-DD
    }

    function pad(n) { return ('0' + n).slice(-2); }

    /**
     * DD/MM/YYYY -> Date, for the range check. Returns null if unparseable.
     *
     * The field is a text input, so an impossible date can be typed. new Date()
     * would roll 31/02/2026 forward to 03/03/2026 silently (as would Postgres
     * TO_DATE), so the components are round-tripped and a rollover is rejected.
     */
    function parseDmy(v) {
        var s = toDmy(v);
        var m = /^(\d{2})\/(\d{2})\/(\d{4})$/.exec(s);
        if (!m) { return null; }
        var dd = +m[1], mm = +m[2], yy = +m[3];
        var d = new Date(yy, mm - 1, dd);
        if (isNaN(d.getTime())) { return null; }
        if (d.getDate() !== dd || d.getMonth() !== mm - 1 || d.getFullYear() !== yy) {
            return null;   // rolled over, e.g. 31/02
        }
        return d;
    }

    function toast(type, msg) {
        if (typeof toastr !== 'undefined') { toastr[type](msg); }
        else { $log.warn('[' + type + '] ' + msg); }
    }

    function show(msg) { $scope.loadingText = msg || 'Please wait…'; $scope.loading = true; }
    function hide()    { $scope.loading = false; }

    /**
     * The effective date window. A chosen Month wins over From/To, so picking
     * MAY lists exactly the vessels that sailed in May (requirement 10).
     * month_text is MM/YYYY.
     */
    function range() {
        if ($scope.filter.month) {
            var p   = $scope.filter.month.split('/');
            var mm  = parseInt(p[0], 10);
            var yy  = parseInt(p[1], 10);
            var last = new Date(yy, mm, 0).getDate();   // day 0 of next month
            var m2  = (mm < 10 ? '0' : '') + mm;
            return { from: '01/' + m2 + '/' + yy, to: last + '/' + m2 + '/' + yy };
        }
        return { from: toDmy($scope.filter.fromDate), to: toDmy($scope.filter.toDate) };
    }

    /**
     * Caption rows that span the whole grid.
     *
     * 'section' is deliberately NOT one of them. On sheets 1/2/3/6 a section row
     * is a real P&L line carrying amounts - Net Profit/(Loss), Profit before
     * Depreciation, Net Profit before Finance Cost & Depr - all of which have
     * sub_order = 0. Treating them as captions hid their figures, so the screen
     * showed only the "%" row underneath while Excel showed both.
     * The synthesized captions on sheets 4/5 use 'group' instead.
     */
    $scope.isBand = function (row) {
        return row && (row._style === 'month' || row._style === 'group'
                    || row._style === 'vessel' || row._style === 'note');
    };

    /** Port rotation toggle on the Vessel/Voyage list. */
    $scope.toggleRotation = function (v, $event) {
        if ($event) { $event.stopPropagation(); }
        v.showRotation = !v.showRotation;
    };

    /** Mirrors fmtNum in MisReportServiceImpl: blank/zero as "-", negatives in brackets. */
    $scope.fmtNum = function (v) {
        if (v === null || v === undefined || v === '') { return '-'; }
        var d = parseFloat(v);
        if (isNaN(d) || d === 0) { return '-'; }
        var s = Math.abs(d).toFixed(2).replace(/\B(?=(\d{3})+(?!\d))/g, ',');
        return d < 0 ? '(' + s + ')' : s;
    };

    // 'Not Applicable' is the cost status of a third-party voyage: Cost
    // Validation is only ever raised for the company's own vessels, so there is
    // nothing outstanding to chase. It must not read as Pending.
    $scope.statusClass = function (status) {
        if (status === 'Completed')      { return 'mis-status-completed'; }
        if (status === 'Not Applicable') { return 'mis-status-na'; }
        return 'mis-status-pending';
    };

    $scope.monthLabel = function () {
        for (var i = 0; i < $scope.monthList.length; i++) {
            if ($scope.monthList[i].month_text === $scope.filter.month) {
                return $scope.monthList[i].sailing_month_label;
            }
        }
        return '';
    };

    function validate() {
        $scope.err = {};
        var ok = true;
        if (!$scope.filter.companyCode) { $scope.err.company  = true; ok = false; }
        if (!$scope.filter.fromDate)    { $scope.err.fromDate = true; ok = false; }
        if (!$scope.filter.toDate)      { $scope.err.toDate   = true; ok = false; }
        var f = parseDmy($scope.filter.fromDate), t = parseDmy($scope.filter.toDate);
        // DD/MM/YYYY sorts wrong lexically ('01/12/2026' < '02/01/2026'), so the
        // range check has to compare parsed dates.
        if ($scope.filter.fromDate && !f) { $scope.err.fromDate = true; ok = false; }
        if ($scope.filter.toDate   && !t) { $scope.err.toDate   = true; ok = false; }
        if (ok && f && t && f > t) {
            toast('error', 'From Date cannot be greater than To Date.');
            ok = false;
        }
        return ok;
    }

    /* ── load the company dropdown ────────────────────────────────────── */
    function loadCompanies() {
        $http.get(API + '/getCompanyList').success(function (data) {
            $scope.companyList = data || [];
            if (!$scope.companyList.length) {
                $log.warn('misReport: company list is empty');
                return;
            }
            var def = $scope.companyList[0].id;
            for (var i = 0; i < $scope.companyList.length; i++) {
                if ($scope.companyList[i].id === 'C0001') { def = 'C0001'; }
            }
            $scope.filter.companyCode = def;
            loadMonths();
        }).error(function (data, status) {
            $log.error('misReport getCompanyList failed: ' + status);
            toast('error', 'Failed to load company list. HTTP ' + status);
        });
    }

    /** Month filter options — the sailing months that actually have voyages. */
    function loadMonths() {
        if (!$scope.filter.companyCode) { $scope.monthList = []; return; }
        $http.get(API + '/sailingMonths', { params: { companyCode: $scope.filter.companyCode } })
            .success(function (data) { $scope.monthList = data || []; })
            .error(function (data, status) {
                $log.error('misReport sailingMonths failed: ' + status);
                $scope.monthList = [];
            });
    }

    $scope.onCompanyChange = function () {
        $scope.filter.month = '';
        $scope.viewed = false;
        loadMonths();
    };

    $scope.onRangeChange = function () {
        if ($scope.viewed) { $scope.loadVesselVoyage(); }
    };

    /* ── View ─────────────────────────────────────────────────────────── */
    $scope.misView = function () {
        if (!validate()) { return; }
        $scope.viewed = true;
        $scope.loadVesselVoyage();
        loadSheet($scope.activeTab);
    };

    $scope.setTab = function (id) {
        $scope.activeTab = id;
        if (id === 7) {
            if ($scope.sel.voyage) { $scope.loadVoyageProfitability(); }
        } else {
            loadSheet(id);
        }
    };

    /** One of the six fixed sheets. Rows arrive pre-tagged with their _style. */
    function loadSheet(n) {
        if (n < 1 || n > 6 || !$scope.filter.companyCode) { return; }
        var r = range();
        show('Loading sheet ' + n + '…');
        $scope.sheet = null;
        $http.get(API + '/sheetData', {
            params: {
                sheet: n,
                companyCode: $scope.filter.companyCode,
                fromDate: toDmy($scope.filter.fromDate),
                toDate: toDmy($scope.filter.toDate)
            }
        }).success(function (data) {
            $scope.sheet = data;
            hide();
        }).error(function (data, status) {
            hide();
            $log.error('misReport sheetData failed: ' + status);
            toast('error', 'Could not load sheet ' + n + '. HTTP ' + status);
        });
        if (n === 1) { loadPlVoyages(); }
        return r;
    }

    /*
     * Sheet 1 drill-down. One fetch when the tab opens, so clicking a vessel
     * line opens its popup with no round trip and no spinner. A failure here is
     * logged but not toasted: the sheet itself is already on screen and still
     * correct, only the drill-down is unavailable.
     */
    function loadPlVoyages() {
        $scope.plVoyages = [];
        $http.get(API + '/plVoyages', {
            params: {
                companyCode: $scope.filter.companyCode,
                fromDate: toDmy($scope.filter.fromDate),
                toDate: toDmy($scope.filter.toDate)
            }
        }).success(function (data) {
            $scope.plVoyages = data || [];
        }).error(function (data, status) {
            $log.error('misReport plVoyages failed: ' + status);
        });
    }

    /*
     * Which sheet-1 rows drill down: the vessel lines under Revenue - Voyage
     * (main_order 1) and Less :Cost of Revenue (main_order 2). sub_order 0 is
     * the section heading and 98 / 99 / 9999 are the totals, so 1..97 is the
     * vessel band. Every other row on sheet 1 — admin expenses, finance,
     * depreciation — is left alone, as is every other sheet.
     */
    $scope.isVesselLine = function (row) {
        if ($scope.activeTab !== 1 || !row) { return false; }
        var main = parseInt(row.main_order, 10),
            sub  = parseInt(row.sub_order, 10);
        return (main === 1 || main === 2) && sub >= 1 && sub <= 97;
    };

    $scope.openVesselVoyages = function (row) {
        if (!$scope.isVesselLine(row)) { return; }

        var main = parseInt(row.main_order, 10),
            sub  = parseInt(row.sub_order, 10),
            rows = [], i, v;

        for (i = 0; i < $scope.plVoyages.length; i++) {
            v = $scope.plVoyages[i];
            if (parseInt(v.main_order, 10) === main &&
                parseInt(v.vessel_order, 10) === sub) { rows.push(v); }
        }

        $scope.voyPopup = {
            vessel:  row.particulars,
            heading: main === 1 ? 'Revenue - Voyage' : 'Less :Cost of Revenue',
            rows:    rows,
            // the vessel line's own figures, so the popup shows what it must add up to
            aed:     row.aed,
            usd:     row.usd,
            // Name the section when there is nothing to list. A whole section
            // can be legitimately empty for a narrow range - there is no cost
            // in the ledger for January 2026 at all, for instance - and a
            // generic "nothing here" reads like the drill-down is broken.
            empty:   main === 1
                     ? 'No revenue posted against this vessel in the selected period.'
                     : 'No cost of revenue posted against this vessel in the selected period.'
        };
    };

    $scope.closeVoyPopup = function () { $scope.voyPopup = null; };

    /*
     * Invoice Status drill-down. Unlike the sheet 1 popup this fetches on
     * click rather than up front: a cycle row can carry a few hundred BLs and
     * most rows are never opened.
     *
     * $event.stopPropagation() because the link sits inside the row, and the
     * row's own ng-click selects the voyage for tab 7.
     */
    $scope.openBls = function (v, $event) {
        if ($event) { $event.stopPropagation(); $event.preventDefault(); }
        $scope.blPopup = { vessel: v.vessel_name, voyage: v.voyage_code,
                           cycle: v.cycle, rows: [], loading: true,
                           onlyPending: false };
        $http.get(API + '/voyageBls', { params: { voyageCode: v.voyage_code } })
            .success(function (data) {
                if (!$scope.blPopup) { return; }        // closed while loading
                $scope.blPopup.rows     = (data && data.rows) || [];
                $scope.blPopup.total    = data && data.total;
                $scope.blPopup.invoiced = data && data.invoiced;
                $scope.blPopup.pending  = data && data.pending;
                $scope.blPopup.loading  = false;
            })
            .error(function (data, status) {
                $scope.blPopup = null;
                $log.error('misReport voyageBls failed: ' + status);
                toast('error', 'Could not load the BL list. HTTP ' + status);
            });
    };

    $scope.closeBlPopup = function () { $scope.blPopup = null; };

    /*
     * Open the transaction behind a Voyage Profitability line, the same way the
     * main Voyage Profitability Report does it: utilsService.reportVoucherPrint
     * routes on the voucher prefix (MIN/MOS to the invoice print, MPIN to the
     * purchase invoice, MJVPR to the journal voucher, CN/DN, BP/CP/BR/CR and so
     * on) and opens that document in its own window.
     *
     * Reusing the shared service rather than mapping the prefixes here means a
     * document type added there is picked up by this tab for free, and the two
     * screens can never disagree about where a voucher opens.
     *
     * utilsService is in the global bundle (webapp/views/layout/scripts.jsp and
     * the Gruntfile), so the lazy-loaded controller can inject it.
     */
    $scope.openVoucher = function (voucherNo) {
        if (!voucherNo || voucherNo === '-') { return; }
        utilsService.reportVoucherPrint(voucherNo);
    };

    /** Green for a BL that is settled either way, orange while it is not. */
    $scope.blClass = function (status) {
        return status === 'Pending' ? 'mis-status-pending' : 'mis-status-completed';
    };

    /*
     * True when tab 7 is reporting a whole IMR cycle rather than a single
     * voyage. The per-voyage Sl. column, the rule between voyages and the
     * colspan of the total rows all key off it, so it lives in one place.
     */
    $scope.multiVoyage = function () {
        return !!($scope.voyProf && $scope.voyProf.voyagesCovered
                  && $scope.voyProf.voyagesCovered.length > 1);
    };

    /** Vessel/Voyage list with the three statuses, for the selected month. */
    $scope.loadVesselVoyage = function () {
        if (!$scope.filter.companyCode) { return; }
        var r = range();
        if (!r.from || !r.to) { return; }
        $http.get(API + '/vesselVoyageStatus', {
            params: { companyCode: $scope.filter.companyCode, fromDate: r.from, toDate: r.to }
        }).success(function (data) {
            $scope.vesselVoyage = data || [];
            // keep the selection only if it is still in the list
            var keep = null;
            if ($scope.sel.voyage) {
                for (var i = 0; i < $scope.vesselVoyage.length; i++) {
                    if ($scope.vesselVoyage[i].voyage_code === $scope.sel.voyage.voyage_code) {
                        keep = $scope.vesselVoyage[i];
                    }
                }
            }
            $scope.sel.voyage = keep;
            if (!keep) { $scope.voyProf = null; }
        }).error(function (data, status) {
            $log.error('misReport vesselVoyageStatus failed: ' + status);
            $scope.vesselVoyage = [];
            toast('error', 'Could not load the Vessel/Voyage list. HTTP ' + status);
        });
    };

    $scope.selectVoyage = function (v) {
        $scope.sel.voyage = v;
        if ($scope.activeTab === 7) { $scope.loadVoyageProfitability(); }
    };

    /** Tab 7 — credit notes are already netted into their invoice line server-side. */
    $scope.loadVoyageProfitability = function () {
        $scope.voyProf = null;
        if (!$scope.sel.voyage) { return; }
        show('Loading voyage profitability…');
        $http.get(API + '/voyageProfitability', {
            params: {
                companyCode: $scope.filter.companyCode,
                vesselCode: $scope.sel.voyage.vessel_code,
                voyageCode: $scope.sel.voyage.voyage_code,
                fromDate: toDmy($scope.filter.fromDate),
                toDate: toDmy($scope.filter.toDate)
            }
        }).success(function (data) {
            $scope.voyProf = data;
            hide();
        }).error(function (data, status) {
            hide();
            $log.error('misReport voyageProfitability failed: ' + status);
            toast('error', 'Could not load voyage profitability. HTTP ' + status);
        });
    };

    /* ── Export (unchanged behaviour: hidden iframe download) ─────────── */
    $scope.misExport = function (type) {
        if (!validate()) { return; }
        var endpoint = type === 'excel' ? 'exportExcel' : 'exportPdf';
        show(type === 'excel' ? 'Generating Excel Report…' : 'Generating PDF Report…');

        var url = API + '/' + endpoint
                + '?companyCode=' + encodeURIComponent($scope.filter.companyCode)
                + '&fromDate='    + encodeURIComponent(toDmy($scope.filter.fromDate))
                + '&toDate='      + encodeURIComponent(toDmy($scope.filter.toDate));

        var ifr = document.getElementById('misDownloadFrame');
        if (!ifr) {
            ifr = document.createElement('iframe');
            ifr.id = 'misDownloadFrame';
            ifr.style.display = 'none';
            document.body.appendChild(ifr);
        }
        ifr.src = url;

        // The download arrives outside Angular, so there is nothing to hook;
        // the overlay is released on a timer as it always has been.
        setTimeout(function () { $scope.$apply(hide); }, 5000);
    };

    /* ── Reset ────────────────────────────────────────────────────────── */
    $scope.misReset = function () {
        $scope.filter.fromDate = '';
        $scope.filter.toDate   = '';
        $scope.filter.month    = '';
        setPicker('#mis_fromDate', null);
        setPicker('#mis_toDate',   null);
        $scope.err             = {};
        $scope.viewed          = false;
        $scope.sheet           = null;
        $scope.plVoyages       = [];
        $scope.voyPopup        = null;
        $scope.blPopup         = null;
        $scope.voyProf         = null;
        $scope.vesselVoyage    = [];
        $scope.sel.voyage      = null;
        $scope.activeTab       = 1;
    };

    /* ── date pickers ─────────────────────────────────────────────────── */
    /*
     * Same setup as the General Ledger screen (generalLedgerCtrl.js): the
     * picker is bound to the wrapping div and writes DD/MM/YYYY into the input.
     *
     * $timeout(0) so the template is in the DOM before we bind — ui-router
     * instantiates the controller during view linking and GL gets away with
     * binding immediately, but deferring one tick is free and removes the
     * ordering assumption.
     *
     * The dp.change handler keeps the scope in step explicitly. The picker sets
     * the value through jQuery, and relying on that change event reaching
     * ng-model is the usual source of "the date looks right but the report used
     * the old one" bugs.
     */
    function initPickers() {
        angular.forEach([['#mis_fromDate', '#misFromDate', 'fromDate'],
                         ['#mis_toDate',   '#misToDate',   'toDate']],
            function (d) {
                var $wrap = $(d[0]);
                if (!$wrap.length || !$wrap.datetimepicker) { return; }
                // bootstrap-datetimepicker (Eonasdan) 4.14.30 — the copy
                // scripts.jsp loads. A date-only `format` is all that is needed;
                // generalLedgerCtrl.js also passes `pickTime: false`, which was
                // a v2 option and is silently ignored by v4, so it is left out.
                $wrap.datetimepicker({ format: 'DD/MM/YYYY' });
                $wrap.on('dp.change', function () {
                    var val = $(d[1]).val();
                    $scope.$applyAsync(function () {
                        $scope.filter[d[2]] = val;
                        $scope.onRangeChange();
                    });
                });
            });
    }

    /** Clear or set the widget itself; blanking ng-model alone leaves it showing. */
    function setPicker(sel, val) {
        var $wrap = $(sel);
        if (!$wrap.length || !$wrap.data) { return; }
        var dp = $wrap.data('DateTimePicker');
        if (!dp) { return; }
        // v4 API is date(); setDate() was v2 and is absent from 4.14.30.
        try {
            if (typeof dp.date === 'function')          { dp.date(val); }
            else if (typeof dp.setDate === 'function')  { dp.setDate(val); }
        } catch (e) { $log.warn('misReport: could not reset ' + sel, e); }
    }

    /* ── init ─────────────────────────────────────────────────────────── */
    $timeout(initPickers, 0);
    loadCompanies();
});
