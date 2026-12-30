app.controller('ggrnListCtrl', function($scope, $state, $window, $rootScope, $location, $http, logger, $log, ngDialog, $modal, utilsService) {
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.numPages = 0

    $scope.isDisplay = false;
    $scope.isUpload=true;

    $scope.getList = function() {
        var url = 'app/grn/list?formName=grn&limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.get(url).success(function(data) {
            if (data.success == true) {
                $scope.rowCollection = $scope.rowCollection.concat(data.lGRNBean);
                sharedProperties.setObject($scope.emptyObject);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        $scope.offsetCount = $scope.offsetCount + $scope.limitCount;
    };

    $scope.getList();

    $scope.add = function() {
        $state.go("app.finance.inventory.ggrn.add");
    };

    $scope.editRowBtn=function(grnCode){
        $location.url('/finance/inventory/ggrn/view?grnCode='+grnCode);
    }

    $scope.deleteRow = function(grnNo, index) {
        ngDialog.openConfirm().then(function() {
            var myURL = 'app/grn/delete';
            $http({
                method : 'post',
                url : myURL,
                data : grnNo,
            }).success(function(data) {
                if (data == true) {
                    $scope.rowCollection.splice(index, 1);
                    $state.reload();
                    logger.logSuccess("deleted successfully");
                } else {
                    logger.logError("Error in deleting Record!");
                }
            }).error(function(data) {
                logger.logSuccess("Error in Delete!");
            });
        });

    };
});
