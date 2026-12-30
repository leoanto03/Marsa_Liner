'use strict';
app.controller('slotswapaccountingListCtrl', function($scope,$state, $window, $rootScope, $location, $http,logger, $log, ngDialog, $modal, utilsService) {


    
    
    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;

    $scope.add = function() {
        $state.go('app.finance.transaction.slotswapaccounting.add');
    };
   
    $http.get('app/slotswapaccount/list').success(
            function(datas) {
                console.log(datas);
                $scope.rowCollection = datas.listbean;

            }).error(function(datas) {
    });
    
    $scope.editRow = function(objManageLocation) {
        var id = objManageLocation.rowId;
        $location.url("/finance/transaction/slotswapaccounting/edit?rowId="+ id);
    };
    
    $scope.deleteRow = function(rowid) {

        ngDialog.openConfirm().then(function() {
            var myURL = 'app/slotswapaccount/delete';
            $http({
                method : 'post',
                url : myURL,
                data : rowid,
            }).success(function(data) {
                if (data == 1) {
                    logger.logSuccess("Deleted Successfully");
                    $state.reload();
                }             
                else {
                    logger.logError("Error in deleting Record!");
                }
            }).error(function(data) {
                logger.logSuccess("Error in Delete!");
            });
        });

    };
    

   

    
    
});
