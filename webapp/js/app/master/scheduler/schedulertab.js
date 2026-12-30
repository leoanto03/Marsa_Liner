
'use strict';
app.controller('schedulertab', function($scope, $rootScope, $http, $location, logger, utilsService,$state,sharedProperties,$window) {

    
	$scope.dataLoopCount = 0;
	$scope.offsetCount = 0;
	$scope.limitCount = 1000;
	$scope.updatedData = [];
	$scope.rowCollection = [];
	$scope.displayedCollection = [];
	$scope.rowCollection1 = [];
	$scope.displayedCollection1 = [];
	$scope.rowCollection2 = [];
	$scope.displayedCollectio2 = [];
	$scope.rowCollection3 = [];
	$scope.displayedCollection3 = [];
	$scope.itemsByPage = 150;


	$scope.getTranslationListUtil = function(limit, offset) {
		var url = 'app/schedulertab/list?limit=' + limit + '&offset=' + offset;
		$http.get(url).success(function(data) {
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



	$scope.create = function() {

		 $location.path('/schedulertab');
	    };


	$scope.pushTranslationListUtil = function(data) {
		if (utilsService.isUndefinedOrNull(data.lschedulertabBean)) {
			if ($scope.dataLoopCount == 0) {
				$scope.showEmptyLabel = true;
			}
		}
		 
		 else {
			$scope.rowCollection = $scope.rowCollection.concat(data.lschedulertabBean);
			$scope.rowCollection1 = $scope.rowCollection1.concat(data.lschedulertab2Bean);
			$scope.rowCollection2 = $scope.rowCollection2.concat(data.lschedulertab3Bean);
			$scope.rowCollection3 = $scope.rowCollection3.concat(data.lschedulertab4Bean);
			$scope.offsetCount = $scope.offsetCount + $scope.limitCount;

			/*$scope.getTranslationListUtil($scope.limitCount, $scope.offsetCount);
			console.log($scope.rowCollection);*/
		}
	};

	$scope.getTranslationList = function() {
		$scope.dataLoopCount = 0;
		$scope.showEmptyLabel = false;
		$scope.offsetCount = 0;
		$scope.limitCount = 1000;
		$scope.rowCollection = [];
		$scope.getTranslationListUtil($scope.limitCount, $scope.offsetCount);
	};

	$scope.getTranslationList();

	});

