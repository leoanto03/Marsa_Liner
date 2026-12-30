'use strict';
app.controller('weeklyPerformanceUtilizationCtrl', function($scope, $rootScope, $http, $location, logger, ngDialog, utilsService, $state, sharedProperties, $window, $stateParams) {

	$scope.rowCollection = [];
	$scope.weeklyPerformanUtilRpt = {
		companyCode: 'C0000',
		year: '',
		week: ''
	}
	var d = new Date();
	var currentYear = d.getFullYear();
	$scope.getDropdownvalue = function() {
		console.log("company");
		$http.post('app/dashboard/getUserObj').success(function(datas) {
			$scope.companyCode = datas.companyCode;
			$scope.companyCountry = datas.companyCountry;
			if ($scope.companyCode == 'C0001') {
				$http.get('app/weekReport/getCompany').success(function(datas) {
					console.log("company list");
					console.log(datas);
					$scope.companyList = datas.lWeeklyPerformanceBean;
				}).error(function(data) {
				});
			} else {
				var data = { id: $scope.companyCode, text: $scope.companyCountry };
				$scope.companyList = [];
				$scope.companyList.push(data);
				$scope.weeklyPerformanceReport.companyCode = datas.companyCode;
			}
		}).error(function(data) {
		});


		$http.get('app/weekReport/getYear').success(function(datas) {
			console.log("year list");
			console.log(datas);
			$scope.yearList = datas.yearList;

			$scope.weeklyPerformanUtilRpt.year = currentYear + '';
		}).error(function(data) {
		});

		$scope.weekList = [];
		for (var i = 1; i <= 53; i++) {
			var week = {};
			if (i < 10) {
				week.id = '0' + i;
			} else {
				week.id = '' + i;
			}
			week.text = '' + i;
			$scope.weekList.push(week);
		}
		console.log($scope.weekList);
	}
	$scope.getDropdownvalue();
	$scope.viewWeekReportUtil = function() {
		$state.go('app.operations.vesselreport.weeklyperformaceViewutilization', {
			companyCode: $scope.weeklyPerformanUtilRpt.companyCode,
			week: $scope.weeklyPerformanUtilRpt.week,
			year: $scope.weeklyPerformanUtilRpt.year,

		});
	}

	$scope.excelutilizationReport = function() {
		if ($scope.weeklyPerformanUtilRpt.year != '' && $scope.weeklyPerformanUtilRpt.year != undefined) {
			if ($scope.weeklyPerformanUtilRpt.week != '' && $scope.weeklyPerformanUtilRpt.week != undefined) {
				$('.LoadingIndicator').show();
				$scope.weeklyPerformanceReport1 = {};
				$scope.weeklyPerformanceReport1 = angular.copy($scope.weeklyPerformanUtilRpt);

				$scope.wprFilePath = "filePath/WeeklyPerformanceUtilization-" + $scope.weeklyPerformanceReport1.week + ".xls";
				$scope.wprFileName = "WeeklyPerformanceUtilization-" + $scope.weeklyPerformanceReport1.week + ".xls";

				var url = 'app/weekReportUtilization/viewExcel';
				$http.post('app/weekReportUtilization/viewExcel', $scope.weeklyPerformanceReport1).success(function(data) {
					if (data.success == true) {
						logger.logSuccess("Report Exported successfully!");
						$('.LoadingIndicator').hide();
						$('#divLikId').append('<a id="wprExcelExport" stype="display:none" href="filePath/WeeklyPerformanceUtilization-01.xls" download="WeeklyPerformanceUtilization-01.xls"></a>');
						$("#wprExcelExport").bind('click', function() {
						});
						$('#wprExcelExport').simulateClick('click');
					}
				}).error(function(data) {
					logger.logError("Error Please Try Again");
				});

			}
			else {
				logger.logError("Please select the Week!");
			}
		} else {
			logger.logError("Please select the Year!");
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

