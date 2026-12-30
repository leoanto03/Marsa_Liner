'use strict';
app.controller('charterhireInsuranceListCtrl', function($scope, $rootScope, $http, $location,ngDialog, logger, utilsService,$state,sharedProperties,$window) {

    $scope.showExcel = true;
    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.empexcel = [];
    $scope.hideUploadIcon = true;
    
    $scope.emptyObject={};
    
    $scope.getList = function() {
        var url = 'app/vesselapproval/insurancelist?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.get(url).success(function(data) {

            if (data.success == true && !utilsService.isUndefinedOrNull(data.lVAInsuranceBean)) {
                $scope.rowCollection = $scope.rowCollection.concat(data.lVAInsuranceBean);
                sharedProperties.setObject($scope.emptyObject);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        $scope.offsetCount = $scope.offsetCount + $scope.limitCount;
    };

    $scope.getList();

    $scope.goBack = function(){
        $state.go('app.operations.charterhirestatement.list');
    }
});
