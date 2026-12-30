'use strict';
app.controller('companyDocRegListCtrl', function($scope, $http, logger, $state, ngDialog) {
    
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    var basePath = 'app/companyDocReg/';

    // FETCH LIST
    $scope.getList = function(){
        $http.get(basePath + 'companyDoclist').success(function(datas) {
            $scope.rowCollection = datas;
        }).error(function() {
            logger.logError("Error fetching documents list");
        });
    };
    $scope.getList();

    // NAVIGATION
    $scope.add = () => $state.go('app.master.companyDocReg.add');
    $scope.editRow = (id) => $state.go('app.master.companyDocReg.edit', { companyDocID: id });
    $scope.viewCall = (id) => $state.go('app.master.companyDocReg.view', { documentId: id });
    $scope.viewcall = $scope.viewCall;

    // DELETE
    $scope.deleteRow = function(id) {
        ngDialog.openConfirm().then(function() {
            $http.get(basePath + 'delete?agentAgreementId=' + id).success(function(result) {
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
