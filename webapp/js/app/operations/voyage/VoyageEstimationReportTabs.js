'use strict';

/*
 * Report tabs of Voyage Forecast Vs Actual Analysis (MOTKT05102026944, point 10).
 * Templates: views/operations/voyage/voyageEstimationReportTabs.jsp.
 *
 * Each tab is a view-only copy of a report screen for one voyage of the forecast's
 * vessel. A tab's body only exists while the tab is open (ng-if on rpt.active, so a
 * report's own page styles never reach the forecast tabs), and its controller keeps what
 * it fetched in the parent's rpt.cache, so going back to a tab does not fetch it again.
 * Every controller reads $scope.rpt / $scope.vesselSummary from the forecast screen
 * (VoyageEstimation controller) and reloads when another voyage is picked.
 */

/* Shared helpers for the tab controllers below. */
app.factory('rptTabSupport', function() {
    return {
        vessel: function(scope) {
            return ((scope.vesselSummary && scope.vesselSummary.vesselCode) || '').trim();
        },
        /* cached result for this tab and voyage, or undefined */
        cached: function(scope, key) {
            var c = scope.rpt.cache[key];
            return (c && c.voyage === scope.rpt.voyage) ? c : undefined;
        },
        store: function(scope, key, value) {
            value.voyage = scope.rpt.voyage;
            scope.rpt.cache[key] = value;
            return value;
        },
        /* downloads a file the server has just written under filePath/ */
        download: function(href, name) {
            var a = document.createElement('a');
            a.href = href;
            if (name) a.download = name;
            a.style.display = 'none';
            document.body.appendChild(a);
            a.click();
            document.body.removeChild(a);
        }
    };
});

/*
 * FREIGHT MANIFEST - the report's own view page (FreightManifestView.jsp with
 * freightManifestReportCtrl, Export included). That controller reads the search result
 * from sharedProperties / setFreightManifestObj, exactly as the search screen leaves them,
 * so they are filled first and the view is mounted afterwards.
 */
app.controller('rptFmTabCtrl', function($scope, $http, $injector, $timeout, logger, sharedProperties, rptTabSupport) {

    $scope.fmReady = false;
    $scope.fmEmpty = false;

    function show(entry) {
        sharedProperties.setObject(entry.data);
        $injector.get('setFreightManifestObj').setObj(entry.filter);
        $scope.fmReady = false;
        $timeout(function() { $scope.fmReady = true; });   // fresh view controller for each voyage
    }

    function load() {
        var voyage = $scope.rpt.voyage;
        $scope.fmEmpty = false;
        $scope.fmReady = false;
        if (!voyage) return;

        var cached = rptTabSupport.cached($scope, 'fm');
        if (cached) {
            if (cached.data) show(cached); else $scope.fmEmpty = true;
            return;
        }

        // the search screen's own filter, vessel + voyage only
        var filter = { vesselId: rptTabSupport.vessel($scope), vesselName: '', slotId: '', slotAc: '', subSlotCode: '',
                       pol: '', pod: '', sectorName: '', mloId: '', sailingFromDate: '', sailingToDate: '',
                       voucherFromDate: '', voucherToDate: '', voyageNo: voyage, sectorId: '', invoiceNo: '',
                       quotation: '', polList: [], podList: [], filename: 'FreightManifest' + new Date().getTime() };

        $scope.rpt.busy.fm = true;
        $http.post('app/freightmanifest/viewReport', filter).success(function(data) {
            $scope.rpt.busy.fm = false;
            var found = data && data.success && data.dynamicConList && data.dynamicConList.length > 0;
            var entry = rptTabSupport.store($scope, 'fm', { data: found ? data : null, filter: filter });
            if (found) show(entry); else $scope.fmEmpty = true;
        }).error(function() {
            $scope.rpt.busy.fm = false;
            logger.logError("Could not load the Freight Manifest for " + voyage + ".");
        });
    }

    $scope.$watch('rpt.voyage', load);
});

/*
 * COST VALIDATION - the voyage's row of the Cost Validation list (as Voyage Financial Report
 * shows it), then the Cost Validation view page of each of its estimates with every cost
 * block (02-Nov-2026). The view's controller lives in EstimatesAddCtrl.js (300 KB), so it is
 * only loaded the first time this tab opens.
 */
app.controller('rptCostTabCtrl', function($scope, $http, $ocLazyLoad, logger, rptTabSupport) {

    $scope.costViewReady = false;
    $ocLazyLoad.load(['js/app/finance/controlscreen/estimates/EstimatesAddCtrl.js',
                      'js/app/finance/controlscreen/estimates/EstimatesThirdPartyAddCtrl.js']).then(function() {
        $scope.costViewReady = true;
    }, function() {
        logger.logError("Could not load the Cost Validation view.");
    });

    function load() {
        var voyage = $scope.rpt.voyage;
        $scope.costRows = null;
        if (!voyage) return;

        var cached = rptTabSupport.cached($scope, 'cost');
        if (cached) { $scope.costRows = cached.rows; return; }

        $scope.rpt.busy.cost = true;
        $http.post('app/estimates/list').success(function(data) {
            $scope.rpt.busy.cost = false;
            var rows = ((data && data.estimatesList) || []).filter(function(e) {
                return (e.voyageId || '').trim() === voyage;
            });
            $scope.costRows = rptTabSupport.store($scope, 'cost', { rows: rows }).rows;
        }).error(function() {
            $scope.rpt.busy.cost = false;
            logger.logError("Could not load Cost Validation for " + voyage + ".");
        });
    }

    $scope.$watch('rpt.voyage', load);
});

/*
 * One estimate's view page - Third Party vessels have their own page and controller, as on
 * the Cost Validation list. Both controllers read the estimate from the route
 * ($stateParams), so they are started here with this row's values instead, in view mode -
 * no Approve, and the page's Cancel is hidden by the tab's CSS.
 */
app.controller('rptCostViewCtrl', function($scope, $controller) {
    var e = $scope.e;
    var thirdParty = e.vesselOwner === 'Third Party';
    $scope.costViewTemplate = 'views/finance/controlscreen/estimates/'
                            + (thirdParty ? 'EstimatesThirdPartyView' : 'EstimatesView');
    $controller(thirdParty ? 'estimatesThirdPartyAddCtrl' : 'estimatesViewCtrl', {
        $scope: $scope,
        $stateParams: { estimateCode: e.estimateCode, operation: 'view',
                        vesselOwner: e.vesselOwner, voyageCostingStatus: e.voyageCostingStatus }
    });
});

/*
 * BUNKER CONSUMPTION - Voyage Costing's (RVC) "Bunker Consumption" sheet, on screen
 * (02-Nov-2026). The rows are the sheet's own (bunker_consumption_calc: every stage of every
 * port call with date, bunker received and ROB); sea and port consumption are worked out
 * here with the sheet's formulas:
 *   port consumption, on the BOSP row = EOSP ROB + received - BOSP ROB, port hours EOSP to BOSP
 *   sea consumption, on the first row at a new port = previous ROB - this ROB,
 *   sea hours since the previous row, distance = the next leg of bunker_consumption_distance_calc
 * Export is Voyage Costing's own Excel for the voyage.
 */
app.controller('rptBunkerTabCtrl', function($scope, $http, logger, rptTabSupport) {

    function num(v) { var n = parseFloat(v); return isNaN(n) ? 0 : n; }

    /* "dd-MM-yyyy HH:mm" -> ms, or null */
    function parseDt(text) {
        var m = /^(\d{2})-(\d{2})-(\d{4})\s+(\d{2}):(\d{2})/.exec(text || '');
        return m ? new Date(+m[3], +m[2] - 1, +m[1], +m[4], +m[5]).getTime() : null;
    }

    function hoursBetween(from, to) {
        var a = parseDt(from), b = parseDt(to);
        return (a === null || b === null) ? null : (b - a) / 3600000;
    }

    function per24(qty, hours) { return hours ? qty / hours * 24 : null; }

    function build(resp) {
        var src = (resp && resp.rows) || [], distances = (resp && resp.distances) || [];
        var b = { rows: [], total: { seaFo: 0, seaGo: 0, portFo: 0, portGo: 0, seaHrs: 0, portHrs: 0, dist: 0 } };
        var eosp = null, leg = 0, t = b.total;

        src.forEach(function(r, i) {
            var stage = (r.stage || '').trim().toUpperCase();
            var o = { port: r.port, stage: r.stage, date: r.arrival_departure_dt, nextVoyage: r.next_voyage_flag,
                      recFo: num(r.vslfo_bunker_re_ar_dep), recGo: num(r.lsmgo_bunker_re_ar_dep),
                      robFo: num(r.vslfo_bunker_ar_dep), robGo: num(r.lsmgo_bunker_ar_dep) };
            if (stage === 'EOSP') eosp = o;

            if (i > 0) {
                var prev = b.rows[i - 1];
                if ((r.port || '').toUpperCase() === (prev.port || '').toUpperCase()) {
                    if (stage === 'BOSP' && eosp) {                       // in port
                        o.portFo = eosp.robFo + o.recFo - o.robFo;
                        o.portGo = eosp.robGo + o.recGo - o.robGo;
                        o.portHrs = hoursBetween(eosp.date, o.date);
                        o.portFo24 = per24(o.portFo, o.portHrs);
                        o.portGo24 = per24(o.portGo, o.portHrs);
                        t.portFo += o.portFo; t.portGo += o.portGo; t.portHrs += o.portHrs || 0;
                    }
                } else {                                                  // at sea
                    o.seaFo = prev.robFo - o.robFo;
                    o.seaGo = prev.robGo - o.robGo;
                    o.dist = leg < distances.length ? num(distances[leg].distance) : 0;
                    leg++;
                    o.seaHrs = hoursBetween(prev.date, o.date);
                    o.speed = o.seaHrs ? o.dist / o.seaHrs : null;
                    o.seaFo24 = per24(o.seaFo, o.seaHrs);
                    o.seaGo24 = per24(o.seaGo, o.seaHrs);
                    t.seaFo += o.seaFo; t.seaGo += o.seaGo; t.seaHrs += o.seaHrs || 0; t.dist += o.dist;
                }
            }
            b.rows.push(o);
        });

        t.speed = t.seaHrs ? t.dist / t.seaHrs : null;
        t.seaFo24 = per24(t.seaFo, t.seaHrs);   t.seaGo24 = per24(t.seaGo, t.seaHrs);
        t.portFo24 = per24(t.portFo, t.portHrs); t.portGo24 = per24(t.portGo, t.portHrs);
        return b;
    }

    function load() {
        var voyage = $scope.rpt.voyage;
        $scope.bunker = null;
        if (!voyage) return;

        var cached = rptTabSupport.cached($scope, 'bunker');
        if (cached) { $scope.bunker = cached; return; }

        $scope.rpt.busy.bunker = true;
        $http.get('voyage/voyageEstimation/rvcBunker', { params: { voyage: voyage } }).success(function(resp) {
            $scope.rpt.busy.bunker = false;
            $scope.bunker = rptTabSupport.store($scope, 'bunker', build(resp));
        }).error(function() {
            $scope.rpt.busy.bunker = false;
            logger.logError("Could not load Bunker Consumption for " + voyage + ".");
        });
    }

    /* Voyage Costing's own Bunker Consumption Excel for this voyage */
    $scope.exportBunker = function() {
        var voyage = $scope.rpt.voyage;
        $scope.rpt.busy.bunker = true;
        $http.get('voyageCostingOptmzd/bunkerConsumptionExportExcel', { params: { voyage: voyage } }).success(function(data) {
            $scope.rpt.busy.bunker = false;
            if (data && data.success) {
                var name = 'BunkerConsumption_Details-' + voyage + '.xlsx';
                rptTabSupport.download('filePath/' + name, name);
                logger.logSuccess("Exported successfully!");
            } else {
                logger.logError("Error Please Try Again");
            }
        }).error(function() {
            $scope.rpt.busy.bunker = false;
            logger.logError("Error Please Try Again");
        });
    };

    $scope.$watch('rpt.voyage', load);
});

/*
 * VOYAGE PROFITABILITY - the same body as Voyage Financial Report's Profitability tab
 * (voyageProfitabilityTabBody.jsp) with the same functions as voyageFinancialReportCtrl.js.
 * From Date defaults to the voyage's commencement, To Date to today, and View Report runs
 * as soon as the tab opens.
 */
app.controller('rptProfitTabCtrl', function($scope, $http, $filter, $q, logger, utilsService, rptTabSupport) {

    function todayDdMmYyyy() {
        var d = new Date();
        return ('0' + d.getDate()).slice(-2) + '/' + ('0' + (d.getMonth() + 1)).slice(-2) + '/' + d.getFullYear();
    }

    function dateOnly(text) {
        if (!text || String(text).trim() === '-') return '';
        var val = String(text).split(' ')[0].trim();
        return val === '-' ? '' : val;
    }

    $scope.voyprofrep = { companyCode: '', fromDate: '', toDate: todayDdMmYyyy(), vesselcode: '', voyage: '' };
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.totals = { incomeUsd: 0, incomeAed: 0, expenseUsd: 0, expenseAed: 0, netUsd: 0, netAed: 0 };
    $scope.showReportSection = false;
    $scope.showSummarySection = false;
    $scope.showVoyageDetails = false;
    $scope.voyageSchedule = { startDate: '', endDate: '' };
    $scope.itemsByPage = 100;

    var companies = $http.get('app/usermaster/getCompanyList?formCode=F0166').success(function(datas) {
        $scope.companyList = datas;
        var base = $filter('filter')(datas || [], { baseCompany: 1 })[0];
        if (base) $scope.voyprofrep.companyCode = base.id;
    });

    function setVoyageDetails(data) {
        if (data.voyageList && data.voyageList.length > 0) {
            var v = data.voyageList[0];
            $scope.voyageRoute = v.voyage;
            $scope.sailingDate = v.sailingDate;
            $scope.voyageTotalDays = v.voyageTotalDays;
            $scope.totalTeusLoaded = v.totalTeusLoaded;
            $scope.bunkerConsumption = v.bunkerConsumption;
            $scope.teuUtilization = v.teuUtilization;
            $scope.tonnageUtilization = v.tonnageUtilization;
        }
    }

    $scope.calculateTotals = function() {
        var t = $scope.totals;
        t.incomeUsd = 0; t.incomeAed = 0; t.expenseUsd = 0; t.expenseAed = 0;
        angular.forEach($scope.displayedCollection, function(item) {
            t.incomeUsd += parseFloat(item.incomeUsd) || 0;
            t.incomeAed += parseFloat(item.incomeAed) || 0;
            t.expenseUsd += parseFloat(item.expenseUsd) || 0;
            t.expenseAed += parseFloat(item.expenseAed) || 0;
        });
        t.netUsd = t.incomeUsd - t.expenseUsd;
        t.netAed = t.incomeAed - t.expenseAed;
    };

    /* one row per voucher: lines that differ only by account head are merged (same as the report) */
    $scope.consolidateByVoucher = function(list) {
        var map = {}, consolidated = [];
        angular.forEach(list, function(item) {
            var key = [item.particulars, item.ledgerDate, item.payerCode, item.payerName,
                       item.supplierCode, item.supplierName].join('||');
            if (!map[key]) {
                map[key] = { particulars: item.particulars, ledgerDate: item.ledgerDate,
                             payerCode: item.payerCode, payerName: item.payerName,
                             supplierCode: item.supplierCode, supplierName: item.supplierName,
                             incomeUsd: 0, incomeAed: 0, expenseUsd: 0, expenseAed: 0 };
                consolidated.push(map[key]);
            }
            map[key].incomeUsd += parseFloat(item.incomeUsd) || 0;
            map[key].incomeAed += parseFloat(item.incomeAed) || 0;
            map[key].expenseUsd += parseFloat(item.expenseUsd) || 0;
            map[key].expenseAed += parseFloat(item.expenseAed) || 0;
        });
        return consolidated;
    };

    $scope.viewVoyProfit = function() {
        if (!$scope.voyprofrep.companyCode) { logger.logError("Please select Company"); return; }
        if (!$scope.voyprofrep.voyage) { logger.logError("Please select Voyage"); return; }
        if (!$scope.voyprofrep.toDate) { logger.logError("Please enter To Date"); return; }

        $scope.rpt.busy.profit = true;
        $http.post('app/voyprofreport/getVoyageProfitabilityReport', $scope.voyprofrep).success(function(data) {
            $scope.rpt.busy.profit = false;
            if (data.success) {
                $scope.rowCollection = $scope.consolidateByVoucher(data.voyageProfitabilityList);
                $scope.displayedCollection = [].concat($scope.rowCollection);
                setVoyageDetails(data);
                $scope.calculateTotals();
                $scope.showReportSection = true;
                $scope.showSummarySection = false;
                $scope.showVoyageDetails = true;
            } else {
                $scope.showReportSection = false;
                logger.logError("No Records Found");
            }
        }).error(function() {
            $scope.rpt.busy.profit = false;
            logger.logError("Error loading profitability");
        });
    };

    $scope.viewSummary = function() {
        $scope.rpt.busy.profit = true;
        $http.post('app/voyprofreport/viewSummary', $scope.voyprofrep).success(function(data) {
            $scope.rpt.busy.profit = false;
            if (data.success) {
                $scope.rowCollection = data.voyageProfitabilityList;
                $scope.displayedCollection = [].concat($scope.rowCollection);
                setVoyageDetails(data);
                $scope.calculateTotals();
                $scope.showSummarySection = true;
                $scope.showReportSection = false;
                $scope.showVoyageDetails = true;
            } else {
                logger.logError("No Records Found");
            }
        }).error(function() {
            $scope.rpt.busy.profit = false;
            logger.logError("Error loading summary");
        });
    };

    /* shadows the forecast's own Export Excel inside this tab */
    $scope.exportExcel = function() {
        $http.post('app/voyprofreport/exportExcel', $scope.voyprofrep).success(function(data) {
            if (data) {
                window.location = 'filePath/' + data;
            } else {
                logger.logError("Export failed");
            }
        }).error(function() {
            logger.logError("Export error");
        });
    };

    $scope.openVoucher = function(voucherNo) {
        utilsService.reportVoucherPrint(voucherNo);
    };

    /* voyage start / end and the default From Date come from the voyage's costing summary */
    function load() {
        var voyage = $scope.rpt.voyage;
        if (!voyage) return;
        $scope.voyprofrep.vesselcode = rptTabSupport.vessel($scope);
        $scope.voyprofrep.voyage = voyage;
        $scope.voyprofrep.fromDate = '';
        $scope.voyageSchedule = { startDate: '', endDate: '' };
        $scope.showReportSection = false;
        $scope.showSummarySection = false;
        $scope.showVoyageDetails = false;

        var schedule = $http.get('voyageCostingFullSummary/get?voyage=' + encodeURIComponent(voyage)).success(function(data) {
            if (data && data.statementFacts) {
                $scope.voyageSchedule.startDate = data.statementFacts.commencement || '';
                $scope.voyageSchedule.endDate = data.statementFacts.completion || '';
                if (data.statementFacts.commencement) {
                    $scope.voyprofrep.fromDate = dateOnly(data.statementFacts.commencement);
                }
            }
        });

        // run View Report once the company and the voyage dates are in, whichever way the calls end
        $q.all([companies.then(null, angular.noop), schedule.then(null, angular.noop)]).then(function() {
            if ($scope.rpt.voyage === voyage) $scope.viewVoyProfit();
        });
    }

    $scope.$watch('rpt.voyage', load);
});

/*
 * OFF HIRE - the Off Hire view page (offHireView.jsp) once for every off-hire entry of the
 * voyage, read with the view screen's own call; Export is the Off Hire report's Excel.
 */
app.controller('rptOffHireTabCtrl', function($scope, $http, $q, logger, rptTabSupport) {

    function load() {
        var voyage = $scope.rpt.voyage;
        $scope.offHireDetails = null;
        if (!voyage) return;

        var cached = rptTabSupport.cached($scope, 'offhire');
        if (cached) { $scope.offHireDetails = cached.details; return; }

        $scope.rpt.busy.offhire = true;
        $http.get('app/offHire/offList?limit=1000&offset=0').success(function(data) {
            var ids = ((data && data.offHireList) || []).filter(function(o) {
                return (o.voyageId || '').trim() === voyage;
            }).map(function(o) { return o.offHireId; });

            $q.all(ids.map(function(id) {
                return $http.get('app/offHire/viewDetailOffHire?offHireId=' + encodeURIComponent(id)).then(function(res) {
                    return (res.data && res.data.success) ? res.data.offHireBean : null;
                });
            })).then(function(beans) {
                $scope.rpt.busy.offhire = false;
                var details = beans.filter(function(b) { return !!b; });
                $scope.offHireDetails = rptTabSupport.store($scope, 'offhire', { details: details }).details;
            }, function() {
                $scope.rpt.busy.offhire = false;
                logger.logError("Could not load the off-hire details for " + voyage + ".");
            });
        }).error(function() {
            $scope.rpt.busy.offhire = false;
            logger.logError("Could not load Off Hire for " + voyage + ".");
        });
    }

    /* the Off Hire report's Excel, for this vessel and voyage */
    $scope.exportOffHire = function() {
        var filter = { vesselId: rptTabSupport.vessel($scope), voyageCode: $scope.rpt.voyage, sectorCode: '',
                       stopVoyageFlag: '', fromDate: '', toDate: '', monthYear: '' };
        $http.post('app/offHire/getOffHireExcelReport', filter).success(function(data) {
            if (data.success && data.message == "") {
                rptTabSupport.download('filePath/OffhireExportedList.xls', 'OffhireExportedList.xls');
                logger.logSuccess("Exported successfully!");
            } else if (data.message) {
                logger.logError(data.message);
            } else {
                logger.logError("Error Please Try Again");
            }
        }).error(function() {
            logger.logError("Error Please Try Again");
        });
    };

    $scope.$watch('rpt.voyage', load);
});

/* PORT PRODUCTIVITY - the report's full grid (no charts); dates left empty so the whole voyage comes back. */
app.controller('rptPortTabCtrl', function($scope, $http, logger, rptTabSupport) {

    function filter() {
        return { fromDate: '', toDate: '', vesselCode: rptTabSupport.vessel($scope), voyageCode: $scope.rpt.voyage,
                 portCode: '', portISO: '', portCodeISO: '', objSectorCodes: [], service: '', option: '',
                 consolidateOption: '' };
    }

    function load() {
        var voyage = $scope.rpt.voyage;
        $scope.portRows = null;
        if (!voyage) return;

        var cached = rptTabSupport.cached($scope, 'port');
        if (cached) { $scope.portRows = cached.rows; return; }

        $scope.rpt.busy.port = true;
        $http.post('app/operations/arrivalreport/search', filter()).success(function(data) {
            $scope.rpt.busy.port = false;
            $scope.portRows = rptTabSupport.store($scope, 'port', { rows: (data && data.searchList) || [] }).rows;
        }).error(function() {
            $scope.rpt.busy.port = false;
            logger.logError("Could not load Port Productivity for " + voyage + ".");
        });
    }

    /* the report's own Excel, for this vessel and voyage */
    $scope.exportPort = function() {
        $http.post('app/operations/arrivalreport/exportExcel', filter()).success(function(data) {
            if (data) {
                rptTabSupport.download('filePath/PortProd.xlsx', 'PortProd.xlsx');
                logger.logSuccess("Exported successfully!");
            } else {
                logger.logError("Failed to export");
            }
        }).error(function() {
            logger.logError("Failed to export");
        });
    };

    $scope.$watch('rpt.voyage', load);
});
