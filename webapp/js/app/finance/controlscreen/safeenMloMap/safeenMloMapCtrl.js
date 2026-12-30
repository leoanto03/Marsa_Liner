/**
 * list page
 */
app.controller('safeenMloMapListCtrl', function($scope, $controller, $window, $rootScope, $location, $http, logger, $log,
	ngDialog, $modal, utilsService, $state) {

	$scope.rowCollection = [];

	$scope.getPayerMappingListUtil = function(limit, offset) {
		var start = new Date().getTime();

		var url = 'app/safeenmlomap/getList';
		$http.get(url).success(function(data) {

			if (data.success == true) {
				$scope.rowCollection = $scope.rowCollection.concat(data.lSafeenMloMappingBean);
				$scope.dataLoopCount++;
			} else {
				if ($scope.dataLoopCount == 0) {
					$scope.showEmptyLabel = true;
				}
				logger.logError("Error Please Try Again");
			}
			var end = new Date().getTime();
			var time = end - start;
			console.log('Execution time: ' + time);

		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});

	};

	$scope.getPayerMappingListUtil();

	$scope.add = function() {
		$state.go('app.finance.controlscreen.safeenmlomapping.add');
	};

});
;

app.controller('SafeenMloMapAddCtrl', function($scope, $controller, $window, $filter, $rootScope, $location, $http, logger, $log, ngDialog, $modal,
	utilsService, sharedProperties, $state, $injector, $timeout, $stateParams, validationService, toaster) {

	$scope.safMloMap = {
		gfscust: '',
		gfscustName: '',
		gfsaccCode: '',
		gfscustAddress: '',
		gfscustGst: '',
		safcust: '',
		safcustName: '',
		safaccCode: '',
		safcustAddress: '',
		safcustGst: ''
	}


	$scope.customerList = [];
	$scope.SafeenList = [];

	$scope.getDropdownData = function() {
		$http.get('app/safeenmlomap/getMloList').success(function(data) {
			$scope.customerList = data.gfsList;
			$scope.SafeenList = data.safeenList;
		}).error(function(data) {
		});
	}

	$scope.getDropdownData();

	$scope.save = function() {
		if (($scope.safMloMap.gfscust != undefined && $scope.safMloMap.gfscust != null && $scope.safMloMap.gfscust != '')
			&& ($scope.safMloMap.safcust != undefined && $scope.safMloMap.safcust != null && $scope.safMloMap.safcust != '')) {
			$http.post('app/safeenmlomap/save', $scope.safMloMap).success(function(result) {

				if (result.success) {
					logger.logSuccess("Saved successfully!");
					$location.path('/controlscreen/safeenmlomapping/list');

				} else {
					if (result.message != '') {
						logger.logError(result.message);
					} else {
						logger.logError("Error in Save!");
					}
				}
			}).error(function(result) {
				console.log("data" + result);
			});

		} else {
			logger.logError("Please select Customers!");
		}
	};


	$scope.$watch('safMloMap.gfscust', function(newValue, oldValue) {
		if (newValue != '' && newValue != null) {
			for (var i = 0; i < $scope.customerList.length; i++) {
				if ($scope.customerList[i].gfscust == newValue) {
					$scope.safMloMap.gfscustAddress = $scope.customerList[i].gfscustAddress;
					$scope.safMloMap.gfscustName = $scope.customerList[i].gfscustName;
					$scope.safMloMap.gfscustGst = $scope.customerList[i].gfscustGst;
					$scope.safMloMap.gfsaccCode = $scope.customerList[i].gfsaccCode;
				}
			}
		}
	});


	$scope.$watch('safMloMap.safcust', function(newValue, oldValue) {
		if (newValue != '' && newValue != null) {
			for (var i = 0; i < $scope.SafeenList.length; i++) {
				if ($scope.SafeenList[i].safcust == newValue) {
					$scope.safMloMap.safcustName = $scope.SafeenList[i].safcustName;
					$scope.safMloMap.safaccCode = $scope.SafeenList[i].safaccCode;
					$scope.safMloMap.safcustAddress = $scope.SafeenList[i].safcustAddress;
					$scope.safMloMap.safcustGst = $scope.SafeenList[i].safcustGst;
				}
			}
		}
	});


	$scope.cancel = function() {
		$state.go('app.finance.controlscreen.safeenmlomapping');
	};

});
