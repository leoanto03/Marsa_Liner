'use strict';
app.controller('pdaTariffMasterListCtrl', function($scope, $http, $state, ngDialog, logger) {

    $scope.limitCount = 1000;
    $scope.offsetCount = 0;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    // rows are deleted one at a time, so hide the header's bulk delete button
    $scope.hideEditIcon = true;

    $scope.pdaTariffList = function() {
        var url = 'app/pdaTariffMaster/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.get(url).success(function(data) {
            if (data.success == true) {
                $scope.rowCollection = $scope.rowCollection.concat(data.lPdaTariffBean);
            } else {
                logger.logError("Error Please Try Again");
            }
        }).error(function() {
            logger.logError("Error Please Try Again");
        });
    };

    $scope.pdaTariffList();

    $scope.add = function() {
        $state.go('app.finance.controlscreen.tariff.pdatariff.add');
    };

    $scope.onView = function(item) {
        $state.go('app.finance.controlscreen.tariff.pdatariff.view', {pdaTariffId : item.pdaTariffId});
    };

    $scope.editRow = function(item) {
        $state.go('app.finance.controlscreen.tariff.pdatariff.edit', {pdaTariffId : item.pdaTariffId});
    };

    $scope.deleteRow = function(item) {
        $scope.deleteItem = item;
        ngDialog.openConfirm({
            template : 'pdaDeleteModal',
            scope : $scope
        }).then(function() {
            $http.post('app/pdaTariffMaster/delete', item.pdaTariffId).success(function(data) {
                if (data === true) {
                    $scope.rowCollection.splice($scope.rowCollection.indexOf(item), 1);
                    logger.logSuccess("Deleted successfully!");
                } else {
                    logger.logError("Not Deleted!");
                }
            }).error(function() {
                logger.logError("Not Deleted!");
            });
        });
    };
});
