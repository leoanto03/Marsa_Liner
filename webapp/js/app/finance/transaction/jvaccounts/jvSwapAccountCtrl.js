/**
 * Swap Accounting List page
 */

app.controller('jvSwapListCtrl', function($scope, $rootScope, $http, $location, logger, utilsService, ngDialog, $state,sharedProperties,$window) {

    $scope.dataLoopCount = 0;
    $scope.from = 0;
    $scope.to = 100;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.getJVSwapAccListUtil = function(limit, offset) {
        var start = new Date().getTime();
        console.log("::$scope.limitCount:::::::::::" + $scope.limitCount);
        var url = 'app/jvSwapAcc/swaplist?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.get(url).success(function(data) {
            if (data.success == true) {
                $scope.pushJVSwapListUtil(data);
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
    $scope.pushJVSwapListUtil = function(data) {
        if (utilsService.isUndefinedOrNull(data.swapMasterList)) {

            $scope.showEmptyLabel = true;

        } else {

            $scope.rowCollection = $scope.rowCollection.concat(data.swapMasterList);

        }
    };
    $scope.getJVSwapAccListUtil();
    
    $scope.deleteRow = function(swapNo, index) {

        ngDialog.openConfirm().then(function() {
            var myURL = 'app/jvSwapAcc/delete';
            $http({
                url : myURL,
                data : swapNo,
                method : 'post',
                dataType : 'json',
                headers : {
                    'Accept' : 'application/json',
                    'Content-Type' : 'application/json'
                }
            }).success(function(data) {
                if (data == true) {
                    var tableData = $scope.rowCollection;
                    $scope.result = [];
                    angular.forEach($scope.rowCollection, function(row, idx) {
                        if (row.swapCode != swapNo) {
                            $scope.result.push(row);
                        }

                    });
                    $scope.rowCollection = $scope.result;
                    logger.logSuccess("Swap Accounting Deleted Successfully");
                } else {
                    logger.logError("Error in Delete Swap Accounting!");
                }
            }).error(function(data) {
                logger.logSuccess("Error in Delete Swap Accounting!");
            });
        }, function(reason) {
            console.log('Modal promise rejected. Reason: ', reason);
        });

    };


   $scope.add = function() {
   $state.go('app.finance.transaction.jvaccounts.jvswapping.add'); };

   $scope.editSwapAcc = function(swapCode){
           $location.url('/transaction/jvaccounts/jvswapping/add?swapCode='+swapCode);


   };

});



