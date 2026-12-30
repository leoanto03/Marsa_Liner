'use strict';
app.controller('costCentreCtrl', function($scope, $rootScope, $http, $location, logger, utilsService,$state,sharedProperties,$window) {

    
    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.hideUploadIcon = true;
    
   
    
    $scope.add = function() {
        $state.go('app.master.financeControl.costCentre-Add');    
    };
    
    $scope.getList = function() {
        var url = 'app/costcentre/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.get(url).success(function(data) {
            if (data.success == true && !utilsService.isUndefinedOrNull(data.lCostcentreBean)) {
                $scope.rowCollection = $scope.rowCollection.concat(data.lCostcentreBean);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        $scope.offsetCount = $scope.offsetCount + $scope.limitCount;
    };

    $scope.getList();
});
