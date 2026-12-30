'use strict';
app.controller('quarterlyReportAddCtrl', function($scope, $http, logger, $state, $stateParams) {

    $scope.qr = { qrId: '', srNumber: '', quarter: '', year: '', quarterCode: '', reportDate: '', openDate: '', closeDate: '', status: true, remarks: '' };
    $scope.quarters = [
        { id: '1', text: 'Q1 (Jan - Mar)' },
        { id: '2', text: 'Q2 (Apr - Jun)' },
        { id: '3', text: 'Q3 (Jul - Sep)' },
        { id: '4', text: 'Q4 (Oct - Dec)' }
    ];

    $scope.isView = $state.current.name.indexOf('.view') > -1;
    $scope.isEdit = !$scope.isView && !!$stateParams.qrId;

    function pad(n) { return (n < 10 ? '0' : '') + n; }

    // Quarter + Year -> quarter code (Q1_2026) + auto open/close date range (editable)
    $scope.onQuarterChange = function() {
        var q = parseInt($scope.qr.quarter, 10);
        var y = parseInt($scope.qr.year, 10);
        if (!q || !y) { return; }
        $scope.qr.quarterCode = 'Q' + q + '_' + y;
        var start = new Date(y, (q - 1) * 3, 1);
        var end   = new Date(y, (q - 1) * 3 + 3, 0); // last day of the quarter
        $scope.qr.openDate  = pad(start.getDate()) + '/' + pad(start.getMonth() + 1) + '/' + start.getFullYear();
        $scope.qr.closeDate = pad(end.getDate())   + '/' + pad(end.getMonth() + 1)   + '/' + end.getFullYear();
    };

    if ($stateParams.qrId) {
        $http.get('app/quarterlyReport/edit?qrId=' + encodeURIComponent($stateParams.qrId)).success(function(data) {
            if (data) {
                $scope.qr = data;
                if (data.quarterCode) {
                    var m = /Q(\d)_(\d+)/.exec(data.quarterCode);
                    if (m) { $scope.qr.quarter = m[1]; $scope.qr.year = m[2]; }
                }
            }
        });
    }

    $scope.save = function(form) {
        if (form && form.$invalid) { logger.logError('Please fill all mandatory fields'); return; }
        $http.post('app/quarterlyReport/insert', $scope.qr).success(function(res) {
            if (res && res.success) { logger.logSuccess(res.message || 'Saved'); $state.go('app.master.quarterlyReports.list'); }
            else { logger.logError(res && res.message ? res.message : 'Save failed'); }
        });
    };

    $scope.update = function(form) {
        if (form && form.$invalid) { logger.logError('Please fill all mandatory fields'); return; }
        $http.post('app/quarterlyReport/update', $scope.qr).success(function(res) {
            if (res && res.success) { logger.logSuccess(res.message || 'Updated'); $state.go('app.master.quarterlyReports.list'); }
            else { logger.logError(res && res.message ? res.message : 'Update failed'); }
        });
    };

    $scope.reset  = function() { if (!$scope.isEdit) { $scope.qr = { status: true }; } };
    $scope.cancel = function() { $state.go('app.master.quarterlyReports.list'); };
});
