'use strict';
app.controller('serviceAllocationCtrl', function($scope, $rootScope, $http,ngDialog, $location, logger, utilsService,$state,sharedProperties,$window) {

    
    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.hideUploadIcon = true;
    
    $scope.serviceTypeList = [];
    
    $scope.emptyObject={};
    $scope.add = function() {
        $state.go('app.salesmarketing.serviceallocation-Add');    
    };
    
    
    $scope.getList = function() {
        var url = 'app/serviceallocation/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.get(url).success(function(data) {
            if (data.success == true && !utilsService.isUndefinedOrNull(data.lServiceallocationBean)) {
                $scope.rowCollection = $scope.rowCollection.concat(data.lServiceallocationBean);
                
                sharedProperties.setObject($scope.emptyObject);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        $scope.offsetCount = $scope.offsetCount + $scope.limitCount;
    };

    $scope.getList();
    
   /* $scope.deleteRow = function(allocId, index) {
        ngDialog.openConfirm().then(function() {
            var myURL = 'app/serviceallocation/delete';
            $http({
                method : 'post',
                url : myURL,
                data : allocId,
            }).success(function(data) {
                if (data == true) {
                    var tableData = $scope.rowCollection;
                    $scope.rowCollection.splice(index, 1);
                    logger.logSuccess("deleted successfully");
                    $state.reload();
                } else {
                    logger.logError("Error in deleting Allocation!");
                }
            }).error(function(data) {
                logger.logSuccess("Error in Delete!");
            });
        });

    };
    */
    
    
    /**
     * Delete Row
     */
    $scope.deleteRow = function(allocId) {
        ngDialog.openConfirm().then(function() {
        
            var url = 'app/serviceallocation/delete?allocId=' + allocId;
            $http.get(url).success(function(result){
                console.log(result);
                if (result ==  true) {
                    logger.logSuccess("Deleted successfully");
                    $state.reload();
               } else {
                    logger.logError("You Can't Delete this Record, Related Data Exist! ");
                }
            }).error(function(result) {
                logger.logError("Error Please Try Again");
            });
        }, function(reason) {
            console.log('Modal promise rejected. Reason: ', reason);
        });
    };

    
    

    
    // Redirecting Page For Edit Functionality
    $scope.editRow = function(serviceCode) {
        $location.url('/customerservice/serviceallocation/edit?serviceCode='+serviceCode);
    };
    
});
