'use strict';

/**
 * Bunker Consumption Report
 *
 * Screen filter -> POST app/bunkerConsumption/list -> backend calls the
 * new bunker_consumption_calc_range() SQL function and returns rows
 * already shaped for the JSP bindings.
 *
 * Balance is computed in SQL (per-voyage running balance via LAG); the
 * controller no longer recalculates it client-side. Totals are still
 * summed in JS so they update with whatever filter the user picks.
 */
app.controller('BunkerconsumptionCtrl', function ($scope, $http, logger, $state, $timeout, utilsService, ngDialog) {

    // dd/mm/yyyy of today - used as the default for the "To" date so the
    // user only has to pick the From date in the common "up to today"
    // case. zero-pads day/month to match the datepicker's DD/MM/YYYY
    // format (set up in the $timeout below).
    function todayDdMmYyyy() {
        var d  = new Date();
        var dd = ('0' + d.getDate()).slice(-2);
        var mm = ('0' + (d.getMonth() + 1)).slice(-2);
        return dd + '/' + mm + '/' + d.getFullYear();
    }

    // Filter model (all four fields are mandatory).
    $scope.bunker = {
        company  : '',
        vessel   : '',
        fromDate : '',
        toDate   : todayDdMmYyyy()
    };

    $scope.rowCollection       = [];
    $scope.displayedCollection = [];
    $scope.companyList         = [];
    $scope.vesselList          = [];

    // Opening balance row (left blank by the server for now; can be
    // populated as a follow-up enhancement).
    $scope.openingDateValue = '';
    $scope.openingFoValue   = 0;
    $scope.openingDoValue   = 0;

    // Totals over the currently rendered rows.
    $scope.totalSupplyFo = 0;
    $scope.totalSupplyDo = 0;
    $scope.totalConsFo   = 0;
    $scope.totalConsDo   = 0;

    // Wire jQuery datepickers to the markup (the inputs use the same
    // ids/format the rest of the app uses).
    //
    // After init, explicitly seed the To-date picker with today's date so
    // both the visible input AND the picker's internal state are in sync
    // (relying on the picker to read .val() at init time is plugin-version
    // sensitive - some builds ignore the existing value).
    $timeout(function () {
        $('#fromDate').datetimepicker({ format : 'DD/MM/YYYY', pickTime : false });
        $('#toDate'  ).datetimepicker({ format : 'DD/MM/YYYY', pickTime : false });

        var toPicker = $('#toDate').data('DateTimePicker');
        if (toPicker && typeof toPicker.date === 'function') {
            toPicker.date(new Date());
        }
    }, 500);

    // Dropdown loaders
    $scope.loadCompanyList = function () {
        $http.get('app/bunkerConsumption/getCompanyList').success(function (response) {
            if (response && response.success) {
                $scope.companyList = response.companyList;
            } else {
                logger.logError('Failed to fetch Company List');
            }
        }).error(function () {
            logger.logError('Error in Network: Company List API');
        });
    };

    $scope.loadVesselList = function () {
        $http.get('app/bunkerConsumption/getVesselList').success(function (response) {
            if (response && response.success) {
                $scope.vesselList = response.vesselList;
            } else {
                logger.logError('Failed to fetch Vessel List');
            }
        }).error(function () {
            logger.logError('Error in Network: Vessel List API');
        });
    };

    $scope.loadCompanyList();
    $scope.loadVesselList();

    /**
     * Search button handler. Validates all four filters (mandatory),
     * pushes the filter to the backend, then surfaces the response on
     * the scope.
     */
    $scope.getList = function () {

        // Pull the current datepicker values (they're typed inputs;
        // ng-model picks up the change on blur but the user might
        // click Search while focus is still inside the field).
        $scope.bunker.fromDate = $('#txtFromDate').val();
        $scope.bunker.toDate   = $('#txtToDate').val();

        if (!$scope.bunker.company)  { logger.logError('Please select Company');   return; }
        if (!$scope.bunker.vessel)   { logger.logError('Please select Vessel');    return; }
        if (!$scope.bunker.fromDate) { logger.logError('Please select From Date'); return; }
        if (!$scope.bunker.toDate)   { logger.logError('Please select To Date');   return; }

        $http.post('app/bunkerConsumption/list', $scope.bunker).success(function (response) {

            if (!response || !response.success) {
                logger.logError(response && response.message ? response.message : 'Error fetching report');
                $scope.rowCollection = [];
                resetTotals();
                return;
            }

            $scope.rowCollection       = response.reportList || [];
            $scope.openingDateValue    = response.openingBalanceDate || '';
            $scope.openingFoValue      = response.openingFo || 0;
            $scope.openingDoValue      = response.openingDo || 0;

            // Aggregate totals across the returned rows. Balance is NOT
            // recomputed - the SQL function already returns a per-row
            // running balance (LAG-based) which is the source of truth.
            resetTotals();
            angular.forEach($scope.rowCollection, function (item) {
                $scope.totalSupplyFo += parseFloat(item.supplyFo || 0);
                $scope.totalSupplyDo += parseFloat(item.supplyDo || 0);
                $scope.totalConsFo   += parseFloat(item.consFo   || 0);
                $scope.totalConsDo   += parseFloat(item.consDo   || 0);
            });

            if ($scope.rowCollection.length === 0) {
                logger.logError('No records found');
                $scope.openingDateValue = '';
                $scope.openingFoValue   = 0;
                $scope.openingDoValue   = 0;
            }
        }).error(function () {
            logger.logError('Error in Network: Report API');
        });
    };

    function resetTotals() {
        $scope.totalSupplyFo = 0;
        $scope.totalSupplyDo = 0;
        $scope.totalConsFo   = 0;
        $scope.totalConsDo   = 0;
    }

    // =====================================================================
    // JV print drill-down
    //
    // Standard pattern across the codebase (otherCostEstimatesListCtrl,
    // assetSaleListCtrl, journalVoucherCtrlAdd, ~18 other screens):
    //   GET app/journalVoucher/print?journalNo=<JV> -> opens print dialog
    // window.open(...).print() pops the browser print preview directly.
    //
    // expense_voucher in the consolidated list can be:
    //   - a single JV ("MJVPR2600028")
    //   - two JVs separated by " / " (when bunker FO and GO posted to
    //     different JVs - see bunker_jv CTE in the SQL function)
    // jvList() splits on " / " so the JSP can render one anchor per JV.
    // =====================================================================
    $scope.jvList = function (expenseVoucher) {
        if (!expenseVoucher) { return []; }
        // Split on slash with or without surrounding spaces, drop blanks.
        return String(expenseVoucher).split(/\s*\/\s*/).filter(function (v) {
            return v && v.length;
        });
    };

    $scope.printJournalVoucher = function (journalNo) {
        if (!journalNo) { return; }
        var url = 'app/journalVoucher/print?journalNo=' + encodeURIComponent(journalNo);
        var wnd = window.open(url, 'Simatech',
            'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,'
          + 'status=yes,menubar=no,location=no,directories=no,resizable=yes');
        if (wnd) {
            // Match the otherCostEstimatesListCtrl pattern - call print()
            // on the popup so the browser print dialog opens directly.
            try { wnd.print(); } catch (e) { /* popup may not be ready yet */ }
        } else {
            logger.logError('Popup blocked - allow popups to print the JV');
        }
    };

    /**
     * Purchase Invoice print drill-down.
     *
     * Same pattern as the JV print above, hitting the standard
     * /app/purchaseinvoice/print endpoint used by utilsService and
     * ~10 other screens (mdaaccounting, disbursementInvoiceCtrl,
     * paymentInformationCtrl, etc.). Window dimensions and popup
     * name "Simatech" match the project convention.
     */
    $scope.printPurchaseInvoice = function (purInvNo) {
        if (!purInvNo) { return; }
        var url = 'app/purchaseinvoice/print?purInvNo=' + encodeURIComponent(purInvNo);
        var wnd = window.open(url, 'Simatech',
            'height=700,width=800,top=100,left=100,toolbar=no,scrollbars=yes,'
          + 'fullscreen=no,status=yes,menubar=no,location=no,directories=no,'
          + 'resizable=yes');
        if (wnd) {
            try { wnd.print(); } catch (e) { /* popup may not be ready yet */ }
        } else {
            logger.logError('Popup blocked - allow popups to print the PINV');
        }
    };

    // =====================================================================
    // Voyage drill-down (per second screenshot)
    //
    // Voyage column in the consolidated list is now a hyperlink. Clicking
    // it pulls the per-leg arrival/departure events from the new
    // /app/bunkerConsumption/voyageDetail endpoint and opens a read-only
    // dialog modelled on the existing port-wise screen.
    //
    // The dialog is bound to detailHeader / detailLegs on this scope - we
    // also derive the closing-ROB and total-consumption footer values
    // here so the JSP stays template-only (no expressions doing math).
    // =====================================================================
    $scope.detailHeader        = null;
    $scope.detailLegs          = [];
    $scope.detailClosingRobFo  = 0;
    $scope.detailClosingRobDo  = 0;
    $scope.detailTotalConsFo   = 0;
    $scope.detailTotalConsDo   = 0;

    $scope.openVoyageDetail = function (voyageId) {
        if (!voyageId) { return; }

        $http.get('app/bunkerConsumption/voyageDetail',
                  { params: { voyageId: voyageId } })
             .success(function (resp) {
                 if (!resp || !resp.success) {
                     logger.logError((resp && resp.message)
                         ? resp.message
                         : 'Failed to load voyage detail');
                     return;
                 }
                 $scope.detailHeader = resp.detailHeader || {};
                 $scope.detailLegs   = resp.detailLegs   || [];

                 // Closing ROB = last leg's ROB; total consumption = sum.
                 var closingFo = 0, closingDo = 0, totFo = 0, totDo = 0;
                 angular.forEach($scope.detailLegs, function (leg) {
                     if (leg.robFo !== null && leg.robFo !== undefined) {
                         closingFo = parseFloat(leg.robFo) || 0;
                     }
                     if (leg.robDo !== null && leg.robDo !== undefined) {
                         closingDo = parseFloat(leg.robDo) || 0;
                     }
                     totFo += parseFloat(leg.consumptionFo || 0);
                     totDo += parseFloat(leg.consumptionDo || 0);
                 });
                 $scope.detailClosingRobFo = closingFo;
                 $scope.detailClosingRobDo = closingDo;
                 $scope.detailTotalConsFo  = totFo;
                 $scope.detailTotalConsDo  = totDo;

                 // Dialog width / max-height are scoped inside the popup
                 // JSP's own <style> block (same pattern as
                 // views/master/service/servicePortWindowPop.jsp) so it
                 // CANNOT bleed into other ngDialog popups - the styles
                 // only apply while this template is mounted.
                 // showClose:false removes the floating "x"; the JSP has
                 // an explicit Close button in its footer.
                 ngDialog.open({
                     template  : 'views/commercial/BunkerConsumption/bunkerConsumptionVoyageDetail',
                     scope     : $scope,
                     showClose : false
                 });
             })
             .error(function () {
                 logger.logError('Error in Network: Voyage Detail API');
             });
    };

    // =====================================================================
    // Excel / Print / PDF buttons
    //
    // All three operate on the data already in $scope.rowCollection so we
    // don't need a backend export endpoint. Excel uses the well-known
    // "save HTML table as .xls" trick (Excel opens HTML tables natively).
    // Print and PDF both open a styled popup and call window.print(); the
    // user picks "Save as PDF" in their print dialog for the PDF case.
    // Same pattern used by bunkerRate / agencyTariff / charterHireStatement.
    // =====================================================================

    function fmtNum(n) {
        if (n === null || n === undefined || n === '') { return ''; }
        var num = parseFloat(n);
        if (isNaN(num)) { return ''; }
        return num.toFixed(2);
    }

    /**
     * Resolve a {id, text} list entry by id and return its display text.
     * Falls back to the raw id (or '-' if blank) so the meta header always
     * has something printable, even if the lookup list isn't loaded.
     */
    function lookupText(list, id) {
        if (!id) { return '-'; }
        if (list && list.length) {
            for (var i = 0; i < list.length; i++) {
                if (list[i].id === id) { return list[i].text || id; }
            }
        }
        return id;
    }

    /** Build a self-contained HTML document of the report for export/print. */
    function buildPrintableHtml() {
        var rows = '';
        angular.forEach($scope.rowCollection, function (item, idx) {
            // Mirror the on-screen conditional rendering: SUPPLY rows blank
            // their consumption cells, CONSUMPTION rows blank their supply
            // cells. Keeps Excel / Print output identical to the JSP.
            var isSupply = item.type === 'BUNKER SUPPLY';
            var isCons   = item.type === 'BUNKER CONSUMPTION';
            rows += '<tr>'
                  + '<td style="text-align:center;">' + (idx + 1) + '</td>'
                  + '<td>' + (item.vesselName || '') + '</td>'
                  + '<td>' + (item.voyage     || '') + '</td>'
                  + '<td>' + (item.date       || '') + '</td>'
                  + '<td>' + (item.time       || '') + '</td>'
                  + '<td>' + (item.type       || '') + '</td>'
                  + '<td style="text-align:right;">' + (isSupply ? fmtNum(item.supplyFo)     : '') + '</td>'
                  + '<td style="text-align:right;">' + (isSupply ? fmtNum(item.supplyRateFo) : '') + '</td>'
                  + '<td style="text-align:right;">' + (isSupply ? fmtNum(item.supplyDo)     : '') + '</td>'
                  + '<td style="text-align:right;">' + (isSupply ? fmtNum(item.supplyRateDo) : '') + '</td>'
                  + '<td style="text-align:right;">' + (isCons   ? fmtNum(item.consFo)       : '') + '</td>'
                  + '<td style="text-align:right;">' + (isCons   ? fmtNum(item.consDo)       : '') + '</td>'
                  + '<td style="text-align:right;">' + fmtNum(item.balanceFo)    + '</td>'
                  + '<td style="text-align:right;">' + fmtNum(item.balanceDo)    + '</td>'
                  + '<td>' + (item.expenseVoucher || '') + '</td>'
                  + '<td>' + (item.pinv           || '') + '</td>'
                  + '</tr>';
        });

        // Totals row mirroring the on-screen <tfoot>.
        var totalsRow =
              '<tr style="font-weight:bold;background:#f5f5f5;">'
            + '<td colspan="6" style="text-align:right;">TOTAL</td>'
            + '<td style="text-align:right;">' + fmtNum($scope.totalSupplyFo) + '</td>'
            + '<td></td>'
            + '<td style="text-align:right;">' + fmtNum($scope.totalSupplyDo) + '</td>'
            + '<td></td>'
            + '<td style="text-align:right;">' + fmtNum($scope.totalConsFo) + '</td>'
            + '<td style="text-align:right;">' + fmtNum($scope.totalConsDo) + '</td>'
            + '<td></td><td></td><td></td><td></td>'
            + '</tr>';

        return ''
            + '<html><head><meta charset="utf-8"><title>Bunker Consumption Report</title>'
            + '<style>'
            + ' body { font-family: Arial, sans-serif; font-size: 11px; margin: 16px; }'
            + ' h2   { margin: 0 0 6px 0; }'
            + ' .meta{ color:#555; margin-bottom: 12px; }'
            + ' table{ border-collapse: collapse; width: 100%; }'
            + ' th, td { border: 1px solid #999; padding: 3px 5px; }'
            + ' thead th { background: #2c3e50; color: #fff; font-weight: bold; }'
            + ' @media print { @page { size: landscape; margin: 8mm; } }'
            + '</style></head><body>'
            + '<h2>Bunker Consumption Report</h2>'
            + '<div class="meta">'
            +   ' <b>Vessel:</b> '  + lookupText($scope.vesselList,  $scope.bunker.vessel)
            + ' &nbsp; | &nbsp; <b>Company:</b> ' + lookupText($scope.companyList, $scope.bunker.company)
            + ' &nbsp; | &nbsp; <b>From:</b> '    + ($scope.bunker.fromDate || '-')
            + ' &nbsp; | &nbsp; <b>To:</b> '      + ($scope.bunker.toDate   || '-')
            + '</div>'
            + '<table>'
            + ' <thead>'
            + '  <tr>'
            + '   <th rowspan="2">Sl.No</th>'
            + '   <th rowspan="2">VESSEL</th>'
            + '   <th rowspan="2">VOYAGE</th>'
            + '   <th rowspan="2">DATE</th>'
            + '   <th rowspan="2">Time</th>'
            + '   <th rowspan="2">TYPE</th>'
            + '   <th colspan="4">SUPPLY</th>'
            + '   <th colspan="2">CONSUMPTION</th>'
            + '   <th colspan="2">BALANCE</th>'
            + '   <th rowspan="2">Expense Voucher</th>'
            + '   <th rowspan="2">PINV</th>'
            + '  </tr>'
            + '  <tr>'
            + '   <th>FO</th><th>RATE</th><th>GO</th><th>RATE</th>'
            + '   <th>FO</th><th>GO</th>'
            + '   <th>FO</th><th>GO</th>'
            + '  </tr>'
            + ' </thead>'
            + ' <tbody>' + rows + '</tbody>'
            + ' <tfoot>' + totalsRow + '</tfoot>'
            + '</table>'
            + '</body></html>';
    }

    /** Excel: HTML-table-as-XLS trick. */
    $scope.exportExcel = function () {
        if (!$scope.rowCollection || $scope.rowCollection.length === 0) {
            logger.logError('No data to export. Run a search first.');
            return;
        }
        try {
            // ﻿ (BOM) makes Excel render UTF-8 text correctly.
            var blob = new Blob(['﻿', buildPrintableHtml()],
                                { type: 'application/vnd.ms-excel' });
            var url  = window.URL.createObjectURL(blob);
            var a    = document.createElement('a');
            a.href = url;
            a.download = 'BunkerConsumptionReport.xls';
            document.body.appendChild(a);
            a.click();
            document.body.removeChild(a);
            // Release the blob a tick later so the download has time to start.
            setTimeout(function () { window.URL.revokeObjectURL(url); }, 1000);
            logger.logSuccess('Excel Exported');
        } catch (e) {
            logger.logError('Export failed');
        }
    };

    /** Print: open popup with the same HTML and trigger the print dialog. */
    $scope.printReport = function () {
        if (!$scope.rowCollection || $scope.rowCollection.length === 0) {
            logger.logError('No data to print. Run a search first.');
            return;
        }
        var w = window.open('', 'BunkerConsumptionReport',
            'height=700,width=1100,toolbar=no,scrollbars=yes,resizable=yes');
        if (!w) {
            logger.logError('Popup blocked - allow popups for this site to print');
            return;
        }
        w.document.write(buildPrintableHtml());
        w.document.close();
        w.focus();
        // Tiny delay lets the popup render fully before the print dialog opens.
        setTimeout(function () { w.print(); }, 250);
    };

    /**
     * PDF: same popup flow as Print. Modern browsers (Chrome, Edge,
     * Firefox, Safari) all expose "Save as PDF" in the print dialog,
     * so we don't need to ship a separate PDF library for this 15-column
     * table. Saves a meaningful filename and avoids the headaches of
     * raw jsPDF column-fitting on landscape.
     */
    $scope.exportPdf = function () {
        $scope.printReport();
    };

});
