'use strict';
app.controller('currencyController', function($scope, ngDialog, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window) {

	$scope.emptyobject = {};
    $scope.showExcel = true;
	$scope.dataLoopCount = 0;
	$scope.offsetCount = 0;
	$scope.limitCount = 1000;
	$scope.updatedData = [];
	$scope.rowCollection = [];
	$scope.displayedCollection = [];
	$scope.itemsByPage = 150;
	$scope.emptyObject = {};
	// $scope.pageCounters = [ 10, 16, 17, 18, 150, 500, 1000 ];


	$scope.add = function() {
		$state.go('app.finance.controlscreen.currency.add');
	};

	$scope.getTranslationList = function() {
		var url = 'app/currency/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
		$http.get(url).success(function(data) {
			if (data.success == true && !utilsService.isUndefinedOrNull(data.lCurrencyBean)) {
				$scope.rowCollection = $scope.rowCollection.concat(data.lCurrencyBean);
				sharedProperties.setObject($scope.emptyobject);
			}
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});
		$scope.offsetCount = $scope.offsetCount + $scope.limitCount;
		sharedProperties.setObject($scope.emptyObject);
	};

	$scope.getTranslationList();

	// remove to the real data holder
	$scope.deleteRow = function(currencyCode, index) {
		ngDialog.openConfirm().then(function() {
			var myURL = 'app/currency/delete';
			$http({
				method: 'post',
				url: myURL,
				data: currencyCode,
			}).success(function(data) {
				if (data == true) {
					var tableData = $scope.rowCollection;
					$scope.rowCollection.splice(index, 1);
					logger.logSuccess("Currency Master Deleted Successfully");
					$state.reload();
				} else {
					logger.logError("Error in Deleting Currency Master!");
				}
			}).error(function(data) {
				logger.logSuccess("Error in Currency Master!");
			});
			console.log('Modal promise resolved. Value: ');
		}, function(reason) {
			console.log('Modal promise rejected. Reason: ', reason);
		});

	};

	/* *//**
			 * Delete Row
			 */
	/*
	 * $scope.deleteRow = function(currencyCode) {
	 * 
	 * var deleteCurrency = $window.confirm('Are you sure you want to delete?');
	 * 
	 * if (deleteCurrency == true) { var url =
	 * 'app/currency/delete?currencyCode=' + currencyCode;
	 * $http.get(url).success(function(result) { if (result == true) {
	 * logger.logSuccess("Deleted successfully"); $state.reload(); } else {
	 * logger.logError("Not Deleted "); } }).error(function(result) {
	 * logger.logError("Error Please Try Again"); }); } else { $state.reload(); } };
	 */
	// Redirecting Page For Edit Functionality
	$scope.editRow = function(currencyData) {
		sharedProperties.setObject(currencyData);
		$scope.add();
	};

	$scope.view = function(currencyData) {
		sharedProperties.setObject(currencyData);
		$state.go('app.finance.controlscreen.currency.view');
	};
	
	$scope.excel = function() {
		$http.post("app/currency/generateExcel").success(function(response) {



			$('#exportXl').append('<a id="tbExcelExport" stype="display:none" href="filePath/Currency_Master.xlsx" download="Currency_Master.xlsx"></a>');
			$("#tbExcelExport").bind('click', function() {
			});
			$('#tbExcelExport').simulateClick('click');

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
					this.click(); // IE
				}
			});
		}
	}

});
