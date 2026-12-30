'use strict';
app.controller('formmasterCtrl', function($scope, $rootScope, $http, $location, logger, utilsService,$state,sharedProperties,$window) {

    
    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
   
    $scope.emptyObject={};
    $scope.add = function() {
        $state.go('app.master.general.formmaster-Add');    
    };
    
    // Redirecting Page For Edit Functionality
    $scope.editRow = function(formmasterData) {
        sharedProperties.setObject(formmasterData);
        $scope.add();
    };
    
    
    $scope.getList = function() {
        var url = 'app/formmaster/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.get(url).success(function(data) {
            if (data.success == true && !utilsService.isUndefinedOrNull(data.lFormmasterBean)) {
                $scope.rowCollection = $scope.rowCollection.concat(data.lFormmasterBean);
                sharedProperties.setObject($scope.emptyObject);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        $scope.offsetCount = $scope.offsetCount + $scope.limitCount;
    };

    $scope.getList();
  
});
