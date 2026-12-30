'use strict';
app.controller('leaseDocRegListCtrl', function($scope, $http, logger, $state, ngDialog) {
      
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;  
    var basePath = 'app/leaseDocReg/';

    // Get List
    $scope.getList = function(){
        $http.get(basePath + 'leaseDoclist').success(function(datas) {
            $scope.rowCollection = datas;
        }).error(function() {
            logger.logError("Error in fetching list");
        });
    };
    $scope.getList();

    // Navigation
    $scope.add = () => $state.go('app.master.leaseDocReg.add');
    $scope.editRow = (id) => $state.go('app.master.leaseDocReg.edit', { documentId: id });
    $scope.viewRow = (id) => $state.go('app.master.leaseDocReg.view', { documentId: id });
    
    // Delete Row
    $scope.deleteRow = function(documentId) {
        ngDialog.openConfirm().then(function() {
            $http.get(basePath + 'delete?documentId=' + documentId).success(function(result){
                if (result == true) {
                    logger.logSuccess("Deleted Successfully");
                    $scope.getList();
                } else {
                    logger.logError("Error in Delete");
                }
            });
        });
    };
});
