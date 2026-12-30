'use strict';
app.controller('vendorMasterController', function($scope, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window, ngDialog) {

	$scope.rowCollection = [];
	$scope.emptyObject = {};
	$scope.itemsByPage = 150;
	$scope.showExcel = true;

	//    $scope.pageCounters = [14, 16, 17, 18, 150, 500, 1000 ];
	//    $scope.itemsByPage = 150;

	$scope.add = function() {
		$state.go('app.finance.controlscreen.vendormasteradd');
	}


	$scope.getCharterhireList = function() {

		$http.get('app/vendorMaster/list').success(function(data) {
			console.log("list data")
			console.log(data)
			$scope.rowCollection = data;
			console.log($scope.rowCollection);
			sharedProperties.setObject($scope.emptyObject);
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});
	};

	$scope.getCharterhireList();


	$scope.editVendorMaster = function(vendorCode) {
		$location.path('/controlscreen/vendorMasterEdit/' + vendorCode);
	}

	/**
	 * Delete Row
	 */

	$scope.deleteRow = function(vendorCode) {
		debugger;
		ngDialog.openConfirm().then(function() {
			var myURL = 'app/vendorMaster/delete?vendorCode=' + vendorCode;
			$http({
				method: 'post',
				url: myURL,
				data: "",
			}).success(function(data) {
				if (data == true) {
					logger.logSuccess("deleted successfully");
					$state.reload();
				} else {
					logger.logError("Error in deleting Record!");
				}
			}).error(function(data) {
				logger.logSuccess("Error in Delete!");
			});
		});

	};


	$scope.view = function(objvendorMaster) {


		console.log("from view data")
		console.log(objvendorMaster)
		sharedProperties.setObject(objvendorMaster);
		$state.go('app.finance.controlscreen.vendormasterview');


	}
	/**
	generateExcel
	 */

	$scope.excel = function() {


		console.log("rowCollection");
		var objWholeData = {
			'lVendorMasterExcel': $scope.rowCollection

		};
		$http.post("app/vendorMaster/generateExcel", objWholeData).success(function(response) {


			$('#exportXl').append('<a id="tbExcelExport" stype="display:none" href=filePath'+response.fileName+' download="VendorMasterTable.xlsx"></a>');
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
					this.click();
				}
		});
	}
}

  $scope.syncVendor = function(vendorCode, index) {
		var url = 'app/gfsIntegration/vendorMasterSync?vendorCode=' + vendorCode;
		$http.get(url).success(function(result) {
			if (result.success == true) {
				logger.logSuccess(result.message);
			} else {
				logger.logError(result.message);
			}
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});

	};


   
   
});
