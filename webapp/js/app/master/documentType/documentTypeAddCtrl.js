'use strict';

app.controller('documentTypeAddCtrl', function($scope, $timeout, $stateParams, $filter, $rootScope,
    $http, $location, logger, utilsService, $state, sharedProperties, $window, ngDialog, 
    $interval, validationService, toaster, $controller, $injector) {

    // Hardcoded List
    $scope.documentTypeList = [
        { id: 'Survey Report', text: 'Survey Report' },
        { id: 'Invoice', text: 'Invoice' },
        { id: 'Legal Notice', text: 'Legal Notice' },
        { id: 'Court Filing', text: 'Court Filing' },
    ];

    $scope.isEdit = false;
    $scope.claimTypeList = [];
    
    // Initial Object
    $scope.legal = {
        claimType: '',
        documentType: '',
        isMandatory: false,
        lctcCode: ''
    };

    // 1. Get Claim Type Dropdown
    $scope.getDropdowns = function() {
        $http.post('app/legal/claimTypeDropDown').success(function(data) {
            $scope.claimTypeList = data;
        }).error(function(data) {
            logger.logError("Error in fetching dropdowns");
        });
    }
    $scope.getDropdowns();

    // 2. Validation Logic
    $scope.checkValidation = function() {
        if (!$scope.legal.claimType) {
            logger.logError("Please select the Claim Type!");
            return false;
        }
        if (!$scope.legal.documentType) {
            logger.logError("Please select the Document Type!");
            return false;
        }
        return true;
    }

    // 3. Save Method
    $scope.save = function() {
        if ($scope.checkValidation()) {
            $http.post('app/legal/saveDocumentType', $scope.legal).success(function(data) {
                if (data.success) {
                    logger.logSuccess("Saved Successfully!");
                    $state.go('app.master.documentType.list'); // Route Fixed
                } else {
                    logger.logError(data.message ? data.message : "Fail to Save Document Type!");
                }
            });
        }
    }

    // 4. Edit / View Logic - Fetching data by lctcCode
    $scope.legal.lctcCode = $location.search().lctcCode;
    if ($stateParams.lctcCode) {
    $scope.isEdit = true;
    $http.post('app/legal/editdocumentType?lctcCode=' + $stateParams.lctcCode).success(function(datas) {
        if (datas.success) {
            $scope.legal = datas;
        }
    });
}

    // 5. Update Method
    $scope.update = function() {
        if ($scope.checkValidation()) {
            $http.post('app/legal/updateDocumentType', $scope.legal).success(function(data) {
                if (data.success) {
                    logger.logSuccess("Updated Successfully!");
                    $state.go('app.master.documentType.list'); // Route Fixed
                } else {
                    logger.logError(data.message ? data.message : "Fail to Update Document Type!");
                }
            });
        }
    }

    // 6. Cancel / Back Method
    $scope.cancel = function() {
        $state.go('app.master.documentType.list'); // Route Fixed
    }

});