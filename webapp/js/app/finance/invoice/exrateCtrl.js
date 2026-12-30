'use strict';
app.controller('exrateCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, sharedProperties, $state, $controller) {
	$scope.dataLoopCount = 0;
	$scope.offsetCount = 0;
	$scope.limitCount = 1000;
	$scope.updatedData = [];
	$scope.rowCollection = [];
	$scope.displayedCollection = [];
	$scope.itemsByPage = 150;


	$scope.excData = {
		dfID: '',
		quotation: '',
		voyage: '',
		examount: '',
		remarks: ''
	}

	//** ********Add,Edit and Delete******** *//*
	$scope.add = function() {
		$scope.isAdd = true;
		$location.path("/exrate/exrateAdd");

	};

	$scope.view = function(dfID) {
		$location.path("/exrate/exrateQuotView/" + dfID);
	}

	$scope.editRow = function(dfID, index) {
		// $scope.isAdd  = false;
		$location.path("/exrate/exrateEdit/" + dfID);
	};

	$scope.emptyObject = {};

	$scope.getList = function() {
		$scope.rowCollection = [];
		var url = 'app/invoice/exrate/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
		$http.post(url).success(function(data) {
			if (data.success == true) {
				$scope.rowCollection = $scope.rowCollection.concat(data.lExRateListBean);
				//$scope.approvelist = data.lExRateListBean;
				sharedProperties.setObject($scope.emptyObject);
			}
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});
		$scope.offsetCount = $scope.offsetCount + $scope.limitCount;
	};

	$scope.getList();

	$scope.deleteRow = function(dfID, index) {
		ngDialog.openConfirm().then(function() {
			var myURL = 'app/invoice/exrate/delete';
			$http({
				method: 'post',
				url: myURL,
				data: dfID,
			}).success(function(data) {
				if (data == true) {
					var tableData = $scope.rowCollection;
					$scope.rowCollection.splice(index, 1);
					logger.logSuccess("deleted successfully");
					$state.reload();
				} else {
					logger.logError("You Can't Delete this Record, Related Data Exist");
				}
			}).error(function(data) {

				logger.logSuccess("Error in Delete!");
			});
		});

	};

	$scope.appRove = function(dfID) {
		$scope.excData.dfID = dfID
		ngDialog.open({
			template: 'approveDetails',
			scope: $scope
		});
		$scope.approvesave = function() {
			$http.post('app/invoice/exrate/approveupdate', $scope.excData).success(function(result) {
				if (result.success == true) {
					logger.logSuccess("Approved Successfully");
					ngDialog.close();
					$scope.getList();
					$location.path("/exrate/exrateview");
				} else {
					logger.logError("Approved Not Successfully !");
				}
			}).error(function(data) {
				console.log("data" + data);
			});

		}

	}
	$scope.closeDialog = function() {
		ngDialog.close();

	};
	$scope.showhide = false;
	$scope.reJect = function(dfID) {
		$scope.excData.dfID = dfID
		ngDialog.open({
			template: 'rejectDetails',
			scope: $scope
		});
		$scope.rejectsave = function() {
			$http.post('app/invoice/exrate/rejectupdate', $scope.excData).success(function(result) {
				if (result.success == true) {

					logger.logSuccess("Rejected Successfully!");
					ngDialog.close();
					$scope.getList();
					$location.path("/exrate/exrateview");

				} else {
					logger.logError("Rejected Not Successfully !");
				}
			}).error(function(data) {
				console.log("data" + data);
			});

		}
	}
	$scope.closeDialog = function() {
		ngDialog.close();

	};







});
