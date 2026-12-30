'use strict';

// ================= LIST CONTROLLER =================
app.controller('vesselInsuranceValuesListCtrl', function (
    $scope, ngDialog, $stateParams, logger, $rootScope, $http, $state
) {

    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.showEmptyLabel = false;
    $scope.offsetCount = 0;
    $scope.limitCount = 100;

    $rootScope.vivListt = [];

    $scope.add = function () { $state.go('app.master.vesselInsuranceValues.add'); };
    $scope.editRow = function (vivCode) { $state.go('app.master.vesselInsuranceValues.edit', { vivCode: vivCode }); };
    $scope.view = function (vivCode) { $state.go('app.master.vesselInsuranceValues.view', { vivCode: vivCode }); };

    $scope.getList = function () {
        $http.get('api/vesselInsuranceValues/list').success(function (data) {
            $scope.rowCollection = data || [];
            $rootScope.vivListt = angular.copy($scope.rowCollection);
            $scope.showEmptyLabel = ($scope.rowCollection.length === 0);
        }).error(function () { logger.logError("Error! Please try again."); });
    };
    $scope.getList();

    $scope.deleteRow = function (vivCode) {
        ngDialog.openConfirm().then(function () {
            $http.post('api/vesselInsuranceValues/delete', vivCode)
                .success(function (data) {
                    if (data === true) { logger.logSuccess("Deleted Successfully"); $state.reload(); }
                    else { logger.logError("Error in Delete"); }
                })
                .error(function () { logger.logError("Error in deleting record!"); });
        });
    };
});


// ================= ADD / EDIT / VIEW CONTROLLER =================
app.controller('vesselInsuranceValuesAddEditCtrl', function (
    $scope, logger, $rootScope, $stateParams, $http, $state, validationService, toaster
) {

    $scope.viv = {
        vivCode: '', vesselCode: '', tiv: 0, hnmValue: 0, ivValue: 0,
        lohValue: 0, lohPerDay: 0, lohDaysCovered: 180, lohDeductibleDays: 3,
        status: true
    };

    $scope.isEdit = false;
    $scope.isView = ($state.current.name === 'app.master.vesselInsuranceValues.view');

    var vivCode = $stateParams.vivCode;

    // Vessel dropdown
    $scope.vesselList = [];
    $http.get('api/vesselInsuranceValues/vesselDropdown').success(function (d) {
        $scope.vesselList = d || [];
    });

    if (vivCode) {
        $scope.isEdit = !$scope.isView;
        $http.post('api/vesselInsuranceValues/edit?vivCode=' + vivCode)
            .success(function (data) {
                if (data) { $scope.viv = data; $scope.recomputeTiv(); }
            });
    }

    // Auto-recompute TIV = H&M Amount + IV Amount whenever either input changes
    $scope.recomputeTiv = function () {
        var hnm = Number($scope.viv.hnmValue) || 0;
        var iv  = Number($scope.viv.ivValue)  || 0;
        $scope.viv.tiv = hnm + iv;
    };

    $scope.cancel = function () { $state.go('app.master.vesselInsuranceValues.list'); };

    $scope.save = function (form) {
        if (new validationService().checkFormValidity(form)) {
            $http.post('api/vesselInsuranceValues/insert', $scope.viv).success(function (data) {
                if (data.isSuccess) { logger.logSuccess("Saved Successfully!"); $scope.cancel(); }
                else { logger.logError(data.message); }
            });
        } else {
            toaster.pop('error', "Please fill required fields", logger.getErrorHtmlNew(form.$validationSummary), 5000, 'trustedHtml');
        }
    };

    $scope.update = function (form) {
        if (new validationService().checkFormValidity(form)) {
            $http.post('api/vesselInsuranceValues/update', $scope.viv).success(function (data) {
                if (data.isSuccess) { logger.logSuccess("Updated Successfully!"); $scope.cancel(); }
                else { logger.logError(data.message); }
            });
        }
    };

    $scope.reset = function () {
        if (!$scope.isEdit) {
            $scope.viv = {
                vivCode: '', vesselCode: '', tiv: 0, hnmValue: 0, ivValue: 0,
                lohValue: 0, lohPerDay: 0, lohDaysCovered: 180, lohDeductibleDays: 3,
                status: true
            };
        } else {
            $http.post('api/vesselInsuranceValues/edit?vivCode=' + vivCode)
                .success(function (data) { if (data) $scope.viv = data; });
        }
    };
});
