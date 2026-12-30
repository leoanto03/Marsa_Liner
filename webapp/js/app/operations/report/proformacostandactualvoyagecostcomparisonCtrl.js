'use strict';
app.controller('proformacostandactualvoyagecostcomparisonCtrl', function($scope, $timeout, $rootScope, $http,
	logger, $log, ngDialog, $modal, $location, $filter) {

	$scope.hideUploadIcon = true;
	$scope.hideAddIcon = true;
	$scope.hideEditIcon = true;

	$('#tdr_fromDate').datetimepicker({
		format: 'DD/MM/YYYY',
		pickTime: false
	});


	$('#tdr_toDate').datetimepicker({
		format: 'DD/MM/YYYY',
		pickTime: false
	});


	$scope.proformaReport = {

		fromDate: '',
		toDate: '',
	}


	$scope.exportExcel = function(proformaReport) {

		console.log("Check 0 ");
		console.log(proformaReport);

		var temperr = '';

		$scope.proformaReport.fromDate = $('#fromDate').val();
		$scope.proformaReport.toDate = $('#toDate').val();




		if (($scope.proformaReport.toDate == '' || $scope.proformaReport.fromDate == '')) {
			temperr = 'Please select Valid Date Range!';
		}

		let fromDateObj = new Date($scope.proformaReport.fromDate);
		let toDateObj = new Date($scope.proformaReport.toDate);

		if (fromDateObj > toDateObj) {
			temperr = temperr + '--' + ' FromDate should be less than toDate';
		}

		if (temperr == '') {

			$http.post('app/proformaReport/ExportExcel', $scope.proformaReport).success(function(data) {
				if (data) {


					$timeout(function() {
						$("#proformaExport").bind('click', function() {
						});
						$('#proformaExport').simulateClick('click');
					}, 200);

					logger.logSuccess("Exported successfully!");

				} else {
					logger.logSuccess("Failed to export");
				}

			}).error(function(data) {
				logger.logError("Error Please Try Again");
			});

		} else {
			logger.logError(temperr);
		}
	}


	$.fn.simulateClick = function() {
		return this.each(function() {
			if ('createEvent' in document) {
				var doc = this.ownerDocument, evt = doc.createEvent('MouseEvents');
				evt.initMouseEvent('click', true, true, doc.defaultView, 1, 0, 0, 0, 0, false, false, false, false, 0, null);
				this.dispatchEvent(evt);
			} else {
				this.click(); // IE
			}
		});
	}

});

