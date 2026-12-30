'use strict';
app.controller('vesselApprovalListCtrl', function($scope, ngDialog, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window) {

	$scope.rowCollection = [];
	$scope.displayedCollection = [];
	$scope.itemsByPage = 150;
	$scope.emptyObject = {};


	$scope.refresh = function() {
		$scope.getVesselApprovalListUtil($scope.limitCount, $scope.offsetCount);
	};

	$scope.vesselApprovalEdit = function(vesselApprovalId) {
		$state.go('app.operations.vesselapproval.edit', {
			vesselApprovalId: vesselApprovalId
		});
	};

	$scope.getVesselApprovalListUtil = function(limit, offset) {
		var start = new Date().getTime();
		var url = 'app/vesselapproval/list?limit=' + limit + '&offset=' + offset;
		$http.get(url).success(function(data) {
			if (data.success == true) {
				$scope.pushVesselApprovalListUtil(data);
				$scope.dataLoopCount++;
			} else {
				if ($scope.dataLoopCount == 0) {
					$scope.showEmptyLabel = true;
				}
				logger.logError("Error Please Try Again");
			}
			var end = new Date().getTime();
			var time = end - start;
			console.log('Execution time: ' + time);
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});
	};

	$scope.pushVesselApprovalListUtil = function(data) {
		console.log(data);
		if (utilsService.isUndefinedOrNull(data.lvesselApprovalBean)) {

			if ($scope.dataLoopCount == 0) {
				$scope.showEmptyLabel = true;
			}
		} else {
			$scope.rowCollection = $scope.rowCollection.concat(data.lvesselApprovalBean);
			sharedProperties.setObject($scope.emptyObject);

		}
	};

	$scope.getVesselApprovalList = function() {
		$scope.dataLoopCount = 0;
		$scope.showEmptyLabel = false;
		$scope.offsetCount = 0;
		$scope.limitCount = 1000;
		$scope.rowCollection = [];
		$scope.getVesselApprovalListUtil($scope.limitCount, $scope.offsetCount);
	};

	$scope.getVesselApprovalList();

	$scope.view = function(vesselApprovalId) {
		$state.go('app.operations.vesselapproval.view', {
			vesselApprovalId: vesselApprovalId
		});
	}
});

app.controller('vesselApprovalEditCtrl', function($scope, $filter, $timeout, $controller, $rootScope, $injector, $http, $stateParams, $location, logger, utilsService, $state, sharedProperties, $window, $modal, ngDialog, toaster, validationService) {
	$scope.vesselApprovalId = $stateParams.vesselApprovalId;
	$scope.vesselMasterBean = {};
	$scope.charterHireHDRBean = {
		currencyCode: '',
		chartererCode: '',
		vesselMainCode: '',
		lChaterHireDTLBean: []
	};
	$('.datetimepick').datetimepicker({
		format: 'DD/MM/YYYY HH:mm'
	});
	$('.timepick').datetimepicker({
		format: 'HH:mm',
	});
	// $scope.vesselMasterBean.gearedString='N';
	$scope.lVAInsuranceBean = [];

	$scope.lAllocationTypeBean = [];
	$scope.insuranceTypeList = [];
	$scope.charterList = [];
	$scope.currencyList = [];
	$scope.sMonths = [];
	$scope.sDays = [];
	$scope.periodTypes = [];
	$scope.minValues = [];
	$scope.maxValues = [];
	$scope.statusRA = false;
	$scope.statusA = false;
	$scope.statusP = false;
	$scope.view = true;

	$scope.companyList = [{ "id": "C0001", "text": "DUBAI" }, { "id": "C0003", "text": "SINGAPORE" }];
	$scope.fuelOilCstList = [{
		"id": "180 CST",
		"text": "180 CST"
	}, {
		"id": "380 CST",
		"text": "380 CST"
	}];
	$scope.fuelTypeList = [{
		"id": "BT001",
		"text": "Fuel Oil"
	}, {
		"id": "BT002",
		"text": "Gas Oil"
	}, {
		"id": "BT010",
		"text": "LS MGO"
	},
	{
		"id": "BT011",
		"text": "Fuel Oil (HS)"
	},
	{
		"id": "BT009",
		"text": "LS Fuel Oil"
	},
	{
		"id": "BT012",
		"text": "Fuel Oil (VLS)"

	}];


	/** ***** Vessel Master ****** */
	$scope.getVesselApprovalObj = function() {
		// vesselDetailForm
		$http.get('app/vesselapproval/getvesselapproval/' + $scope.vesselApprovalId).success(function(result) {
			if (result.success) {
				console.log("kathir");
				console.log(result);
				$scope.lAllocationTypeBean = result.lAllocationTypeBean;
				$scope.insuranceTypeList = result.insuranceTypeList;
				$scope.charterList = result.charterList;
				$scope.currencyList = result.currencyList;
				$scope.sMonths = result.sMonths;
				$scope.sDays = result.sDays;
				$scope.periodTypes = result.periodTypes;

				$scope.vesselMasterBean = result.vesselMasterBean;
				if ($scope.vesselMasterBean.status == "RA") {
					$scope.statusRA = true;
					$scope.vesselMasterBean.gearedString = 'N';
				} else if ($scope.vesselMasterBean.status == "A") {
					$scope.statusA = true;
				}
				else if ($scope.vesselMasterBean.status == "P") {
					$scope.statusP = true;
				}

				if ($scope.vesselMasterBean.isFlag == 'S') {
					$scope.vesselMasterBean.isFlag = 'Owned - MARSALINER';
				} else if ($scope.vesselMasterBean.isFlag == 'O') {
					$scope.vesselMasterBean.isFlag = 'Owned - Chartered out';
				} else if ($scope.vesselMasterBean.isFlag == 'C') {
					$scope.vesselMasterBean.isFlag = 'Chartered - MARSALINER';
				} else if ($scope.vesselMasterBean.isFlag == 'J') {
					$scope.vesselMasterBean.isFlag = 'JV Operated';
				} else if ($scope.vesselMasterBean.isFlag == 'T') {
					$scope.vesselMasterBean.isFlag = 'Third Party';
				}
				else if ($scope.vesselMasterBean.isFlag == 'R') {
					$scope.vesselMasterBean.isFlag = 'Owners Trading';
				}
				else if ($scope.vesselMasterBean.isFlag == 'U') {
					$scope.vesselMasterBean.isFlag = 'Owners - ThirdParty';
				}
				$scope.charterHireHDRBean = result.charterHireHDRBean;
				if (utilsService.isUndefinedOrNull($scope.charterHireHDRBean.currencyCode)) {
					$scope.charterHireHDRBean.currencyCode = '';
				}
				if (utilsService.isUndefinedOrNull($scope.charterHireHDRBean.chartererCode)) {
					$scope.charterHireHDRBean.chartererCode = '';
				}

				if ($scope.charterHireHDRBean.lChaterHireDTLBean.length == 0) {
					$scope.addCHDtlRow();
				}

				$scope.lVAInsuranceBean = result.lVAInsuranceBean;
				if ($scope.lVAInsuranceBean.length == 0) {
					$scope.addInsRow();
				}



			}
		}).error(function(result) {

		})
	};

	$scope.getVesselApprovalObj();

	/*  $scope.$validationOptions = {
		  isolatedScope : $scope
	  };*/
	$scope.typeFlag = ['Owned - MARSALINER', 'Owned - Chartered out', 'Chartered - MARSALINER', 'JV Operated', 'Third Party', 'Owners Trading', 'Owners - ThirdParty'];
	$scope.getDropdownvalue = function() {

		$http.get('app/vesselMaster/getOwner').success(function(datas) {
			$scope.ownerList = datas.ownerList;
		}).error(function(data) {
		});

		$http.get('app/vesselMaster/getVessel').success(function(datas) {
			$scope.vesselList = datas;
		}).error(function(data) {
		});
	}

	$scope.getDropdownvalue();
	
	$scope.saveVesselDetail = function() {
		if (new validationService().checkFormValidity($scope.vesselDetailForm)) {
			$scope.vesselMasterBean.status = 'D';
			if ($scope.vesselMasterBean.isFlag == 'Owned - MARSALINER') {
				$scope.vesselMasterBean.isFlag = 'S';
			} else if ($scope.vesselMasterBean.isFlag == 'Owned - Chartered out') {
				$scope.vesselMasterBean.isFlag = 'O';
			} else if ($scope.vesselMasterBean.isFlag == 'Chartered - MARSALINER') {
				$scope.vesselMasterBean.isFlag = 'C';
			} else if ($scope.vesselMasterBean.isFlag == 'JV Operated') {
				$scope.vesselMasterBean.isFlag = 'J';
			} else if ($scope.vesselMasterBean.isFlag == 'Third Party') {
				$scope.vesselMasterBean.isFlag = 'T';
			} else if ($scope.vesselMasterBean.isFlag == 'Owners Trading') {
				$scope.vesselMasterBean.isFlag = 'R';
			}
			else if ($scope.vesselMasterBean.isFlag == 'Owners - ThirdParty') {
				$scope.vesselMasterBean.isFlag = 'U';
			}
			$http.post('app/vesselapproval/savevesselmaster', $scope.vesselMasterBean).success(function(result) {
				if (result.success) {
					$scope.vesselMasterBean = result.vesselMasterBean;
					$scope.statusRA = false;
					logger.logSuccess("Saved successfully");
					$state.go('app.operations.vesselapproval.list');
				} else {
					$scope.vesselMasterBean.message = result.message;
					//logger.logError("Unable to Save. "+result.message);
					ngDialog.open({
						scope: $scope,
						template: 'popUpCheck',
						controller: $controller('checkPropertyctrl', {
								$stateParams: $stateParams,
								$scope: $scope,
								$timeout: $timeout,
								$rootScope: $rootScope,
								$http: $http,
								$location: $location,
								logger: logger,
								utilsService: utilsService,
								$state: $state,
								$window: $window
							}),
							showClose: false,
							closeByDocument: false,
							closeByEscape: false,
							preCloseCallback: $scope.getTranslationListUtil
					});
				}
			}).error(function(result) {
				logger.logError("Unable to Save");
			})
			return true;
		} else {
			toaster.pop('error', "Please correct the errors", logger.getErrorHtmlNew($scope.vesselDetailForm.$validationSummary), 555000, 'trustedHtml');
			return false;
		}
	};
	//Approve
	$scope.submitVesselDetail = function() {

		if (new validationService().checkFormValidity($scope.vesselDetailForm)) {
			/*var isChMaster = true;
			var isInsMaster = true;

			if (utilsService.isUndefinedOrNull($scope.charterHireHDRBean.charterHireCode) || $scope.charterHireHDRBean.lChaterHireDTLBean.length == 0) {
				isChMaster = false;
			}

			if ($scope.charterHireHDRBean.lChaterHireDTLBean.length == 0) {
				isChMaster = false;
			} else if (utilsService.isUndefinedOrNull($scope.charterHireHDRBean.lChaterHireDTLBean[0].charterHireCode)) {
				isChMaster = false;
			}

			if ($scope.lVAInsuranceBean.length == 0) {
				isInsMaster = false;
			} else if ($scope.lVAInsuranceBean[0].insuranceId == 0) {
				isInsMaster = false;
			}

			if (!isChMaster) {
				logger.logError("Please save Charter Hire Master");
			}

			if (!isInsMaster) {
				logger.logError("Please save Insurance Master Details");
			}

			if (!isInsMaster || !isChMaster) {
				return false;
			} else {*/
			$scope.vesselMasterBean.status = 'A';
			if ($scope.vesselMasterBean.isFlag == 'Owned - MARSALINER') {
				$scope.vesselMasterBean.isFlag = 'S';
			} else if ($scope.vesselMasterBean.isFlag == 'Owned - Chartered out') {
				$scope.vesselMasterBean.isFlag = 'O';
			} else if ($scope.vesselMasterBean.isFlag == 'Chartered - MARSALINER') {
				$scope.vesselMasterBean.isFlag = 'C';
			} else if ($scope.vesselMasterBean.isFlag == 'JV Operated') {
				$scope.vesselMasterBean.isFlag = 'J';
			} else if ($scope.vesselMasterBean.isFlag == 'Third Party') {
				$scope.vesselMasterBean.isFlag = 'T';
			} else if ($scope.vesselMasterBean.isFlag == 'Owners Trading') {
				$scope.vesselMasterBean.isFlag = 'R';
			}
			else if ($scope.vesselMasterBean.isFlag == 'Owners - ThirdParty') {
				$scope.vesselMasterBean.isFlag = 'U';
			}
			if ($scope.vesselMasterBean.vesselCode != null && $scope.vesselMasterBean.vesselCode != undefined && $scope.vesselMasterBean.vesselCode != '') {
				$http.post('app/vesselapproval/savevesselmaster', $scope.vesselMasterBean).success(function(result) {
					if (result.success) {
						$scope.vesselMasterBean = result.vesselMasterBean;
						logger.logSuccess("Saved successfully");
						$state.go('app.operations.vesselapproval.list');
					} else {
						logger.logError("Unable to Save. " + result.message);
					}
				}).error(function(result) {
					logger.logError("Unable to Save");
				})
			} else {
				logger.logError("Vessel code should not be empty");
			}
			return true;

		}
		else {
			toaster.pop('error', "Please correct the errors", logger.getErrorHtmlNew($scope.vesselDetailForm.$validationSummary), 555000, 'trustedHtml');
			return false;
		}

	};
	/** ***** Charter Master ****** *//*
	$scope.saveCharterHire = function() {
		alert("asfasdf"+$scope.charterHireHDRBean.offHireDate);
		alert($scope.charterHireHDRBean.onHireDate);
		if (new validationService().checkFormValidity($scope.charterHireForm)) {
			var chHdrBeanTmp = angular.copy($scope.charterHireHDRBean);
			chHdrBeanTmp.vesselCode = $scope.vesselMasterBean.vesselCode;
			chHdrBeanTmp.vesselMainCode = $scope.vesselMasterBean.vesselMainCode;
			chHdrBeanTmp.owner = $scope.vesselMasterBean.owner;
			chHdrBeanTmp.vesselApprovalId = $scope.vesselMasterBean.vesselApprovalId;

			if (!utilsService.isUndefinedOrNull(chHdrBeanTmp.offHireDate)) {
				chHdrBeanTmp.offHireDate = formatDate(chHdrBeanTmp.offHireDate);
			}

			chHdrBeanTmp.onHireDate = formatDate(chHdrBeanTmp.onHireDate);
			chHdrBeanTmp.charterFromDate = formatDate(chHdrBeanTmp.charterFromDate);
			chHdrBeanTmp.charterToDate = formatDate(chHdrBeanTmp.charterToDate);
			var saveCnt = 0;
			for ( var index in chHdrBeanTmp.lChaterHireDTLBean) {
				chHdrBeanTmp.lChaterHireDTLBean[index].fromDate = formatDate(chHdrBeanTmp.lChaterHireDTLBean[index].fromDate);
				chHdrBeanTmp.lChaterHireDTLBean[index].toDate = formatDate(chHdrBeanTmp.lChaterHireDTLBean[index].toDate);
				if (chHdrBeanTmp.lChaterHireDTLBean[index].status == "I" || chHdrBeanTmp.lChaterHireDTLBean[index].status == "U") {
					saveCnt = saveCnt + 1;
				}
			}
			if (saveCnt == 0) {
				logger.logError("Please add atleast one row of charter details");
				return false;
			}
			console.log(chHdrBeanTmp);
			$http.post('app/vesselapproval/savecharterhirebean', chHdrBeanTmp).success(function(result) {
				if (result.success) {
					$scope.charterHireHDRBean = result.charterHireHDRBean;
					logger.logSuccess("Saved successfully");
				} else {
					logger.logError("Error.Unable to save");
				}
			}).error(function(result) {
				logger.logError("Error.Unable to save");
			})
			return true;
		} else {
			toaster.pop('error', "Please correct the errors", logger.getErrorHtmlNew($scope.charterHireForm.$validationSummary), 555000, 'trustedHtml');
			return false;
		}
	};

	$scope.addCHDtlRow = function() {
		$scope.charterHireHDRBean.lChaterHireDTLBean.push({
			status : "I",
			srNo : 0
		});
	}

	$scope.delCHDtlRow = function(chDtl) {
		chDtl.status = 'D';
	};

	$scope.expCHDtlRow = function(chDtl) {
		// chDtl.status = 'D';
	};

	$scope.filterDeletedDtl = function(chDtl) {
		return chDtl.status === 'D' ? false : true;
	};

	$scope.changeMin = function(type) {
		if (type == "D") {
			$scope.minValues = $scope.sDays;
		} else if (type == "M") {
			$scope.minValues = $scope.sMonths;
		}
	};

	$scope.changeMax = function(type) {
		if (type == "D") {
			$scope.maxValues = $scope.sDays;
		} else if (type == "M") {
			$scope.maxValues = $scope.sMonths;
		}
	};

	$scope.$watch('charterHireHDRBean.currencyCode', function(newVal, oldVal) {
		if (!utilsService.isUndefinedOrNull(newVal)) {
			$http.get('app/charterHireMaster/exchangeRate?currencyCode=' + newVal).success(function(result) {
				$scope.charterHireHDRBean.exchangeRate = result;
			}).error(function(result) {
				logger.logError("Error.Unable to save");
			})
		}
	}, true);

	*//** ***** Insurance Master ****** *//*
	$scope.filterDeleted = function(insuranceBean) {
		return insuranceBean.status === 'D' ? false : true;
	};

	$scope.deleteInsRow = function(insuranceBean) {
		insuranceBean.status = 'D';
	};

	$scope.addInsRow = function() {
		$scope.lVAInsuranceBean.push({
			'insuranceId' : 0,
			'vesselApprovalId' : $scope.vesselMasterBean.vesselApprovalId,
			'status' : 'I'
		});
	};

	$scope.saveInsurance = function() {
		if (new validationService().checkFormValidity($scope.insuranceForm)) {
			var insList = angular.copy($scope.lVAInsuranceBean);
			for ( var insIndex in insList) {
				insList[insIndex].periodFrom = formatDate(insList[insIndex].periodFrom);
				insList[insIndex].periodTo = formatDate(insList[insIndex].periodTo);
			}
			console.log(insList);
			$http.post('app/vesselapproval/saveinsurancebean', insList).success(function(result) {
				if (result.success) {
					$scope.lVAInsuranceBean = [];
					$scope.lVAInsuranceBean = result.lVAInsuranceBean;
					logger.logSuccess("Saved successfully");
				} else {
					logger.logError("Error.Unable to save");
				}
			}).error(function(result) {
				logger.logError("Error.Unable to save");
			})
			return true;
		} else {
			toaster.pop('error', "Please correct the errors", logger.getErrorHtmlNew($scope.insuranceForm.$validationSummary), 555000, 'trustedHtml');
			return false;
		}
	};*/

});
app.controller('checkPropertyctrl', function($stateParams, $timeout, $scope, $rootScope, $http, $location, logger, utilsService, $state, $window, ngDialog) {
	$scope.confirm = function() {
		
		$http.post('app/vesselapproval/vesselcodemodify', $scope.vesselMasterBean).success(function(result) {
			if (result.success) {
				$scope.vesselMasterBean = result.vesselMasterBean;
				$scope.statusRA = false;
				logger.logSuccess("Vessel Code Saved successfully");
				ngDialog.close();
				$state.go('app.operations.vesselapproval.list');
				
			} else {
				logger.logError("Unable to Save");
				ngDialog.close();
			}
		}).error(function(result) {
			logger.logError("Unable to Save");
			ngDialog.close();
		})

	}

});
