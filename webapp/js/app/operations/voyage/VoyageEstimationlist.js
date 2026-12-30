	'use strict';

app.controller('VoyageEstimationlistCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService,  $state, sharedProperties) {

    /* Vessel, Voyage, Month, Date From / To (voyage date), Completed / Ongoing, Service */
    $scope.filter = { vessel: '', voyage: '', month: '', fromDate: '', toDate: '', status: '', service: '' };
    $scope.allRows = [];
    $scope.rowCollection = [];

    /* voyages whose versions are showing, kept across reloads */
    $scope.expanded = {};

    /* rows whose Summary is open, by estimate id */
    $scope.summaryOpen = {};

    $scope.toggleSummary = function(r) {
        $scope.summaryOpen[r.voyageEstId] = !$scope.summaryOpen[r.voyageEstId];
    };

    function num(v) { var n = parseFloat(v); return isNaN(n) ? 0 : n; }

    /*
     * The forecast screen's Summary for one row (04-Dec-2026). Forecast lines are the
     * estimate's own figures, actuals come live from the server (ledger costs, invoices
     * less credit notes). An actual stays blank (null) while nothing is posted / loaded.
     * Cost variance = forecast - actual, revenue and P&L variance = actual - forecast,
     * so a positive variance is always the better side.
     */
    $scope.buildSummary = function(r) {
        var posted = r.ledgerRows > 0, loaded = r.blCount > 0;
        var eff = num(r.eff_teu);
        var f = { port: num(r.fcPortCharge), bunker: num(r.fcBunker), ewri: num(r.ewri), misc: num(r.misc),
                  other: num(r.otherCharge), hire: num(r.fcHire) };
        var a = { port: num(r.actPortChargeTotal), bunker: num(r.actBunkerCost), ewri: num(r.actEwri), misc: num(r.actMisc),
                  other: num(r.actOtherCharge), hire: num(r.actTtlHire) };
        r.costF = f.port + f.bunker + f.ewri + f.misc + f.other + f.hire;
        r.costA = a.port + a.bunker + a.ewri + a.misc + a.other + a.hire;
        r.slotF = eff ? r.costF / eff : 0;
        r.slotA = eff ? r.costA / eff : 0;

        function cost(label, fv, av, bold, dp) {
            return { label: label, f: fv, a: posted ? av : null, v: posted ? fv - av : null, bold: !!bold, dp: dp === undefined ? 0 : dp };
        }
        var revA = loaded ? num(r.actRevenue) : null;
        r.sum = {
            partial: r.voyageStatus === 'Completed' && posted && (a.bunker === 0 || a.hire === 0),
            lines: [
                cost('Port charge', f.port, a.port), cost('Bunker', f.bunker, a.bunker),
                cost('EWRI', f.ewri, a.ewri), cost('Misc', f.misc, a.misc),
                cost('Others', f.other, a.other), cost('Charter hire', f.hire, a.hire),
                cost('Total cost', r.costF, r.costA, true),
                { label: 'Net revenue', f: num(r.fcRevenue), a: revA, v: revA === null ? null : revA - num(r.fcRevenue), bold: true, dp: 0 },
                { label: 'P&L', f: num(r.fcPl), a: r.actPl, v: r.actPl === null ? null : r.actPl - num(r.fcPl), bold: true, dp: 0 },
                cost('Slot cost / TEU', r.slotF, r.slotA, false, 2)
            ]
        };
        return r;
    };

    $scope.varColor = function(v) {
        if (v === null || v === undefined || Math.abs(v) < 0.005) return '#4a5866';
        return v > 0 ? '#1d7a45' : '#c0392b';
    };

    /* "+1,234" / "-1,234" */
    $scope.signed = function(v, dp) {
        if (v === null || v === undefined) return '';
        return (v > 0 ? '+' : '') + $filter('number')(v, dp || 0);
    };

    /*
     * The business's "COMPLETED VOY" sheet layout (07-Dec-2026): Proforma / Actual / Variance
     * for R/V days, charter hire, bunker (F.O / D.O), port cost, EWRI + misc, voyage run cost,
     * revenue and P&L. Others (survey, stevedore damage...) ride in EWRI + misc so the run
     * cost still adds up. An actual is null while nothing is posted / loaded for the voyage.
     * Cost and R/V days variance = proforma - actual; revenue and P&L = actual - proforma.
     */
    function triple(p, a, isCost, dp) {
        return { p: p, a: a, v: a === null ? null : (isCost ? p - a : a - p), dp: dp, isCost: isCost };
    }

    /* 'DD-MM-YYYY HH24:MI' -> sortable 'YYYYMMDDHHMI' */
    function sortableDate(text) {
        var m = /^(\d{2})-(\d{2})-(\d{4})\s+(\d{2}):(\d{2})/.exec(text || '');
        return m ? m[3] + m[2] + m[1] + m[4] + m[5] : '';
    }

    $scope.buildSheet = function(r) {
        var posted = r.ledgerRows > 0, loaded = r.blCount > 0;
        r.voyageRef = (r.voyageNo || '').indexOf('-') >= 0 ? r.voyageNo : (r.vesselCode || '') + '-' + (r.voyageNo || '');
        r.voyStartSort = sortableDate(r.voyStartDate);
        r.completionSort = sortableDate(r.completionDate);
        var bunker = { pFo: num(r.fcBunkerFo), pDo: num(r.fcBunkerDo),
                       aFo: posted ? num(r.actBunkerFo) : null, aDo: posted ? num(r.actBunkerDo) : null };
        bunker.vFo = bunker.aFo === null ? null : bunker.pFo - bunker.aFo;
        bunker.vDo = bunker.aDo === null ? null : bunker.pDo - bunker.aDo;
        r.sheet = {
            first: [
                triple(num(r.rvdays), num(r.actRvdays) ? num(r.actRvdays) : null, true, 2),
                triple(num(r.fcHire), posted ? num(r.actTtlHire) : null, true, 2)
            ],
            bunker: bunker,
            second: [
                triple(num(r.fcPortCharge), posted ? num(r.actPortChargeTotal) : null, true, 2),
                triple(num(r.ewri) + num(r.misc) + num(r.otherCharge),
                       posted ? num(r.actEwri) + num(r.actMisc) + num(r.actOtherCharge) : null, true, 2),
                triple(r.costF, posted ? r.costA : null, true, 2),
                triple(num(r.fcRevenue), loaded ? num(r.actRevenue) : null, false, 2),
                triple(num(r.fcPl), r.actPl === null || r.actPl === undefined ? null : num(r.actPl), false, 2)
            ]
        };
        return r;
    };

    /* TOTAL row: every voyage the filters leave (one row each, its original), actuals where present */
    $scope.computeTotals = function(rows) {
        function sumTriples(key) {
            return rows[0].sheet[key].map(function(t0, i) {
                var t = { p: 0, a: 0, v: 0, dp: t0.dp };
                angular.forEach(rows, function(r) {
                    var x = r.sheet[key][i];
                    t.p += x.p;
                    if (x.a !== null) { t.a += x.a; t.v += x.v; }
                });
                return t;
            });
        }
        if (!rows.length) { $scope.totals = { count: 0 }; return; }
        var b = { pFo: 0, pDo: 0, aFo: 0, aDo: 0, vFo: 0, vDo: 0 };
        angular.forEach(rows, function(r) {
            var x = r.sheet.bunker;
            b.pFo += x.pFo; b.pDo += x.pDo;
            if (x.aFo !== null) { b.aFo += x.aFo; b.aDo += x.aDo; b.vFo += x.vFo; b.vDo += x.vDo; }
        });
        $scope.totals = { count: rows.length, first: sumTriples('first'), bunker: b, second: sumTriples('second') };
    };

    /* Ops. / Fin. Status: the Actual Voyages screen's own rollup (C = Completed, A = Partial, else Pending) */
    $scope.progress = {};
    $scope.loadProgress = function(rows) {
        var ids = [];
        angular.forEach(rows, function(r) { if (ids.indexOf(r.voyageRef) === -1) ids.push(r.voyageRef); });
        if (!ids.length) return;
        $http.post('voyage/actualVoyage/getVoyageProgressRollup', ids).success(function(list) {
            var map = {};
            angular.forEach(list || [], function(p) { map[p.voyageId] = p; });
            $scope.progress = map;
        });
    };
    $scope.statusText = function(code) {
        if (code === undefined) return '';
        return code === 'C' ? 'Completed' : (code === 'A' ? 'Partial' : 'Pending');
    };
    $scope.statusColor = function(code) {
        return code === 'C' ? '#1d7a45' : (code === 'A' ? '#a14c00' : '#c0392b');
    };

    /* Management Review Status / Remarks, saved per row */
    $scope.reviewStatuses = ['Reviewed', 'Not completed'];
    $scope.saveReview = function(r) {
        $http.post('voyage/voyageEstimation/mgmtReview', {
            voyageEstId: r.voyageEstId, mgmtReviewStatus: r.mgmtReviewStatus || null, mgmtRemarks: r.mgmtRemarks || null
        }).success(function(result) {
            if (result.success) {
                r.reviewDirty = false;
                logger.logSuccess($scope.versionName(r) + ': review saved.');
            } else {
                logger.logError(result.message || "Could not save the review.");
            }
        }).error(function() {
            logger.logError("Error Please Try Again");
        });
    };

    /* the filtered voyages (one row each), in the sheet layout */
    $scope.exporting = false;
    $scope.exportList = function() {
        var ids = $scope.rowCollection.map(function(r) { return r.voyageEstId; });
        $scope.exporting = true;
        $http.post('voyage/voyageEstimation/exportList', ids).success(function(result) {
            $scope.exporting = false;
            if (result.success && result.message) {
                var a = document.createElement('a');
                a.href = 'filePath/' + result.message;
                a.download = result.message;
                a.style.display = 'none';
                document.body.appendChild(a);
                a.click();
                document.body.removeChild(a);
            } else {
                logger.logError(result.message || "Export failed.");
            }
        }).error(function() {
            $scope.exporting = false;
            logger.logError("Export failed.");
        });
    };

    $scope.loadList = function() {
        $http.get('voyage/voyageEstimation/list').success(function(data) {
            angular.forEach(data.list || [], function(r) { $scope.buildSheet($scope.buildSummary(r)); });
            $scope.allRows = $scope.groupVersions(data.list || []);
            $scope.buildFilterOptions();
            $scope.applyFilter();
            $scope.loadProgress(data.list || []);
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };
    $scope.loadList();

    /*
     * One row per voyage: the lowest version (the original, version 0) heads the group and
     * its copies "(1)", "(2)"... hang under it, shown with the + icon. A copy keeps the
     * vessel / voyage of the original, which is what groups them.
     */
    $scope.groupVersions = function(rows) {
        var groups = {}, order = [];
        angular.forEach(rows, function(r) {
            var key = (r.vesselCode || '') + '|' + (r.voyageNo || '');
            if (!groups[key]) { groups[key] = []; order.push(key); }
            groups[key].push(r);
        });
        return order.map(function(key) {
            var versions = groups[key].sort(function(a, b) { return (a.versionNo || 0) - (b.versionNo || 0); });
            var head = versions[0];
            head.groupKey = key;
            head.children = versions.slice(1);
            // the Final may be any version - show it on the voyage's row too
            var finalRow = versions.find(function(v) { return v.finalVersion; });
            head.groupFinal = finalRow ? $scope.versionName(finalRow) : '';
            return head;
        });
    };

    /* "MRVI-2603" for the original, "MRVI-2603 (2)" for a copy */
    $scope.versionName = function(r) {
        return (r.voyageNo || '') + (r.versionNo > 0 ? ' (' + r.versionNo + ')' : '');
    };

    /* the voyage's row, then its versions while expanded - same objects every digest */
    $scope.groupRows = function(head) {
        if (!$scope.expanded[head.groupKey] || !head.children || !head.children.length) {
            return head.selfOnly || (head.selfOnly = [head]);
        }
        return head.withVersions || (head.withVersions = [head].concat(head.children));
    };

    $scope.toggleVersions = function(r) {
        $scope.expanded[r.groupKey] = !$scope.expanded[r.groupKey];
    };

    $scope.duplicateRow = function(r) {
        $http.post('voyage/voyageEstimation/duplicate?id=' + encodeURIComponent(r.voyageEstId)).success(function(result) {
            if (result.success) {
                logger.logSuccess(r.voyageNo + ' ' + result.message);
                var head = $scope.allRows.find(function(g) {
                    return g.groupKey === (r.vesselCode || '') + '|' + (r.voyageNo || '');
                });
                if (head) $scope.expanded[head.groupKey] = true;
                $scope.loadList();
            } else {
                logger.logError(result.message || "Could not duplicate the forecast.");
            }
        }).error(function() {
            logger.logError("Error Please Try Again");
        });
    };

    $scope.finalizeRow = function(r) {
        if (!confirm('Mark ' + $scope.versionName(r) + ' as the Final version? Performance Tracker will use it.')) return;
        $http.post('voyage/voyageEstimation/finalize?id=' + encodeURIComponent(r.voyageEstId)).success(function(result) {
            if (result.success) {
                logger.logSuccess($scope.versionName(r) + ' marked as Final.');
                $scope.loadList();
            } else {
                logger.logError(result.message || "Could not finalize the forecast.");
            }
        }).error(function() {
            logger.logError("Error Please Try Again");
        });
    };

    /* drop-down values are the ones present in the list, so nothing offered can come back empty */
    $scope.buildFilterOptions = function() {
        var vessels = {}, services = {}, months = {};
        angular.forEach($scope.allRows, function(r) {
            var vessel = r.vesselName || r.vesselCode;
            if (vessel) vessels[vessel] = true;
            var service = r.serviceName || r.serviceCode;
            if (service) services[service] = true;
            if (r.voyageMonth) months[r.voyageMonth] = true;
        });
        $scope.vesselOptions = Object.keys(vessels).sort();
        $scope.serviceOptions = Object.keys(services).sort();
        $scope.monthOptions = Object.keys(months).sort().reverse().map(function(m) {
            var parts = m.split('-');
            return { id: m, text: $filter('date')(new Date(+parts[0], +parts[1] - 1, 1), 'MMM yyyy') };
        });
    };

    /* 'DD/MM/YYYY' -> yyyymmdd number, so dates compare as plain numbers */
    function dayNumber(text) {
        var m = /^(\d{2})\/(\d{2})\/(\d{4})/.exec((text || '').trim());
        return m ? Number(m[3] + m[2] + m[1]) : null;
    }

    $scope.applyFilter = function() {
        var f = $scope.filter;
        var from = dayNumber(f.fromDate), to = dayNumber(f.toDate);
        var voyage = (f.voyage || '').trim().toUpperCase();

        $scope.rowCollection = $scope.allRows.filter(function(r) {
            if (f.vessel && (r.vesselName || r.vesselCode) !== f.vessel) return false;
            if (voyage && (r.voyageNo || '').toUpperCase().indexOf(voyage) === -1) return false;
            if (f.month && r.voyageMonth !== f.month) return false;
            if (f.status && r.voyageStatus !== f.status) return false;
            if (f.service && (r.serviceName || r.serviceCode) !== f.service) return false;
            var day = dayNumber(r.voyageDate);
            if (from && (day === null || day < from)) return false;
            if (to && (day === null || day > to)) return false;
            return true;
        });
        $scope.computeTotals($scope.rowCollection);
    };

    // the date pickers do not always fire ng-change, so every filter change re-runs the filter
    $scope.$watch('filter', function() { $scope.applyFilter(); }, true);

    $scope.clearFilter = function() {
        $scope.filter = { vessel: '', voyage: '', month: '', fromDate: '', toDate: '', status: '', service: '' };
        $scope.applyFilter();
    };

    $scope.serviceTypeText = function(type) {
        return { OWN: 'Own', JV: 'JV', SLOT_SWAP: 'Slot swap' }[type] || type || '';
    };


      $scope.addScreen = function() {
        $location.url('/operations/voyage/VoyageEstimation');

    }

      $scope.deleteRow = function(id) {
    	    $scope.deleteId = id;
    	    $('#deleteConfirmModal').modal('show');
    	};

    	$scope.confirmDelete = function() {

    	    var id = $scope.deleteId;

    	    $('#deleteConfirmModal').modal('hide');

    	    $http.get('voyage/voyageEstimation/delete?id=' + id)
    	        .success(function(result) {

    	            if (result.success) {

    	                logger.logSuccess("Successfully Deleted row");

    	                $scope.loadList();

    	            } else {
    	                logger.logError(result.message || "Error during deletion");
    	            }
    	        })
    	        .error(function() {
    	            logger.logError("Error Please Try Again");
    	        });
    	};


     $scope.editVoyage = function(voyageEstId) {
    	    $location.url('/operations/voyage/VoyageEstimation?voyageEstId=' + voyageEstId);
    	};
});
