/**
 * 
 */'use strict';

app.controller('PorttariffmasterfilelistCtrl', function($scope, $rootScope, $http, ngDialog, $location, logger, utilsService, $state, sharedProperties, $window) {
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
        $state.go('app.master.general.Porttariffmasterfile-Add');
    };

    $scope.showEmptyLabel = false;

    $scope.editRow = function(ptmidcode, IndexVal) {
        $location.path('/master/tariffmaster/Porttariffmasterfile/edit/' + ptmidcode);
    };

    $scope.view = function(ptmidcode) {
        $location.path('/master/tariffmaster/Porttariffmasterfile/view/' + ptmidcode);
    };

    $scope.getRateControlListUtil = function(limit, offset) {
        var url = 'app/portTariffMaster/list?limit=' + $scope.limitCount  + '&offset=' + $scope.offsetCount;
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
            var end = new Date().getTime();
            var time = end - start;
            console.log('Execution time: ' + time);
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
       // remove to the real data holder
    $scope.deleteRow = function(ptmidcode, index) {
        ngDialog.openConfirm().then(function() {
            var myURL = 'app/portTariffMaster/delete';
            $http({
                url: myURL,
                data: ptmidcode,
                method: 'post',
                dataType: 'json',
                headers: {
                    'Accept': 'application/json',
                    'Content-Type': 'application/json'
                }
            }).success(function(data) {
                if (data == false) {
                    logger.logError("Delete UnSuccessfull");
                } else {
                    var tableData = $scope.rowCollection;
                    $scope.rowCollection.splice(index, 1);
                    logger.logSuccess(" Deleted Successfully");
                    //$scope.getList();
                }
            }).error(function(data) {
                logger.logError("Error in Delete!");
            });
        }), function(reason) {
            console.log('Modal promise rejected. Reason: ', reason);
        }

    };

});

