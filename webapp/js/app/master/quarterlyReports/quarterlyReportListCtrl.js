'use strict';
app.controller('quarterlyReportListCtrl', function($scope, $http, logger, $state, $timeout) {

    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 50;
    $scope.showExcel = true;   // header Excel icon

    $scope.getList = function() {
        $http.get('app/quarterlyReport/list').success(function(datas) {
            $scope.rowCollection = datas || [];
        }).error(function() {
            logger.logError("Error in fetching list");
        });
    };
    $scope.getList();

    $scope.refresh = function() { $scope.getList(); };

    // header "+" add icon (form_property A) and row actions
    $scope.add     = function()   { $state.go('app.master.quarterlyReports.add'); };
    $scope.editRow = function(id) { $state.go('app.master.quarterlyReports.edit', { qrId: id }); };
    $scope.viewRow = function(id) { $state.go('app.master.quarterlyReports.view', { qrId: id }); };

    // Click a quarter -> open the Evidence Readiness Tracker for that quarter's date range
    $scope.openTracker = function(row) {
        $state.go('app.master.evidenceReadinessTracker.list', { fromDate: row.openDate, toDate: row.closeDate });
    };

    $scope.deleteRow = function(id) {
        if (!confirm('Delete this quarterly report?')) { return; }
        $http.post('app/quarterlyReport/delete?qrId=' + encodeURIComponent(id)).success(function(ok) {
            if (ok) { logger.logSuccess('Deleted successfully'); $scope.getList(); }
            else { logger.logError('Delete failed'); }
        }).error(function() { logger.logError('Delete failed'); });
    };

    $scope.excel = function() {
        $http.post('app/quarterlyReport/exportExcel', {}).success(function(ok) {
            if (ok) {
                logger.logSuccess('Exported successfully!');
                $timeout(function() { document.getElementById('quarterlyExportLink').click(); }, 200);
            } else {
                logger.logError('Export failed');
            }
        });
    };
});
