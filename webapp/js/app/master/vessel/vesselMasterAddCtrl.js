'use strict';
app.controller('vesselMasterAddCtrl', function($scope, $timeout, $rootScope, $http, $location, logger,
	$log, ngDialog, utilsService, $injector, sharedProperties, toaster, validationService,$controller,$stateParams,$state, $window) {

	$scope.ownerList = [];
	$scope.vesselList = [];
	$scope.validated = false;
	 $scope.checkType = false;
	$scope.ownerList = {
		owner: '',
		vendorCode: ''
	};

	$scope.vesselList = {
		vesselCode: '',
		vesselName: ''
	};
	$scope.viewDisable = true;


	$('#from_date').datetimepicker({
		format: 'DD/MM/YYYY',
		pickTime: false,

	});
	$('#fro_date').datetimepicker({
		format: 'DD/MM/YYYY',
		pickTime: false,

	});

	$('#to_date').datetimepicker({
		format: 'DD/MM/YYYY',
		pickTime: false
	});

	$('#purcdate').datetimepicker({
		format: 'DD/MM/YYYY'

	});

	$http.post('app/dashboard/getUserObj').success(function(datas) {
		$scope.userId = datas.userId;
		$scope.companyCode = datas.companyCode;
	}).error(function(datas) {
		logger.logError("Error");
	});

	/**
	 */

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

	$scope.reset = function() {
		$scope.vesselMasterData = [];
		$scope.getDropdownvalue();
	}

	/* $scope.reset = function(form) {
		 new validationService().resetForm($scope.form1);
	 };*/

	$scope.vesselMasterData = {
		vesselCode: '',
		vesselName: '',
		fromDate: '',
		toDate: '',
		purchasedate: '',
		owner: '',
		vendorCode: '',
		imoNumber: '',
		flagOfficialNumber: '',
		callSign: '',
		yearPlace: '',
		loaLBP: '',
		beam: '',
		grossReg: '',
		netRegdTonnage: '',
		summerDwtDraft: '',
		noOfCrew: '',
		freshWaterCapacity: '',
		foCapacity: '',
		fuelOilType: '',
		fuelOilCst: '',
		portFoConsumSpeed: '',
		gasOilCapacity: '',
		gasOilType: '',
		portGasOilConsumDay: '',
		vesselSpeed: '',
		vesselCapacity: '',
		craneCapacity: '',
		noRefPoints: '',
		highCubeLoad: '',
		swlOfCranes: '',
		noOfCranes: '',
		steamFoConsum: '',
		steamGasOilConsumDay: '',
		isActive: 'Y',
		createdBy: '',
		createdDate: '',
		isFlag: '',
		gear: 'Y',
		deck: 'Y',
		isEdit: false,
		classCode: '',
		isDraft: false,
		oldVesselType: '',
		typFromDate : '',
		checkType : false,
		vesAppId: '',
		commVesselType: '',
		vesselEmailID : '',
		/** New Fields from 'Vessel Approval' Screen */
		dwt: '', registry: '', nominalTeus: '', satcNo: '',
		fomeCons12Kts: '', fomeCons13Kts: '', fomeCons14Kts: '', fomeCons15Kts: '', fomeCons16Kts: '', fomeCons17Kts: '', perAuxConsSea: '',
		portConsWithCranes: '', portConsWithoutCranes: '', perReeferConsSea: '', perReeferConsPort: '', mobNo: '', comCategory: '',
		fomeCons8Kts: '', fomeCons9Kts: '', fomeCons10Kts: '', fomeCons11Kts: '', fomeCons18Kts: '',
		foPortCons8Kts: '', foPortCons9Kts: '', foPortCons10Kts: '', foPortCons11Kts: '', foPortCons12Kts: '', 
		foPortCons13Kts: '', foPortCons14Kts: '', foPortCons15Kts: '', foPortCons16Kts: '', foPortCons17Kts: '', foPortCons18Kts: '',
		charteredType: '',
	};
	// $scope.typeFlag = ['Third Party','Owned Tonnage','JV Operated'];
	$scope.typeFlag = ['Owned - MARSALINER', 'Owned - Chartered out', 'Chartered - MARSALINER', 'JV Operated', 'Third Party', 'Owners Trading', 'Owners - ThirdParty', 'Owned Tonnage'];
	$scope.commercialtypeFlag = ['Owned - MARSALINER', 'Owned - Chartered out', 'Chartered - MARSALINER', 'JV Operated', 'Third Party', 'Owners Trading', 'Owners - ThirdParty', 'Owned Tonnage'];




	var today = new Date();
	var dd = today.getDate();
	var mm = today.getMonth() + 1;

	var yyyy = today.getFullYear();
	if (dd < 10) {
		dd = '0' + dd
	}
	if (mm < 10) {
		mm = '0' + mm
	}

	//
	var today = dd + '/' + mm + '/' + yyyy;
	$scope.vesselMasterData.purchasedate = today;

   
	$scope.CheckDot = function() {
		if ($scope.vesselMasterData.dwt != undefined && $scope.vesselMasterData.dwt != '') {
			if ($scope.vesselMasterData.dwt == '.') {
				$scope.vesselMasterData.dwt = '';
			}else if ($scope.vesselMasterData.dwt.startsWith('.')) {
				$scope.vesselMasterData.dwt = $scope.vesselMasterData.dwt.replaceAll('.','0.');
			}
		}
	}


	$scope.checkDate = function(values) {
		$scope.code = values;
		if ($scope.code != '' && $scope.code != null && $scope.code != undefined) {
			$http.get('app/vesselMaster/getHistory?vesselCode=' + $scope.code).success(function(data) {
				if (data.success && (data.lVesselMasterBean != null)) {
					
					$scope.objDtl = data.lVesselMasterBean;			
				
					ngDialog.open({
						scope: $scope,
						template: 'views/master/vessel/vesselTypeCheckDetails',
						controller: $controller('vesselTypeCheckCtrl', {
							$stateParams: $stateParams,
							$scope: $scope,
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

				}  else if (!data.success && data.lVesselMasterBean == null) {
					logger.logError('No History available for this Vessel');
				} else {
					logger.logError('Error While Fetching History !');
				}
			});
		} else {
			logger.logError('code Undefined!');
		}

	};
	
	 $scope.checkType = false;
    $scope.$watch('vesselMasterData.isFlag', function(newValue, oldValue) {
	
		if (newValue == 'Owned - MARSALINER') {
			newValue = 'S';
		} else if (newValue == 'Owned - Chartered out') {
			newValue = 'O';
		} else if (newValue == 'Chartered - MARSALINER') {
			newValue = 'C';
		} else if (newValue == 'JV Operated') {
			newValue = 'J';
		} else if (newValue == 'Third Party') {
			newValue = 'T';
		}
		else if (newValue == 'Owners Trading') {
			newValue = 'R';
		}
		else if (newValue == 'Owners - ThirdParty') {
			newValue = 'U';
		}
		else if (newValue == 'Owned Tonnage') {
			newValue = 'V';
		}
		
        if (newValue != null && newValue != undefined && newValue != '') {
            if (newValue != oldValue && oldValue != '' && oldValue != null && oldValue != undefined) {
                if($scope.vesselMasterData.oldVesselType == newValue){
                    $scope.checkType = false;
                    $scope.vesselMasterData.checkType = false;
                    $scope.vesselMasterData.typFromDate = '';
                }else{
                    $scope.checkType = true;
                    $scope.vesselMasterData.checkType = true;
                }
                   
            } else {
                $scope.checkType = false;                     
            }      
        }
    });


	/**
	 * Save Functionality
	 */

	$scope.save = function(vesselMasterForm, vesselMasterData) {
		debugger
		if (new validationService().checkFormValidity($scope.vesselMasterForm)) {
			/*
			 * $scope.vesselMasterData.fromDate = $('#fromDate').val();
			 * $('#fromDate').blur(); $scope.vesselMasterData.toDate =
			 * $('#toDate').val(); $('#toDate').blur();
			 */
			if (vesselMasterData.perAuxConsSea == null || vesselMasterData.perAuxConsSea == undefined || vesselMasterData.perAuxConsSea == '' || parseFloat(vesselMasterData.perAuxConsSea) == 0 || parseFloat(vesselMasterData.perAuxConsSea) <= 15) {
				$scope.vesselMasterData.vesAppId = vesAppId;
				console.log("vesselMasterData******");
				console.log(vesselMasterData);
				console.log("$scope.vesselMasterData.isFlag ")
				console.log($scope.vesselMasterData.isFlag)
				if (($scope.vesselMasterData.isFlag == 'Third Party') || ($scope.vesselMasterData.isFlag == 'Chartered - MARSALINER') || ($scope.vesselMasterData.isFlag == 'JV Operated')) {

					// alert($scope.vesselMasterData.isFlag+"
					// ="+$scope.vesselMasterData.vendorCode);
					if (($scope.vesselMasterData.isFlag != 'Third Party') || ($scope.vesselMasterData.isFlag == 'Third Party') || ($scope.vesselMasterData.isFlag == 'JV Operated')) {

						var sumOnUnder = parseFloat(vesselMasterData.noRefPointsUnder) + parseFloat(vesselMasterData.noRefPoints);

						var nominalTeus = vesselMasterData.nominalTeus;

						if (nominalTeus >= sumOnUnder) {

							if (vesselMasterData.netRegdTonnage < vesselMasterData.grossReg) {
								var isActive = $scope.vesselMasterData.isActive;
								$scope.vesselMasterData.isActive = isActive ? 'Y' : 'N';

								/*
								 * var isFlag = $scope.vesselMasterData.isFlag
								 * $scope.vesselMasterData.isFlag = isFlag ? 'T' : 'S';
								 */

								if ($scope.vesselMasterData.isFlag == 'Third Party') {
									$scope.vesselMasterData.isFlag = 'T';
								}

								if ($scope.vesselMasterData.isFlag == 'Chartered - MARSALINER') {
									$scope.vesselMasterData.isFlag = 'C';
								}

								if ($scope.vesselMasterData.isFlag == 'JV Operated') {
									$scope.vesselMasterData.isFlag = 'J';
								}

								if ($scope.vesselMasterData.isFlag == 'Owners - ThirdParty') {
									$scope.vesselMasterData.isFlag = 'U';
								}

								if ($scope.vesselMasterData.isFlag == 'Owned Tonnage') {
									$scope.vesselMasterData.isFlag = 'V';
								}

								if ($scope.vesselMasterData.commVesselType == 'Chartered - MARSALINER') {
									$scope.vesselMasterData.commVesselType = 'C';
								}

								if ($scope.vesselMasterData.commVesselType == 'Owners - ThirdParty') {
									$scope.vesselMasterData.commVesselType = 'U';
								}

								if ($scope.vesselMasterData.commVesselType == 'Owned Tonnage') {
									$scope.vesselMasterData.commVesselType = 'V';
								}

								if ($scope.vesselMasterData.commVesselType == 'JV Operated') {
									$scope.vesselMasterData.commVesselType = 'J';
								}

								if ($scope.vesselMasterData.commVesselType == 'Third Party') {
									$scope.vesselMasterData.commVesselType = 'T';
								}

								console.log(vesselMasterData);
								$scope.Duplicate(vesselMasterData);
								/*
								 * $http.post('app/vesselMaster/add',
								 * vesselMasterData).success(function(result) {
								 * console.log("inside") if (result == false) {
								 * logger.logError("Vessel Code already Exists"); } else {
								 * logger.logSuccess("Vessel Master added
								 * successfully"); $location.path('vessel/master'); }
								 * }).error(function(data) { console.log(data); });
								 */

							} else {
								logger.logError(" Net Registered Tonnage value not to exceed Gross Registered Tonnage value");

							}
						} else {
							logger.logError("Nominal Capacity should not be lesser than Reefer points(ON/UNDER DECK)");

						}

					} else {
						logger.logError("Owners: Field is required!");
					}

				}

				if ($scope.vesselMasterData.isFlag == 'Owners - ThirdParty' || $scope.vesselMasterData.isFlag == 'Owned - Chartered out' || $scope.vesselMasterData.isFlag == 'Owners Trading' || $scope.vesselMasterData.isFlag == 'Owned - MARSALINER' || $scope.vesselMasterData.isFlag == 'Owned Tonnage') {

					console.log("hello")

					if ($scope.vesselMasterData.isFlag == 'Owners - ThirdParty') {
						$scope.vesselMasterData.isFlag = 'U';
					} else if ($scope.vesselMasterData.isFlag == 'Owned - Chartered out') {
						$scope.vesselMasterData.isFlag = 'O';
					} else if ($scope.vesselMasterData.isFlag == 'Owners Trading') {
						$scope.vesselMasterData.isFlag = 'R';
					} else if ($scope.vesselMasterData.isFlag == 'Owned - MARSALINER') {
						$scope.vesselMasterData.isFlag = 'S';
					} else if ($scope.vesselMasterData.isFlag == 'Owned Tonnage') {
						$scope.vesselMasterData.isFlag = 'V';
					}

					if ($scope.vesselMasterData.commVesselType == 'Owners - ThirdParty') {
						$scope.vesselMasterData.commVesselType = 'U';
					} else if ($scope.vesselMasterData.commVesselType == 'Owned - Chartered out') {
						$scope.vesselMasterData.commVesselType = 'O';
					} else if ($scope.vesselMasterData.commVesselType == 'Owners Trading') {
						$scope.vesselMasterData.commVesselType = 'R';
					} else if ($scope.vesselMasterData.commVesselType == 'Owned - MARSALINER') {
						$scope.vesselMasterData.commVesselType = 'S';
					} else if ($scope.vesselMasterData.commVesselType == 'Owned Tonnage') {
						$scope.vesselMasterData.commVesselType = 'V';
					}

					var isActive = $scope.vesselMasterData.isActive;
					$scope.vesselMasterData.isActive = isActive ? 'Y' : 'N';

					console.log(vesselMasterData);
					$scope.Duplicate(vesselMasterData);
					/*
					 * $http.post('app/vesselMaster/add',
					 * vesselMasterData).success(function(result) {
					 * 
					 * if (result == false) { logger.logError("Vessel Code already
					 * Exists"); } else { logger.logSuccess("Vessel Master added
					 * successfully"); $location.path('vessel/master'); }
					 * }).error(function(data) { console.log(data); });
					 */
				}
			} else {
				if (parseFloat(vesselMasterData.perAuxConsSea) > 15) {
					logger.logError("Please enter Per Aux Cons @ Sea less than 15");
				} else {
					logger.logError("Please enter value for Per Aux Cons @ Sea");
				}

			}
		} else {
			toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.vesselMasterForm.$validationSummary), 5000, 'trustedHtml');
		}

	};

	$scope.saveAfterDup = function(vesselMasterData) {
		var isdate = false;
		var fromDate = $scope.vesselMasterData.fromDate;
		var toDate = $scope.vesselMasterData.toDate;
		if (fromDate != null && toDate != null && fromDate != "" && toDate != "") {

			isdate = true;
			var splitFArray = new Array();
			splitFArray = fromDate.split(" ");
			var splitTArray = new Array();
			splitTArray = toDate.split(" ");
			var fDate = splitFArray[0];
			var fTime = splitFArray[1];
			var tDate = splitTArray[0];
			var tTime = splitTArray[1];
			fromDate = fDate.split("/");
			fromDate = new Date(fromDate[2], fromDate[1] - 1, fromDate[0]);
			toDate = tDate.split("/");
			toDate = new Date(toDate[2], toDate[1] - 1, toDate[0]);

		} else {
			if (fromDate != null && fromDate != "") {
				$scope.vesselMasterData.fromDate;
			} else {
				$scope.vesselMasterData.fromDate = null
			}

			if (toDate != null && toDate != "") {
				$scope.vesselMasterData.toDate;
			} else {
				$scope.vesselMasterData.toDate = null
			}

			isdate = false;

		}
 
		if (isdate == true) {
			if (fromDate < toDate) {
				$http.post('app/vesselMaster/add', vesselMasterData).success(function(result) {
					console.log("inside")
					if (result == false) {
						logger.logError("Vessel Code/Vessl Name/IMO Number already Exists!");
					} else {
						logger.logSuccess("Vessel Master added successfully");
						$location.path('vessel/master');
					}
				}).error(function(data) {
					console.log(data);
				});

			} else {
				logger.logError("From Date should be lesser than To Date");

			}

		} else {
			$http.post('app/vesselMaster/add', vesselMasterData).success(function(result) {
				console.log("inside")
				if (result == false) {
					logger.logError("Vessel Code and Vessl Name already Exists");
				} else {
					logger.logSuccess("Vessel Master added successfully");
					$location.path('vessel/master');
				}
			}).error(function(data) {
				console.log(data);
			});
		}

	}
	$scope.Duplicate = function(vesselMasterData) {
		$http.post('app/vesselMaster/checkVesselExist', vesselMasterData).success(function(result) {
			if (result.success = true) {
				if (result.code) {
					logger.logError("Vessel Code Already Exist");
				} else if (result.name) {
					logger.logError("Vessel Name Already Exist");
				} else {
					sharedProperties.clearObject();
					$scope.saveAfterDup(vesselMasterData);
				}
			} else {
				return false;
			}
		}).error(function(response) {
			return false;
		});
	};


	/**
	 * update functionality
	 */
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
	}, {
		"id": "BT009",
		"text": "LS Fuel Oil"
	},
	{
		"id": "BT011",
		"text": "Fuel Oil (HS)"
	}, {
		"id": "BT012",
		"text": "Fuel Oil (VLS)"

	}];



	$scope.update = function(vesselMasterForm, vesselMasterData) {
		/* $scope.vesselMasterData.fromDate = $('#fromDate').val();
		 $('#fromDate').blur();
		 $scope.vesselMasterData.toDate = $('#toDate').val();
		 $('#toDate').blur();*/
		var flag = false;
		if (new validationService().checkFormValidity($scope.vesselMasterForm)) {
			if (vesselMasterData.perAuxConsSea == null || vesselMasterData.perAuxConsSea == undefined || vesselMasterData.perAuxConsSea == '' || parseFloat(vesselMasterData.perAuxConsSea) == 0 || parseFloat(vesselMasterData.perAuxConsSea) <= 15) {

				if (($scope.vesselMasterData.isFlag != 'THIRD PARTY VESSEL') || ($scope.vesselMasterData.isFlag == 'THIRD PARTY VESSEL')) {

					/*
					 * var fdate = new Date(vesselMasterData.fromDate); var tdate =
					 * new Date(vesselMasterData.toDate); if(fdate < tdate){
					 */

					var sumOnUnder = parseFloat(vesselMasterData.noRefPointsUnder) + parseFloat(vesselMasterData.noRefPoints);

					var nominalTeus = vesselMasterData.nominalTeus;

					if (nominalTeus >= sumOnUnder) {
						if (vesselMasterData.netRegdTonnage < vesselMasterData.grossReg) {

							/*
							 * var isActive = $scope.vesselMasterData.isActive; isActive =
							 * "true" ? $scope.vesselMasterData.isActive = 'Y' :
							 * $scope.vesselMasterData.isActive = 'N';
							 * 
							 * var isFlag = $scope.vesselMasterData.isFlag isFlag =
							 * "true" ? $scope.vesselMasterData.isFlag = 'T' :
							 * $scope.vesselMasterData.isFlag = 'S';
							 */
							var isActive = $scope.vesselMasterData.isActive;
							$scope.vesselMasterData.isActive = isActive ? 'Y' : 'N';

							/*
							 * var isFlag = $scope.vesselMasterData.isFlag
							 * $scope.vesselMasterData.isFlag = isFlag ? 'T' : 'S';
							 */

							if ($scope.vesselMasterData.isFlag == 'Owned - MARSALINER') {
								$scope.vesselMasterData.isFlag = 'S';
							} else if ($scope.vesselMasterData.isFlag == 'Owned - Chartered out') {
								$scope.vesselMasterData.isFlag = 'O';
							} else if ($scope.vesselMasterData.isFlag == 'Chartered - MARSALINER') {
								$scope.vesselMasterData.isFlag = 'C';
							} else if ($scope.vesselMasterData.isFlag == 'JV Operated') {
								$scope.vesselMasterData.isFlag = 'J';
							} else if ($scope.vesselMasterData.isFlag == 'Third Party') {
								$scope.vesselMasterData.isFlag = 'T';
							} else if ($scope.vesselMasterData.isFlag == 'Owners Trading') {
								$scope.vesselMasterData.isFlag = 'R';
							} else if ($scope.vesselMasterData.isFlag == 'Owners - ThirdParty') {
								$scope.vesselMasterData.isFlag = 'U';
							} else if ($scope.vesselMasterData.isFlag == 'Owned Tonnage') {
								$scope.vesselMasterData.isFlag = 'V';
							}

							if ($scope.vesselMasterData.commVesselType == 'Owned - MARSALINER') {
								$scope.vesselMasterData.commVesselType = 'S';
							} else if ($scope.vesselMasterData.commVesselType == 'Owned - Chartered out') {
								$scope.vesselMasterData.commVesselType = 'O';
							} else if ($scope.vesselMasterData.commVesselType == 'Chartered - MARSALINER') {
								$scope.vesselMasterData.commVesselType = 'C';
							} else if ($scope.vesselMasterData.commVesselType == 'JV Operated') {
								$scope.vesselMasterData.commVesselType = 'J';
							} else if ($scope.vesselMasterData.commVesselType == 'Third Party') {
								$scope.vesselMasterData.commVesselType = 'T';
							} else if ($scope.vesselMasterData.commVesselType == 'Owners Trading') {
								$scope.vesselMasterData.commVesselType = 'R';
							} else if ($scope.vesselMasterData.commVesselType == 'Owners - ThirdParty') {
								$scope.vesselMasterData.commVesselType = 'U';
							} else if ($scope.vesselMasterData.commVesselType == 'Owned Tonnage') {
								$scope.vesselMasterData.commVesselType = 'V';
							}

							var isdate = false;
							var fromDate = $scope.vesselMasterData.fromDate;
							var toDate = $scope.vesselMasterData.toDate;

							if (fromDate != null && toDate != null && fromDate != "" && toDate != "") {

								isdate = true;
								var splitFArray = new Array();
								splitFArray = fromDate.split(" ");
								var splitTArray = new Array();
								splitTArray = toDate.split(" ");
								var fDate = splitFArray[0];
								var fTime = splitFArray[1];
								var tDate = splitTArray[0];
								var tTime = splitTArray[1];
								fromDate = fDate.split("/");
								fromDate = new Date(fromDate[2], fromDate[1] - 1, fromDate[0]);
								toDate = tDate.split("/");
								toDate = new Date(toDate[2], toDate[1] - 1, toDate[0]);

							}

							else {
								if (fromDate != null && fromDate != "") {
									$scope.vesselMasterData.fromDate;
								} else {
									$scope.vesselMasterData.fromDate = null
								}

								if (toDate != null && toDate != "") {
									$scope.vesselMasterData.toDate;
								} else {
									$scope.vesselMasterData.toDate = null
								}

								isdate = false;

							}
							if (isdate == true) {
								if (fromDate < toDate) {
									$http.post('app/vesselMaster/update', vesselMasterData).success(function(result) {

										if (result.success == false) {
											if (result.message != '') {
												logger.logError(result.message);
											} else {
												logger.logError("Vessel Name/IMO Number already Exists");
											}
										} else {
											logger.logSuccess("Vessel Master Updated successfully");
											$location.path('vessel/master');
										}
									}).error(function(data) {
										console.log("data" + data);
									});

								} else {
									logger.logError("From Date should be lesser than To Date");

								}

							} else {

								$http.post('app/vesselMaster/update', vesselMasterData).success(function(result) {

									if (result.success == false) {
										if (result.message != '') {
											logger.logError(result.message);
										} else {
											logger.logError("Vessel Name/IMO Number already Exists");
										}
									} else {
										logger.logSuccess("Vessel Master Updated successfully");
										$location.path('vessel/master');
									}
								}).error(function(data) {
									console.log("data" + data);
								});
							}

						} else {
							logger.logError(" Net Registered Tonnage value not to exceed Gross Registered Tonnage value");

						}
					} else {
						logger.logError("Nominal Capacity should not be lesser than Reefer points(ON/UNDER DECK)");

					}


				} else {

					logger.logError("Owners: Field is required!");
				}

			} else {
				if (parseFloat(vesselMasterData.perAuxConsSea) > 15) {
					logger.logError("Please enter Per Aux Cons @ Sea less than 15");
				} else {
					logger.logError("Please enter value for Per Aux Cons @ Sea");
				}

			}
		}
		else {
			toaster.pop('error', "Please fill the required fields",
                    logger.getErrorHtmlNew($scope.vesselMasterForm.$validationSummary), 5000, 'trustedHtml');                      }


	};


	$scope.CheckTypeofOperation = function(vesselMasterForm, vesselMasterData) {
		$http.post('app/vesselMaster/checkTypeofOperation', vesselMasterData).success(function(result) {
			console.log("inside")
			if (result.errors == "Exist") {
				logger.logError("Please Enter the valid from and to date");
			} else {
				$scope.update(vesselMasterForm, vesselMasterData);
			}
		}).error(function(data) {
			console.log(data);
		});
	}

	$scope.reset1 = function() {
		$scope.vesselMasterData = [];

		$http.post('app/vesselMaster/edit', vesselCode).success(function(result) {
			if (result.isEdit == false) {
				logger.logError("Please Try Again");
			} else {
				console.log("result");
				console.log(result.isFlag);
				$scope.vesselMasterData = result;
				$scope.vesselMasterData.isEdit = result.isEdit;
				if ($scope.vesselMasterData.isActive == 'Y') {
					$scope.vesselMasterData.isActive = true;
				} else {
					$scope.vesselMasterData.isActive = false;
				}

				if ($scope.vesselMasterData.isFlag == 'T') {
					$scope.vesselMasterData.isFlag = true;
				} else {
					$scope.vesselMasterData.isFlag = false;
				}
			}







		}).error(function(data) {

		});
	}



	/**
	 * Edit functionality
	 */
	$scope.isEdit = false;

	var vesselCode = $location.search().vesselCode;
	var vesAppId = $location.search().vesAppId;
	if (vesAppId != 0 && vesselCode != undefined) {
		$http.post('app/vesselMaster/editDraft', vesAppId).success(function(result) {
			if (result.isDraft == false) {
				logger.logError("Please Try Again");
			} else {
				console.log("result:::::::::VESSEL_MASTER_DRAFT_EDIT_DATA::::::::::::::::::::");
				console.log(result);
				$scope.vesselMasterData = result;
				$scope.vesselMasterData.isEdit = result.isEdit;
				if ($scope.vesselMasterData.isActive == 'Y') {
					$scope.vesselMasterData.isActive = true;
				} else {
					$scope.vesselMasterData.isActive = false;
				}

				/* if ($scope.vesselMasterData.isFlag =='T') {
					 $scope.vesselMasterData.isFlag = true;
				 } else {
					 $scope.vesselMasterData.isFlag = false;
				 }*/

				if ($scope.vesselMasterData.isFlag == 'S') {
					$scope.vesselMasterData.isFlag = 'Owned - MARSALINER';
				} else if ($scope.vesselMasterData.isFlag == 'O') {
					$scope.vesselMasterData.isFlag = 'Owned - Chartered out';
				} else if ($scope.vesselMasterData.isFlag == 'C') {
					$scope.vesselMasterData.isFlag = 'Chartered - MARSALINER';
				} else if ($scope.vesselMasterData.isFlag == 'J') {
					$scope.vesselMasterData.isFlag = 'JV Operated';
				} else if ($scope.vesselMasterData.isFlag == 'T') {
					$scope.vesselMasterData.isFlag = 'Third Party';
				}
				else if ($scope.vesselMasterData.isFlag == 'R') {
					$scope.vesselMasterData.isFlag = 'Owners Trading';
				}
				else if ($scope.vesselMasterData.isFlag == 'U') {
					$scope.vesselMasterData.isFlag = 'Owners - ThirdParty';
				}
				else if ($scope.vesselMasterData.isFlag == 'V') {
					$scope.vesselMasterData.isFlag = 'Owned Tonnage';
				}

				if ($scope.vesselMasterData.commVesselType == 'S') {
					$scope.vesselMasterData.commVesselType = 'Owned - MARSALINER';
				} else if ($scope.vesselMasterData.commVesselType == 'O') {
					$scope.vesselMasterData.commVesselType = 'Owned - Chartered out';
				} else if ($scope.vesselMasterData.commVesselType == 'C') {
					$scope.vesselMasterData.commVesselType = 'Chartered - MARSALINER';
				} else if ($scope.vesselMasterData.commVesselType == 'J') {
					$scope.vesselMasterData.commVesselType = 'JV Operated';
				} else if ($scope.vesselMasterData.commVesselType == 'T') {
					$scope.vesselMasterData.commVesselType = 'Third Party';
				}
				else if ($scope.vesselMasterData.commVesselType == 'R') {
					$scope.vesselMasterData.commVesselType = 'Owners Trading';
				}
				else if ($scope.vesselMasterData.commVesselType == 'U') {
					$scope.vesselMasterData.commVesselType = 'Owners - ThirdParty';
				}
				else if ($scope.vesselMasterData.commVesselType == 'V') {
					$scope.vesselMasterData.commVesselType = 'Owned Tonnage';
				} else {
					$scope.vesselMasterData.commVesselType = '';
				}
			}

		}).error(function(data) {

		});

	} else if (vesselCode != undefined) {
		$http.post('app/vesselMaster/edit', vesselCode).success(function(result) {

			if (result.isEdit == false) {
				logger.logError("Please Try Again");
			} else {
				console.log("result:::::::::VESSEL_MASTER_EDIT_DATA::::::::::::::::::::");
				console.log(result);
				$scope.vesselMasterData = result;
				$scope.vesselMasterData.isEdit = result.isEdit;
				$scope.vesselMasterData.oldVesselType = result.oldVesselType;
				$scope.vesselMasterData.nominalTeus = parseFloat(result.nominalTeus);
				$scope.vesselMasterData.grossReg = parseFloat(result.grossReg);
				$scope.vesselMasterData.vesselCapacity = parseFloat(result.vesselCapacity);
				$scope.vesselMasterData.netRegdTonnage = parseFloat(result.netRegdTonnage);
				$scope.vesselMasterData.summerDraft = parseFloat(result.summerDraft);
				$scope.vesselMasterData.perAuxConsSea = parseFloat(result.perAuxConsSea);

				if ($scope.vesselMasterData.isActive == 'Y') {
					$scope.vesselMasterData.isActive = true;
				} else {
					$scope.vesselMasterData.isActive = false;
				}

				/*
				 * if ($scope.vesselMasterData.isFlag =='T') {
				 * $scope.vesselMasterData.isFlag = true; } else {
				 * $scope.vesselMasterData.isFlag = false; }
				 */

				if ($scope.vesselMasterData.isFlag == 'S') {
					$scope.vesselMasterData.isFlag = 'Owned - MARSALINER';
				} else if ($scope.vesselMasterData.isFlag == 'O') {
					$scope.vesselMasterData.isFlag = 'Owned - Chartered out';
				} else if ($scope.vesselMasterData.isFlag == 'C') {
					$scope.vesselMasterData.isFlag = 'Chartered - MARSALINER';
				} else if ($scope.vesselMasterData.isFlag == 'J') {
					$scope.vesselMasterData.isFlag = 'JV Operated';
				} else if ($scope.vesselMasterData.isFlag == 'T') {
					$scope.vesselMasterData.isFlag = 'Third Party';
				} else if ($scope.vesselMasterData.isFlag == 'R') {
					$scope.vesselMasterData.isFlag = 'Owners Trading';
				} else if ($scope.vesselMasterData.isFlag == 'U') {
					$scope.vesselMasterData.isFlag = 'Owners - ThirdParty';
				} else if ($scope.vesselMasterData.isFlag == 'V') {
					$scope.vesselMasterData.isFlag = 'Owned Tonnage';
				}

				if ($scope.vesselMasterData.commVesselType == 'S') {
					$scope.vesselMasterData.commVesselType = 'Owned - MARSALINER';
				} else if ($scope.vesselMasterData.commVesselType == 'O') {
					$scope.vesselMasterData.commVesselType = 'Owned - Chartered out';
				} else if ($scope.vesselMasterData.commVesselType == 'C') {
					$scope.vesselMasterData.commVesselType = 'Chartered - MARSALINER';
				} else if ($scope.vesselMasterData.commVesselType == 'J') {
					$scope.vesselMasterData.commVesselType = 'JV Operated';
				} else if ($scope.vesselMasterData.commVesselType == 'T') {
					$scope.vesselMasterData.commVesselType = 'Third Party';
				} else if ($scope.vesselMasterData.commVesselType == 'R') {
					$scope.vesselMasterData.commVesselType = 'Owners Trading';
				} else if ($scope.vesselMasterData.commVesselType == 'U') {
					$scope.vesselMasterData.commVesselType = 'Owners - ThirdParty';
				} else if ($scope.vesselMasterData.commVesselType == 'V') {
					$scope.vesselMasterData.commVesselType = 'Owned Tonnage';
				}


				$http.post('app/vesselMaster/getTypeList', vesselCode).success(function(data) {
					console.log("typelist");
					if ($scope.vesselMasterData.isEdit == true) {
						$scope.typeFlag = data.vesselTypeList;
						//$scope.typeFlag.push($scope.vesselMasterData.isFlag);
					}
				}).error(function(data) {

				});
			}

		}).error(function(data) {

		});



	}

	// cancel Functionality

	$scope.cancel = function() {
		$location.path("vessel/master");
	};

});

/**
 * typeahead suggest ***********************
 */
'use strict';
app.filter('concatVesselName', function() {
	return function(input, viewValue) {
		if (input && input.length) {
			var obj = {};
			obj.vesselName = viewValue;
			if (input.indexOf(viewValue) === -1) {
				input.unshift(obj);
			}
			return input;
		} else {
			return [];
		}
	};
});
app.filter('concatVesselCode', function() {
	return function(input, viewValue) {
		if (input && input.length) {
			var obj = {};
			obj.vesselCode = viewValue;
			if (input.indexOf(viewValue) === -1) {
				input.unshift(obj);
			}
			return input;
		} else {
			return [];
		}
	};










});

app.controller('vesselTypeCheckCtrl', function($stateParams, $scope, $rootScope, $http, $location, logger, utilsService, $state, $window, ngDialog) {

	$scope.rowCollectionVType = [];
	$scope.cancelPopup = function() {
		ngDialog.close();
	};

	for(var i = 0 ; i < $scope.objDtl.length; i++) {
		
		if ($scope.objDtl[i].oldVesselType == 'S') {
			$scope.objDtl[i].isFlag = 'Owned - MARSALINER';
		} else if ($scope.objDtl[i].oldVesselType == 'O') {
			$scope.objDtl[i].isFlag = 'Owned - Chartered out';
		} else if ($scope.objDtl[i].oldVesselType == 'C') {
			$scope.objDtl[i].isFlag = 'Chartered - MARSALINER';
		} else if ($scope.objDtl[i].oldVesselType == 'J') {
			$scope.objDtl[i].isFlag = 'JV Operated';
		} else if ($scope.objDtl[i].oldVesselType == 'T') {
			$scope.objDtl[i].isFlag = 'Third Party';
		}
		else if ($scope.objDtl[i].oldVesselType == 'R') {
			$scope.objDtl[i].isFlag = 'Owners Trading';
		}
		else if ($scope.objDtl[i].oldVesselType == 'U') {
			$scope.objDtl[i].isFlag = 'Owners - ThirdParty';
		}
		else if ($scope.objDtl[i].oldVesselType == 'V') {
			$scope.objDtl[i].isFlag = 'Owned Tonnage';
		}
		
	};

	$scope.rowCollectionVType = $scope.objDtl;


});
