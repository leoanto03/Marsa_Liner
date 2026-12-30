'use strict';
app.controller('eCreditNoteCtrl', function($scope, $stateParams, $controller, $window, $rootScope, $location, $http, logger, $log,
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


		var url = 'app/creditNote/cnlistEinvoice?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount + '&formCode='+$('#form_code_id').val();
		$http.get(url).success(function(data) {

			if (data.success == true) {
				$scope.rowCollection = $scope.rowCollection.concat(data.lCreditNoteBean);

			}
		});
	};
	$scope.getMyrList();

	$scope.cancel = function() {
		$state.go('app.finance.invoice.generalinvoice');
	};


	$scope.submitInvoice = function(creditNoteCode, index, $event) {
		var button = angular.element($event.currentTarget);
		button.attr('disabled', true);
		var url = 'app/creditNote/submitCNPreProd?creditNoteCode=' + creditNoteCode;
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
		var url = 'app/creditNote/cancelCNPreProd?uuid=' + uuid;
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
	
	
	
	$scope.submitInvoiceProd = function(creditNoteCode, index, $event) {
		var button = angular.element($event.currentTarget);
		button.attr('disabled', true);
		var url = 'app/creditNote/submitCNProd?creditNoteCode=' + creditNoteCode;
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
		var url = 'app/creditNote/cancelCNProd?uuid=' + uuid;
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
