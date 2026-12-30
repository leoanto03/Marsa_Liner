'use strict';

app.controller('assetValuationListCtrl', function($scope, $state, $http, ngDialog, logger, $location, $controller, $injector, sharedProperties, toaster, $rootScope) {
        $scope.dataLoopCount = 0;
        $scope.offsetCount = 0;
        $scope.limitCount = 1000;
        $scope.updatedData = [];
        $scope.rowCollection = [];
        $scope.displayedCollection = [];
        $scope.itemsByPage = 150;

        $scope.add = function() {
            $state.go('app.finance.asset.assetvaluation.add');
        }
        $scope.editRow = function(assetValList) {            
            $location.url('/finance/asset/assetvaluation/add?assetValId=' + assetValList.assetValId);
        }

        $scope.getList = function() {
            $http.get("asset/valuation/getValuationList").success(function(response) {              
                $scope.rowCollection = response.valuationList;
            });
        }
        $scope.getList();

        $scope.deleteRow = function(assetValId) {
            ngDialog.openConfirm().then(function() {
                $http.post("asset/valuation/delete", assetValId).success(function(response) {
                    if (response.success == true) {
                        logger.logSuccess("Deleted Successfully");
                        $scope.getList();
                    } else {
                        logger.logSuccess("Sorry, Can't delete.");
                    }
                });
            });
        }

    });

