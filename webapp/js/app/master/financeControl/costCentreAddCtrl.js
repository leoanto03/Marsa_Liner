'use strict';
app.controller('costCentreAddCtrl', function($scope, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window, validationService, toaster) {

    $scope.costCentreData = {
        cCode : '',
        ccName : '',
        company : '',
        type : '',
        project : ''

    };

    $scope.companyList = [];
    $scope.typeList = [];
    $scope.projectList = [];

    $scope.checked = false;

    $scope.cancel = function() {
        $location.path("/financeControl/costCentre");
    };

    // Drop Down Functionality

    $scope.getDropdownvalue = function() {
        $http.get('app/costcentre/getCompany').success(function(datas) {
            $scope.companyList = datas.companyList;
        });
        $http.get('app/costcentre/getType').success(function(datas) {
            $scope.typeList = datas.typeList;
        });
        $http.get('app/costcentre/getProject').success(function(datas) {
            $scope.projectList = datas.projectList;
        });

    }
    $scope.getDropdownvalue();

    
    
    
    //Drop Down End

    $scope.reset=function(){
        $scope.costCentreData=[];
        $scope.getDropdownvalue();
    }
    //Save Functionality

    var s1;
    $scope.save = function(costCentreAddForm, costCentreData) {
        $scope.checked = true;

        if (new validationService().checkFormValidity($scope.costCentreAddForm)) {

            $http.post('app/costcentre/add', costCentreData).success(function(result) {
                console.log("result" + result);
                if (result) {
                    logger.logSuccess("Saved successfully!");
                    $state.go('app.master.financeControl.costCentre');
                } else {
                    logger.logError("Not Saved!");
                }
            }).error(function(result) {
                console.log("data" + result);
            });
        } else {

            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.costCentreAddForm.$validationSummary), 5000, 'trustedHtml');
        }
    }

});