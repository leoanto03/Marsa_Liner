'use strict';

// ================= LIST CONTROLLER =================
app.controller('kpiCategoriesListCtrl', function($scope, ngDialog, logger, $rootScope, $http, $state, $timeout) {

    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    var basePath = 'app/kpiCategories/';

    $scope.getList = function() {
        $http.get(basePath + 'list').success(function(data) {
            $scope.rowCollection = data || [];
            $rootScope.kpiMasterDataList = angular.copy($scope.rowCollection);
        });
    };
    $scope.getList();

    $scope.add = () => $state.go('app.master.kpiCategories.add');
    $scope.editRow = (catcode) => $state.go('app.master.kpiCategories.edit', { catcode: catcode });
    $scope.view = (catcode) => $state.go('app.master.kpiCategories.view', { catcode: catcode });

    $scope.deleteRow = function(catcode) {
        ngDialog.openConfirm().then(function() {
            $http.post(basePath + 'delete', catcode).success(function(data) {
                if (data == true) { logger.logSuccess("Deleted Successfully"); $scope.getList(); }
            });
        });
    };

    $scope.exportExcel = function() {
        $http.post(basePath + 'excelExport', {}).success(function(response) {
            if (response) {
                logger.logSuccess("Exported successfully!");
                $timeout(() => document.getElementById("kpiExport").click(), 200);
            }
        });
    };
});

// ================= ADD / EDIT / VIEW CONTROLLER =================
app.controller('kpiCategoriesAddEditCtrl', function($scope, logger, $rootScope, $stateParams, $http, $state, validationService, toaster) {
    
    $scope.kpi = { catname: '', catshortname: '', description: '', status: true };
    $scope.isEdit = false;
    $scope.isView = ($state.current.name.indexOf('view') !== -1);
    var basePath = 'app/kpiCategories/';

    // FETCH DATA
    if ($stateParams.catcode) {
        $scope.isEdit = !$scope.isView;
        $http.post(basePath + 'edit?catcode=' + $stateParams.catcode).success(function(data) {
            if (data) $scope.kpi = data;
        });
    }

    $scope.save = function(form) {
        if (new validationService().checkFormValidity(form)) {
            // Regex validation for 4-letter Short Name
            if (!/^[A-Za-z]{4}$/.test($scope.kpi.catshortname)) {
                return logger.logError("KPI Short Name must be exactly 4 alphabets.");
            }
            $http.post(basePath + 'insert', $scope.kpi).success(function(data) {
                if (data.isSuccess) { logger.logSuccess("Saved Successfully!"); $scope.cancel(); }
                else { logger.logError(data.message); }
            });
        } else {
            toaster.pop('error', "Please fill required fields", logger.getErrorHtmlNew(form.$validationSummary), 5000, 'trustedHtml');
        }
    };

    $scope.update = function(form) {
        if (new validationService().checkFormValidity(form)) {
            $http.post(basePath + 'update', $scope.kpi).success(function(data) {
                if (data.isSuccess) { logger.logSuccess("Updated Successfully!"); $scope.cancel(); }
            });
        }
    };

    $scope.cancel = () => $state.go('app.master.kpiCategories.list');
    $scope.reset = () => $state.reload();
});
