'use strict';
app.controller('govtstatutoryCtrl', function($scope, $rootScope,ngDialog, $http, $location, logger, utilsService,$state,sharedProperties,$window) {

    
    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
   
    $scope.emptyObject={};
    $scope.add = function() {
        $state.go('app.master.general.govtstatutory-Add');    
    };
    
    // Redirecting Page For Edit Functionality
    $scope.editRow = function(govtstatutoryData) {
        sharedProperties.setObject(govtstatutoryData);
        $scope.add();
    };
    
    
    $scope.getList = function() {
        var url = 'app/govtstatutory/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.get(url).success(function(data) {
            if (data.success == true && !utilsService.isUndefinedOrNull(data.lGovtstatutoryBean)) {
                $scope.rowCollection = $scope.rowCollection.concat(data.lGovtstatutoryBean);
                sharedProperties.setObject($scope.emptyObject);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        $scope.offsetCount = $scope.offsetCount + $scope.limitCount;
    };

    $scope.getList();
    
    
 // remove to the real data holder
    $scope.deleteRow = function(statutoryCode, index) {
        ngDialog.openConfirm().then(function() {
            var myURL = 'app/govtstatutory/delete';
            $http({
                method : 'post',
                url : myURL,
                data : statutoryCode,
            }).success(function(data) {
                if (data == true) {
                    var tableData = $scope.rowCollection;
                    $scope.rowCollection.splice(index, 1);
                    logger.logSuccess("deleted successfully");
                    $state.reload();
                } else {
                    logger.logError("Error in deleting Employee!");
                }
            }).error(function(data) {
                logger.logSuccess("Error in Delete!");
            });
        });

    };

});
