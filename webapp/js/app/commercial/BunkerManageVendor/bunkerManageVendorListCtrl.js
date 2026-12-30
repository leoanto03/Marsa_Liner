'use strict';
app.controller('bunkerManageVendorCtrl', function($scope, $rootScope, $http, $location, logger, ngDialog, utilsService,$state,sharedProperties,$window) {

    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.showAddIcon = true;
    
    $scope.emptyObject={};
    
    $scope.add = function() {
        $state.go('app.commercial.bunkerLab.bunkerManageVendor.add');    
    };
    
 
    $scope.getList = function() {
        var url = 'app/bunkerManageVendor/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.get(url).success(function(data) {
            if (data.success == true && !utilsService.isUndefinedOrNull(data.lbunkerManageVendorBean)) {
                $scope.rowCollection = $scope.rowCollection.concat(data.lbunkerManageVendorBean);
                sharedProperties.setObject($scope.emptyObject);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        $scope.offsetCount = $scope.offsetCount + $scope.limitCount;
    };

    $scope.getList();
    
  //Edit
    $scope.editRow = function(bmId) { 
        
       sharedProperties.setObject(bmId);
        $state.go("app.commercial.bunkerLab.bunkerManageVendor.edit");
//        $location.url('/bunkermanagevendor/edit?name='+bmId);
   }
    
    //Delete
    $scope.deleteRow = function(bmId, index) {
        ngDialog.openConfirm().then(function() {
            var myURL = 'app/bunkerManageVendor/delete';
            $http({
                url : myURL,
                data : bmId,
                method : 'post',
                dataType : 'json',
                headers : {
                    'Accept' : 'application/json',
                    'Content-Type' : 'application/json'
                }
            }).success(function(data) {
                console.log("delete data*********************");
                console.log(data);
                if (data == true) {
                    var tableData = $scope.rowCollection;
                    $scope.rowCollection.splice(index, 1);
                    logger.logSuccess("Bunker Manage Vendor Deleted Successfully");
                } else {
                    logger.logSuccess("You Can't Delete this Record, Related Data Exist");
                }
            }).error(function(data) {
                logger.logSuccess("Error in Delete Bunker Manage Vendor Detail!");
            });
        });
    };
    
    
});
