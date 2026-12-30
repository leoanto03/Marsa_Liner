'use strict';
app.controller('legalClaimTariffAddCtrl', function($scope, $timeout, $stateParams, $filter, $rootScope,
		$http, $location, logger, utilsService, $state, sharedProperties, $window, ngDialog, 
		validationService, toaster, $controller, $injector) {
		
		$scope.isEdit = false;
		$scope.containerTypeList = [];
		$scope.terminalList = [];
		$scope.claimTypeList = [];
		$scope.currencyList = [];
		$scope.agentList = [];
		
		$scope.legal = {
			lctcCode: '',
			agent: '',
			terminal: '',
			validFrom: '',
			validTill: '',
			detailList: [
				{
					select: false,
					containerType: '',
					claimType: '',
					currency: '',
					freeDays: '',
					rate: '',
				}
			],
			deletedList: [],
		};

		var basePath = 'app/legal/';

		// get Terminal List
		$http.post(basePath + 'getTerminalList').success(function(data) {
			$scope.terminalList = data;			        		
		});

		$http.post(basePath + 'getAgentList').success(function(datas) {
			$scope.agentList = datas;
		});
		
		$http.post(basePath + 'getCurrencyList').success(function(datas) {
			$scope.currencyList = datas;
		});
		
		$http.post(basePath + 'getContainerTypeList').success(function(data) {
			$scope.containerTypeList = data;
		});
		
		$http.post(basePath + 'claimTypeDropDown').success(function(data) {
			$scope.claimTypeList = data;			        		
		});
		
		$scope.addRow = function() {
			$scope.legal.detailList.push({
				id: 0,
				select: false,
				containerType: '',
				claimType: '',
				currency: '',
				freeDays: '',
				rate: '',
			});
		};
		
		$scope.removeRow = function() {
			var temDetails = [];
			for(var i=0; i<$scope.legal.detailList.length; i++) {
				if(!$scope.legal.detailList[i].select) {
					temDetails.push($scope.legal.detailList[i]);
				} else {
					if($scope.legal.detailList[i].id) {
						if(!$scope.legal.deletedList) {
							$scope.legal.deletedList = [];
						}
						$scope.legal.deletedList.push($scope.legal.detailList[i].id);
					} 
				}
			}
			$scope.legal.detailList = temDetails;
		};
		
		$scope.cancel = function() {
		    $state.go('app.master.legalClaimTariff.list');
		};
		
		$scope.checkGridValidation = function() {
			var tempData = $scope.legal;
			var flag = true;
			
			if(!tempData.detailList || tempData.detailList.length == 0) {
				flag = false;
				logger.logError("At least one Detail Row is required!");
				return flag;
			} 
			for(var i=0; i < tempData.detailList.length; i++) {
				var tempDtls = tempData.detailList[i];
				if(!tempDtls.containerType) { flag = false; logger.logError("Row " + (i + 1) + " Container Type is required!"); break; }
				if(!tempDtls.claimType) { flag = false; logger.logError("Row " + (i + 1) + " Claim Type is required!"); break; }
				if(!tempDtls.currency) { flag = false; logger.logError("Row " + (i + 1) + " Currency is required!"); break; }
				if(!tempDtls.freeDays && tempDtls.freeDays !== 0 && tempDtls.freeDays !== '0') { flag = false; logger.logError("Row " + (i + 1) + " Free Days is required!"); break; }
				if(!tempDtls.rate && tempDtls.rate !== 0 && tempDtls.rate !== '0') { flag = false; logger.logError("Row " + (i + 1) + " Rate is required!"); break; }
			}
			return flag;
		};
		
		$scope.save = function(legalAgreementForm) {
			$('#save_btn').attr('disabled', true);
			
			if (new validationService().checkFormValidity(legalAgreementForm)) {
				if($scope.checkGridValidation()) {
					$http.post(basePath + 'saveTariff', $scope.legal).success(function(data) {
						if(data.success) {
							logger.logSuccess("Saved Successfully!");
							$state.go('app.master.legalClaimTariff.list'); // ROUTING FIXED HERE
						} else {
							logger.logError(data.message ? data.message : "Failed to Save Tariff!");
							$('#save_btn').attr('disabled', false);
						}		        		
					}).error(function() {
						logger.logError("Error in saving data!");
						$('#save_btn').attr('disabled', false);
					});
				} else {
					$('#save_btn').attr('disabled', false);
				}
			} else {
				toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew(legalAgreementForm.$validationSummary), 10000, 'trustedHtml');
				$('#save_btn').attr('disabled', false);
			}
		};
		
		$scope.legal.lctcCode = $stateParams.lctcCode; 
		
		if($scope.legal.lctcCode) {
			$scope.isEdit = true;
			$http.post(basePath + 'editTariff?lctcCode=' + $scope.legal.lctcCode).success(function(datas) {
				if(datas.success) {
					$scope.legal = datas;
				} else {
					logger.logError("Error in Fetching Data!");
				}
			}).error(function() {
				logger.logError("Failed to fetch edit details!");
			});
		}
		
		$scope.update = function(legalAgreementForm) {
			$('#update_btn').attr('disabled', true);
			
			if (new validationService().checkFormValidity(legalAgreementForm)) {
				if($scope.checkGridValidation()) {
					$http.post(basePath + 'updateTariff', $scope.legal).success(function(data) {
						if(data.success) {
							logger.logSuccess("Updated Successfully!");
							$state.go('app.master.legalClaimTariff.list'); // ROUTING FIXED HERE
						} else {
							logger.logError(data.message ? data.message : "Failed to Update Tariff!");
							$('#update_btn').attr('disabled', false);
						}		        		
					}).error(function() {
						logger.logError("Error in updating data!");
						$('#update_btn').attr('disabled', false);
					});
				} else {
					$('#update_btn').attr('disabled', false);
				}
			} else {
				toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew(legalAgreementForm.$validationSummary), 10000, 'trustedHtml');
				$('#update_btn').attr('disabled', false);
			}
		};
			
});