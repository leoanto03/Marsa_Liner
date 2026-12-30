'use strict';
app.controller('insTypeMasterListCtrl', function($scope, $http, logger, $state, ngDialog) {

    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;

    var basePath = 'app/insuranceType/';

    $scope.getList = function() {
        $http.get(basePath + 'list').success(function(datas) {
            $scope.rowCollection = datas;
        }).error(function() {
            logger.logError("Error in fetching list");
        });
    };
    $scope.getList();

    $scope.add = function() {
        $state.go('app.master.insTypeMaster.add');
    };

    $scope.editRow = function(insTypeCode) {
        $state.go('app.master.insTypeMaster.edit', { insTypeCode: insTypeCode });
    };
    
    $scope.viewRow = function(insTypeCode) {
        $state.go('app.master.insTypeMaster.view', { insTypeCode: insTypeCode });
    };
    
    $scope.deleteRow = function(insTypeCode) {
        ngDialog.openConfirm().then(function() {
            $http.delete(basePath + 'delete?insTypeCode=' + insTypeCode).success(function(result) {  
                if (result.success) {  
                    logger.logSuccess("Deleted Successfully");
                    $scope.getList();
                } else {
                    logger.logError("Error in Delete");
                }
            });
        });
    };
});
