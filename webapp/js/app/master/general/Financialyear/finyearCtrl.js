'use strict';
app.controller('finyearCtrl', function($scope, $rootScope, $http, $location, logger, utilsService,$state,sharedProperties,$window) {


    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.hideUploadIcon = true;



    $scope.add = function() {
        $state.go('app.master.general.finyear');
    };
    $scope.getList = function() {
        var url = 'app/finyear/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.get(url).success(function(data) {
            if (data.success == true && !utilsService.isUndefinedOrNull(data.lFinyearBean)) {
                $scope.rowCollection = $scope.rowCollection.concat(data.lFinyearBean);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        $scope.offsetCount = $scope.offsetCount + $scope.limitCount;
    };

   $scope.getList();

});
