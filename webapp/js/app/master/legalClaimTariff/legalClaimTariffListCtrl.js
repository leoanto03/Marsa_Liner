'use strict';
app.controller('legalClaimTariffListCtrl', function($scope, $timeout, sharedProperties, toaster,
		$filter, $rootScope, $http, $location, logger, $state, ngDialog, $controller, $window) {
	
	$scope.rowCollection = [];
	$scope.displayedCollection = [];
	$scope.itemsByPage = 150;

	$scope.legal = {
		pod: '',	
	};
	
	var basePath = 'app/legal/';

	$scope.getList = function() {
		$http.post(basePath + 'tariffList', $scope.legal).success(function(datas) {
			if(datas.length > 0) {
				$scope.rowCollection = datas;
			} else {
				logger.logError("No Record Found!");
			}
		}).error(function(datas){
			logger.logError("Error in fetching list");
		});
	};
	
	$scope.getList();
	
	$scope.add = function() {
        $state.go('app.master.legalClaimTariff.add');
	};
	
	$scope.edit = function(lctcCode) {
		$state.go('app.master.legalClaimTariff.edit', { lctcCode: lctcCode });
	};
	
	$scope.view = function(legalClaimCode) {
		$state.go('app.master.legalClaimTariff.view', { lctcCode: legalClaimCode });
	};

});
