'use strict';
app.controller('portISOListCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, sharedProperties, $state, $controller) {
	$scope.dataLoopCount = 0;
	$scope.offsetCount = 0;
	$scope.limitCount = 1000;
	$scope.updatedData = [];
	$scope.rowCollection = [];
	$scope.displayedCollection = [];
	$scope.itemsByPage = 150;
	$scope.rowCollectionlist = [];

	//** ********Add,Edit and Delete******** *//*
	$scope.add = function() {
		$scope.isAdd = true;
		$location.path("/portiso/add");

	};

	$scope.PortWiseData = {
		typeOfCustGrp: 'C'

	}

	$scope.getList = function() {
		$scope.rowCollection = [];
		var url = 'app/portiso/gettwoportlist?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
		$http.post(url).success(function(data) {
			if (data.success == true) {
				$scope.rowCollection = $scope.rowCollection.concat(data.getTwoPortIsoBean);

				sharedProperties.setObject($scope.emptyObject);
			}
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});
		$scope.offsetCount = $scope.offsetCount + $scope.limitCount;
	};
	$scope.getList();

	$scope.getlist = function() {

		$scope.rowCollectionlist = [];
		var url = 'app/portiso/getportlist?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
		$http.post(url).success(function(data) {
			if (data.success == true) {
				$scope.rowCollectionlist = $scope.rowCollectionlist.concat(data.getPortIsoBean);

				sharedProperties.setObject($scope.emptyObject);
			}
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});
		$scope.offsetCount = $scope.offsetCount + $scope.limitCount;
	};
	$scope.getlist();

	$scope.deleteRow = function(qppid, index) {
		ngDialog.openConfirm().then(function() {
			var myURL = 'app/portiso/delete';
			$http({
				method: 'post',
				url: myURL,
				data: qppid,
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

	$scope.deletePort = function(qppisoid, index) {
		ngDialog.openConfirm().then(function() {
			var myURL = 'app/portiso/deleteiso';
			$http({
				method: 'post',
				url: myURL,
				data: qppisoid,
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

});

app.controller('portISOAddtCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, sharedProperties, $state, $controller, toaster,validationService) {
	$scope.dataLoopCount = 0;
	$scope.offsetCount = 0;
	$scope.limitCount = 1000;
	$scope.updatedData = [];
	$scope.rowCollection = [];
	$scope.displayedCollection = [];
	$scope.itemsByPage = 150;
	$scope.disabled = false;

	$scope.portiso = [];
	$scope.cancel = function() {
		$location.path("/portiso/view");
	};

	$scope.reset = function() {
		$scope.portisocrt = {
			sector: '',
			fromport: '',
			toport: '',
			portid: ''
		};
	}


	$http.get('app/commonUtility/getSector').success(function(datas) {
		$scope.sectorList = datas.commonUtilityBean;
	}).error(function(data) {

	});

	$http.get('app/TransQuotSel/getPortIsoCode').success(function(datas) {
		$scope.toportiso = datas;
		$scope.fromportiso = datas;
	}).error(function(data) {

	});


	$scope.portisocrt = {
		sector: '',
		fromport: '',
		toport: '',
		portid: '',
		typeOfCustGrp: 'C'

	}



	if ($scope.portisocrt.typeOfCustGrp == null) {
		$scope.portisocrt.typeOfCustGrp = "C";
	}


	$scope.$watch('portisocrt.toport', function(newValue, oldValue) {
		if (newValue != '' && newValue != undefined) {
			var fromport = $scope.portisocrt.fromport;
			if (fromport != null && fromport != '' && fromport != undefined && fromport != '') {
				if (fromport == newValue) {
					$scope.portisocrt.toport = '';
					logger.logError("Please select different POL and POD");
					return false;
				}
			}
		}
	});

	$scope.$watch('portisocrt.fromport', function(newValue, oldValue) {
		if (newValue != '' && newValue != undefined) {
			var toport = $scope.portisocrt.toport;
			if (toport != null && toport != '' && toport != undefined && toport != '') {
				if (toport == newValue) {
					$scope.portisocrt.fromport = '';
					logger.logError("Please select different POL and POD");
					return false;
				}
			}
		}
	});


	$scope.save = function(PortIsoCreationForm) {

		if ($scope.portisocrt.typeOfCustGrp == 'P') {
			if ($scope.portisocrt.sector != undefined && $scope.portisocrt.sector != '' && $scope.portisocrt.portid != undefined && $scope.portisocrt.portid != '') {
				var SaveData = $scope.portisocrt;
				console.log("Save Detail");
				console.log(SaveData);
				var myURL = 'app/portiso/add';
				$http({
					url: myURL,
					data: SaveData,
					method: 'post',
					dataType: 'json',
					headers: {
						'Accept': 'application/json',
						'Content-Type': 'application/json'
					}
				}).success(function(data) {
					debugger;
					if (data.success == true) {
						logger.logSuccess(" Added Successfully");
						$scope.cancel();
					}
					else {
						logger.logError(data.message);
					}
				}).error(function(data) {
					logger.logSuccess("Unable to Save");
				});
			} else {
				logger.logError("Please select Both Sector and Port for SAVE !!!");
			}

		} else if ($scope.portisocrt.typeOfCustGrp == 'C') {
			if (new validationService().checkFormValidity($scope.PortIsoCreationForm)) {

				var SaveData = $scope.portisocrt;
				console.log("Save Detail");
				console.log(SaveData);
				var myURL = 'app/portiso/add';
				$http({
					url: myURL,
					data: SaveData,
					method: 'post',
					dataType: 'json',
					headers: {
						'Accept': 'application/json',
						'Content-Type': 'application/json'
					}
				}).success(function(data) {
					debugger;
					if (data.success == true) {
						logger.logSuccess(" Added Successfully");
						$scope.cancel();
					}
					else {
						logger.logError(data.message);
					}
				}).error(function(data) {
					logger.logSuccess("Unable to Save");
				});
			}
			else {
				toaster.pop('error', "Please fill the required fields",
					logger.getErrorHtmlNew($scope.PortIsoCreationForm.$validationSummary), 555000, 'trustedHtml');
			}
		}

	};
	
	
    

});
