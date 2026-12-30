'use strict';
app.controller('handOverRequestListCtrl', function($scope, $http, logger, $state, ngDialog) {

    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    var basePath = 'app/legal/handOverRequest/';

    // FETCH LIST
    $scope.getList = function() {
        $http.get(basePath + 'list').success(function(response) {
            $scope.rowCollection = response;
        }).error(function() {
            logger.logError("Error in fetching HandOver Request List");
        });
    };
    $scope.getList();

    // NAVIGATION
    $scope.add = () => $state.go('app.master.handOverRequest.add');
    $scope.editRow = (sno) => $state.go('app.master.handOverRequest.edit', { sno: sno });
    $scope.view = (sno) => $state.go('app.master.handOverRequest.viewPage', { sno: sno });
    $scope.approve = (sno) => $state.go('app.master.handOverRequest.view', { sno: sno });

    // DELETE
    $scope.deleteRow = function(sno) {
        ngDialog.openConfirm().then(function() {
            $http.post(basePath + 'delete', sno).success(function(data) {
                if (data == true) { 
                    logger.logSuccess("Deleted Successfully"); 
                    $scope.getList(); 
                } else { 
                    logger.logError("Error in Delete"); 
                }
            }).error(function() {
                logger.logError("Error in deleting Record!");
            });
        });
    };
});