/**
 * 
 */'use strict';

app.controller('freighttaxListCtrl', function($scope, $rootScope, $http, ngDialog, $location, logger, utilsService, $state, sharedProperties, $window) {
    $scope.hideBreadcrumb=true;
    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;

    $scope.containerTypeList = [];

    $scope.pageCounters = [ 14, 16, 17, 18, 150, 500, 1000 ];
    $scope.itemsByPage = 150;

    $scope.emptyObject = {};

    $scope.add = function() {
        $state.go('app.finance.controlscreen.freighttaxAdd');

        $http.get('app/otherPortCost/getContainerTypeList').success(function(data) {
            console.log(data);
            sharedProperties.setObject(data);
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };

    $scope.showEmptyLabel = false;

    $scope.editRow = function(rateControlCode, IndexVal) {
        $location.path('/freighttaxlist/freighttaxedit/' + rateControlCode);
    };

    $scope.view = function(rateControlCode) {
        $location.path('/freighttaxlist/freighttaxview/' + rateControlCode);
    };

    $scope.getRateControlListUtil = function(limit, offset) {
        var url = 'app/freightTaxTariff/list?limit=' + $scope.limitCount  + '&offset=' + $scope.offsetCount;
        $http.post(url).success(function(data) {
            console.log(data);
            if (data.success == true) {
                $scope.pushRateControlListUtil(data);
                $scope.dataLoopCount++;
            } else {
                if ($scope.dataLoopCount == 0) {
                    $scope.showEmptyLabel = true;
                }
                logger.logError("Error Please Try Again");
            }
            /*var end = new Date().getTime();
            var time = end - start;
            console.log('Execution time: ' + time);*/
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };

    $scope.pushRateControlListUtil = function(data) {
        if (utilsService.isUndefinedOrNull(data.lRateControlBean)) {
            console.log("1");
            if ($scope.dataLoopCount == 0) {
                $scope.showEmptyLabel = true;
            }
        } else {
            console.log("2");
            $scope.rowCollection = $scope.rowCollection.concat(data.lRateControlBean);
            sharedProperties.setObject($scope.emptyObject);
            console.log($scope.rowCollection);

        }
    };

    $scope.getRateControlList = function() {
        $scope.dataLoopCount = 0;
        $scope.showEmptyLabel = false;
        $scope.offsetCount = 0;
        $scope.limitCount = 1000;
        $scope.rowCollection = [];
        $scope.getRateControlListUtil($scope.limitCount, $scope.offsetCount);
    };

    $scope.getRateControlList();

    /**
     * Delete Row
     */
     $scope.deleteRow = function(rCode, index) {
		logger.clearNew();
        ngDialog.openConfirm().then(function() {
            var myURL = 'app/freightTaxTariff/delete';
            $http({
                method : 'post',
                url : myURL,
                data : rCode,
            }).success(function(data) {
                if (data == true) {
                    var tableData = $scope.rowCollection;
                    $scope.rowCollection.splice(index, 1);
                    logger.logSuccess("Deleted successfully");
                    $state.reload();
                } else {
                    logger.logErrorNew("Error in deleting Rate Control!");
                }
            }).error(function(data) {
                logger.logErrorNew("Error in Delete!");
            });
        });

    };

});

