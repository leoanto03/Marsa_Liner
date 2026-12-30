'use strict';

app.controller('NoonReportListCtrl', function($scope, $timeout, $state, $http,
		ngDialog, logger, $location, $controller, $injector, sharedProperties,
		toaster, $rootScope, $stateParams, $filter, validationService) {

	$scope.rowCollection = [];
	$scope.displayedCollection = [];
	$scope.vesselList = [];

	// The export writes one sheet per reported day, so a very wide range makes an
	// unwieldy workbook. A quarter is the practical ceiling.
	var MAX_EXPORT_DAYS = 92;

	$scope.noonFilter = {
		fromDate : '',
		toDate : '',
		vesselCode : ''
	};

	$scope.scheduleVoyage = {

		noonReportEntryId : '',
		vessel : '',
		latitude : '',
		date : '',
		etaDate : '',
		avgSpeed : ''

	};

	//    $scope.add = function() {
	//	    $state.go('app.reports.noonRptAdd');
	//	};
	//
	//    $scope.edit = function(id) {
	//    	$state.go('app.reports.noonRptEdit', { id: id });
	//
	//    };

	$scope.getVesselList = function() {

		$http.get('btl/Reports/NoonVesselList').success(function(response) {
			$scope.vesselList = (response && response.list) ? response.list : [];
		});
	};

	$scope.getlist = function() {
		$scope.rowCollection = [];

		var url = 'btl/Reports/Noonlist';

		$http.get(url, {
			params : {
				fromDate : $scope.noonFilter.fromDate,
				toDate : $scope.noonFilter.toDate,
				vesselCode : $scope.noonFilter.vesselCode
			}
		}).success(function(response) {
			var data = response.list;

			if (data && data.length > 0) {
				$scope.rowCollection = data;
			} else {
				$scope.rowCollection = [];
				logger.logError("Data not found.");
			}
		});
	};

	$scope.resetFilter = function() {
		$scope.noonFilter.fromDate = '';
		$scope.noonFilter.toDate = '';
		$scope.noonFilter.vesselCode = '';
		$scope.getlist();
	};

	/** dd/mm/yyyy -> Date, so the range can be validated before posting. */
	var parseDate = function(value) {
		if (!value) {
			return null;
		}
		var parts = value.split('/');
		if (parts.length !== 3) {
			return null;
		}
		var date = new Date(parseInt(parts[2], 10), parseInt(parts[1], 10) - 1,
				parseInt(parts[0], 10));
		return isNaN(date.getTime()) ? null : date;
	};

	/** Both range exports share the same range rules; only the wording differs. */
	var rangeIsValid = function(perDayNote) {

		var from = parseDate($scope.noonFilter.fromDate);
		var to = parseDate($scope.noonFilter.toDate);

		if (!from || !to) {
			logger.logError("Please select both From Date and To Date to export.");
			return false;
		}
		if (to < from) {
			logger.logError("To Date cannot be earlier than From Date.");
			return false;
		}

		var days = Math.round((to - from) / 86400000) + 1;
		if (days > MAX_EXPORT_DAYS) {
			logger.logError("Please select a period of " + MAX_EXPORT_DAYS
					+ " days or less - the export " + perDayNote + ".");
			return false;
		}
		return true;
	};

	var rangeParams = function() {
		return {
			fromDate : $scope.noonFilter.fromDate,
			toDate : $scope.noonFilter.toDate,
			vesselCode : $scope.noonFilter.vesselCode
		};
	};

	/** Ships' noon report format - one sheet per day. */
	$scope.exportExcel = function() {
		if (!rangeIsValid("writes one sheet per day")) {
			return;
		}
		download('btl/Reports/exportNoonReportExcel', rangeParams());
	};

	/** Day-over-day comparison - one tab per vessel, one column per day. */
	$scope.exportComparison = function() {
		if (!rangeIsValid("uses one column per day")) {
			return;
		}
		download('btl/Reports/exportNoonReportComparisonExcel', rangeParams());
	};

	/** One day, straight off its list row. */
	$scope.exportDay = function(noonReportEntryId) {
		download('btl/Reports/exportNoonReportDayExcel', {
			entryId : noonReportEntryId
		});
	};

	var download = function(url, params) {

		$(".LoadingIndicator").show();

		$http.post(url, null, {
			params : params
		}).success(function(data) {
			$(".LoadingIndicator").hide();
			if (data.success && data.filePath) {
				window.location.href = 'assets/excelDocument/' + data.filePath;
				logger.logSuccess("Excel exported successfully.");
			} else {
				logger.logError(data.message || "Failed to generate Excel.");
			}
		}).error(function() {
			$(".LoadingIndicator").hide();
			logger.logError("Server error occurred during export.");
		});
	};

	$scope.getVesselList();
	$scope.getlist();

	//view
	$scope.viewVoyage = function(empId) {

		$location.url('/dailysalesRpt/noonRptview/' + empId);
	}

});
