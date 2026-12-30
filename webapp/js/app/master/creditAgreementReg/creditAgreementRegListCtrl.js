'use strict';
app.controller('creditAgreementRegListCtrl', function($scope, $http, logger, $state, ngDialog) {

    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    var basePath = 'app/creditAgreementReg/';

    // FETCH LIST
    $scope.getList = function() {
        $http.get(basePath + 'creditAgreementList').success(function(datas) {
            $scope.rowCollection = datas;
        }).error(function() {
            logger.logError("Error fetching credit agreement list");
        });
    };
    $scope.getList();

    // NAVIGATION
    $scope.add = () => $state.go('app.master.creditAgreementReg.add');
    $scope.editRow = (id) => $state.go('app.master.creditAgreementReg.edit', { creditId: id });
    $scope.viewCall = (id) => $state.go('app.master.creditAgreementReg.view', { creditId: id });
    $scope.viewcall = $scope.viewCall;

    // DELETE
    $scope.deleteRow = function(id) {
        ngDialog.openConfirm().then(function() {
            $http.get(basePath + 'delete?creditId=' + id).success(function(result) {
                if (result == true || result.success == true) {
                    logger.logSuccess("Deleted Successfully");
                    $scope.getList();
                } else {
                    logger.logError("Error in Delete");
                }
            });
        });
    };
});
