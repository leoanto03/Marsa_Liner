'use strict';
app.controller('RecentlyChangedCtrl', function($scope, $rootScope, $http, $location, ngDialog,logger, utilsService,$state,sharedProperties,$window) {
    
    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;

    
    $scope.emptyObject={};
    
    $scope.add = function() {
        $state.go('app.master.user.recentlyChanged.recentlyChangedAdd');    
    };  
    
    $scope.showEmptyLabel = false;    
    
    // Redirecting Page For Edit Functionality
    $scope.editRow = function(recentlyChangedCode) {
        $state.go('app.master.user.recentlyChanged.recentlyChangedEdit',{recentlyChangedCode:recentlyChangedCode});
        
    };
 
    /**
     * List
     */    
    $scope.getrecentlyChangedListUtil = function(limit, offset) {
        var start = new Date().getTime();
        var url = 'app/recentlyChanged/list?limit=' + limit + '&offset=' + offset;
        $http.get(url).success(function(data) {
            
            if (data.success == true) {
                $scope.rowCollection = data.lRecentlyChangedBean;
                $scope.pushrecentlyChangedListUtil(data);
                $scope.dataLoopCount++;
            } else {
                if ($scope.dataLoopCount == 0) {
                    $scope.showEmptyLabel = true;
                }
                logger.logError("Error Please Try Again");
            }
            var end = new Date().getTime();
            var time = end - start;
            console.log('Execution time: ' + time);
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };

    $scope.pushrecentlyChangedListUtil = function(data) {
        if (utilsService.isUndefinedOrNull(data.lRecentlyChangedBean)) {
            
            if ($scope.dataLoopCount == 0) {
                $scope.showEmptyLabel = true;
            }
        } else { //forloop
            
            for(var i =0;i<data.lRecentlyChangedBean.length;i++){
                var dateSplitted = data.lRecentlyChangedBean[i].exchangeRateDate.split("/").reverse().join("/");
                var  ms = Date.parse(dateSplitted);
                console.log(dateSplitted +" : " +ms)
                data.lRecentlyChangedBean[i].exchangeDate=ms;
             }
            
            $scope.rowCollection = $scope.rowCollection.concat(data.lRecentlyChangedBean);
            sharedProperties.setObject($scope.emptyObject);

        }
    };

    $scope.getrecentlyChangedList = function() {
        $scope.dataLoopCount = 0;
        $scope.showEmptyLabel = false;
        $scope.offsetCount = 0;
        $scope.itemsByPage = 150;
        $scope.limitCount = 1000;
        $scope.rowCollection = [];
        $scope.getrecentlyChangedListUtil($scope.limitCount, $scope.offsetCount);
    };

    $scope.getrecentlyChangedList();

    /**
     * Delete Row
     */
    $scope.deleteRow = function(rCCode, index) {
        ngDialog.openConfirm().then(function() {
            var myURL = 'app/recentlyChanged/delete?recentlyChangedCode';
            $http({
                method : 'post',
                url : myURL,
                data : rCCode,
            }).success(function(data) {
                if (data == true) {
                    var tableData = $scope.rowCollection;
                    $scope.rowCollection.splice(index, 1);
                    logger.logSuccess("Deleted successfully");
                    $state.reload();
                } else {
                    logger.logError("Error in deleting!");
                }
            }).error(function(data) {
                logger.logSuccess("Error in Delete!");
            });
        });
    };
    
});
