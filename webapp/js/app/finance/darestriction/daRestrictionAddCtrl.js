'use strict';
app.controller('daRestrictionAddCtrl', function($scope, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window, validationService, toaster) {
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;

    $scope.cancel = function() {
        $location.path("/controlscreen/darestrictionmapping");
    };

    $scope.vendorList = [];
    $scope.chargesList = [];
    $scope.viewDisable = true;

    $scope.vendorValidateData = {
        isEdit : false
    };

    $scope.vendorPortMap = {
        vendorCode : '',
        mulPort : []
    };

    $scope.getDropdownvalue = function() {
        $http.get('app/daRestrictionMapping/getVendorList').success(function(datas) {
            $scope.vendorList = datas.vendorList;
        });

        $http.get('app/daRestrictionMapping/getChargesList').success(function(datas) {
            $scope.chargesList = datas;
        }).error(function(data) {
        });
    }
    $scope.getDropdownvalue();

    $scope.validate = function(portMapAddForm, vendorPortMap, vendorValidateData) {
        if (new validationService().checkFormValidity($scope.portMapAddForm)) {
            $scope.save(portMapAddForm, vendorPortMap, vendorValidateData);
        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.portMapAddForm.$validationSummary), 555000, 'trustedHtml');
        }
    }

    var s1;
    $scope.save = function(portMapAddForm, vendorPortMap, vendorValidateData) {
        $scope.submitted = true;

        if (vendorValidateData.isEdit == false) {
            if (portMapAddForm.$invalid) {
                logger.logError(s1);
                s1 = "";
            } else {
                var addRowData = vendorPortMap;
                $http.post('app/daRestrictionMapping/add', addRowData).success(function(data) {
                    console.log("result");
                    console.log(data);
                    if (data.success == true && data.message == '') {
                        logger.logSuccess("Saved successfully!");
                        $state.go('app.finance.controlscreen.darestrictionmapping');
                    } else if (data.message != '') {
                        logger.logError(data.message);
                    } else if (data.success == false) {
                        logger.logSuccess("Not Saved!");
                    }
                }).error(function(data) {
                    console.log("data");
                });
            }
        }
    }

});

app.controller('daRestrictionEditCtrl', function($scope, $timeout, toaster, $injector, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window, validationService) {

    $scope.offsetCount = 0;
    $scope.limitCount = 1000;

    $scope.cancel = function() {
        $location.path("/controlscreen/darestrictionmapping");
    };

    $scope.vendorPortMap = {
        vendorCode : '',
        mulPort : [],
        vendorName : ''
    };

    $scope.vendorList = [];
    $scope.chargesList = [];

    $scope.vendorValidateData = {
        isEdit : false
    };

    $scope.getDropdownvalue = function() {
        $http.get('app/daRestrictionMapping/getVendorList').success(function(datas) {
            $scope.vendorList = datas.vendorList;
        });

        $http.get('app/daRestrictionMapping/getChargesList').success(function(datas) {
            $scope.chargesList = datas;
        }).error(function(data) {
        });
    }
    $scope.getDropdownvalue();

    var vendorCode = $location.search().vendorCode;

    $http.post('app/daRestrictionMapping/edit', vendorCode).success(function(result) {

        $scope.vendorPortMap.vendorCode = result.vendorCode;
        $scope.vendorPortMap.mulPort = result.mulPort;
        $scope.vendorPortMap.vendorName = result.vendorName;
        $scope.vendorValidateData.isEdit = true;

    }).error(function(data) {
        console.log("data" + data);
    });

    $scope.validate = function(portMapAddForm, vendorPortMap, vendorValidateData) {
        if (new validationService().checkFormValidity($scope.portMapAddForm)) {
            $scope.save(portMapAddForm, vendorPortMap, vendorValidateData);
        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.portMapAddForm.$validationSummary), 555000, 'trustedHtml');
        }
    }

    var s1;
    $scope.save = function(portMapAddForm, vendorPortMap, vendorValidateData) {
        $scope.submitted = true;

        if (vendorValidateData.isEdit == true) {
            if (portMapAddForm.$invalid) {
                logger.logError(s1);
                s1 = "";
            } else {
                var updateRowData = vendorPortMap;
                $http.post('app/daRestrictionMapping/update', updateRowData).success(function(data) {
                    console.log("result");
                    console.log(data);
                    if (data) {
                        logger.logSuccess("DA Restriction Mapping Updated successfully!");
                        $state.go('app.finance.controlscreen.darestrictionmapping');
                    } else {
                        logger.logError("DA Restriction Mapping Not Updated!");
                    }
                }).error(function(data) {
                    console.log("data");
                });
            }
        }
    }

});