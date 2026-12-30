
	'use strict';

	app.controller('customer', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService) {

	$scope.dataLoopCount = 0;
	$scope.offsetCount = 0;
	$scope.limitCount = 10;
	$scope.updatedData = [];
	$scope.displayedCollection = [];
	$scope.displayedCollection1 = [];
	$scope.displayedCollection2 = [];
	$scope.displayedCollection3 = [];
	$scope.itemsByPage = 150;
	$scope.rowCollection = [];
	$scope.rowCollection1=[];
	$scope.rowCollection2=[];
	$scope.rowCollection3=[];

	$scope.getTranslationListUtil = function(limit, offset) {
		var url = 'app/customer/list?limit=' + limit + '&offset=' + offset;
		$http.get(url).success(function(data) {
			console.log("Vignesh-------------------"+data);
			if (data.success == true) {
				$scope.pushTranslationListUtil(data);
				$scope.dataLoopCount++;
			} else {
				if ($scope.dataLoopCount == 0) {
					$scope.showEmptyLabel = true;
				}
				logger.logError("Error Please Try Again");
			}
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});
	};

	$scope.pushTranslationListUtil = function(data) {
		if (utilsService.isUndefinedOrNull(data.customerBean)) {
			if ($scope.dataLoopCount == 0) {
				$scope.showEmptyLabel = true;
			}
		} else {
			$scope.rowCollection = $scope.rowCollection.concat(data.customerBean);
			$scope.rowCollection1 = $scope.rowCollection1.concat(data.lloading);
			$scope.rowCollection2 = $scope.rowCollection2.concat(data.lportperformance);
			$scope.rowCollection3 = $scope.rowCollection3.concat(data.lpayment);
		}
	};

	$scope.getTranslationList = function() {
		$scope.dataLoopCount = 0;
		$scope.showEmptyLabel = false;
		$scope.offsetCount = 0;
		$scope.limitCount = 0;
		$scope.getTranslationListUtil($scope.limitCount, $scope.offsetCount);
	};

	$scope.getTranslationList();

});



