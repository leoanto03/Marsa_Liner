'use strict';

// ================= LIST CONTROLLER =================
app.controller('kpiGradeListCtrl', function($scope, ngDialog, logger, $http, $state) {

    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    var basePath = 'app/kpiGradeLogin/';

    $scope.getList = function() {
        $http.get(basePath + 'list').success(function(data) {
            $scope.rowCollection = data || [];
        });
    };
    $scope.getList();

    $scope.add = () => $state.go('app.master.kpiGradeLogin.add');
    $scope.editRow = (id) => $state.go('app.master.kpiGradeLogin.edit', { gradeId: id });
    $scope.view = (id) => $state.go('app.master.kpiGradeLogin.view', { gradeId: id });

    $scope.deleteRow = function(id) {
        ngDialog.openConfirm().then(function() {
            $http.post(basePath + 'delete', id).success(function(data) {
                if (data == true) { logger.logSuccess("Deleted Successfully"); $scope.getList(); }
            });
        });
    };
});

// ================= ADD / EDIT / VIEW CONTROLLER =================
app.controller('kpiGradeAddEditCtrl', function($scope, logger, $stateParams, $http, $state, validationService, toaster) {
    
    $scope.kpi = { scoreFrom: '', scoreTo: '', cycle: '', interpretation: '', actionRequired: '', status: true };
    $scope.isEdit = false;
    $scope.isView = ($state.current.name.indexOf('view') !== -1);
    var basePath = 'app/kpiGradeLogin/';

    // GET ACTION REQUIRED DROPDOWN
    $http.get(basePath + 'actionRequired').success(data => $scope.kpiList = data);

    // FETCH DATA
    if ($stateParams.gradeId) {
        $scope.isEdit = !$scope.isView;
        $http.post(basePath + 'edit?gradeId=' + $stateParams.gradeId).success(function(data) {
            if (data) $scope.kpi = data;
        });
    }

    $scope.save = function(form) {
        if (new validationService().checkFormValidity(form)) {
            $http.post(basePath + 'insert', $scope.kpi).success(function(data) {
                if (data.gradeId || data.isSuccess) { logger.logSuccess("Saved Successfully!"); $scope.cancel(); }
                else { logger.logError(data.message); }
            });
        } else {
            toaster.pop('error', "Please fill required fields", logger.getErrorHtmlNew(form.$validationSummary), 5000, 'trustedHtml');
        }
    };

    $scope.update = function(form) {
        if (new validationService().checkFormValidity(form)) {
            $http.post(basePath + 'update', $scope.kpi).success(function(data) {
                logger.logSuccess("Updated Successfully!");
                $scope.cancel();
            });
        }
    };

    $scope.cancel = () => $state.go('app.master.kpiGradeLogin.list');
    $scope.reset = () => $state.reload();
});
