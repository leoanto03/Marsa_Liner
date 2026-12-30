'use strict';

app.controller('NoonReportController', function($scope, $timeout, $state,
		$http, ngDialog, logger, $location, $controller, $injector,
		sharedProperties, toaster, $rootScope, $stateParams, $filter,
		validationService) {

	$scope.reportData = {
		hdr : {},
		runningHrsList : [],
		purifierList : [],
		consumptionList : []
	};

	$scope.id = $state.params.id;

	$scope.loadReportData = function(reportId) {

		$http({
			method : 'post',
			url : 'btl/Reports/Noonreportedit',
			params : {
				id : $scope.id
			}
		}).success(function(data) {
			$scope.reportData=data;

		}).error(function() {

			logger.logError("Failed to fetch Edit data.");
		});

	};
	
	$scope.loadReportData();
	
	 $scope.cancel = function() {
	        $location.path("/dailysalesRpt/noonReportlist");
	    };

});