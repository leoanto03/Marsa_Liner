'use strict';
app.controller('vesselAllocationCtrl', function($scope, $rootScope, $http,ngDialog,$location, logger, utilsService,$state,sharedProperties,$window) {
    
    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    
    
    $scope.add = function() {
        $state.go('app.salesmarketing.vesselallocationAdd');    
    }; 
    
   // $scope.pageCounters = [14, 16, 17, 18, 150, 500, 1000 ];
   
    
    $scope.emptyObject={};
    
    $scope.showEmptyLabel = false;    
    
    $scope.getVesselAllocationListUtil = function(limit, offset) {
        var url = 'app/vesselallocation/list?limit=' + limit + '&offset=' + offset;
        $http.get(url).success(function(data) {
            console.log(data);
            if (data.success == true) {
                $scope.pushVesselAllocationListUtil(data);
                $scope.dataLoopCount++;
            } else {
                if ($scope.dataLoopCount == 0) {
                    $scope.showEmptyLabel = true;
                }
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };

    $scope.pushVesselAllocationListUtil = function(data) {
        if (utilsService.isUndefinedOrNull(data.lVesselAllocationBean)) {
            
            if ($scope.dataLoopCount == 0) {
                $scope.showEmptyLabel = true;
            }
        } else {
            $scope.rowCollection = $scope.rowCollection.concat(data.lVesselAllocationBean);
            sharedProperties.setObject($scope.emptyObject);

        }
    };

    $scope.getVesselAllocationList = function() {
        $scope.dataLoopCount = 0;
        $scope.showEmptyLabel = false;
        $scope.offsetCount = 0;
        $scope.limitCount = 1000;
        $scope.rowCollection = [];
        $scope.getVesselAllocationListUtil($scope.limitCount, $scope.offsetCount);
    };

    $scope.getVesselAllocationList();
    
    $scope.editRow = function(charterTermsVoyage) {
        $location.path('customerservicedepartment/vesselAllocationadd/edit/' + charterTermsVoyage);
    }
    
    /**
     * Delete Row
     */
    $scope.deleteRow = function(charterTermsVoyage, index) {
        ngDialog.openConfirm().then(function() {
            var myURL = 'app/vesselallocation/delete?charterTermsVoyage';
            $http({
                method : 'post',
                url : myURL,
                data : charterTermsVoyage,
            }).success(function(data) {
                if (data == true) {
                    var tableData = $scope.rowCollection;
                    $scope.rowCollection.splice(index, 1);
                    logger.logSuccess("Deleted successfully");
                    $state.reload();
                } else {
                    logger.logError("Error in deleting Vessel Allocation!");
                }
            }).error(function(data) {
                logger.logSuccess("Error in Delete!");
            });
        });

    };
    
});
