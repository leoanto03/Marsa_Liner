'use strict';
app.controller('AccountHeadListCtrl', function($scope, $rootScope, $http, $location, logger, utilsService, ngDialog, $state,sharedProperties,$window) {

    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;

    $scope.emptyObject = {};

    $scope.getList = function() {
        var url = 'app/accounthead/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.get(url).success(function(data) {
            if (data.success == true && !utilsService.isUndefinedOrNull(data.lAccountHeadMasterBeanBean)) {
                $scope.rowCollection = $scope.rowCollection.concat(data.lAccountHeadMasterBeanBean);
                sharedProperties.setObject($scope.emptyObject);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        $scope.offsetCount = $scope.offsetCount + $scope.limitCount;
    };

    $scope.getList();
    
    $scope.add = function() {
        $state.go('app.finance.controlscreen.accounthead-add');
    };
   
    $scope.editRow = function(subGroupAcctCode) {
        $location.url('/controlscreen/accounthead/AccountHeadAdd?subGroupAcctCode='+subGroupAcctCode);
     }
        
    $scope.deleteRow = function(subGroupAcctCode, index) {
        ngDialog.openConfirm().then(function() {
            var myURL = 'app/accounthead/delete';
            $http({
                method : 'post',
                url : myURL,
                data : subGroupAcctCode,
            }).success(function(data) {
                if (data == true) {
                    var tableData = $scope.rowCollection;
                    $scope.rowCollection.splice(index, 1);
                    logger.logSuccess("Deleted Successfully");
                    $state.reload();
                } else {
                    logger.logError("Error in deleting Record!");
                }
            }).error(function(data) {
                logger.logSuccess("Error in Delete!");
            });
        });

    };
    
    $scope.view = function(subGroupAcctCode) {
        $location.url('/controlscreen/accounthead/AccountHeadView?subGroupAcctCode='+subGroupAcctCode);
     }
    
});
