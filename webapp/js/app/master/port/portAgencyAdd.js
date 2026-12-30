'use strict';
app.controller('portAgencyAdd', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, validationService, toaster) {

    $scope.vesselList = [];
    $scope.portList = [];
    $scope.validated = false;
    $scope.portAgencyData = {
        vesselId : '',
        slNo : 0,
        vesselName : '',
        vesselCode : '',
        portName : '',
        portDues : '',
        agencyCharges : '',
        isEdit : false

    };

    $scope.reset = function() {
        $scope.portAgencyData = [];

    }

    $scope.getDropDownValues = function() {

        var url = 'portagency/request/getDropDownValues';
        $http.get(url).success(function(data) {
            $scope.vesselList = data.vesselInfo;

            console.log($scope.vesselList);
            $scope.portList = data.portInfo;

        });
    };

    $scope.getDropDownValues();
    /** ********Add,Edit and Delete******** */
    var ModalInstanceCtrl = function($scope, $modalInstance) {

        $scope.ok = function() {
            $modalInstance.close();
        };

        $scope.cancel = function() {
            $modalInstance.dismiss('cancel');
        };
    };

    // cancel
    $scope.cancel = function() {
        $location.path("/port/portAgency");
    };

    // validation for allowing oly 2 decimal points
    $scope.$watch('portAgencyData.portDues', function(newValue, oldValue) {
        var index_dot, arr = String(newValue).split("");
        if (arr.length == undefined)
            return;
        else if (arr.length === 0)
            return;
        else if (arr.length === 1 && (arr[0] == '' || arr[0] === '.'))
            return;
        else if (arr.length === 2 && newValue === '.')
            return;
        else if ((newValue != undefined && newValue != '' && isNaN(newValue)) || ((index_dot = String(newValue).indexOf('.')) != -1 && String(newValue).length - index_dot > 3)) {
            $scope.portAgencyData.portDues = oldValue;

        }
    });

    $scope.$watch('portAgencyData.agencyCharges', function(newValue, oldValue) {

        var index_dot, arr = String(newValue).split("");
        if (arr.length == undefined)
            return;
        else if (arr.length === 0)
            return;
        else if (arr.length === 1 && (arr[0] == '' || arr[0] === '.'))
            return;
        else if (arr.length === 2 && newValue === '.')
            return;
        else if ((newValue != undefined && newValue != '' && isNaN(newValue)) || ((index_dot = String(newValue).indexOf('.')) != -1 && String(newValue).length - index_dot > 3)) {
            $scope.portAgencyData.agencyCharges = oldValue;

        }
    });

    // save functionality
    $scope.save = function(portAgencyForm, portAgencyData) {

        if (new validationService().checkFormValidity($scope.portAgencyForm)) {

            $http.post('portagency/request/add', portAgencyData).success(function(result) {
                if (result == false) {
                    logger.logError("Port Agency not added");

                } else {
                    logger.logSuccess("Port And Agency added successfully");
                    $location.path('/port/portAgency');
                }
            }).error(function(data) {
                console.log("data" + data);

            });

        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.portAgencyForm.$validationSummary), 5000, 'trustedHtml');
        }
    };

});

app.controller('portAgencyEdit', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, validationService, toaster) {
    var path = $location.path();
    var splitpath = path.split("/");
    var slNo = splitpath[(splitpath.length - 1)];

    $scope.vesselList = [];
    $scope.portList = [];
    $scope.validated = false;
    $scope.portAgencyData = {
        vesselId : '',
        vesselName : '',
        vesselCode : '',
        portName : '',
        portDues : '',
        agencyCharges : '',
        slNo : 0,
        isEdit : true
    };

    $scope.getDropdownValue = function() {
        $http.get('portagency/request/getDropDownValues').success(function(data) {
            if (data.success == true) {
                $scope.vesselList = data.vesselInfo;
                $scope.portList = data.portInfo;
                // $scope.geteditvalues();
            } else {
                alert("ERROR");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }
    $scope.getDropdownValue();

    var ModalInstanceCtrl = function($scope, $modalInstance) {

        $scope.ok = function() {
            $modalInstance.close();
        };

        $scope.cancel = function() {
            $modalInstance.dismiss('cancel');
        };
    };

    // cancel
    $scope.cancel = function() {
        $location.path("/port/portAgency");
    };

    // validation for allowing oly 2 decimal points
    $scope.$watch('portAgencyData.portDues', function(newValue, oldValue) {
        var index_dot, arr = String(newValue).split("");
        if (arr.length == undefined)
            return;
        else if (arr.length == 0)
            return;
        else if (arr.length == 1 && (arr[0] == '' || arr[0] == '.'))
            return;
        else if (arr.length == 2 && newValue == '.')
            return;
        else if ((newValue != undefined && newValue != '' && isNaN(newValue)) || ((index_dot = String(newValue).indexOf('.')) != -1 && String(newValue).length - index_dot > 3)) {
            $scope.portAgencyData.portDues = oldValue;

        }
    });

    $scope.$watch('portAgencyData.agencyCharges', function(newValue, oldValue) {

        var index_dot, arr = String(newValue).split("");
        if (arr.length == undefined)
            return;
        else if (arr.length == 0)
            return;
        else if (arr.length == 1 && (arr[0] == '' || arr[0] == '.'))
            return;
        else if (arr.length == 2 && newValue == '.')
            return;
        else if ((newValue != undefined && newValue != '' && isNaN(newValue)) || ((index_dot = String(newValue).indexOf('.')) != -1 && String(newValue).length - index_dot > 3)) {
            $scope.portAgencyData.agencyCharges = oldValue;

        }
    });

    // Update functionality
    $scope.update = function(portAgencyForm, portAgencyData) {
        if (new validationService().checkFormValidity($scope.portAgencyForm)) {
            $http.post('portagency/request/updatePortAgency', portAgencyData).success(function(result) {
                //console.log("passed data " + portAgencyData);
                //console.log("Updated result" + result);

                if (result == "false") {
                    logger.logError("Port Agency not updated");

                } else {
                    logger.logSuccess("Port And Agency updated successfully");
                    $location.path('/port/portAgency');
                }
            }).error(function(data) {
                console.log("data" + data);

            });

            // update

        }

        else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.portAgencyForm.$validationSummary), 5000, 'trustedHtml');
        }
    };

    // edit
    var editPortAgencyData
    $scope.geteditvalues = function() {
        // var editDatas = data.slNo;
        $http.post('portagency/request/editPortAndAgency', slNo).success(function(data) {
           // console.log(data);
            $scope.portAgencyData.vesselCode = data.vesselCode;
            $scope.portAgencyData.slNo = data.slNo;
            $scope.portAgencyData.portName = data.portName;
            $scope.portAgencyData.portDues = data.portDues;
            $scope.portAgencyData.agencyCharges = data.agencyCharges;
            editPortAgencyData=angular.copy(data);
        }).error(function(data) {

        });
    };
    $scope.geteditvalues();

    $scope.reset1 = function() {
         $scope.portAgencyData={};
        $scope.portAgencyData=angular.copy(editPortAgencyData);
//        $scope.geteditvalues();

    }
    
});
