'use strict';
app.controller('userwiseDeleteCtrl', function($scope, $rootScope, $window, $http, $filter, $location, logger, $log, ngDialog, $modal, utilsService, $stateParams) {

  /*  var employeeId = $stateParams.empName;

    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection2 = [];
    $scope.displayedCollection2 = [];
    $scope.itemsByPage = 150;
    var sectorId = $scope.sectorCode;

    $scope.getTranslationListUtil = function(limit, offset) {

        var url = 'app/userwiseSector/deletelist?limit=' + limit + '&offset=' + offset + '&employee=' + employeeId;
        $http.get(url).success(function(data) {

            if (data.success == true) {
                $scope.pushTranslationListUtil(data);
                $scope.dataLoopCount++;
            } else {
                if ($scope.dataLoopCount != 0) {
                    $scope.showEmptyLabel = false;

                }
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };

    $scope.pushTranslationListUtil = function(data) {

         if (utilsService.isUndefinedOrNull(data.luserwiseDeleteBean)) { 
        if ($scope.dataLoopCount != 0) {
            $scope.showEmptyLabel = false;
        } else {
            $scope.rowCollection2 = $scope.rowCollection2.concat(data.luserwiseDeleteBean);
            var length = ($scope.rowCollection2).length;
            console.log(length);
            if (length > 0) {
            } else {
                logger.logError("No record Found");
                $location.path("/service/userwisesector");
            }

        }
    };
    $scope.getTranslationList = function() {
        $scope.dataLoopCount = 0;
        $scope.showEmptyLabel = false;
        $scope.offsetCount = 0;
        $scope.limitCount = 1000;
        $scope.rowCollection1 = [];
        $scope.getTranslationListUtil($scope.limitCount, $scope.offsetCount);
    };
    $scope.getTranslationList();

    $scope.deleteRow = function removeItem(userwiseRow, rowIndex) {
        var deletePort = $window.confirm('Are you absolutely sure you want to delete?');
        if (deletePort) {
            var myURL = '/app/userwiseSector/deleteEmployee';
            $http({
                url : myURL,
                data : userwiseRow,
                method : 'post',
                dataType : 'json',
                headers : {
                    'Accept' : 'application/json',
                    'Content-Type' : 'application/json'
                }
            }).success(function(data) {
                if (data == true) {
                    var tableData = $scope.rowCollection2;
                    $location.path("/service/userwisesector");
                    logger.logSuccess("Deleted Successfully");

                } else
                    logger.logSuccess("Error in Delete!");
            }).error(function(data) {
                logger.logSuccess("Error in!");
            });
        }
    };

    $scope.cancel = function() {
        $location.path("/service/userwisesector");

    };

    $scope.getDropdownvalue = function() {
        $http.get('app/userwiseSector/getEmployee').success(function(datas) {
            $scope.employeeList = datas;
            var myRedObjects = $filter('filter')($scope.employeeList, {
                empId : employeeId
            });
            $scope.employee = myRedObjects[0];
        }).error(function(data) {

        });
    }

    $scope.getDropdownvalue();*/

});

