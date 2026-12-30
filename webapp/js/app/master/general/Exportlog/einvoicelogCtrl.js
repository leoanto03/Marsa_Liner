'use strict';
app.controller('einvoiceLogCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, sharedProperties, $state, $controller) {
	$scope.dataLoopCount = 0;
	$scope.offsetCount = 0;
	$scope.limitCount = 1000;
	$scope.updatedData = [];
	$scope.rowCollection = [];
	$scope.displayedCollection = [];
	$scope.itemsByPage = 150;


	$scope.trigger = function() {
		$http.post('app/einvoice/getDocumentDetailsAPIService').success(function(data) {
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});

	}

	/*$scope.getVoyageSyncLogListUtil = function(limit, offset) {
		var url = 'app/VoyageSyncLog/list?limit=' + limit + '&offset=' + offset;
		$http.get(url).success(function(data) {
			if (data.success == true) {
				$scope.pushVoyageSyncLogListUtil(data);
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

	$scope.pushVoyageSyncLogListUtil = function(data) {
		if (utilsService.isUndefinedOrNull(data.voyageSyncLogListBean)) {
			if ($scope.dataLoopCount == 0) {
				$scope.showEmptyLabel = true;
			}
		} else {
			$scope.rowCollection = $scope.rowCollection.concat(data.voyageSyncLogListBean);
			sharedProperties.setObject($scope.emptyObject);
		}
	};

	$scope.getVoyageSyncLog = function() {
		$scope.dataLoopCount = 0;
		$scope.showEmptyLabel = false;
		$scope.offsetCount = 0;
		$scope.limitCount = 1000;
		$scope.rowCollection = [];
		$scope.getVoyageSyncLogListUtil($scope.limitCount, $scope.offsetCount);
	};
	$scope.getVoyageSyncLog();


	$scope.DiscriptionDetails = function(logid) {
		ngDialog.close();
		ngDialog.open({
			template: 'description',
			scope: $scope
		});

		var url = 'app/VoyageSyncLog/discription?logid=' + logid;
		$http.get(url).success(function(data) {
			$scope.popupDescription = data.description;
		});
	}*/

	$scope.closeDialog = function() {
		ngDialog.close();
	};

});

