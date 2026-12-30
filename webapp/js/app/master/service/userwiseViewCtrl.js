'use strict';
app.controller('userwiseViewCtrl', function($scope, $rootScope, $http, $filter, $location, logger, $log, ngDialog, $modal, utilsService, $stateParams) {

    var employeeId = $stateParams.empName;

    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection1 = [];
    $scope.displayedCollection1 = [];
    $scope.itemsByPage = 150;

    $scope.getTranslationListUtil = function(limit, offset) {

        var url = 'app/userwiseSector/viewlist?limit=' + limit + '&offset=' + offset + '&employee=' + employeeId;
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
        /* if (utilsService.isUndefinedOrNull(data.luserwiseViewBean)) { */
        if ($scope.dataLoopCount != 0) {
            $scope.showEmptyLabel = false;
        } else {
            $scope.rowCollection1 = $scope.rowCollection1.concat(data.luserwiseViewBean);
            var length = ($scope.rowCollection1).length;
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

    $scope.getDropdownvalue();

});

