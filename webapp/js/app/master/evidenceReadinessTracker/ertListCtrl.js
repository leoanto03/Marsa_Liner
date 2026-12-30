'use strict';
app.controller('ertListCtrl', function($scope, $http, logger, $state, $stateParams, $filter, $timeout, $window) {

    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.hideAddIcon = true;   // Evidence tracker is read-only (loaded from legal claims) — not an add page
    
    // Seeded from a Quarterly Reports row click ($stateParams); empty when opened from the menu
    $scope.legal = {
        fromDate: ($stateParams && $stateParams.fromDate) ? $stateParams.fromDate : '',
        toDate:   ($stateParams && $stateParams.toDate)   ? $stateParams.toDate   : ''
    };

    var basePath = 'app/legal/';

    // GET LIST DATA
    $scope.getList = function() {
        $scope.rowCollection = [];
        $http.post(basePath + 'evidenceReadinessTrackerList', $scope.legal).success(function(datas) {
            if (datas.length > 0) {
                $scope.rowCollection = datas;
            } else {
                logger.logError("No Record Found !...");
            }
        }).error(function() {
            logger.logError("Error in fetching list");
        });
    };
    
    $scope.getList();

    // VIEW REDIRECT (Adjust state name if needed)
    $scope.viewRow = function(legalClaimCode) {
        $state.go('app.master.legal.view', { legalClaimCode: legalClaimCode });
    };

    // EXCEL EXPORT
    $scope.exportExcel = function() {
        $http.post(basePath + 'ertExportExcel', $scope.legal).success(function(response) {
            if (response) {
                logger.logSuccess("Exported successfully!");
                $timeout(function() {
                    document.getElementById("ertExportLink").click();
                }, 200);
            } else {
                logger.logError("Failed to export");
            }
        }).error(function() {
            logger.logError("Error in export. Please try again.");
        });
    };

    // Current-Status progress bar: current legal-stage order ÷ total active stages (from the tracker function)
    $scope.progressPct = function(row) {
        if (!row || !row.maxFlowOrderNo) { return 0; }
        var pct = Math.round((row.flowOrderNo / row.maxFlowOrderNo) * 100);
        if (pct < 0) { pct = 0; }
        if (pct > 100) { pct = 100; }
        return pct;
    };
});
