'use strict';
app.controller('insuranceMasterListCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, 
        utilsService, sharedProperties, $state,validationService) {

	$scope.rowCollection = [];
	$scope.displayedCollection = [];
    $scope.itemsByPage = 150;
	$scope.getList = function() {
		var url = 'app/insurancemaster/list';
		$http.get(url).success(function(data) {
			if (data.success == true) {
				$scope.rowCollection = $scope.rowCollection.concat(data.lInsuranceMasterBean);
				console.log("*********")
				console.log($scope.rowCollection)
			}
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});
	};

	$scope.getList();

	$scope.add = function() {
		$state.go('app.insurance.master.add');
	}

	$scope.editRow = function(vesselCode, ownerType) {
		$state.go('app.insurance.master.edit', {
			ownerType : ownerType,
			vesselCode : vesselCode
		});
	}

	$scope.deleteRow = function(insuranceMasterId, index) {
		ngDialog.openConfirm().then(function() {
			var myURL = 'app/insurancemaster/deleteinsurancemaster/' + insuranceMasterId;
			$http.get(myURL).success(function(data) {
				if (data == true) {
					$scope.displayedCollection.splice(findObjectIndex(insuranceMasterId, $scope.displayedCollection, 'insuranceMasterId'), 1);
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

app.controller('insuranceMasterAddCtrl', function($scope, $rootScope, $http, $location, logger, 
        $log, ngDialog, $modal, utilsService, sharedProperties, $state, validationService, toaster, $stateParams,$controller) {

	$scope.ownnedVesselList = [];
	$scope.chartedVesselList = [];
	$scope.chartedSsfVesselList = [];
	$scope.chartedJvVesselList = [];
	$scope.chartedOwnedVesselList = [];
	$scope.ownersTradingVesselList = [];
	$scope.ownersThirdPartyVesselList = [];
	$scope.vesselList = [];

	$scope.ownerList = [];
	$scope.insurerList = [];
	$scope.clubList = [];
	$scope.brokerList = [];
	$scope.portList = [];
	$scope.allocationTypeList = [];

	$scope.lInsuranceMasterBean = [];
	$scope.vesselCode = '';
	$scope.ownerType = '';
	$scope.ownerName = '';
	
	$scope.selectedYear = new Date().getFullYear();
	console.log($scope.selectedYear);
	$scope.listOfYears = [];

	$scope.isOwned = false;
	$scope.isCharted = false;
	$scope.isEdit = false;

	function setOwnerType(ownerType) {
	    $scope.vesselList=[];
		$scope.isOwned = false;
		$scope.isCharted = false;
		if (ownerType == "S") {
			$scope.isOwned = true;
			$scope.vesselList = $scope.ownnedVesselList;
		} else if (ownerType == "C") {
			$scope.isCharted = true;
			$scope.vesselList = $scope.chartedSsfVesselList;
		}/*else if (ownerType == "O") {
            $scope.isOwned = true;
            $scope.vesselList = $scope.chartedOwnedVesselList;
        }else if (ownerType == "J") {
            $scope.isCharted = true;
            $scope.vesselList = $scope.chartedJvVesselList;
        }else if (ownerType == "T") {
            $scope.isCharted = true;
            $scope.vesselList = $scope.chartedVesselList;
        }
        else if (ownerType == "R") {
            $scope.isCharted = true;
            $scope.vesselList = $scope.ownersTradingVesselList;
        }
        else if (ownerType == "U") {
            $scope.isCharted = true;
            $scope.vesselList = $scope.ownersThirdPartyVesselList;
        }*/
		

		if (!utilsService.isUndefinedOrNull($scope.vesselCode)) {
			for (var index = 0; index < $scope.vesselList.length; index++) {
				if ($scope.vesselList[index].id == $scope.vesselCode) {
				    console.log($scope.vesselList[index])
					$scope.grt = $scope.vesselList[index].grt;
				    $scope.built=$scope.vesselList[index].built;
				    $scope.draft=$scope.vesselList[index].draft;
				}
			}
		}
	}

	function filterIns(list) {
		for (var index = 0; index < list.length; index++) {
			$scope.listOfYears.push(list[index].forYear);
		}
		$scope.lInsuranceMasterBean = $scope.lInsuranceMasterBean.concat(list);
	}

	$scope.changeOwner = function(ownerType) {
		$scope.isEdit = false;
		$scope.vesselCode = '';
		$scope.lInsuranceMasterBean = [];
		setOwnerType(ownerType);
	};

	$scope.getDropDownValues = function() {
		$http.get('app/insurancemaster/getdropdowns').success(function(data) {
			if (data.success) {
				$scope.ownerList = data.lOwnerBean;
				$scope.insurerList = data.lInsurerBean;
				$scope.clubList = data.lClubBean;
				$scope.brokerList = data.lBrokerBean;
				$scope.allocationTypeList = data.lAllocationType;
			//	$scope.chartedVesselList = data.mVesselList['T'];
				$scope.ownnedVesselList = data.mVesselList['S'];
				$scope.chartedSsfVesselList = data.mVesselList['C'];
			  //  $scope.chartedJvVesselList = data.mVesselList['J'];
			 //   $scope.chartedOwnedVesselList = data.mVesselList['O'];
			  //  $scope.ownersTradingVesselList = data.mVesselList['R'];
             //   $scope.ownersThirdPartyVesselList = data.mVesselList['U'];
				setOwnerType($stateParams.ownerType);
				console.log( data.mVesselList['S']);
				console.log( data.mVesselList['C']);
			}
		}).error(function(data) {
		});
	};
	 $http.get('app/Quotation/getPort').success(function(datas) {
	     $scope.portList = datas.lQuotationBean;
	     console.log("PORT LIST");
	     console.log($scope.portList);
     }).error(function(data) {
     });

	$scope.getInsuranceMaster = function() {
		$http.get('app/insurancemaster/getinsurancemaster/' + $scope.vesselCode).success(function(data) {
			if (data.success) {
				filterIns(data.lInsuranceMasterBean);
			}
		}).error(function(data) {
		});
	};

	var watchIntVal = 0;
	$scope.$watch('vesselCode', function(newVal, oldVal) {
		if (!utilsService.isUndefinedOrNull($scope.vesselCode)) {
			$scope.lInsuranceMasterBean = [];
			$scope.listOfYears = [];
			$scope.isEdit = true;
			$scope.getInsuranceMaster();
			console.log($scope.vesselList)
			for (var index = 0; index < $scope.vesselList.length; index++) {
				console.log($scope.vesselList[index].id == newVal);
				if ($scope.vesselList[index].id == newVal) {
				    console.log($scope.vesselList[index])
                    $scope.grt = $scope.vesselList[index].grt;
                    $scope.built=$scope.vesselList[index].built;
                    $scope.draft=$scope.vesselList[index].draft;
				}
			}
		}
	}, true);

	if (!utilsService.isUndefinedOrNull($stateParams.vesselCode) && !utilsService.isUndefinedOrNull($stateParams.ownerType)) {
		$scope.vesselCode = $stateParams.vesselCode;
		$scope.ownerType = $stateParams.ownerType;
		$scope.isEdit = true;
	}

	$scope.getDropDownValues();

	/** ***********Util Func***************** */

	$scope.addInsurance = function(selectedYear) {
		var yrNotExists = true;
		for ( var yearIndex in $scope.listOfYears) {
			if (selectedYear == $scope.listOfYears[yearIndex]) {
				yrNotExists = false;
			}
		}
		if (yrNotExists) {
			var index = $scope.listOfYears.length;
			$scope.listOfYears.push(selectedYear);
			var insMasterTmp = {
				forYear : selectedYear,
				vesselCode : $scope.vesselCode,
				ownerType : $scope.ownerType,
				insuranceMasterId : 0,
				insuranceTypeHMBean : {
					insuranceTypeId : 0
				},
				insuranceTypePIBean : {
					insuranceTypeId : 0
				},
				insuranceTypeCLBean : {
					insuranceTypeId : 0
				},
				insuranceTypeLOHBean : {
                    insuranceTypeId : 0
                },
				insuranceTypeCLASSOTBean : {
                    insuranceTypeId : 0
                },
                insuranceTypeCLASSTWOBean : {
                    insuranceTypeId : 0
                },
				insuranceTypeCLASSTBean : {
                    insuranceTypeId : 0
                },
				lInsuranceTypeAWRBean : [],
				lInsuranceTypeKNRLOHBean : []
			};
			$scope.lInsuranceMasterBean.push(insMasterTmp);
		} else {
			logger.logError("Data Already Exists");
		}
	};

	/*$scope.$validationOptions = {
		isolatedScope : $scope
	};*/

	/** *****************HM********************* */
	$scope.saveHM = function(insuranceMasterBean, formName) {
	  //  if (new validationService().checkFormValidity(formName)) {
        /*var requiredFields = [ {
            friendlyName : 'From Date',
            value : insuranceMasterBean.insuranceTypeHMBean.fromDate
        }, {
            friendlyName : 'To Date',
            value : insuranceMasterBean.insuranceTypeHMBean.toDate
        }, {
            friendlyName : 'Broker',
            value : insuranceMasterBean.insuranceTypeHMBean.brokerCode
        }, {
            friendlyName : 'Insurer',
            value : insuranceMasterBean.insuranceTypeHMBean.insurerCode
        }, {
            friendlyName : 'Value',
            value : insuranceMasterBean.insuranceTypeHMBean.value
        }, {
            friendlyName : 'Increased Value',
            value : insuranceMasterBean.insuranceTypeHMBean.increasedValue
        }, {
            friendlyName : 'Rate for Value',
            value : insuranceMasterBean.insuranceTypeHMBean.rateValue
        }, {
            friendlyName : 'Rate for IV',
            value : insuranceMasterBean.insuranceTypeHMBean.rateIncreasedValue
        }, {
            friendlyName : 'Rate for War Risk',
            value : insuranceMasterBean.insuranceTypeHMBean.rateWarRisk
        }, {
            friendlyName : 'Premium for Value',
            value : insuranceMasterBean.insuranceTypeHMBean.premiumValue
        }, {
            friendlyName : 'Premium for IV',
            value : insuranceMasterBean.insuranceTypeHMBean.premiumIncreasedValue
        }, {
            friendlyName : 'Premium for War Risk',
            value : insuranceMasterBean.insuranceTypeHMBean.premiumWarRisk
        }, {
            friendlyName : 'Deductibles',
            value : insuranceMasterBean.insuranceTypeHMBean.deductibles
        }, {
            friendlyName : 'Total Premium',
            value : insuranceMasterBean.insuranceTypeHMBean.total
        }, {
            friendlyName : 'MDAD',
            value : insuranceMasterBean.insuranceTypeHMBean.mdad
        } ];
        requiredFields = utilsService.requiredValidation(requiredFields);*/

       // if (requiredFields.length == 0) {
            var insuranceMasterBeanReq = {
                vesselCode : $scope.vesselCode,
                insuranceMasterId : insuranceMasterBean.insuranceMasterId,
                forYear : insuranceMasterBean.forYear,
                ownerType : $scope.ownerType,
                insuranceTypeCode : "HM"
            };
            insuranceMasterBeanReq.insuranceTypeHMBean = angular.copy(insuranceMasterBean.insuranceTypeHMBean)
            insuranceMasterBeanReq.insuranceTypeHMBean = withoutCommaFilter(insuranceMasterBeanReq.insuranceTypeHMBean, [ 'premiumValue', 'premiumIncreasedValue', 'premiumWarRisk', 'value', 'increasedValue', 'deductibles', 'mdad', 'total' ]);
            //insuranceMasterBeanReq.insuranceTypeHMBean.fromDate = moment(insuranceMasterBeanReq.insuranceTypeHMBean.fromDate, "DD/MM/YYYY").format("YYYY-MM-DD");
            //insuranceMasterBeanReq.insuranceTypeHMBean.toDate = moment(insuranceMasterBeanReq.insuranceTypeHMBean.toDate, "DD/MM/YYYY").format("YYYY-MM-DD");
            $http.post('app/insurancemaster/saveinsurancemaster', insuranceMasterBeanReq).success(function(data) {
                if (data.success) {
                    insuranceMasterBean.insuranceMasterId = data.insuranceMasterBean.insuranceMasterId;
                    insuranceMasterBean.insuranceTypeHMBean = data.insuranceMasterBean.insuranceTypeHMBean;
                    logger.logSuccess("Successfully Saved");
                } else {
                    logger.logError("Error Please Try Again");
                }
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
       /* } else {
            toaster.pop('error', "Please fill the required fields",logger.getErrorHtmlNew(formName.$validationSummary), 5500, 'trustedHtml');
            //toaster.pop('error', "Please correct the errors", logger.getErrorHtmlNew(requiredFields), 555000, 'trustedHtml');
        }*/
    };
	/** *********PI************ */
	$scope.savePI = function(insuranceMasterBean, formName) {
		/*var requiredFields = [ {
			friendlyName : 'Broker',
			value : insuranceMasterBean.insuranceTypePIBean.brokerCode
		}, {
			friendlyName : 'Club',
			value : insuranceMasterBean.insuranceTypePIBean.clubCode
		}, {
			friendlyName : 'From Date',
			value : insuranceMasterBean.insuranceTypePIBean.fromDate
		}, {
			friendlyName : 'To Date',
			value : insuranceMasterBean.insuranceTypePIBean.toDate
		}, {
			friendlyName : 'GRT',
			value : $scope.grt
		}, {
			friendlyName : 'Rate(USD)',
			value : insuranceMasterBean.insuranceTypePIBean.rate
		}, {
			friendlyName : 'XS Loss',
			value : insuranceMasterBean.insuranceTypePIBean.xsLoss
		}, {
			friendlyName : 'Adjustment',
			value : insuranceMasterBean.insuranceTypePIBean.adjustment
		}, {
			friendlyName : 'P&I Premium',
			value : insuranceMasterBean.insuranceTypePIBean.pniPremium
		}, {
			friendlyName : 'FD&D Premium',
			value : insuranceMasterBean.insuranceTypePIBean.fdndPremium
		}, {
			friendlyName : 'Total P&I + FD&D Premium',
			value : insuranceMasterBean.insuranceTypePIBean.totalFdndPniPremium
		}, {
			friendlyName : 'Collision Claims',
			value : insuranceMasterBean.insuranceTypePIBean.collisionClaims
		}, {
			friendlyName : 'Fixed & Floating Objects',
			value : insuranceMasterBean.insuranceTypePIBean.fixednfloatingObjects
		}, {
			friendlyName : 'Cargo Claims',
			value : insuranceMasterBean.insuranceTypePIBean.cargoClaims
		}, {
			friendlyName : 'Crew Claims',
			value : insuranceMasterBean.insuranceTypePIBean.crewClaims
		}, {
			friendlyName : 'All other Claims',
			value : insuranceMasterBean.insuranceTypePIBean.allOtherClaims
		} ];*/

		//requiredFields = utilsService.requiredValidation(requiredFields);
	    if (new validationService().checkFormValidity(formName)) {
		//if (requiredFields.length == 0) {
			console.log($scope[formName]);
			var insuranceMasterBeanReq = {
				vesselCode : $scope.vesselCode,
				insuranceMasterId : insuranceMasterBean.insuranceMasterId,
				forYear : insuranceMasterBean.forYear,
				ownerType : $scope.ownerType,
				insuranceTypeCode : "PI"
			};
			insuranceMasterBeanReq.insuranceTypePIBean = angular.copy(insuranceMasterBean.insuranceTypePIBean);
			insuranceMasterBeanReq.insuranceTypePIBean = withoutCommaFilter(insuranceMasterBeanReq.insuranceTypePIBean, [ 'xsLoss', 'adjustment', 'fdndPremium', 'pniPremium', 'totalFdndPniPremium', 'collisionClaims', 'fixednfloatingObjects', 'cargoClaims', 'crewClaims', 'allOtherClaims' ]);
			//insuranceMasterBeanReq.insuranceTypePIBean.fromDate = formatDate(insuranceMasterBeanReq.insuranceTypePIBean.fromDate);
			//insuranceMasterBeanReq.insuranceTypePIBean.toDate = formatDate(insuranceMasterBeanReq.insuranceTypePIBean.toDate);
			insuranceMasterBeanReq.insuranceTypePIBean.grt = $scope.grt;
			$http.post('app/insurancemaster/saveinsurancemaster', insuranceMasterBeanReq).success(function(data) {
				if (data.success) {
					insuranceMasterBean.insuranceTypePIBean = data.insuranceMasterBean.insuranceTypePIBean;
					insuranceMasterBean.insuranceMasterId = data.insuranceMasterBean.insuranceMasterId;
					logger.logSuccess("Successfully Saved");
				} else {
					logger.logError("Error Please Try Again");
				}
			}).error(function(data) {
				logger.logError("Error Please Try Again");
			});
		} else {
		    toaster.pop('error', "Please fill the required fields", 
                    logger.getErrorHtmlNew(formName.$validationSummary), 5500, 'trustedHtml');
		}
	};
	/** *********KNRLOH************ */

	$scope.addKNRLOH = function(insuranceMasterBean) {
		var insTypeKNRLOHTmp = {
			insuranceTypeId : 0,
			insuranceMasterId : insuranceMasterBean.insuranceMasterId,
			brokerCode : null,
			insurerCode : null,
			fromDate : null,
			toDate : null,
			allocationTypeCode : null,
			count : 0,
			portRotation : null,
			knrPremium : null,
			lohPremium : null,
			totalPremium : null,
			remarksWithCalc : null
		};
		insuranceMasterBean.lInsuranceTypeKNRLOHBean.push(insTypeKNRLOHTmp);
	};
	$scope.saveKNRLOH = function(insuranceMasterBean, formName) {
		var insuranceMasterBeanReq = {
			vesselCode : $scope.vesselCode,
			insuranceMasterId : insuranceMasterBean.insuranceMasterId,
			forYear : insuranceMasterBean.forYear,
			ownerType : $scope.ownerType,
			insuranceTypeCode : "KNRLOH"
		};
		insuranceMasterBeanReq.lInsuranceTypeKNRLOHBean = angular.copy(insuranceMasterBean.lInsuranceTypeKNRLOHBean);
		var requiredFields = [];
		var indexInit = 1;
		/*for ( var indexKey in insuranceMasterBeanReq.lInsuranceTypeKNRLOHBean) {
			requiredFields.push({
				friendlyName : 'Broker ' + indexInit,
				value : insuranceMasterBeanReq.lInsuranceTypeKNRLOHBean[indexKey].brokerCode
			});
			requiredFields.push({
				friendlyName : 'Insurer ' + indexInit,
				value : insuranceMasterBeanReq.lInsuranceTypeKNRLOHBean[indexKey].insurerCode
			});
			requiredFields.push({
				friendlyName : 'From Date ' + indexInit,
				value : insuranceMasterBeanReq.lInsuranceTypeKNRLOHBean[indexKey].fromDate
			});
			requiredFields.push({
				friendlyName : 'To Date ' + indexInit,
				value : insuranceMasterBeanReq.lInsuranceTypeKNRLOHBean[indexKey].toDate
			});
			requiredFields.push({
				friendlyName : 'Allocation Type ' + indexInit,
				value : insuranceMasterBeanReq.lInsuranceTypeKNRLOHBean[indexKey].allocationTypeCode
			});
			requiredFields.push({
				friendlyName : 'Count ' + indexInit,
				value : insuranceMasterBeanReq.lInsuranceTypeKNRLOHBean[indexKey].count
			});
			requiredFields.push({
				friendlyName : 'Port Rotation ' + indexInit,
				value : insuranceMasterBeanReq.lInsuranceTypeKNRLOHBean[indexKey].portRotation
			});
			requiredFields.push({
				friendlyName : 'K&R Premium ' + indexInit,
				value : insuranceMasterBeanReq.lInsuranceTypeKNRLOHBean[indexKey].knrPremium
			});
			requiredFields.push({
				friendlyName : 'LOH Premium ' + indexInit,
				value : insuranceMasterBeanReq.lInsuranceTypeKNRLOHBean[indexKey].lohPremium
			});
			requiredFields.push({
				friendlyName : 'Total Premium ' + indexInit,
				value : insuranceMasterBeanReq.lInsuranceTypeKNRLOHBean[indexKey].totalPremium
			});
			requiredFields.push({
				friendlyName : 'Remarks/Calculation ' + indexInit,
				value : insuranceMasterBeanReq.lInsuranceTypeKNRLOHBean[indexKey].remarksWithCalc
			});
			indexInit = indexInit + 1;
		}

		requiredFields = utilsService.requiredValidation(requiredFields);*/
		if (new validationService().checkFormValidity(formName)) {
		//if (requiredFields.length == 0) {
			for ( var indexKey in insuranceMasterBeanReq.lInsuranceTypeKNRLOHBean) {
				var insKNRLOHTmp = insuranceMasterBeanReq.lInsuranceTypeKNRLOHBean[indexKey];
				//insKNRLOHTmp.fromDate = formatDate(insKNRLOHTmp.fromDate);
				//insKNRLOHTmp.toDate = formatDate(insKNRLOHTmp.toDate);
				insKNRLOHTmp = withoutCommaFilter(insKNRLOHTmp, [ 'knrPremium', 'lohPremium', 'totalPremium' ]);
			}
			console.log(insuranceMasterBeanReq);
			$http.post('app/insurancemaster/saveinsurancemaster', insuranceMasterBeanReq).success(function(data) {
				if (data.success) {
					insuranceMasterBean.lInsuranceTypeKNRLOHBean = data.insuranceMasterBean.lInsuranceTypeKNRLOHBean;
					insuranceMasterBean.insuranceMasterId = data.insuranceMasterBean.insuranceMasterId;
					logger.logSuccess("Successfully Saved");
				} else {
					logger.logError("Error Please Try Again");
				}
			}).error(function(data) {
				logger.logError("Error Please Try Again");
			});
		} else {
		    toaster.pop('error', "Please fill the required fields", 
                    logger.getErrorHtmlNew(formName.$validationSummary), 5500, 'trustedHtml');
			//toaster.pop('error', "Please correct the errors", logger.getErrorHtmlNew(requiredFields), 555000, 'trustedHtml');
		}
	};
	/** *********AWR************ */

	$scope.addAWR = function(insuranceMasterBean) {
		var insTypeAWRTmp = {
			insuranceTypeId : 0,
			insuranceMasterId : insuranceMasterBean.insuranceMasterId,
			brokerCode : null,
			insurerCode : null,
			fromDate : null,
			toDate : null,
			allocationTypeCode : null,
			count : null,
			portRotation : null,
			premium : null,
			remarksWithCalc : null,
			port: null
		};
		insuranceMasterBean.lInsuranceTypeAWRBean.push(insTypeAWRTmp);
	};

	$scope.saveAWR = function(insuranceMasterBean,formName) {
debugger;
		var insuranceMasterBeanReq = {
			vesselCode : $scope.vesselCode,
			insuranceMasterId : insuranceMasterBean.insuranceMasterId,
			forYear : insuranceMasterBean.forYear,
			ownerType : $scope.ownerType,
			insuranceTypeCode : "AWR"
		};

		insuranceMasterBeanReq.lInsuranceTypeAWRBean = angular.copy(insuranceMasterBean.lInsuranceTypeAWRBean);

		var requiredFields = [];
		var indexInit = 1;
		/*for ( var indexKey in insuranceMasterBeanReq.lInsuranceTypeAWRBean) {
			requiredFields.push({
				friendlyName : 'Broker ' + indexInit,
				value : insuranceMasterBeanReq.lInsuranceTypeAWRBean[indexKey].brokerCode
			});
			requiredFields.push({
				friendlyName : 'Insurer ' + indexInit,
				value : insuranceMasterBeanReq.lInsuranceTypeAWRBean[indexKey].insurerCode
			});
			requiredFields.push({
				friendlyName : 'From Date ' + indexInit,
				value : insuranceMasterBeanReq.lInsuranceTypeAWRBean[indexKey].fromDate
			});
			requiredFields.push({
				friendlyName : 'To Date ' + indexInit,
				value : insuranceMasterBeanReq.lInsuranceTypeAWRBean[indexKey].toDate
			});
			requiredFields.push({
				friendlyName : 'Allocation Type ' + indexInit,
				value : insuranceMasterBeanReq.lInsuranceTypeAWRBean[indexKey].allocationTypeCode
			});
			requiredFields.push({
				friendlyName : 'Count ' + indexInit,
				value : insuranceMasterBeanReq.lInsuranceTypeAWRBean[indexKey].count
			});
			requiredFields.push({
				friendlyName : 'Port Rotation ' + indexInit,
				value : insuranceMasterBeanReq.lInsuranceTypeAWRBean[indexKey].portRotation
			});
			requiredFields.push({
				friendlyName : 'Premium ' + indexInit,
				value : insuranceMasterBeanReq.lInsuranceTypeAWRBean[indexKey].premium
			});
			requiredFields.push({
				friendlyName : 'Remarks/Calculation ' + indexInit,
				value : insuranceMasterBeanReq.lInsuranceTypeAWRBean[indexKey].remarksWithCalc
			});
			indexInit = indexInit + 1;
		}

		requiredFields = utilsService.requiredValidation(requiredFields);*/
		if (new validationService().checkFormValidity(formName)) {
		    
			for ( var indexKey in insuranceMasterBeanReq.lInsuranceTypeAWRBean) {
				var insAWRTmp = insuranceMasterBeanReq.lInsuranceTypeAWRBean[indexKey];
				//insAWRTmp.fromDate = formatDate(insAWRTmp.fromDate);
				//insAWRTmp.toDate = formatDate(insAWRTmp.toDate);
				insAWRTmp = withoutCommaFilter(insAWRTmp, [ 'premium' ]);
			}
			$http.post('app/insurancemaster/saveinsurancemaster', insuranceMasterBeanReq).success(function(data) {
				if (data.success) {
					insuranceMasterBean.lInsuranceTypeAWRBean = data.insuranceMasterBean.lInsuranceTypeAWRBean;
					insuranceMasterBean.insuranceMasterId = data.insuranceMasterBean.insuranceMasterId;
					logger.logSuccess("Successfully Saved");
				} else {
					logger.logError("Error Please Try Again");
				}
			}).error(function(data) {
				logger.logError("Error Please Try Again");
			});
		
		} else {
		    toaster.pop('error', "Please fill the required fields", 
                    logger.getErrorHtmlNew(formName.$validationSummary), 5500, 'trustedHtml');
			/*toaster.pop('error', "Please correct the errors", logger.getErrorHtmlNew(requiredFields), 555000, 'trustedHtml');*/
		}
	};
	/** *********CL************ */
	$scope.saveCL = function(insuranceMasterBean, formName) {
		/*var requiredFields = [ {
			friendlyName : 'GRT',
			value : $scope.grt
		}, {
			friendlyName : 'Broker',
			value : insuranceMasterBean.insuranceTypeCLBean.brokerCode
		}, {
			friendlyName : 'Club',
			value : insuranceMasterBean.insuranceTypeCLBean.clubCode
		}, {
			friendlyName : 'From Date',
			value : insuranceMasterBean.insuranceTypeCLBean.fromDate
		}, {
			friendlyName : 'To Date',
			value : insuranceMasterBean.insuranceTypeCLBean.toDate
		}, {
			friendlyName : 'No of Days',
			value : insuranceMasterBean.insuranceTypeCLBean.noOfDays
		}, {
			friendlyName : 'Min No of Days',
			value : insuranceMasterBean.insuranceTypeCLBean.minNoOfDays
		}, {
			friendlyName : 'Rate for P&I',
			value : insuranceMasterBean.insuranceTypeCLBean.ratePNI
		}, {
			friendlyName : 'Premium for P&I',
			value : insuranceMasterBean.insuranceTypeCLBean.premiumPNI
		}, {
			friendlyName : 'Rate for DTH/H&M',
			value : insuranceMasterBean.insuranceTypeCLBean.rateDTHHNM
		}, {
			friendlyName : 'Premium for DTH/H&M',
			value : insuranceMasterBean.insuranceTypeCLBean.premiumDTHHNM
		}, {
			friendlyName : 'Value for FD&D',
			value : insuranceMasterBean.insuranceTypeCLBean.valueFDND
		}, {
			friendlyName : 'Premium for FD&D',
			value : insuranceMasterBean.insuranceTypeCLBean.premiumFDND
		}, {
			friendlyName : 'Value for Bunker',
			value : insuranceMasterBean.insuranceTypeCLBean.valueBunker
		}, {
			friendlyName : 'Rate for Bunker (USD)',
			value : insuranceMasterBean.insuranceTypeCLBean.rateBunker
		}, {
			friendlyName : 'Premium for Bunker',
			value : insuranceMasterBean.insuranceTypeCLBean.premiumBunker
		}, {
			friendlyName : 'Total Premium',
			value : insuranceMasterBean.insuranceTypeCLBean.totalPremium
		}, {
			friendlyName : 'Per Day Premium',
			value : insuranceMasterBean.insuranceTypeCLBean.perDayPremium
		} ];

		console.log(requiredFields);

		requiredFields = utilsService.requiredValidation(requiredFields);*/
		//console.log(requiredFields);
		if (new validationService().checkFormValidity(formName)) {
		//if (requiredFields.length == 0) {
			var insuranceMasterBeanReq = {
				vesselCode : $scope.vesselCode,
				insuranceMasterId : insuranceMasterBean.insuranceMasterId,
				forYear : insuranceMasterBean.forYear,
				ownerType : $scope.ownerType,
				insuranceTypeCode : "CL"
			};
			insuranceMasterBeanReq.insuranceTypeCLBean = angular.copy(insuranceMasterBean.insuranceTypeCLBean);
			insuranceMasterBeanReq.insuranceTypeCLBean = withoutCommaFilter(insuranceMasterBeanReq.insuranceTypeCLBean, [ 'valueFDND', 'valueBunker', 'premiumDTHHNM', 'premiumPNI', 'premiumFDND', 'premiumBunker','valueCreditBunker', 'premiumCreditDTHHNM', 'premiumCreditPNI', 'premiumCreditFDND', 'premiumCreditBunker', 'totalPremium', 'perDayPremium', 'totalCreditPremium', 'perDayCreditPremium' ]);
			//insuranceMasterBeanReq.insuranceTypeCLBean.fromDate = formatDate(insuranceMasterBeanReq.insuranceTypeCLBean.fromDate);
			//insuranceMasterBeanReq.insuranceTypeCLBean.toDate = formatDate(insuranceMasterBeanReq.insuranceTypeCLBean.toDate);
			insuranceMasterBeanReq.insuranceTypeCLBean.grt = $scope.grt;
			$http.post('app/insurancemaster/saveinsurancemaster', insuranceMasterBeanReq).success(function(data) {
				if (data.success) {
					insuranceMasterBean.insuranceTypeCLBean = data.insuranceMasterBean.insuranceTypeCLBean;
					insuranceMasterBean.insuranceMasterId = data.insuranceMasterBean.insuranceMasterId;
					logger.logSuccess("Successfully Saved");
				} else {
					logger.logError("Error Please Try Again");
				}
			}).error(function(data) {
				logger.logError("Error Please Try Again");
			});
		} else {
		    toaster.pop('error', "Please fill the required fields", 
                    logger.getErrorHtmlNew(formName.$validationSummary), 5500, 'trustedHtml');
			//toaster.pop('error', "Please correct the errors", logger.getErrorHtmlNew(requiredFields), 555000, 'trustedHtml');
		}
	};
	
	/** *****************LOH********************* */
    $scope.saveLOH = function(insuranceMasterBean, formName) {
        /*var requiredFields = [ {
            friendlyName : 'Daily Amount',
            value : insuranceMasterBean.insuranceTypeLOHBean.dailyAmount
        }, {
            friendlyName : 'No of Days',
            value : insuranceMasterBean.insuranceTypeLOHBean.noOfDays
        }, {
            friendlyName : 'Rate',
            value : insuranceMasterBean.insuranceTypeLOHBean.rate
        }, {
            friendlyName : 'Sum',
            value : insuranceMasterBean.insuranceTypeLOHBean.sum
        }, {
            friendlyName : 'Premium',
            value : insuranceMasterBean.insuranceTypeLOHBean.premium
        } ];
        requiredFields = utilsService.requiredValidation(requiredFields);*/
        if (new validationService().checkFormValidity(formName)) {
        //if (requiredFields.length == 0) {
            var insuranceMasterBeanReq = {
                vesselCode : $scope.vesselCode,
                insuranceMasterId : insuranceMasterBean.insuranceMasterId,
                forYear : insuranceMasterBean.forYear,
                ownerType : $scope.ownerType,
                insuranceTypeCode : "LOH"
            };
            insuranceMasterBeanReq.insuranceTypeLOHBean = angular.copy(insuranceMasterBean.insuranceTypeLOHBean)
            console.log(insuranceMasterBeanReq)
            $http.post('app/insurancemaster/saveinsurancemaster', insuranceMasterBeanReq).success(function(data) {
                if (data.success) {
                    debugger;
                    insuranceMasterBean.insuranceMasterId = data.insuranceMasterBean.insuranceMasterId;
                    insuranceMasterBean.insuranceTypeLOHBean = data.insuranceMasterBean.insuranceTypeLOHBean;
                    logger.logSuccess("Successfully Saved");
                } else {
                    logger.logError("Error Please Try Again");
                }
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        } else {
            toaster.pop('error', "Please fill the required fields", 
                    logger.getErrorHtmlNew(formName.$validationSummary), 5500, 'trustedHtml');
            /*toaster.pop('error', "Please correct the errors", logger.getErrorHtmlNew(requiredFields), 555000, 'trustedHtml');*/
        }
    };
    
    /** *****************Class I & II********************* */
    $scope.saveClassOT = function(insuranceMasterBean, formName) {
        /*var requiredFields = [ {
            friendlyName : 'Daily Amount',
            value : insuranceMasterBean.insuranceTypeClassOTBean.dailyAmount
        }, {
            friendlyName : 'Rate',
            value : insuranceMasterBean.insuranceTypeClassOTBean.rate
        }, {
            friendlyName : 'Premium',
            value : insuranceMasterBean.insuranceTypeClassOTBean.premium
        } ];
        requiredFields = utilsService.requiredValidation(requiredFields);*/
        if (new validationService().checkFormValidity(formName)) {
        //if (requiredFields.length == 0) {
            var insuranceMasterBeanReq = {
                vesselCode : $scope.vesselCode,
                insuranceMasterId : insuranceMasterBean.insuranceMasterId,
                forYear : insuranceMasterBean.forYear,
                ownerType : $scope.ownerType,
                insuranceTypeCode : "ClassOT"
            };
            insuranceMasterBeanReq.insuranceTypeClassOTBean = angular.copy(insuranceMasterBean.insuranceTypeClassOTBean)
            console.log(insuranceMasterBeanReq)
            $http.post('app/insurancemaster/saveinsurancemaster', insuranceMasterBeanReq).success(function(data) {
                if (data.success) {
                    debugger;
                    insuranceMasterBean.insuranceMasterId = data.insuranceMasterBean.insuranceMasterId;
                    insuranceMasterBean.insuranceTypeClassOTBean = data.insuranceMasterBean.insuranceTypeClassOTBean;
                    logger.logSuccess("Successfully Saved");
                } else {
                    logger.logError("Error Please Try Again");
                }
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        } else {
            toaster.pop('error', "Please fill the required fields", 
                    logger.getErrorHtmlNew(formName.$validationSummary), 5500, 'trustedHtml');
            /*toaster.pop('error', "Please correct the errors", logger.getErrorHtmlNew(requiredFields), 555000, 'trustedHtml');*/
        }
    };
    
    $scope.saveClassTwo = function(insuranceMasterBean, formName) {
        /*var requiredFields = [ {
            friendlyName : 'Daily Amount',
            value : insuranceMasterBean.insuranceTypeClassOTBean.dailyAmount
        }, {
            friendlyName : 'Rate',
            value : insuranceMasterBean.insuranceTypeClassOTBean.rate
        }, {
            friendlyName : 'Premium',
            value : insuranceMasterBean.insuranceTypeClassOTBean.premium
        } ];
        requiredFields = utilsService.requiredValidation(requiredFields);*/
        if (new validationService().checkFormValidity(formName)) {
        //if (requiredFields.length == 0) {
            var insuranceMasterBeanReq = {
                vesselCode : $scope.vesselCode,
                insuranceMasterId : insuranceMasterBean.insuranceMasterId,
                forYear : insuranceMasterBean.forYear,
                ownerType : $scope.ownerType,
                insuranceTypeCode : "CLASSTWO"
            };
            insuranceMasterBeanReq.insuranceTypeClassTWOBean = angular.copy(insuranceMasterBean.insuranceTypeClassTWOBean)
            console.log("insuranceMasterBeanReq")
            console.log(insuranceMasterBeanReq)
            $http.post('app/insurancemaster/saveinsurancemaster', insuranceMasterBeanReq).success(function(data) {
                if (data.success) {
                    debugger;
                    console.log(data)
                    insuranceMasterBean.insuranceMasterId = data.insuranceMasterBean.insuranceMasterId;
                    insuranceMasterBean.insuranceTypeClassTWOBean = data.insuranceMasterBean.insuranceTypeClassTWOBean;
                    logger.logSuccess("Successfully Saved");
                } else {
                    logger.logError("Error Please Try Again");
                }
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        } else {
            toaster.pop('error', "Please fill the required fields", 
                    logger.getErrorHtmlNew(formName.$validationSummary), 5500, 'trustedHtml');
            /*toaster.pop('error', "Please correct the errors", logger.getErrorHtmlNew(requiredFields), 555000, 'trustedHtml');*/
        }
    };
    
    /** *****************Class III********************* */
    $scope.saveClassT = function(insuranceMasterBean, formName) {
        /*var requiredFields = [ {
            friendlyName : 'Daily Amount',
            value : insuranceMasterBean.insuranceTypeClassTBean.dailyAmount
        }, {
            friendlyName : 'Rate',
            value : insuranceMasterBean.insuranceTypeClassTBean.rate
        }, {
            friendlyName : 'Premium',
            value : insuranceMasterBean.insuranceTypeClassTBean.premium
        } ];
        requiredFields = utilsService.requiredValidation(requiredFields);*/

        if (new validationService().checkFormValidity(formName)) {
        //if (requiredFields.length == 0) {
            var insuranceMasterBeanReq = {
                vesselCode : $scope.vesselCode,
                insuranceMasterId : insuranceMasterBean.insuranceMasterId,
                forYear : insuranceMasterBean.forYear,
                ownerType : $scope.ownerType,
                insuranceTypeCode : "ClassT"
            };
            insuranceMasterBeanReq.insuranceTypeClassTBean = angular.copy(insuranceMasterBean.insuranceTypeClassTBean)
            console.log(insuranceMasterBeanReq)
            $http.post('app/insurancemaster/saveinsurancemaster', insuranceMasterBeanReq).success(function(data) {
                if (data.success) {
                    debugger;
                    insuranceMasterBean.insuranceMasterId = data.insuranceMasterBean.insuranceMasterId;
                    insuranceMasterBean.insuranceTypeClassTBean = data.insuranceMasterBean.insuranceTypeClassTBean;
                    logger.logSuccess("Successfully Saved");
                } else {
                    logger.logError("Error Please Try Again");
                }
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        } else {
            toaster.pop('error', "Please fill the required fields", 
                    logger.getErrorHtmlNew(formName.$validationSummary), 5500, 'trustedHtml');
            //toaster.pop('error', "Please correct the errors", logger.getErrorHtmlNew(requiredFields), 555000, 'trustedHtml');
        }
    };

	/** ***********************Date Validation CL ************************** */
	$scope.checkDatesCL = function(insuranceTypeCLBean) {
		var noOfDays = 0;
		if (!utilsService.isUndefinedOrNull(insuranceTypeCLBean.fromDate) && !utilsService.isUndefinedOrNull(insuranceTypeCLBean.toDate)) {
			noOfDays = moment(insuranceTypeCLBean.toDate, 'DD/MM/YYYY').diff(moment(insuranceTypeCLBean.fromDate, 'DD/MM/YYYY'), 'days');
		}
		if (noOfDays < 0) {
			insuranceTypeCLBean.toDate = insuranceTypeCLBean.fromDate = '';
			logger.logError("To date should be greater than From date");
		}
		insuranceTypeCLBean.noOfDays = noOfDays;
		$scope.calculateCLPremiumValue(insuranceTypeCLBean);
	};
	
	/** ***********************Date Validation Credit Date CL ************************** */
	$scope.checkCreditDatesCL = function(insuranceTypeCLBean) {
		var noOfCreditDays = 0;
		if (!utilsService.isUndefinedOrNull(insuranceTypeCLBean.returnDate) && !utilsService.isUndefinedOrNull(insuranceTypeCLBean.toDate)) {
			noOfCreditDays = moment(insuranceTypeCLBean.toDate, 'DD/MM/YYYY').diff(moment(insuranceTypeCLBean.returnDate, 'DD/MM/YYYY'), 'days');
		}
		if (noOfCreditDays < 0) {
			insuranceTypeCLBean.toDate = insuranceTypeCLBean.returnDate = '';
			logger.logError("To date should be greater than Return date");
		}
		insuranceTypeCLBean.noOfCreditDays = noOfCreditDays;
		$scope.calculateCreditCLPremiumValue(insuranceTypeCLBean);
	};
	
	/** ***********************Date Validation PI ************************** */
	$scope.checkDatesPI = function(insuranceTypePIBean) {
		var noOfDays = 0;
		if (!utilsService.isUndefinedOrNull(insuranceTypePIBean.fromDate) && !utilsService.isUndefinedOrNull(insuranceTypePIBean.toDate)) {
			noOfDays = moment(insuranceTypePIBean.toDate, 'DD/MM/YYYY').diff(moment(insuranceTypePIBean.fromDate, 'DD/MM/YYYY'), 'days');
		}
		if (noOfDays < 0) {
			insuranceTypePIBean.toDate = insuranceTypePIBean.fromDate = '';
			logger.logError("To date should be greater than From date");
		}
		insuranceTypePIBean.noOfDays = noOfDays;
		$scope.calculatePIPremiumValue(insuranceTypePIBean);
	};

	$scope.checkDatesHM = function(insuranceTypeHMBean) {
	    var noOfDays = 0;
        if (!utilsService.isUndefinedOrNull(insuranceTypeHMBean.fromDate) && !utilsService.isUndefinedOrNull(insuranceTypeHMBean.toDate)) {
            noOfDays = moment(insuranceTypeHMBean.toDate, 'DD/MM/YYYY').diff(moment(insuranceTypeHMBean.fromDate, 'DD/MM/YYYY'), 'days');
        }
        if (noOfDays < 0) {
            insuranceTypeHMBean.toDate = insuranceTypeHMBean.fromDate = '';
            logger.logError("To date should be greater than From date");
        }
        $scope.calculateHMPremiumValue(insuranceTypeHMBean);
    };
	/** ***********************Date Validation General************************** */
	$scope.checkDates = function(toDate, fromDate) {
		var noOfDays = 0;
		if (!utilsService.isUndefinedOrNull(fromDate) && !utilsService.isUndefinedOrNull(toDate)) {
			noOfDays = moment(toDate, 'DD/MM/YYYY').diff(moment(fromDate, 'DD/MM/YYYY'), 'days');
		}
		console.log(noOfDays);
		if (noOfDays < 0) {
			toDate = fromDate = '';
			logger.logError("To date should be greater than From date");
		}
	};
	
	$scope.checkDates = function(toDate, fromDate) {
        var noOfDays = 0;
        if (!utilsService.isUndefinedOrNull(fromDate) && !utilsService.isUndefinedOrNull(toDate)) {
            noOfDays = moment(toDate, 'DD/MM/YYYY').diff(moment(fromDate, 'DD/MM/YYYY'), 'days');
        }
        return noOfDays;
    };
	/** *************************Ins Calc Func******************** */

	/** **************** Insurance Type HM ********************* */
	$scope.calculateHMPremiumValue = function(insuranceTypeHMBean) {
		var value = insuranceTypeHMBean.value;
		var increasedValue = insuranceTypeHMBean.increasedValue;
		var rateValue = insuranceTypeHMBean.rateValue;
		var rateIncreasedValue = insuranceTypeHMBean.rateIncreasedValue;
		var rateWarRisk = insuranceTypeHMBean.rateWarRisk;
		var noOfDays = $scope.checkDates(insuranceTypeHMBean.toDate,insuranceTypeHMBean.fromDate);
		if (!utilsService.isUndefinedOrNull(noOfDays) ) {
//            noOfDays = noOfDays < minNoOfDays ? minNoOfDays : noOfDays;
        } else {
            noOfDays = 365;
        }
		
		if (!utilsService.isUndefinedOrNull(value) && !utilsService.isUndefinedOrNull(rateValue)) {
		   /* alert(" withoutComma(value) : "+withoutComma(value));
		    alert(" rateValue / 100 : "+rateValue / 100);
		    alert(" rateValue / 100 : "+((withoutComma(value)) * (rateValue / 100)).formatMoney(2));*/
			insuranceTypeHMBean.premiumValue = ((withoutComma(value)) * (rateValue / 100)*(noOfDays/$scope.yearDaysHM)).formatMoney(2);
			console.log(insuranceTypeHMBean.premiumValue);
		}

		if (!utilsService.isUndefinedOrNull(increasedValue) && !utilsService.isUndefinedOrNull(rateIncreasedValue)) {
			insuranceTypeHMBean.premiumIncreasedValue = ((withoutComma(increasedValue)) * (rateIncreasedValue / 100)*(noOfDays/$scope.yearDaysHM)).formatMoney(2);
		/*	  alert(" withoutComma(increasedValue) : "+withoutComma(increasedValue));
			  alert(" rateIncreasedValue  : "+rateIncreasedValue);
	            alert(" rateIncreasedValue / 100 : "+rateIncreasedValue / 100);
	            alert(" rateValue / 100 : "+((withoutComma(increasedValue)) * (rateIncreasedValue / 100)).formatMoney(2));*/
		}

		if (!utilsService.isUndefinedOrNull(increasedValue) && !utilsService.isUndefinedOrNull(value) && !utilsService.isUndefinedOrNull(rateWarRisk)) {
			insuranceTypeHMBean.premiumWarRisk = ((parseFloat(withoutComma(value)) + parseFloat(withoutComma(increasedValue))) * (rateWarRisk / 100)*(noOfDays/$scope.yearDaysHM)).formatMoney(2);
		}

		var premiumValue = insuranceTypeHMBean.premiumValue;
		var premiumIncreasedValue = insuranceTypeHMBean.premiumIncreasedValue;
		var premiumWarRisk = insuranceTypeHMBean.premiumWarRisk;

		if (!utilsService.isUndefinedOrNull(premiumValue) && !utilsService.isUndefinedOrNull(premiumIncreasedValue) && !utilsService.isUndefinedOrNull(premiumWarRisk)) {
			insuranceTypeHMBean.total = (parseFloat(withoutComma(premiumValue)) + parseFloat(withoutComma(premiumIncreasedValue)) + parseFloat(withoutComma(premiumWarRisk))).formatMoney(2);
		}
	};

	/** **************** Insurance Type PI ********************* */

	$scope.calculatePIPremiumValue = function(insuranceTypePIBean) {
		var grt = $scope.grt;
		var minNoOfDays = insuranceTypePIBean.minNoOfDays;
		var noOfDays = insuranceTypePIBean.noOfDays;
		if (!utilsService.isUndefinedOrNull(noOfDays) && !utilsService.isUndefinedOrNull(minNoOfDays)) {
			noOfDays = noOfDays < minNoOfDays ? minNoOfDays : noOfDays;
		} else {
			noOfDays = 365;
		}
		var rate = insuranceTypePIBean.rate;
		var xsLoss = insuranceTypePIBean.xsLoss;
		var adjustment = insuranceTypePIBean.adjustment;
		var fdndPremium = insuranceTypePIBean.fdndPremium;
		var pniPremium = 0;

		if (!utilsService.isUndefinedOrNull(grt) && !utilsService.isUndefinedOrNull(rate)) {
			pniPremium = (((grt * rate) / $scope.yearDaysPI) * noOfDays).formatMoney(2);
		}

		if (!utilsService.isUndefinedOrNull(xsLoss)) {
			pniPremium = parseFloat(withoutComma(pniPremium)) + (parseFloat(withoutComma(xsLoss)));
		}

		if (!utilsService.isUndefinedOrNull(adjustment)) {
			pniPremium = parseFloat(withoutComma(pniPremium)) + (parseFloat(withoutComma(adjustment)));
		}

		insuranceTypePIBean.pniPremium = (parseFloat(withoutComma(pniPremium))).formatMoney(2);

		if (!utilsService.isUndefinedOrNull(fdndPremium)) {
			insuranceTypePIBean.totalFdndPniPremium = ((parseFloat(withoutComma(pniPremium)) + parseFloat(withoutComma(fdndPremium)))).formatMoney(2);
		}
	};

	/** **************** Insurance Type CL ********************* */

	$scope.calculateCLPremiumValue = function(insuranceTypeCLBean) {
		var grt = $scope.grt;
		var minNoOfDays = insuranceTypeCLBean.minNoOfDays;
		var noOfDays = insuranceTypeCLBean.noOfDays;
		if (!utilsService.isUndefinedOrNull(noOfDays) && !utilsService.isUndefinedOrNull(minNoOfDays)) {
			noOfDays = noOfDays < minNoOfDays ? minNoOfDays : noOfDays;
		} else {
			noOfDays = 365;
		}
		var ratePNI = insuranceTypeCLBean.ratePNI;
		var rateDTHHNM = insuranceTypeCLBean.rateDTHHNM;
		var valueFDND = insuranceTypeCLBean.valueFDND;
		var valueBunker = insuranceTypeCLBean.valueBunker;
		var rateBunker = insuranceTypeCLBean.rateBunker;

		if (!utilsService.isUndefinedOrNull(ratePNI) && !utilsService.isUndefinedOrNull(grt)) {
			insuranceTypeCLBean.premiumPNI = (((grt * ratePNI) / $scope.yearDaysCL) * noOfDays).formatMoney(2);
		}

		if (!utilsService.isUndefinedOrNull(rateDTHHNM) && !utilsService.isUndefinedOrNull(grt)) {
			insuranceTypeCLBean.premiumDTHHNM = (((grt * rateDTHHNM) / $scope.yearDaysCL) * noOfDays).formatMoney(2);
		}

		if (!utilsService.isUndefinedOrNull(valueFDND)) {
			insuranceTypeCLBean.premiumFDND = ((withoutComma(valueFDND) / $scope.yearDaysCL) * noOfDays).formatMoney(2);
		}

		if (!utilsService.isUndefinedOrNull(valueBunker) && !utilsService.isUndefinedOrNull(rateBunker)) {
			insuranceTypeCLBean.premiumBunker = (((withoutComma(valueBunker) * rateBunker) / $scope.yearDaysCL) * noOfDays).formatMoney(2);
		}
		if (!utilsService.isUndefinedOrNull(valueBunker)) {
		insuranceTypeCLBean.premiumBunker =valueBunker
		}
		var premiumPNI = insuranceTypeCLBean.premiumPNI;
		var premiumDTHHNM = insuranceTypeCLBean.premiumDTHHNM;
		var premiumFDND = insuranceTypeCLBean.premiumFDND;
		var premiumBunker = insuranceTypeCLBean.premiumBunker;

		if (!utilsService.isUndefinedOrNull(premiumBunker) && !utilsService.isUndefinedOrNull(premiumFDND) && !utilsService.isUndefinedOrNull(premiumDTHHNM) && !utilsService.isUndefinedOrNull(premiumPNI)) {
			insuranceTypeCLBean.totalPremium = (parseFloat(withoutComma(premiumBunker)) + parseFloat(withoutComma(premiumFDND)) + parseFloat(withoutComma(premiumDTHHNM)) + parseFloat(withoutComma(premiumPNI))).formatMoney(2);
			insuranceTypeCLBean.perDayPremium = (withoutComma(insuranceTypeCLBean.totalPremium) / noOfDays).formatMoney(2);
		}
	};
	
	/** **************** Insurance Type Credit CL ********************* */
	$scope.calculateCreditCLPremiumValue = function(insuranceTypeCLBean) {
		var grt = $scope.grt;
		var minNoOfDays = insuranceTypeCLBean.minNoOfDays;
		var noOfCreditDays = insuranceTypeCLBean.noOfCreditDays;
		/*if (!utilsService.isUndefinedOrNull(noOfCreditDays) && !utilsService.isUndefinedOrNull(minNoOfDays)) {
			noOfCreditDays = noOfCreditDays < minNoOfDays ? minNoOfDays : noOfCreditDays;
		} else {
			noOfCreditDays = 365;
		}*/
		var ratePNI = insuranceTypeCLBean.ratePNI;
		var rateDTHHNM = insuranceTypeCLBean.rateDTHHNM;
		var valueFDND = insuranceTypeCLBean.valueFDND;
		var valueBunker = insuranceTypeCLBean.valueBunker;
		var rateBunker = insuranceTypeCLBean.rateBunker;

		if (!utilsService.isUndefinedOrNull(ratePNI) && !utilsService.isUndefinedOrNull(grt)) {
			insuranceTypeCLBean.premiumCreditPNI = (((grt * ratePNI) / $scope.yearDaysCL) * noOfCreditDays).formatMoney(2);
		}

		if (!utilsService.isUndefinedOrNull(rateDTHHNM) && !utilsService.isUndefinedOrNull(grt)) {
			insuranceTypeCLBean.premiumCreditDTHHNM = (((grt * rateDTHHNM) / $scope.yearDaysCL) * noOfCreditDays).formatMoney(2);
		}

		if (!utilsService.isUndefinedOrNull(valueFDND)) {
			insuranceTypeCLBean.premiumCreditFDND = ((withoutComma(valueFDND) / $scope.yearDaysCL) * noOfCreditDays).formatMoney(2);
		}

		if (!utilsService.isUndefinedOrNull(valueBunker) && !utilsService.isUndefinedOrNull(rateBunker)) {
			insuranceTypeCLBean.premiumCreditBunker = (((withoutComma(valueBunker) * rateBunker) / $scope.yearDaysCL) * noOfCreditDays).formatMoney(2);
		}
		if (!utilsService.isUndefinedOrNull(valueBunker) && !utilsService.isUndefinedOrNull(noOfCreditDays) && noOfCreditDays != 0) {
			insuranceTypeCLBean.premiumCreditBunker =valueBunker
		}
		var premiumCreditPNI = insuranceTypeCLBean.premiumCreditPNI;
		var premiumCreditDTHHNM = insuranceTypeCLBean.premiumCreditDTHHNM;
		var premiumCreditFDND = insuranceTypeCLBean.premiumCreditFDND;
		var premiumCreditBunker = insuranceTypeCLBean.premiumCreditBunker;

		if (!utilsService.isUndefinedOrNull(premiumCreditBunker) && !utilsService.isUndefinedOrNull(premiumCreditFDND) && !utilsService.isUndefinedOrNull(premiumCreditDTHHNM) && !utilsService.isUndefinedOrNull(premiumCreditPNI) && noOfCreditDays != 0) {
			insuranceTypeCLBean.totalCreditPremium = (parseFloat(withoutComma(premiumCreditFDND)) + parseFloat(withoutComma(premiumCreditDTHHNM)) + parseFloat(withoutComma(premiumCreditPNI))).formatMoney(2);
			insuranceTypeCLBean.perDayCreditPremium = (withoutComma(insuranceTypeCLBean.totalCreditPremium) / noOfCreditDays).formatMoney(2);
		}
		insuranceTypeCLBean.premiumCreditPNI = -Math.abs(parseFloat(withoutComma(insuranceTypeCLBean.premiumCreditPNI)));
		insuranceTypeCLBean.premiumCreditDTHHNM = -Math.abs(parseFloat(withoutComma(insuranceTypeCLBean.premiumCreditDTHHNM)));
		insuranceTypeCLBean.premiumCreditFDND = -Math.abs(parseFloat(withoutComma(insuranceTypeCLBean.premiumCreditFDND)));
		insuranceTypeCLBean.premiumCreditBunker = -Math.abs(parseFloat(withoutComma(insuranceTypeCLBean.premiumCreditBunker)));
		insuranceTypeCLBean.totalCreditPremium = -Math.abs(parseFloat(withoutComma(insuranceTypeCLBean.totalCreditPremium)));
		insuranceTypeCLBean.perDayCreditPremium = -Math.abs(parseFloat(withoutComma(insuranceTypeCLBean.perDayCreditPremium)));
	};

	$scope.yearBasedCalc = 'Y';
	$scope.yearBasedCalcHm = 'Y';
	$scope.yearDaysHM = 365;
    $scope.daysFunc = function(aprm,insuranceTypeCLBean){
        $scope.yearDaysCL = aprm;
        if(insuranceTypeCLBean!=undefined && insuranceTypeCLBean.minNoOfDays!=undefined && insuranceTypeCLBean.minNoOfDays>0){
            $scope.calculateCLPremiumValue(insuranceTypeCLBean);            
        }
//      $scope.calculateCLPremiumValue();
    }
    $scope.daysFunc(365);
    
    $scope.daysFuncPI = function(aprm,insuranceTypePIBean){
        $scope.yearDaysPI = aprm;
        if(insuranceTypePIBean!=undefined && insuranceTypePIBean.minNoOfDays!=undefined && insuranceTypePIBean.minNoOfDays>0){
            $scope.calculatePIPremiumValue(insuranceTypePIBean);            
        }
//      $scope.calculateCLPremiumValue();
    }
    $scope.daysFuncPI(365);
    
    $scope.daysFuncHM = function(aprm,insuranceTypeHMBean){
        $scope.yearDaysHM = aprm;
//        if(insuranceTypeHMBean!=undefined && insuranceTypeHMBean.minNoOfDays!=undefined && insuranceTypeHMBean.minNoOfDays>0){
            $scope.calculateHMPremiumValue(insuranceTypeHMBean);            
//        }
//      $scope.calculateCLPremiumValue();
    }
//    $scope.daysFuncHM(365,$scope.insuranceTypeHMBean);
    /** **************** Insurance Type KNRLOH ********************* */

	$scope.calculateKNRLOHPremiumValue = function(insuranceTypeKNRLOHBean) {

		var knrPremium = insuranceTypeKNRLOHBean.knrPremium;
		var lohPremium = insuranceTypeKNRLOHBean.lohPremium;
		var totalPremium = 0;
		if (!utilsService.isUndefinedOrNull(knrPremium)) {
			totalPremium = parseFloat(totalPremium) + parseFloat(withoutComma(knrPremium));
		}
		if (!utilsService.isUndefinedOrNull(lohPremium)) {
			totalPremium = parseFloat(totalPremium) + parseFloat(withoutComma(lohPremium));
		}
		insuranceTypeKNRLOHBean.totalPremium = (parseFloat(totalPremium)).formatMoney(2);
	};
	
	/** **************** Insurance Type LOH ********************* */
	
	$scope.calculateLOHSumValue = function(insuranceTypeLOHBean) {
        var grt = $scope.grt;
        var dailyAmount = insuranceTypeLOHBean.dailyAmount;
        var noOfDays = insuranceTypeLOHBean.noOfDays;
        var rate = insuranceTypeLOHBean.rate;
        var sum=0;
        var premium = 0;

        if (!utilsService.isUndefinedOrNull(dailyAmount) && !utilsService.isUndefinedOrNull(noOfDays)) {
            sum = dailyAmount * noOfDays;
        }

        if (!utilsService.isUndefinedOrNull(rate)) {
            premium = parseFloat(sum) * parseFloat(withoutComma(rate));
        }
        insuranceTypeLOHBean.sum=sum;
        insuranceTypeLOHBean.premium=premium;
        
    };
    
/** **************** Insurance Type CLASS ONE & TWO ********************* */
    
    $scope.calculateClassOTPremiumValue = function(insuranceTypeClassOTBean) {
        var dailyAmount = insuranceTypeClassOTBean.dailyAmount;
        var rate = insuranceTypeClassOTBean.rate;
        var premium = 0;

        if (!utilsService.isUndefinedOrNull(dailyAmount) && !utilsService.isUndefinedOrNull(rate)) {
            premium = (dailyAmount * rate)/100;
        }
        insuranceTypeClassOTBean.premium=premium;
        
    };
    
    $scope.calculateClassTwoPremiumValue = function(insuranceTypeClassTWOBean) {
        var dailyAmount = insuranceTypeClassTWOBean.dailyAmount;
        var rate = insuranceTypeClassTWOBean.rate;
        var premium = 0;

        if (!utilsService.isUndefinedOrNull(dailyAmount) && !utilsService.isUndefinedOrNull(rate)) {
            premium = (dailyAmount * rate)/100;
        }
        insuranceTypeClassTWOBean.premium=premium;
        
    };
    
/** **************** Insurance Type CLASS THREE ********************* */
    
    $scope.calculateClassTPremiumValue = function(insuranceTypeClassTBean) {
        var dailyAmount = insuranceTypeClassTBean.dailyAmount;
        var rate = insuranceTypeClassTBean.rate;
        var premium = 0;

        if (!utilsService.isUndefinedOrNull(dailyAmount) && !utilsService.isUndefinedOrNull(rate)) {
            premium = (dailyAmount * rate)/100;
        }
        insuranceTypeClassTBean.premium=premium;
        
    };
    $scope.algorithmView = function(){
        ngDialog.close();
        ngDialog.open({
            template : 'algorithmModal',
            scope : $scope,
            controller : $controller('algorithmModalCtrl', {
                $scope : $scope
            })
        });
    }
    
    //excel upload
    

    
    $scope.fileUpload = function() {
        ngDialog.close();
        ngDialog.open({
            template : 'fileUpload',
            scope : $scope
        });
    };
    
    
    $rootScope.closeFileDialog = function() {
        ngDialog.close();
    };

       
    
    $rootScope.fileupload = function() {
        
        console.log("upload file");
        if($scope.excelfile != undefined && $scope.excelfile.size > 0){
            ngDialog.close();
        var excelfile = $scope.excelfile;
        var fileExtension = excelfile.name;
        var fName = [];
        fName = fileExtension.split(".");
        for (var i = 0; i < fName.length; i++) {
            if (fName[i] == "xls" || fName[i] == "xlsx") {
                var frmData = new FormData();
                frmData.append("file", excelfile);
                $.ajax({
                    type : "POST",
                    url : "app/insurancemaster/uploadfile",
                    data : frmData,
                    contentType : false,
                    processData : false,
                    success : function(result) {
                        console.log("result")
                        console.log(result)
                        if(result.success){
                            logger.logSuccess(result.message);
                        }else{
                            logger.logError(result.message);    
                        }

                    }

                });
            }

        }
      }else{
          logger.logError('Please choose a file !')
      }
    }
    
    $rootScope.uploadFile = function(element){
        $scope.excelfile = element.files[0];
        console.log($scope.excelfile);
    }
    
    
    
    
    
    
    // Excel Upload Class
    $scope.uploadExcelClass = function() {
        ngDialog.close();
        ngDialog.open({
            template : 'uploadExcelClass',
            scope : $scope
        });
    };
    
    
    $rootScope.closeFileDialog = function() {
        ngDialog.close();
    };

       
    
    $rootScope.uploadExcelForClass = function() {
        
        console.log("upload file");
        if($scope.excelfile != undefined && $scope.excelfile.size > 0){
            ngDialog.close();
        var excelfile = $scope.excelfile;
        var fileExtension = excelfile.name;
        var fName = [];
        fName = fileExtension.split(".");
        for (var i = 0; i < fName.length; i++) {
            if (fName[i] == "xls" || fName[i] == "xlsx") {
                var frmData = new FormData();
                frmData.append("file", excelfile);
                $.ajax({
                    type : "POST",
                    url : "app/insurancemaster/uploadClassFile",
                    data : frmData,
                    contentType : false,
                    processData : false,
                    success : function(result) {
                        console.log("result")
                        console.log(result)
                        if(result.success){
                            logger.logSuccess(result.message);
                        }else{
                            logger.logError(result.message);    
                        }

                    }

                });
            }

        }
      }else{
          logger.logError('Please choose a file !')
      }
    }
    
    $rootScope.uploadFileClass = function(element){
        $scope.excelfile = element.files[0];
        console.log($scope.excelfile);
    }
    
    
    
 // Excel Upload PI
    $scope.uploadExcelPI = function() {
        ngDialog.close();
        ngDialog.open({
            template : 'uploadExcelPI',
            scope : $scope
        });
    };
    
 // Excel Upload Charter Cl
    $scope.uploadExcelCharterCl = function() {
        ngDialog.close();
        ngDialog.open({
            template : 'uploadExcelCharterCl',
            scope : $scope
        });
    }; 
    
    

    $rootScope.closeFileDialog = function() {
        ngDialog.close();
    };

       
    
    $rootScope.uploadExcelForPI = function() {
        
        console.log("upload file");
        if($scope.excelfile != undefined && $scope.excelfile.size > 0){
            ngDialog.close();
        var excelfile = $scope.excelfile;
        var fileExtension = excelfile.name;
        var fName = [];
        fName = fileExtension.split(".");
        for (var i = 0; i < fName.length; i++) {
            if (fName[i] == "xls" || fName[i] == "xlsx") {
                var frmData = new FormData();
                frmData.append("file", excelfile);
                $.ajax({
                    type : "POST",
                    url : "app/insurancemaster/uploadPIFile",
                    data : frmData,
                    contentType : false,
                    processData : false,
                    success : function(result) {
                        console.log("result")
                        console.log(result)
                        if(result.success){
                            logger.logSuccess(result.message);
                        }else{
                            logger.logError(result.message);    
                        }

                    }

                });
            }

        }
      }else{
          logger.logError('Please choose a file !')
      }
    }
    
    $rootScope.uploadFilePI = function(element){
        $scope.excelfile = element.files[0];
        console.log($scope.excelfile);
    }
    
 $rootScope.uploadExcelForCl = function() {
        
        console.log("upload file");
        if($scope.excelfile != undefined && $scope.excelfile.size > 0){
            ngDialog.close();
        var excelfile = $scope.excelfile;
        var fileExtension = excelfile.name;
        var fName = [];
        fName = fileExtension.split(".");
        for (var i = 0; i < fName.length; i++) {
            if (fName[i] == "xls" || fName[i] == "xlsx") {
                var frmData = new FormData();
                frmData.append("file", excelfile);
                $.ajax({
                    type : "POST",
                    url : "app/insurancemaster/uploadCharterCLFile",
                    data : frmData,
                    contentType : false,
                    processData : false,
                    success : function(result) {
                        console.log("result")
                        console.log(result)
                        if(result.success){
                            logger.logSuccess(result.message);
                        }else{
                            logger.logError(result.message);    
                        }

                    }

                });
            }

        }
      }else{
          logger.logError('Please choose a file !')
      }
    }
 
 //
    
    $rootScope.uploadFileCL = function(element){
        $scope.excelfile = element.files[0];
        console.log($scope.excelfile);
    }
    
    //uploadFileloh
    
    $rootScope.uploadExcelForLoh = function() {
        
        console.log("upload file");
        if($scope.excelfile != undefined && $scope.excelfile.size > 0){
            ngDialog.close();
        var excelfile = $scope.excelfile;
        var fileExtension = excelfile.name;
        var fName = [];
        fName = fileExtension.split(".");
        for (var i = 0; i < fName.length; i++) {
            if (fName[i] == "xls" || fName[i] == "xlsx") {
                var frmData = new FormData();
                frmData.append("file", excelfile);
                $.ajax({
                    type : "POST",
                    url : "app/insurancemaster/uploadExcelForLoh",
                    data : frmData,
                    contentType : false,
                    processData : false,
                    success : function(result) {
                        console.log("result")
                        console.log(result)
                        if(result.success){
                            logger.logSuccess(result.message);
                        }else{
                            logger.logError(result.message);    
                        }

                    }

                });
            }

        }
      }else{
          logger.logError('Please choose a file !')
      }
    }

    $rootScope.uploadFileloh = function(element){
        $scope.excelfile = element.files[0];
        console.log($scope.excelfile);
    }
    
    $scope.uploadExcelLoh = function() {
        ngDialog.close();
        ngDialog.open({
            template : 'uploadExcelLoh',
            scope : $scope
        });
    }; 
    
    $scope.downloadFile=function(type){
        if(type == 'hm'){
            $("#tbPdfExport").bind('click', function() {
            });
            $('#tbPdfExport').simulateClick('click');
        }else if(type == 'class'){
            $("#tbCPdfExport").bind('click', function() {
            });
            $('#tbCPdfExport').simulateClick('click');
        }else if(type == 'pi'){
            $("#tbPPdfExport").bind('click', function() {
            });
            $('#tbPPdfExport').simulateClick('click');
        }
        else if(type == 'cl'){
            $("#tbPPPdfExport").bind('click', function() {
            });
            $('#tbPPPdfExport').simulateClick('click');
        }
        else if(type == 'loh'){
            $("#tblohPdfExport").bind('click', function() {
            });
            $('#tblohPdfExport').simulateClick('click');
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

app.controller('algorithmModalCtrl', function($scope, $http, ngDialog, logger, $location) {

    $scope.closeHelpDialog = function() {
        ngDialog.close();
    };
});
