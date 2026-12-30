'use strict';
app.controller('myrinvoiceInvoiceCtrl', function($scope, $stateParams, $controller, $window, $rootScope, $location, $http, logger, $log,
	ngDialog, $modal, utilsService, $state) {

	$scope.dataLoopCount = 0;
	$scope.from = 0;
	$scope.to = 100;
	$scope.rowCollection = [];
	$scope.displayedCollection = [];
	$scope.GeneralInvoiceList = [];
	$scope.itemsByPage = 150;
	$scope.offsetCount = 0;
	$scope.limitCount = 1000;
	$scope.chkvoyage = true;

	$scope.getMyrList = function() {


		var url = 'app/generalinvoice/eInvoiceList?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount + '&formCode=' + $('#form_code_id').val();
		$http.get(url).success(function(data) {

			if (data.success == true) {
				$scope.rowCollection = $scope.rowCollection.concat(data.lEInvoiceList);

			}
		});
	};
	$scope.getMyrList();

	$scope.cancel = function() {
		$state.go('app.finance.invoice.generalinvoice');
	};

	$scope.view = function(invoiceNo) {
		$location.path('/invoice/generalinvoice/view/' + invoiceNo);
	}
	$scope.submitInvoice = function(invoiceNo, index, $event) {
		var button = angular.element($event.currentTarget);
		button.attr('disabled', true);
		var url = 'app/generalinvoice/submitinvoice?invoiceNo=' + invoiceNo;
		$http.get(url).success(function(result) {
			if (result.success == true) {
				logger.logSuccess(result.message);
				window.location.reload();
			} else {
				logger.logError(result.message);
				button.attr('disabled', false);
			}
		}).error(function(data) {
			logger.logError("Error Please Try Again");
			button.attr('disabled', false);
		});

	};

	$scope.cancelInvoice = function(uuid, index, $event) {
		var button = angular.element($event.currentTarget);
		button.attr('disabled', true);
		var url = 'app/generalinvoice/cancelInvoice?uuid=' + uuid;
		$http.get(url).success(function(result) {
			if (result.success == true) {
				logger.logSuccess(result.message);
				window.location.reload();
			} else {
				logger.logError(result.message);
				button.attr('disabled', false);
			}
		}).error(function(data) {
			logger.logError("Error Please Try Again");
			button.attr('disabled', false);
		});

	};
	
	
	
	$scope.submitInvoiceProd = function(invoiceNo, index, $event) {
		var button = angular.element($event.currentTarget);
		button.attr('disabled', true);
		var url = 'app/generalinvoice/submitinvoiceProd?invoiceNo=' + invoiceNo;
		$http.get(url).success(function(result) {
			if (result.success == true) {
				logger.logSuccess(result.message);
				window.location.reload();
			} else {
				logger.logError(result.message);
				button.attr('disabled', false);
			}
		}).error(function(data) {
			logger.logError("Error Please Try Again");
			button.attr('disabled', false);
		});

	};

	$scope.cancelInvoiceProd = function(uuid, index, $event) {
		var button = angular.element($event.currentTarget);
		button.attr('disabled', true);
		var url = 'app/generalinvoice/cancelInvoiceProd?uuid=' + uuid;
		$http.get(url).success(function(result) {
			if (result.success == true) {
				logger.logSuccess(result.message);
				window.location.reload();
			} else {
				logger.logError(result.message);
				button.attr('disabled', false);
			}
		}).error(function(data) {
			logger.logError("Error Please Try Again");
			button.attr('disabled', false);
		});

	};


});
