'use strict';

app.controller('insuranceMasterListOtCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, sharedProperties, $state) {

	$scope.rowCollection = [];
	$scope.displayedCollection = [];

	$scope.getList = function() {
		var url = 'app/insurancemaster/listot';
		$http.get(url).success(function(data) {
			if (data.success) {
				$scope.rowCollection = $scope.rowCollection.concat(data.lInsuranceMasterOtBean);
			}
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});
	};

	$scope.getList();

	$scope.add = function() {
		$state.go('app.insurance.master.ot.add');
	}

	$scope.editRow = function(insuranceMasterId) {
		$state.go('app.insurance.master.ot.edit', {
			insuranceMasterId : insuranceMasterId,
			isView:0
		});
	}
	$scope.viewRow = function(insuranceMasterId) {
        $state.go('app.insurance.master.ot.edit', {
            insuranceMasterId : insuranceMasterId,
            isView:1
        });
    }

	$scope.deleteRow = function(insuranceMasterId) {
		ngDialog.openConfirm().then(function() {
			var myURL = 'app/insurancemaster/deleteinsurancemasterot/' + insuranceMasterId;
			$http.get(myURL).success(function(data) {
				if (data == true) {
					$scope.displayedCollection.splice(findObjectIndex(insuranceMasterId,$scope.displayedCollection,'insuranceMasterId'), 1);
					logger.logSuccess("Vessel master deleted successfully");
				} else {
					logger.logError("You Can't Delete this Record, Related Data Exist");
				}
			}).error(function(data) {
				logger.logError("Error Occurred");
			});
			console.log('Modal promise resolved. Value: ');
		}, function(reason) {
			console.log('Modal promise rejected. Reason: ', reason);
		});
	};
});

app.controller('insuranceMasterAddOtCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, sharedProperties, $state, validationService, toaster, $stateParams) {

	$scope.insurerList = [];
	$scope.brokerList = [];
	$scope.listOfYears = [];
	$scope.allocationTypeList=[];
	$scope.isView=false;
	$scope.insuranceMasterOtBean = {
		insuranceMasterId : 0
	};
	
	$scope.getDropDownValues = function() {
		$http.get('app/insurancemaster/getdropdownvaluesot').success(function(data) {
			if (data.success) {
				$scope.insurerList = data.lInsurerBean;
				$scope.brokerList = data.lBrokerBean;
				$scope.allocationTypeList=data.lAllocationType;
			}
		}).error(function(data) {
		});
	};

	$scope.getDropDownValues();
	if (!utilsService.isUndefinedOrNull($stateParams.insuranceMasterId) && ! utilsService.isUndefinedOrNull($stateParams.isView)) {
	    if($stateParams.isView == 1)
	        $scope.isView=true;
		$http.get('app/insurancemaster/getinsurancemasterot/' + $stateParams.insuranceMasterId).success(function(data) {
			if (data.success) {
				$scope.insuranceMasterOtBean = data.insuranceMasterOtBean;
			} else {
				logger.logError("Unable to get data");
			}
		}).error(function(data) {
			logger.logError("Unable to get data");
		});
	}

	/** ***********Save Func***************** */
	$scope.$validationOptions = {
			isolatedScope : $scope
	};
	
	$scope.saveIns = function(insuranceMasterOtBean) {
		if (new validationService().checkFormValidity($scope.insuranceOtForm)) {
			var insMasterOtBeanReq = angular.copy(insuranceMasterOtBean);
			//insMasterOtBeanReq.fromDate = formatDate(insMasterOtBeanReq.fromDate);
			//insMasterOtBeanReq.toDate = formatDate(insMasterOtBeanReq.toDate);
			insMasterOtBeanReq.premium = withoutComma(insMasterOtBeanReq.premium);			
			$http.post('app/insurancemaster/saveinsurancemasterot', insMasterOtBeanReq).success(function(data) {
				if (data.success) {
					$scope.insuranceMasterOtBean = data.insuranceMasterOtBean;
					logger.logSuccess("Successfully Saved");
					$state.go('app.insurance.master.ot.list');
				} else {
					logger.logError("Error Please Try Again");
				}
			}).error(function(data) {
				logger.logError("Error Please Try Again");
			});
		} else {
			toaster.pop('error', "Please correct the errors", logger.getErrorHtmlNew($scope.insuranceOtForm.$validationSummary), 555000, 'trustedHtml');
		}
	};
	/** ******************Validation and Submit ********************* */
});