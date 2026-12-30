'use strict';
app.controller('billController', function($scope, $rootScope, ngDialog, $http, $location, logger, utilsService, $state, sharedProperties, $window) {

    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;

    $scope.pageCounters = [ 14, 16, 17, 18, 150, 500, 1000 ];
    $scope.itemsByPage = 150;

    $scope.emptyObject = {};

    // for add

    $scope.add = function() {
        $state.go('app.master.phc.billdocumentAdd');
    };

    $scope.getBillListUtil = function(limit, offset) {
        var url = 'app/billdocument/list?limit=' + limit + '&offset=' + offset;
        $http.get(url).success(function(data) {
            console.log("data");
            console.log(data);
            if (data.success == true) {
                $scope.pushBillListUtil(data);
                $scope.dataLoopCount++;
            } else {
                if ($scope.dataLoopCount == 0) {
                    $scope.showEmptyLabel = true;
                }
                logger.logError("Error Please Try Again");
            }
            /* console.log('Execution time: ' + time); */
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };

    $scope.pushBillListUtil = function(data) {
        if (utilsService.isUndefinedOrNull(data.lBilldocumentfeeResultBean)) {

            if ($scope.dataLoopCount == 0) {
                $scope.showEmptyLabel = true;
            }
        } else {
            $scope.rowCollection = $scope.rowCollection.concat(data.lBilldocumentfeeResultBean);
            sharedProperties.setObject($scope.emptyObject);

        }
    };

    $scope.getBillList = function() {
        $scope.dataLoopCount = 0;
        $scope.showEmptyLabel = false;
        $scope.offsetCount = 0;
        $scope.limitCount = 1000;
        $scope.rowCollection = [];
        $scope.getBillListUtil($scope.limitCount, $scope.offsetCount);
    };

    $scope.getBillList();

    // remove to the real data holder
    $scope.deleteRow = function(feeId, index) {

        ngDialog.openConfirm().then(function() {
            var myURL = 'app/billdocument/delete';
            $http({
                method : 'post',
                url : myURL,
                data : feeId,
            }).success(function(data) {
                if (data == true) {
                    var tableData = $scope.rowCollection;
                    $scope.rowCollection.splice(index, 1);
                    logger.logSuccess(" Deleted Successfully");
                } else {
                    logger.logError("Error in Fresh BOL !");
                }
            }).error(function(data) {
                logger.logSuccess("Error in Bill !");
            });
            console.log('Modal promise resolved. Value: ');
        }, function(reason) {
            console.log('Modal promise rejected. Reason: ', reason);
        });

    };

    $scope.editRow = function(feeId) {
        $location.url('phc/billEdit?feeId=' + feeId);

    }

});
