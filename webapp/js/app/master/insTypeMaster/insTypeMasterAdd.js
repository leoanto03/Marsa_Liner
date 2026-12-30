'use strict';
app.controller('insuranceTypeAddCtrl', function($scope, $stateParams, $http, logger, $state, validationService, toaster) {
    
    $scope.insuranceType = {
        insTypeCode: null,
        insTypeShortName: "",
        insTypeName: "",
        insCategory: "",
        active: true,  
        description: "",
        otherCategory: ""
    };
    
    $scope.isEdit = false;
    $scope.othersFlag = false;
    var basePath = 'app/insuranceType/';

    $scope.onCategoryChange = function(selectedValue) {
        $scope.othersFlag = (selectedValue === 'Others');
    };

    // EDIT FETCH
    var insTypeCode = $stateParams.insTypeCode;
    if (insTypeCode) {
        $scope.isEdit = true;
        $http.get(basePath + 'edit?insTypeCode=' + insTypeCode).success(function (result) {
            if (result) {
                angular.extend($scope.insuranceType, result);
                if ($scope.insuranceType.insCategory === "Others") $scope.othersFlag = true;
            }
        });
    }

    $scope.saveInsuranceType = function() {
        if (new validationService().checkFormValidity($scope.insuranceTypeForm)) {
             if ($scope.insuranceType.insCategory === "Others" && !$scope.insuranceType.otherCategory) {
                 return logger.logError("Please Enter Other Category");
             }
             $http.post(basePath + "save", $scope.insuranceType).success(function(response) {
                 if(response.success) { 
                     logger.logSuccess("Saved successfully!");
                     $state.go('app.master.insTypeMaster.list');
                 } else {
                     logger.logError(response.message || "Save failed");
                 }
             });
        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.insuranceTypeForm.$validationSummary), 5000, 'trustedHtml');
        }
    };

    $scope.updateInsuranceType = function() {
        if (new validationService().checkFormValidity($scope.insuranceTypeForm)) {
            $http.put(basePath + "update", $scope.insuranceType).success(function(response) {
                if(response.success) { 
                    logger.logSuccess("Updated successfully!");
                    $state.go('app.master.insTypeMaster.list');
                }
            });
        }
    };

    $scope.cancel = function() { $state.go('app.master.insTypeMaster.list'); };
    $scope.reset = function() { $state.reload(); };
});

// View Controller logic
app.controller('insTypeMasterViewsCtrl', function($scope, $stateParams, $http, $state) {
    $scope.insuranceType = {};
    $scope.othersFlag = false;
    if ($stateParams.insTypeCode) {
        $http.get('app/insuranceType/edit?insTypeCode=' + $stateParams.insTypeCode).success(function (result) {
            $scope.insuranceType = result;
            if ($scope.insuranceType.insCategory === "Others") $scope.othersFlag = true;
        });
    }
    $scope.cancel = function() { $state.go('app.master.insTypeMaster.list'); };
});