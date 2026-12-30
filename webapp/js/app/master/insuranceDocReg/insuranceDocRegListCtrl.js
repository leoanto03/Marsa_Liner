'use strict';
app.controller('insuranceDocRegListCtrl', function($scope, $http, logger, $state, ngDialog) {
    
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    var basePath = 'app/insDocReg/';

    $scope.getList = function(){
        $http.get(basePath + 'leaseDoclist').success(function(datas) {
            $scope.rowCollection = datas;
        }).error(function() {
            logger.logError("Error in fetching list");
        });
    };
    $scope.getList();

    $scope.add = () => $state.go('app.master.insuranceDocReg.add');
    $scope.editRow = (id) => $state.go('app.master.insuranceDocReg.edit', { documentId: id });
    $scope.viewcall = (id) => $state.go('app.master.insuranceDocReg.view', { documentId: id });

    $scope.deleteRow = function(id) {
        ngDialog.openConfirm().then(function() {
            $http.get(basePath + 'delete?documentId=' + id).success(function(result) {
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