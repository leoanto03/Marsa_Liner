'use strict';
app.controller('exportlogCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, sharedProperties, $state, $controller) {
	$scope.dataLoopCount = 0;
	$scope.offsetCount = 0;
	$scope.limitCount = 1000;
	$scope.updatedData = [];
	$scope.rowCollection = [];
	$scope.displayedCollection = [];
	$scope.itemsByPage = 150;

	$scope.employeeList = [];
	$scope.formCodeList = [];
	$scope.userLog = {
		datefrom: '',
		dateTo: '',
		formname: '',
		empname: ''
	};
	/*
		$('#validFromDate').datetimepicker({
			format: 'DD/MM/YYYY',
			pickTime: false,
		})
		$('#validToDate').datetimepicker({
			format: 'DD/MM/YYYY',
			pickTime: false,
		})*/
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
	$scope.getEmployeeList = function() {
		$http.get('app/userlog/employeelist').success(function(response) {
			$scope.employeeList = response.employeeList;
			$scope.formCodeList = response.formCodeList;
		});
	};
	$scope.getEmployeeList();


	$scope.getList = function() {
		$scope.rowCollection = [];
		var url = 'app/exportlogdtl/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
		$http.post(url).success(function(data) {
			if (data.success == true) {
				$scope.pushTranslationListUtil(data);
				/*$scope.rowCollection = $scope.rowCollection.concat(data.lExportLogListBean);
				sharedProperties.setObject($scope.emptyObject);*/
			}
			else {

				$scope.showEmptyLabel = true;

				logger.logError("Error Please Try Again");
			}
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});
		$scope.offsetCount = $scope.offsetCount + $scope.limitCount;
	};

	$scope.getList();

	$scope.reset = function() {

		$scope.userLog = {
			dateFrom: '',
			dateTo: '',
			formname: '',
			empname: ''
		};
		$scope.getTranslationList();

	}

	$scope.search = function(userLog) {

		$http.post('app/exportlogdtl/searchQuoation', $scope.userLog).success(function(datas) {
			if (datas.lExportLogListBean != null && datas.lExportLogListBean.length > 0) {
				$scope.rowCollection = datas.lExportLogListBean;
			}
		}).error(function(datas) {
		});

	}

	$scope.getTranslationListUtil = function(limit, offset) {
		var url = 'app/exportlogdtl/list?limit=' + limit + '&offset=' + offset;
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

	$scope.pushTranslationListUtil = function(data) {
		if (utilsService.isUndefinedOrNull(data.lExportLogListBean)) {

			$scope.showEmptyLabel = true;

		} else {

			$scope.rowCollection = $scope.rowCollection.concat(data.lExportLogListBean);
            $scope.lExportLogListBean = data.lExportLogListBean;
		}
	};
	$scope.getTranslationList = function() {
		console.log('inside');
		$scope.showEmptyLabel = false;
		$scope.offsetCount = 0;
		$scope.limitCount = 1000;
		$scope.rowCollection = [];
		var start = new Date().getTime();
		var url = 'app/exportlogdtl/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
		$http.get(url).success(function(data) {
			if (data.success == true) {
				$scope.pushTranslationListUtil(data);
			} else {

				$scope.showEmptyLabel = true;

				logger.logError("Error Please Try Again");
			}
			var end = new Date().getTime();
			var time = end - start;
			console.log('Execution time: ' + time);
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});

		console.log($scope.userLog);
	};
	
	
	$scope.excel = function() {

		var objWholeData = {
			'lExportLogListBean': $scope.lExportLogListBean,

		};

		console.log("data");
		console.log(objWholeData);
		$http.post("app/exportlogdtl/generateExcel", objWholeData).success(function(response) {

			if (response) {
				;
				$("#customerExport").bind('click', function() {
				});
				$('#customerExport').simulateClick('click');
				logger.logSuccess("Exported successfully!");
			} else {
				logger.logError("Failed to export");
			}

		}).error(function(result) {
			logger.logError("Error Please Try Again");
		});
		$.fn.simulateClick = function() {
			return this.each(function() {
				if ('createEvent' in document) {
					var doc = this.ownerDocument, evt = doc.createEvent('MouseEvents');
					evt.initMouseEvent('click', true, true, doc.defaultView, 1, 0, 0, 0, 0, false, false, false, false, 0, null);
					this.dispatchEvent(evt);
				} else {
					this.click(); 
				}
			});
		}



	}

});
