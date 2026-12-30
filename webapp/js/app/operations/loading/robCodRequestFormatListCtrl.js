'use strict';
app.controller('robCodRequestFormatlistCtrl', function($scope, $rootScope, ngDialog, $http, $location, logger, utilsService, $state, sharedProperties, $window) {

    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.hideUploadIcon = true;

    $scope.emptyObject = {};

    $scope.add = function() {
        $state.go('app.operations.loading.robCodRequestFormat.add');
    };
    
    
    $scope.editRow = function(robNo) {
        $state.go('app.operations.loading.robCodRequestFormat.edit',{robNo:robNo});

    };

    $scope.view = function(robNo) {
        $state.go('app.operations.loading.robCodRequestFormat.view',{robNo:robNo});

    };


    $scope.getList = function() {
        var url = 'app/robcod/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.get(url).success(function(data) {
            if (data.success == true && !utilsService.isUndefinedOrNull(data.lRobBean)) {
                $scope.rowCollection = $scope.rowCollection.concat(data.lRobBean);
                sharedProperties.setObject($scope.emptyObject);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        $scope.offsetCount = $scope.offsetCount + $scope.limitCount;
    };

    $scope.getList();
   
    // remove to the real data holder
    $scope.deleteRow = function(robNo, index) {
        ngDialog.openConfirm().then(function() {
            var myURL = 'app/robcod/delete';
            $http({
                method : 'post',
                url : myURL,
                data : robNo,
            }).success(function(data) {
                if (data == true) {
                    var tableData = $scope.rowCollection;
                    $scope.rowCollection.splice(index, 1);
                    logger.logSuccess("deleted successfully");
                    $state.reload();
                } else {
                    logger.logError("You Can't Delete this Record, Related Data Exist!");
                }
            }).error(function(data) {
                logger.logSuccess("Error in Delete!");
            });
        });

    };

});
