'use strict';

/*
 * Invoice Reason Check (Finance > Invoice).
 * Pick a BL + a Quotation, then show why the BL is / is not invoiceable.
 * Backend: InvoiceReasonCheckController (@RequestMapping "invoiceReasonCheck").
 */
app.factory('INVOICEREASONCHECK', function($http, $q, logger) {
	var INVOICEREASONCHECK = new Object();

	INVOICEREASONCHECK.getBlList = function() {
		var defer = $q.defer();
		$http.post('invoiceReasonCheck/listBl').success(function(data) {
			defer.resolve(data.lBlList);
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});
		return defer.promise;
	};

	INVOICEREASONCHECK.getQuotationList = function(blNo) {
		var defer = $q.defer();
		$http.post('invoiceReasonCheck/listQuotation?blNo=' + blNo).success(function(data) {
			defer.resolve(data.lQuotationList);
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});
		return defer.promise;
	};

	INVOICEREASONCHECK.findReason = function(reasonData) {
		var defer = $q.defer();
		$http.post('invoiceReasonCheck/findReason', reasonData).success(function(data) {
			defer.resolve(data);
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});
		return defer.promise;
	};

	return INVOICEREASONCHECK;
});

app.controller('invoiceReasonCheckController', function($scope, $rootScope, $http, logger, INVOICEREASONCHECK) {

	$scope.reasonData = {
		blNo : '',
		quotationNo : ''
	};
	$scope.blList = [];
	$scope.quotationList = [];
	$scope.result = null;

	// BL dropdown on init
	INVOICEREASONCHECK.getBlList().then(function(data) {
		$scope.blList = data;
	});

	// Quotation dropdown follows the chosen BL
	$scope.$watch('reasonData.blNo', function(newValue, oldValue) {
		$scope.reasonData.quotationNo = '';
		$scope.quotationList = [];
		$scope.result = null;
		if (newValue != null && newValue !== '') {
			INVOICEREASONCHECK.getQuotationList(newValue).then(function(data) {
				$scope.quotationList = data;
			});
		}
	});

	$scope.findReason = function() {
		if ($scope.reasonData.blNo == null || $scope.reasonData.blNo === '') {
			logger.logError("Please select a BL");
			return;
		}
		if ($scope.reasonData.quotationNo == null || $scope.reasonData.quotationNo === '') {
			logger.logError("Please select a Quotation");
			return;
		}
		INVOICEREASONCHECK.findReason($scope.reasonData).then(function(data) {
			$scope.result = data;
		});
	};

	$scope.reset = function() {
		$scope.reasonData = {
			blNo : '',
			quotationNo : ''
		};
		$scope.blList = [];
		$scope.quotationList = [];
		$scope.result = null;
		INVOICEREASONCHECK.getBlList().then(function(data) {
			$scope.blList = data;
		});
	};
});
