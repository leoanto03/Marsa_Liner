'use strict';
app.controller('SubGroupListCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, sharedProperties, $state) {
   // $scope.pageCounters = [14, 16, 17, 18, 150, 500, 1000 ];

    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.initial = {}; 
    $scope.isAdd = true; 
    $scope.getTranslationList = function() {
        var url = 'app/subgroupacct/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.get(url).success(function(data) {
            console.log("****datasubgroup***");
            console.log(data);
            if (data.success == true && !utilsService.isUndefinedOrNull(data.objSubGroupAccountBeanBean)) {
                $scope.rowCollection = $scope.rowCollection.concat(data.objSubGroupAccountBeanBean);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        $scope.offsetCount = $scope.offsetCount + $scope.limitCount;
    };

    $scope.getTranslationList();

    /** ********Add,Edit and Delete******** */
    $scope.add = function() {
        if($scope.isAdd == true){
        sharedProperties.setObject(angular.copy($scope.initial));
        }
        $state.go('app.finance.controlscreen.subgroupaccount-add');
    };

    // Redirecting Page For Edit Functionality
    $scope.editRow = function(groupHeadMasterData) {
        sharedProperties.setObject(groupHeadMasterData);
        /*$scope.isAdd  = false;
        $scope.add();*/
        $location.url("/controlscreen/subgroupaccount/SubGroupAdd?subGroupCode="+groupHeadMasterData.subGroupCode);
        console.log(groupHeadMasterData);
       
    };

    // remove to the real data holder
    $scope.deleteRow = function(subGroupCode, index) {
        ngDialog.openConfirm().then(function() {
            var myURL = 'app/subgroupacct/delete';
            $http({
                method : 'post',
                url : myURL,
                data : subGroupCode,
            }).success(function(data) {
                if (data == true) {
                    var tableData = $scope.rowCollection;
                    $scope.rowCollection.splice(index, 1);
                    logger.logSuccess("Subgroup Account Code deleted successfully");
                    $state.reload();
                } else {
                    logger.logError("Error in deleting Group Head master!");
                }
            }).error(function(data) {
                logger.logSuccess("Error in Delete Group Head Master!");
            });
            console.log('Modal promise resolved. Value: ');
        }, function(reason) {
            console.log('Modal promise rejected. Reason: ', reason);
        });

    };
    
 // Redirecting Page For View Functionality
    $scope.view = function(subGroupCode) {
        sharedProperties.setObject(subGroupCode);
        /*$scope.isAdd  = false;
        $scope.add();*/
        $location.url('/controlscreen/subgroupaccount/SubGroupView?subGroupCode='+subGroupCode);
        console.log(groupHeadMasterData);
       
    };

});

