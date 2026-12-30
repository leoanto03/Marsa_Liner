'use strict';
app.controller('caApprovalPendingCtrl', function($scope, $stateParams, $filter, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window, ngDialog)
        {
    
    $scope.pending = [];
    $scope.pageCounters = [ 14, 16, 17, 18, 150, 500, 1000 ];
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.itemsByPage = 150;
    $scope.dataLoopCount = 0;
    $scope.rowCollection = [];
    $scope.hideUploadIcon = true;
    $scope.showEmptyLabel = false;
    
     $scope.getPendingList = function(limit, offset) {
            var url = 'app/loadingSummary/PendingList?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount + '&formCode=' + $('#form_code_id').val();
            $http.get(url).success(function(data) {
                if (data.success == true) {
                $scope.rowCollection = (data.getPendingList);
                }else {
                    if ($scope.dataLoopCount == 0) {
                        $scope.showEmptyLabel = true;
                    }
                    logger.logError("Error Please Try Again");
                }
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
          };
        $scope.getPendingList();
        
    });
