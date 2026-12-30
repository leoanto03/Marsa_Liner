'use strict';
/**
 * Agent SOA.
 *
 * Read-only report. For the selected agent it lists every mapped payer and
 * supplier in ONE consolidated table, colour coded by type. Each row expands
 * to its own type specific transaction breakup, and the party code opens a
 * Statement Of Account popup carrying the allocation breakup and the ageing
 * buckets - the same layout the SOA Customer and Payable AgeWise popups use.
 *
 * Nothing on this screen writes.
 */
app.controller('agentSoaCtrl', function($scope, $rootScope, $http, logger, $log, $filter, $timeout, $modal) {

    $scope.agentSoa = {
        companyCode     : '',
        objCompanyCodes : [],
        agentCode       : '',
        fromDate        : '',
        toDate          : '',
        currency        : 'USD'
    };

    $scope.companyList       = [];
    $scope.agentList         = [];
    $scope.agentRows         = [];
    $scope.summary           = {};
    $scope.showReportSection = false;
    $scope.isLoading         = false;
    $scope.isExporting       = false;
    $scope.isAed             = false;

    $('#agentSoa_fromDate').datetimepicker({
        format   : 'DD/MM/YYYY',
        pickTime : false
    });

    $('#agentSoa_toDate').datetimepicker({
        format   : 'DD/MM/YYYY',
        pickTime : false
    });

    // ── Drop-downs ──────────────────────────────────────────────────────────
    $scope.getDropDownList = function() {

        // Rights aware company list - the same source SOA Customer and
        // Payable AgeWise both use.
        $http.get('app/usermaster/getCompanyList?formCode=' + $('#form_code_id').val()).success(function(data) {
            $scope.companyList = data;

            var defaultCompany = $filter('filter')(data, { baseCompany : 1 })[0];
            var defaultId = defaultCompany ? defaultCompany.id : (data.length ? data[0].id : null);
            if (defaultId) {
                $scope.agentSoa.objCompanyCodes = [ defaultId ];
                $scope.agentSoa.companyCode     = defaultId;
            }

            $timeout(function() { // after ng-options has rendered the <option>s
                $('#txtCompanyCode option').each(function() {
                    $(this).prop('selected',
                        $scope.agentSoa.objCompanyCodes.indexOf($(this).val().replace('string:', '')) !== -1);
                });
                $('#txtCompanyCode').multiselect({
                    maxHeight                     : 400,
                    includeSelectAllOption        : true,
                    selectAllText                 : 'Select All',
                    enableFiltering               : true,
                    enableCaseInsensitiveFiltering: true,
                    filterPlaceholder             : 'Search',
                    onChange                      : function() {
                        $timeout(function() {
                            var selected = $('#txtCompanyCode').val() || [];
                            var clean    = selected.map(function(v) { return v.replace('string:', ''); });
                            $scope.agentSoa.companyCode     = clean.join(',');
                            $scope.agentSoa.objCompanyCodes = clean;
                        });
                    }
                });
                $('#multiselect-button').addClass('width_100 input-sm line-height-5');
            }, 2, false);

        }).error(function() {
            logger.logError('Error loading company list');
        });

        // ==== MULTI-SELECT SWITCH POINT : Agent ==========================
        // agentSoa.agentCode is sent to the server as-is and the whole stack
        // below already treats it as a COMMA SEPARATED LIST:
        //   fn_agent_soa_mapping      splits it on commas
        //   fn_agent_soa_consolidated returns one row per agent
        //   the grid binds to that list, so N agents render as N rows
        //
        // So to go multi-select, swap the <selectivity> in agentSoa.jsp for
        // the multiselect markup (marked with the same banner there) and
        // replace the plain assignment below with the Company pattern:
        //
        //   $timeout(function() {
        //       $('#txtAgentCode').multiselect({
        //           maxHeight: 400, includeSelectAllOption: true,
        //           enableFiltering: true, enableCaseInsensitiveFiltering: true,
        //           onChange: function() {
        //               $timeout(function() {
        //                   var sel = $('#txtAgentCode').val() || [];
        //                   $scope.agentSoa.agentCode =
        //                       sel.map(function(v) { return v.replace('string:', ''); }).join(',');
        //               });
        //           }
        //       });
        //   }, 2, false);
        //
        // Nothing else changes - not the validation, not openStatement (it
        // already passes the specific party that was clicked, not the agent).
        // =================================================================
        $http.get('app/agentSoa/getAgentList').success(function(data) {
            $scope.agentList = data;
        }).error(function() {
            logger.logError('Error loading agent list');
        });
    };

    $scope.getDropDownList();

    // ── Validation ──────────────────────────────────────────────────────────
    $scope.collectFilters = function() {
        $scope.agentSoa.fromDate = $('#fromDate').val();
        $scope.agentSoa.toDate   = $('#toDate').val();

        if (!$scope.agentSoa.companyCode) { logger.logError('Please select Company');   return false; }
        if (!$scope.agentSoa.agentCode)   { logger.logError('Please select Agent');     return false; }
        if (!$scope.agentSoa.fromDate)    { logger.logError('Please select From Date'); return false; }
        if (!$scope.agentSoa.toDate)      { logger.logError('Please select To Date');   return false; }

        if (!$scope.isFromBeforeTo($scope.agentSoa.fromDate, $scope.agentSoa.toDate)) {
            logger.logError('From Date cannot be later than To Date');
            return false;
        }
        return true;
    };

    $scope.isFromBeforeTo = function(from, to) {
        var f = from.split('/');
        var t = to.split('/');
        if (f.length !== 3 || t.length !== 3) { return true; }
        return new Date(f[2], f[1] - 1, f[0]) <= new Date(t[2], t[1] - 1, t[0]);
    };

    // ── View Report ─────────────────────────────────────────────────────────
    $scope.viewAgentSoa = function() {
        if (!$scope.collectFilters()) { return; }

        $scope.isLoading = true;
        $http.post('app/agentSoa/getAgentSoaReport', $scope.agentSoa).success(function(data) {
            $scope.isLoading = false;

            if (!data.success) {
                $scope.showReportSection = false;
                logger.logError(data.message || 'Error Please Try Again');
                return;
            }

            $scope.agentRows = data.lAgentRows || [];
            $scope.summary   = data.objSummary || {};
            $scope.isAed     = ($scope.agentSoa.currency === 'AED');

            // One row for the agent, carrying both breakups, so expanding
            // costs no round trip. The party lists arrive newline separated.
            $scope.agentRows.forEach(function(row) {
                row.expanded  = false;
                row.payers    = splitParties(row.payerList);
                row.suppliers = splitParties(row.supplierList);
            });

            if ($scope.agentRows.length === 0) {
                $scope.showReportSection = false;
                logger.logError('No Records Found for this Agent!');
                return;
            }

            $scope.showReportSection = true;

        }).error(function() {
            $scope.isLoading = false;
            $scope.showReportSection = false;
            logger.logError('Error Please Try Again');
        });
    };

    // "CODE - NAME" per line -> array of labels
    function splitParties(list) {
        if (!list) { return []; }
        return list.split('\n').map(function(x) { return x.trim(); })
                   .filter(function(x) { return x.length > 0; });
    }

    // the label is "CODE - NAME"; the functions want the bare code
    function partyCodeOf(label) {
        return (label || '').split(' - ')[0].trim();
    }

    $scope.toggleBreakup = function(row) {
        row.expanded = !row.expanded;
    };

    // Switching currency only re-reads the already loaded rows.
    $scope.$watch('agentSoa.currency', function(newValue) {
        $scope.isAed = (newValue === 'AED');
    });

    // ── Statement Of Account popup ──────────────────────────────────────────
    // Age in days = as-on date − document date, the same formula both existing
    // popups apply to every row.
    function applyAgeing(lines, asOnDate) {
        var asOnParts = (asOnDate || '').split('/');
        if (asOnParts.length !== 3) { return lines; }
        var asOnObj = new Date(asOnParts[2], asOnParts[1] - 1, asOnParts[0]);

        lines.forEach(function(line) {
            if (!line.invoiceDate) { line.ageingDays = 0; return; }
            var dp   = line.invoiceDate.split('-');
            var doc  = new Date(dp[2], dp[1] - 1, dp[0]);
            var diff = Math.floor((asOnObj - doc) / 86400000);
            line.ageingDays = diff > 0 ? diff : 0;
        });
        return lines;
    }

    // Shade each invoice together with the receipts allocated against it, so
    // an invoice and its allocations read as one block.
    function applyGrouping(lines) {
        var gIdx = 0;
        lines.forEach(function(line) {
            var startsGroup = line.receiptVoucherNo || (!line.receiptVoucherNo && !line.receiptAmt);
            if (startsGroup) { gIdx++; }
            line.groupIndex = gIdx;
        });
        return lines;
    }

    $scope.openStatement = function(row, partyType, partyLabel) {
        var isPayer   = (partyType === 'PAYER');
        var partyCode = partyCodeOf(partyLabel);

        var payload = {
            companyCode : $scope.agentSoa.companyCode,
            agentCode   : $scope.agentSoa.agentCode,
            partyCode   : partyCode,
            partyType   : partyType,
            toDate      : $scope.agentSoa.toDate,
            currency    : $scope.agentSoa.currency
        };

        $http.post('app/agentSoa/getPartyStatement', payload).success(function(data) {
            if (!data.success) {
                logger.logError(data.message || 'No Records Found for this ' + (isPayer ? 'Payer' : 'Supplier') + '!');
                return;
            }

            $scope.stmtPartyType    = partyType;
            $scope.stmtPartyCode    = partyCode;
            $scope.stmtPartyDisplay = partyLabel;
            $scope.stmtAgentDisplay = row.agentCode + ' - ' + row.agentName;
            $scope.stmtAsOnDate     = $scope.agentSoa.toDate;

            var lines = data.lStatementList || [];
            applyAgeing(lines, $scope.stmtAsOnDate);
            if (isPayer) { applyGrouping(lines); }

            $scope.stmtLines  = lines;
            $scope.stmtAgeing = data.objAgeing || null;

            $scope.statementModal = $modal.open({
                templateUrl : isPayer ? 'agentPayerSoaModal' : 'agentSupplierSoaModal',
                scope       : $scope,
                size        : 'lg',
                windowClass : 'asoa-modal-xl',
                backdrop    : 'static'
            });

        }).error(function() {
            logger.logError('Error loading Statement Of Account. Please try again.');
        });
    };

    $scope.closeStatement = function() {
        if ($scope.statementModal) { $scope.statementModal.close(); }
    };

    $scope.exportStatement = function() {
        var payload = {
            companyCode : $scope.agentSoa.companyCode,
            agentCode   : $scope.agentSoa.agentCode,
            partyCode   : $scope.stmtPartyCode,
            partyType   : $scope.stmtPartyType,
            toDate      : $scope.stmtAsOnDate,
            currency    : $scope.agentSoa.currency
        };

        $http.post('app/agentSoa/exportPartyStatement', payload).success(function(data) {
            $scope.exportedStatementName = data;
            if ($scope.exportedStatementName) {
                $timeout(function() {
                    document.getElementById('agentSoaStatementExport').click();
                }, 100);
                logger.logSuccess('Exported successfully!');
            } else {
                logger.logError('Export Failed. Please Try Again!');
            }
        }).error(function() {
            logger.logError('Export Error. Please Try Again!');
        });
    };

    // ── Export Excel ────────────────────────────────────────────────────────
    $scope.exportAgentSoaExcel = function() {
        if (!$scope.collectFilters()) { return; }

        $scope.isExporting = true;
        $http.post('app/agentSoa/exportAgentSoaExcel', $scope.agentSoa).success(function(data) {
            $scope.isExporting = false;
            $scope.exportedFileName = data;

            if ($scope.exportedFileName) {
                $timeout(function() {
                    document.getElementById('agentSoaExport').click();
                }, 100);
                logger.logSuccess('Exported successfully!');
            } else {
                logger.logError('Export Failed. Please Try Again!');
            }
        }).error(function() {
            $scope.isExporting = false;
            logger.logError('Export Error. Please Try Again!');
        });
    };

    // ── Reset ───────────────────────────────────────────────────────────────
    $scope.formreset = function() {
        $scope.agentSoa.agentCode = '';
        $scope.agentSoa.fromDate  = '';
        $scope.agentSoa.toDate    = '';
        $scope.agentSoa.currency  = 'USD';

        $('#fromDate').val('');
        $('#toDate').val('');

        $scope.agentRows         = [];
        $scope.summary           = {};
        $scope.showReportSection = false;
    };
});
