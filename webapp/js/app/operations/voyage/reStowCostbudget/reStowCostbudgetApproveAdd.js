'use strict';
app.controller('reStowCostbudgetApproveAddCtrl', function($scope, ngDialog, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window, validationService, toaster, $controller, $stateParams, $filter, $timeout) {

    $scope.offsetCount = 0;
    $scope.limitCount = 1000;

    $scope.cancel = function() {
        $location.path("/operations/voyage/reStowCostbudgetapprove");
    };

    $scope.vesselList = [];
    $scope.voyageList = [];
    $scope.portList = [];
    $scope.expenseList = [];
    $scope.validPortList = [];
    
    
    $scope.chargeTypeList = [
			{ id: 'Via Quay', text: 'Via Quay' },
			{ id: 'OOG', text: 'OOG' },
			{ id: 'On-Board', text: 'On-Board' },
			{ id: 'Reefer Plug in charges', text: 'Reefer Plug in charges' }
		];
	
	// multiselect generate option
	generateSelectivity('chargeTypeDropdown');

    $scope.reStowCostbudgetApprove = {
        vesselCode : '',
        voyageCode : '',
        portCode : '',
        expenseCode : 'Re-Stow Cost',
        bcAmountEx:'',
        bcAmount : '',
        files : [],
        chargeType:[],
        viaQuay20Examount:0,
        viaQuay20rate:0,
        viaQuay40Examount:0,
        viaQuay40rate:0,
        viaQuay45Examount:0,
        viaQuay45rate:0,
        oog20Examount:0,
        oog20rate:0,
        oog40Examount:0,
        oog40rate:0,
        oog45Examount:0,
        oog45rate:0,
        onBoard20Examount:0,
        onBoard20rate:0,
        onBoard40Examount:0,
        onBoard40rate:0,
        onBoard45Examount:0,
        onBoard45rate:0,
        reeferPluginrate:0,
        reeferPluginExamount:0,
		gstcheckflag:false,
		gstPercentage:0,
		gstPercentageExamount:0,
		istarifflistflag:false,
		
		portvalidLnEn:false,
		viaQuay20ExamountLaden:0,
		viaQuay20rateLaden:0,
		viaQuay20ExamountEmpty:0,
        viaQuay20rateEmpty:0,
        viaQuay40ExamountLaden:0,
        viaQuay40rateLaden:0,
		viaQuay40ExamountEmpty: 0,
		viaQuay40rateEmpty: 0,
        viaQuay45ExamountLaden:0,
        viaQuay45rateLaden:0,
		viaQuay45ExamountEmpty: 0,
		viaQuay45rateEmpty: 0,
		
		oog20ExamountLaden:0,
		oog20rateLaden:0,
		oog20ExamountEmpty:0,
        oog20rateEmpty:0,
        oog40ExamountLaden:0,
        oog40rateLaden:0,
		oog40ExamountEmpty: 0,
		oog40rateEmpty: 0,
        oog45ExamountLaden:0,
        oog45rateLaden:0,
		oog45ExamountEmpty: 0,
		oog45rateEmpty: 0,
		
		onBoard20ExamountLaden:0,
		onBoard20rateLaden:0,
		onBoard20ExamountEmpty:0,
        onBoard20rateEmpty:0,
        onBoard40ExamountLaden:0,
        onBoard40rateLaden:0,
		onBoard40ExamountEmpty: 0,
		onBoard40rateEmpty: 0,
        onBoard45ExamountLaden:0,
        onBoard45rateLaden:0,
		onBoard45ExamountEmpty: 0,
		onBoard45rateEmpty: 0,
		comOptcheckflag:false,
		stabReqcheckflag:false,
		planMischeckflag:false,
		comOptremarks:'',
		stabReqremarks:'',
		planMisremarks:''	
    };

    $scope.getDropdownvalue = function() {
        $http.get('app/miscellaneousApprove/getVesselList').success(function(datas) {
            $scope.vesselList = datas.vesselList;
        });
    }
    $scope.getDropdownvalue();

    $scope.$watch('reStowCostbudgetApprove.vesselCode', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.get('app/miscellaneousApprove/getVoyageList?vesselCode=' + newValue).success(function(datas) {
                $scope.voyageList = datas.getVoyageList;
            }).error(function(data) {

            });
        }
    });

    $scope.$watch('reStowCostbudgetApprove.voyageCode', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.get('app/miscellaneousApprove/getPortList?voyageCode=' + newValue).success(function(datas) {
                $scope.portList = datas.getPortList;
            }).error(function(data) {

            });
        }
    });
    
     $scope.getDropdownvalue_Em_Ln_Valid = function() {
        $http.get('app/reStowCostbudgetApprove/getValidPortList').success(function(datas) {
            $scope.validPortList = datas.getValidPortList;
        });
    }
    $scope.getDropdownvalue_Em_Ln_Valid();
    
     $scope.$watch('reStowCostbudgetApprove.portCode', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
			 var str = $scope.validPortList;
             
            let parts = newValue.split('-');
			var statuscheck = str.includes(parts[1]);
			
            $http.post('app/reStowCostbudgetApprove/getreStowCosttariffrate', $scope.reStowCostbudgetApprove).success(function(datas) {
           
				if (statuscheck) {
					if (datas.lReStowCostbudgetApproveBean && datas.lReStowCostbudgetApproveBean.length > 0) {
						let bean = datas.lReStowCostbudgetApproveBean[0];

						$scope.reStowCostbudgetApprove.viaQuay20rateLaden = bean.viaQuay20rateLaden || 0;
						$scope.reStowCostbudgetApprove.viaQuay20rateEmpty = bean.viaQuay20rateEmpty || 0;
						$scope.reStowCostbudgetApprove.viaQuay40rateLaden = bean.viaQuay40rateLaden || 0;
						$scope.reStowCostbudgetApprove.viaQuay40rateEmpty = bean.viaQuay40rateEmpty || 0;
						$scope.reStowCostbudgetApprove.viaQuay45rateLaden = bean.viaQuay45rateLaden || 0;
						$scope.reStowCostbudgetApprove.viaQuay45rateEmpty = bean.viaQuay45rateEmpty || 0;
						
						$scope.reStowCostbudgetApprove.oog20rateLaden = bean.oog20rateLaden || 0;
						$scope.reStowCostbudgetApprove.oog20rateEmpty = bean.oog20rateEmpty || 0;
						$scope.reStowCostbudgetApprove.oog40rateLaden = bean.oog40rateLaden || 0;
						$scope.reStowCostbudgetApprove.oog20rateLaden = bean.oog40rateEmpty || 0;
						$scope.reStowCostbudgetApprove.oog20rateEmpty = bean.oog45rateLaden || 0;
						$scope.reStowCostbudgetApprove.oog40rateLaden = bean.oog45rateEmpty || 0;
						
						$scope.reStowCostbudgetApprove.oog20rateLaden = bean.onBoard20rateLaden || 0;
						$scope.reStowCostbudgetApprove.oog20rateEmpty = bean.onBoard20rateEmpty || 0;
						$scope.reStowCostbudgetApprove.oog40rateLaden = bean.onBoard40rateLaden || 0;
						$scope.reStowCostbudgetApprove.oog20rateLaden = bean.onBoard40rateEmpty || 0;
						$scope.reStowCostbudgetApprove.oog20rateEmpty = bean.onBoard45rateLaden || 0;
						$scope.reStowCostbudgetApprove.oog40rateLaden = bean.onBoard45rateEmpty || 0;
						$scope.reStowCostbudgetApprove.istarifflistflag = bean.istarifflistflag || false;

					} else {
						// Set all values to 0 if the list is empty
						$scope.reStowCostbudgetApprove.viaQuay20rateLaden = 0;
						$scope.reStowCostbudgetApprove.viaQuay20rateEmpty = 0;
						$scope.reStowCostbudgetApprove.viaQuay40rateLaden = 0;
						$scope.reStowCostbudgetApprove.viaQuay40rateEmpty = 0;
						$scope.reStowCostbudgetApprove.viaQuay45rateLaden = 0;
						$scope.reStowCostbudgetApprove.viaQuay45rateEmpty = 0;
						
						$scope.reStowCostbudgetApprove.oog20rateLaden = 0;
						$scope.reStowCostbudgetApprove.oog20rateEmpty = 0;
						$scope.reStowCostbudgetApprove.oog40rateLaden = 0;
						$scope.reStowCostbudgetApprove.oog20rateLaden = 0;
						$scope.reStowCostbudgetApprove.oog20rateEmpty = 0;
						$scope.reStowCostbudgetApprove.oog40rateLaden = 0;
						
						$scope.reStowCostbudgetApprove.oog20rateLaden = 0;
						$scope.reStowCostbudgetApprove.oog20rateEmpty = 0;
						$scope.reStowCostbudgetApprove.oog40rateLaden = 0;
						$scope.reStowCostbudgetApprove.oog20rateLaden = 0;
						$scope.reStowCostbudgetApprove.oog20rateEmpty = 0;
						$scope.reStowCostbudgetApprove.oog40rateLaden = 0;
						$scope.reStowCostbudgetApprove.istarifflistflag = false;
					}
				} else {
					if (datas.lReStowCostbudgetApproveBean && datas.lReStowCostbudgetApproveBean.length > 0) {
						let bean = datas.lReStowCostbudgetApproveBean[0];

						$scope.reStowCostbudgetApprove.viaQuay20rate = bean.viaQuay20rate || 0;
						$scope.reStowCostbudgetApprove.viaQuay40rate = bean.viaQuay40rate || 0;
						$scope.reStowCostbudgetApprove.viaQuay45rate = bean.viaQuay45rate || 0;
						$scope.reStowCostbudgetApprove.oog20rate = bean.oog20rate || 0;
						$scope.reStowCostbudgetApprove.oog40rate = bean.oog40rate || 0;
						$scope.reStowCostbudgetApprove.oog45rate = bean.oog45rate || 0;
						$scope.reStowCostbudgetApprove.onBoard20rate = bean.onBoard20rate || 0;
						$scope.reStowCostbudgetApprove.onBoard40rate = bean.onBoard40rate || 0;
						$scope.reStowCostbudgetApprove.onBoard45rate = bean.onBoard45rate || 0;
						$scope.reStowCostbudgetApprove.istarifflistflag = bean.istarifflistflag || false;

					} else {
						// Set all values to 0 if the list is empty
						$scope.reStowCostbudgetApprove.viaQuay20rate = 0;
						$scope.reStowCostbudgetApprove.viaQuay40rate = 0;
						$scope.reStowCostbudgetApprove.viaQuay45rate = 0;
						$scope.reStowCostbudgetApprove.oog20rate = 0;
						$scope.reStowCostbudgetApprove.oog40rate = 0;
						$scope.reStowCostbudgetApprove.oog45rate = 0;
						$scope.reStowCostbudgetApprove.onBoard20rate = 0;
						$scope.reStowCostbudgetApprove.onBoard40rate = 0;
						$scope.reStowCostbudgetApprove.onBoard45rate = 0;
						$scope.reStowCostbudgetApprove.istarifflistflag = false;
					}
				}
				
				// Ensure Angular detects the change
				$scope.cleardata('chargeTypeDropdown');
				generateSelectivity('chargeTypeDropdown');
				
            }).error(function(data) {

            });
            
           
			if (statuscheck == true) {
			$scope.reStowCostbudgetApprove.portvalidLnEn = true;
			}else{
			$scope.reStowCostbudgetApprove.portvalidLnEn = false;
			}
           
            $scope.reStowCostbudgetApprove.portcodevalid = true;
		} else {
			$scope.reStowCostbudgetApprove.portcodevalid = false;
		}
        
    });

/*   $scope.expenseList = [{
		"id": "Re-Stow Cost",
		"text": "Re-Stow Cost"
	}, {
		"id": "Reefer Plug in charges",
		"text": "Reefer Plug in charges"
	}];*/

    /*$http.get('app/exchangerate/getCurrencyList').success(function(datas) {
        $scope.currencyList = datas.currencyList;
    }).error(function(datas) {
        logger.logError("Error Please Try Again");
    });*/
    
   /* $scope.$watch('reStowCostbudgetApprove.currencyCode', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.get('app/commonUtility/getExchangeRateWithCurrencyByMaxDate?currencyCode=' + newValue).success(function(data) {
                if (data.success) {
                    $scope.reStowCostbudgetApprove.exchangeRate = data.exchangeRate;
                    $scope.reStowCostbudgetApprove.fromCurrency = data.fromCurrency;
                    $scope.reStowCostbudgetApprove.toCurrency = data.toCurrency;
                }
            }).error(function(data) {
            });

        }
    });*/
    
    $scope.calculateExchageRateHdr = function(excahgerate) {
        if (excahgerate > 0) {
            if(parseFloat(excahgerate) < $scope.reStowCostbudgetApprove.fromCurrency || parseFloat(excahgerate) > $scope.reStowCostbudgetApprove.toCurrency){
                logger.logError("Please Enter Exchange Rate Between "+$scope.reStowCostbudgetApprove.fromCurrency+" and "+
                        $scope.reStowCostbudgetApprove.toCurrency);       
                $scope.reStowCostbudgetApprove.exchangeRate=0;
            }
            else{
            if (isNaN(parseFloat($scope.reStowCostbudgetApprove.tcAmount, 10))) {
                if (isNaN(parseFloat($scope.reStowCostbudgetApprove.bcAmount, 10))) {
                    var bcAmt = Math.floor(((isNaN(parseFloat($scope.reStowCostbudgetApprove.tcAmount, 10)) ? 0 : $scope.reStowCostbudgetApprove.tcAmount) / parseFloat(excahgerate)) * 100) / 100;
                    var tcAmt = Math.floor(((isNaN(parseFloat($scope.reStowCostbudgetApprove.bcAmount, 10)) ? 0 : $scope.reStowCostbudgetApprove.bcAmount) * parseFloat(excahgerate)) * 100) / 100;

                    $scope.reStowCostbudgetApprove.tcAmount = parseFloat(tcAmt).toFixed(2);
                    $scope.reStowCostbudgetApprove.bcAmount = parseFloat(bcAmt).toFixed(2);
                } else {
                    var tcAmt = Math.floor(((isNaN(parseFloat($scope.reStowCostbudgetApprove.bcAmount, 10)) ? 0 : $scope.reStowCostbudgetApprove.bcAmount) * parseFloat(excahgerate)) * 100) / 100;
                    $scope.reStowCostbudgetApprove.tcAmount = parseFloat(tcAmt).toFixed(2);
                }
            } else {
                var bcAmt = Math.floor(((isNaN(parseFloat($scope.reStowCostbudgetApprove.tcAmount, 10)) ? 0 : $scope.reStowCostbudgetApprove.tcAmount) / parseFloat(excahgerate)) * 100) / 100;
                $scope.reStowCostbudgetApprove.bcAmount = parseFloat(bcAmt).toFixed(2);
            }
        }
        } else {
            $scope.reStowCostbudgetApprove.bcAmount = parseFloat(0).toFixed(2);
        }
    }
    
    $scope.tcToBcHdrAmtCalculation = function(tcAmount) {
        if (tcAmount != undefined && tcAmount != 0 && tcAmount != '') {
            if ($scope.reStowCostbudgetApprove.exchangeRate != undefined && $scope.reStowCostbudgetApprove.exchangeRate != 0 && $scope.reStowCostbudgetApprove.exchangeRate != "") {
                var bcAmt = Number((parseFloat(tcAmount) / $scope.reStowCostbudgetApprove.exchangeRate));
                $scope.reStowCostbudgetApprove.bcAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
            } else {
                $scope.reStowCostbudgetApprove.exchangeRate = 1;
                var bcAmt = Number((parseFloat(tcAmount) / $scope.reStowCostbudgetApprove.exchangeRate));
                $scope.reStowCostbudgetApprove.bcAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
                $scope.calculateExchageRateHdr($scope.reStowCostbudgetApprove.exchangeRate);
            }
        }
    }
    
    $scope.bcToTcHdrAmtCalculation = function(bcAmount) {
        if (bcAmount != undefined && bcAmount != 0 && bcAmount != '') {
            if ($scope.reStowCostbudgetApprove.tcAmount != undefined && $scope.reStowCostbudgetApprove.tcAmount != 0 && $scope.reStowCostbudgetApprove.tcAmount != "") {
                var tcAmount = Number((parseFloat(bcAmount) * $scope.reStowCostbudgetApprove.exchangeRate));
                $scope.reStowCostbudgetApprove.tcAmount = parseFloat($scope.checkIsNaN(tcAmount)).toFixed(2);
            } else if ($scope.reStowCostbudgetApprove.exchangeRate != undefined && $scope.reStowCostbudgetApprove.exchangeRate != 0 && $scope.reStowCostbudgetApprove.exchangeRate != "") {
                var tcAmount = Number((parseFloat(bcAmount) * $scope.reStowCostbudgetApprove.exchangeRate));
                $scope.reStowCostbudgetApprove.tcAmount = parseFloat($scope.checkIsNaN(tcAmount)).toFixed(2);
            } else {
                row.exchangeRate = 1;
                var bcAmount = Number((parseFloat(bcAmount) * $scope.reStowCostbudgetApprove.exchangeRate));
                $scope.reStowCostbudgetApprove.tcAmount = parseFloat($scope.checkIsNaN(bcAmount)).toFixed(2);
            }
        }
    }
    
	$scope.onChangeDecimal = function(model, num) {

		var bcAmt = 0;
		var str = $scope.validPortList;

		let parts = $scope.reStowCostbudgetApprove.portCode.split('-');
		var statuscheck = str.includes(parts[1]);
		if (statuscheck == true) {

			bcAmt = ($scope.reStowCostbudgetApprove.viaQuay20ExamountLaden *
				$scope.reStowCostbudgetApprove.viaQuay20rateLaden) +
				($scope.reStowCostbudgetApprove.viaQuay20ExamountEmpty *
					$scope.reStowCostbudgetApprove.viaQuay20rateEmpty) +
				($scope.reStowCostbudgetApprove.viaQuay40ExamountLaden *
					$scope.reStowCostbudgetApprove.viaQuay40rateLaden) +
				($scope.reStowCostbudgetApprove.viaQuay40ExamountEmpty *
					$scope.reStowCostbudgetApprove.viaQuay40rateEmpty) +
				($scope.reStowCostbudgetApprove.viaQuay45ExamountLaden *
					$scope.reStowCostbudgetApprove.viaQuay45rateLaden) +
				($scope.reStowCostbudgetApprove.viaQuay45ExamountEmpty *
					$scope.reStowCostbudgetApprove.viaQuay45rateEmpty) +
				($scope.reStowCostbudgetApprove.oog20ExamountLaden *
					$scope.reStowCostbudgetApprove.oog20rateLaden) +
				($scope.reStowCostbudgetApprove.oog20ExamountEmpty *
					$scope.reStowCostbudgetApprove.oog20rateEmpty) +
				($scope.reStowCostbudgetApprove.oog40ExamountLaden *
					$scope.reStowCostbudgetApprove.oog40rateLaden) +
				($scope.reStowCostbudgetApprove.oog40ExamountEmpty *
					$scope.reStowCostbudgetApprove.oog40rateEmpty) +
				($scope.reStowCostbudgetApprove.oog45ExamountLaden *
					$scope.reStowCostbudgetApprove.oog45rateLaden) +
				($scope.reStowCostbudgetApprove.oog45ExamountEmpty *
					$scope.reStowCostbudgetApprove.oog45rateEmpty) +
				($scope.reStowCostbudgetApprove.onBoard20ExamountLaden *
					$scope.reStowCostbudgetApprove.onBoard20rateLaden) +
				($scope.reStowCostbudgetApprove.onBoard20ExamountEmpty *
					$scope.reStowCostbudgetApprove.onBoard20rateEmpty) +
				($scope.reStowCostbudgetApprove.onBoard40ExamountLaden *
					$scope.reStowCostbudgetApprove.onBoard40rateLaden) +
				($scope.reStowCostbudgetApprove.onBoard40ExamountEmpty *
					$scope.reStowCostbudgetApprove.onBoard40rateEmpty) +
				($scope.reStowCostbudgetApprove.onBoard45ExamountLaden *
					$scope.reStowCostbudgetApprove.onBoard45rateLaden) +
				($scope.reStowCostbudgetApprove.onBoard45ExamountEmpty *
					$scope.reStowCostbudgetApprove.onBoard45rateEmpty) +
				($scope.reStowCostbudgetApprove.reeferPluginExamount *
					$scope.reStowCostbudgetApprove.reeferPluginrate);

		} else {
			
			bcAmt = ($scope.reStowCostbudgetApprove.viaQuay20Examount *
				$scope.reStowCostbudgetApprove.viaQuay20rate) +
				($scope.reStowCostbudgetApprove.viaQuay40Examount *
					$scope.reStowCostbudgetApprove.viaQuay40rate) +
				($scope.reStowCostbudgetApprove.viaQuay45Examount *
					$scope.reStowCostbudgetApprove.viaQuay45rate) +
				($scope.reStowCostbudgetApprove.oog20Examount *
					$scope.reStowCostbudgetApprove.oog20rate) +
				($scope.reStowCostbudgetApprove.oog40Examount *
					$scope.reStowCostbudgetApprove.oog40rate) +
				($scope.reStowCostbudgetApprove.oog45Examount *
					$scope.reStowCostbudgetApprove.oog45rate) +
				($scope.reStowCostbudgetApprove.onBoard20Examount *
					$scope.reStowCostbudgetApprove.onBoard20rate) +
				($scope.reStowCostbudgetApprove.onBoard40Examount *
					$scope.reStowCostbudgetApprove.onBoard40rate) +
				($scope.reStowCostbudgetApprove.onBoard45Examount *
					$scope.reStowCostbudgetApprove.onBoard45rate) +
				($scope.reStowCostbudgetApprove.reeferPluginExamount *
					$scope.reStowCostbudgetApprove.reeferPluginrate);

		}

		var bcAmtGST = 0;
		if ($scope.reStowCostbudgetApprove.gstPercentage && $scope.reStowCostbudgetApprove.gstcheckflag) {
			bcAmtGST = (bcAmt * $scope.reStowCostbudgetApprove.gstPercentage) / 100;
		}

		$scope.reStowCostbudgetApprove.bcAmountEx = Number(parseFloat(bcAmt).toFixed(2));

		$scope.reStowCostbudgetApprove.gstPercentageExamount = Number(parseFloat(bcAmtGST).toFixed(2));

		$scope.reStowCostbudgetApprove.bcAmount = Number(parseFloat($scope.reStowCostbudgetApprove.bcAmountEx + $scope.reStowCostbudgetApprove.gstPercentageExamount).toFixed(2));

	}
	
	/*$scope.onChangePortValid = function(portCode) {
		if(portCode){
			
		}else{
			
		}
	}
	ng-click="onChangePortValid(reStowCostbudgetApprove.portCode)"
	*/
	
	$scope.onChangeremoveGST = function(num) {
		if (num) {
			$scope.reStowCostbudgetApprove.bcAmount = $scope.reStowCostbudgetApprove.bcAmount - num;
			$scope.reStowCostbudgetApprove.gstPercentage = 0;
			$scope.reStowCostbudgetApprove.gstPercentageExamount = 0;
		}
	}
    
    $scope.checkIsNaN = function(value) {
        if (isNaN(value))
            value = 0
        return value;
    }

    $scope.reset = function() {
		$scope.reStowCostbudgetApprove = {
			vesselCode: '',
			voyageCode: '',
			portCode: '',
			expenseCode: 'Re-Stow Cost',
			bcAmount: '',
			bcAmountEx:'',
			files: [],
			chargeType: [],
			viaQuay20Examount: 0,
			viaQuay20rate: 0,
			viaQuay40Examount: 0,
			viaQuay40rate: 0,
			viaQuay45Examount: 0,
			viaQuay45rate: 0,
			oog20Examount: 0,
			oog20rate: 0,
			oog40Examount: 0,
			oog40rate: 0,
			oog45Examount: 0,
			oog45rate: 0,
			onBoard20Examount: 0,
			onBoard20rate: 0,
			onBoard40Examount: 0,
			onBoard40rate: 0,
			onBoard45Examount: 0,
			onBoard45rate: 0,
			reeferPluginrate: 0,
			reeferPluginExamount: 0,
			gstcheckflag: false,
			gstPercentage: 0,
			gstPercentageExamount: 0,
			istarifflistflag:false,
			
			portvalidLnEn: false,
			viaQuay20ExamountLaden: 0,
			viaQuay20rateLaden: 0,
			viaQuay20ExamountEmpty: 0,
			viaQuay20rateEmpty: 0,
			viaQuay40ExamountLaden: 0,
			viaQuay40rateLaden: 0,
			viaQuay40ExamountEmpty: 0,
			viaQuay40rateEmpty: 0,
			viaQuay45ExamountLaden: 0,
			viaQuay45rateLaden: 0,
			viaQuay45ExamountEmpty: 0,
			viaQuay45rateEmpty: 0,

			oog20ExamountLaden: 0,
			oog20rateLaden: 0,
			oog20ExamountEmpty: 0,
			oog20rateEmpty: 0,
			oog40ExamountLaden: 0,
			oog40rateLaden: 0,
			oog40ExamountEmpty: 0,
			oog40rateEmpty: 0,
			oog45ExamountLaden: 0,
			oog45rateLaden: 0,
			oog45ExamountEmpty: 0,
			oog45rateEmpty: 0,

			onBoard20ExamountLaden: 0,
			onBoard20rateLaden: 0,
			onBoard20ExamountEmpty: 0,
			onBoard20rateEmpty: 0,
			onBoard40ExamountLaden: 0,
			onBoard40rateLaden: 0,
			onBoard40ExamountEmpty: 0,
			onBoard40rateEmpty: 0,
			onBoard45ExamountLaden: 0,
			onBoard45rateLaden: 0,
			onBoard45ExamountEmpty: 0,
			onBoard45rateEmpty: 0,
			comOptcheckflag: false,
			stabReqcheckflag: false,
			planMischeckflag: false,
			comOptremarks: '',
			stabReqremarks: '',
			planMisremarks: ''
		};
		// Ensure Angular detects the change
		$scope.cleardata('chargeTypeDropdown');
		generateSelectivity('chargeTypeDropdown');

		$scope.reStowCostbudgetApprove.portcodevalid = false;
    }

    $scope.validate = function(reStowCostbudgetApproveAddForm, reStowCostbudgetApprove, reStowCostbudgetApproveValidateData) {
        if (new validationService().checkFormValidity($scope.reStowCostbudgetApproveAddForm)) {
            if ($scope.reStowCostbudgetApprove.files.length > 0) {
                $scope.save(reStowCostbudgetApprove);
            } else {
                logger.logError("The Supporting File is not uploaded.");
            }
        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.reStowCostbudgetApproveAddForm.$validationSummary), 555000, 'trustedHtml');
        }
    }

	$scope.save = function(reStowCostbudgetApprove) {
		if (reStowCostbudgetApprove.bcAmount > 0) {
			$http.post('app/reStowCostbudgetApprove/savereStowCostbudgetApprove', $scope.reStowCostbudgetApprove).success(function(data) {
				if (data.success && data.message == "") {
					logger.logSuccess("Saved Successfully..!");
					var reStowCostNo = data.reStowCostNo;
					if ($scope.files.length > 0) {
						angular.forEach($scope.files, function(files, index) {
							var frmData = new FormData();
							frmData.append("file", files);
							frmData.append("quotation", reStowCostNo);
							$.ajax({
								type: "POST",
								url: "app/reStowCostbudgetApprove/saveuploadfile",
								data: frmData,
								contentType: false,
								processData: false,
								success: function(result) {
									logger.logSuccess("Created successfully!");
									$state.go('app.operations.voyage.reStowCostbudgetapprove');
									$state.reload();
								}
							});
						});
					}
					$state.go('app.operations.voyage.reStowCostbudgetapprove');
				} else if (data.message != "") {
					logger.logError(data.message);
				} else {
					logger.logError("Not Saved!!");
				}
			});
		}else{
			logger.logError("Expense amount should not be zero!!");
		}

	}

    $rootScope.uploadFile = function(element) {
        $scope.excelfile = element.files[0];
        $timeout(function() {
            $scope.reStowCostbudgetApprove.addblock = false;
        }, 100);
    }

    $scope.files = [];
    $scope.adduploadfiles = function() {
        $scope.reStowCostbudgetApprove.addblock = true;
        var obj = []

        if ($scope.checkundefined($scope.excelfile)) {
            logger.logError("Please select the file");
        } else {
            obj = $filter('filter')($scope.reStowCostbudgetApprove.files, {
                filename : $scope.excelfile.name
            }, true);
        }

        var file = $scope.excelfile.name.split('.').pop();
        var ext = 'msg,pdf,txt,xls,xlsx,zip,xps,docx,doc,jpeg,png,jpg,MSG,PDF,TXT,XLS,XLSX,ZIP,XPS,DOCX,DOC,JPEG,PNG,JPG';
        if (!ext.includes(file)) {
            logger.logError("Please upload correct file extension name is irrelevant.File name -" + '\n' + '\'' + $scope.excelfile.name + '\'');
            $scope.reStowCostbudgetApprove.files = [];
            $scope.excelfile.name = '';
            $scope.excelfile = '';
        }
        if (obj != undefined && obj.length > 0) {
            logger.logError($scope.excelfile.name + " same file already added");
        } else {
            var frmData = new FormData();
            frmData.append("file", $scope.excelfile);
            $.ajax({
                type : "POST",
                url : "app/commonUtility/validateFile",
                data : frmData,
                contentType : false,
                processData : false,
                success : function(result) {
                    if (!result.success) {
                        logger.logError(result.message);
                    } else {
                        $timeout(function() {
                            $scope.files.push($scope.excelfile);
                            $scope.reStowCostbudgetApprove.files.push({
                                filename : $scope.excelfile.name,
                                filepath : '',
                                invoiceno : ''
                            });
                        }, 1000);
                    }
                }
            });

        }

    }

    $scope.deleteuploadfiles = function(filename) {
        $scope.tempfiles = [];
        $scope.tempfilename = [];
        angular.forEach($scope.files, function(row, index) {
            if (filename != row.name) {
                $scope.tempfiles.push(row);
            }

        });

        angular.forEach($scope.reStowCostbudgetApprove.files, function(row, index) {
            if (filename != row.filename) {
                $scope.tempfilename.push(row);
            }

        });

        $timeout(function() {
            $scope.reStowCostbudgetApprove.addblock = false;
        }, 100);
        $scope.files = $scope.tempfiles;
        $scope.reStowCostbudgetApprove.files = $scope.tempfilename;

    }

    $scope.checkundefined = function(value) {
        var invalid = false;
        if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
            invalid = true;
        }
        return invalid;

    }
    
    $scope.cleardata = function (id) {
			$timeout(function () {
				//  $("#"+id).multiselect('deselectAll', false);
				$("#" + id).multiselect('updateButtonText');
				$("#" + id).multiselect('rebuild');

			}, 2, false);
		};
    
    function generateSelectivity(id) {

			$timeout(function () {

				$("#" + id).multiselect({
					maxHeight: 200,
					includeSelectAllOption: true,
					selectAllText: 'Select All',
					enableFiltering: true,
					enableCaseInsensitiveFiltering: true,
					filterPlaceholder: 'Search',
					onDropdownHide: function (event) {

					}
				});

				$("#" + id).multiselect('refresh');
				$("#" + id).parent().find('.btn-group button').addClass('width_100 input-sm line-height-5');

			}, 0);
		};
		
	$scope.onlyOneSelected = function(selectedFlag) {
		var flags = $scope.reStowCostbudgetApprove;

		$scope.isAnySelected =
			flags.comOptcheckflag ||
			flags.stabReqcheckflag ||
			flags.planMischeckflag;

		if (selectedFlag !== 'comOptcheckflag') flags.comOptcheckflag = false;
		if (selectedFlag !== 'stabReqcheckflag') flags.stabReqcheckflag = false;
		if (selectedFlag !== 'planMischeckflag') flags.planMischeckflag = false;
	};

});

app.directive('formatNumber', function($filter) {
    return {
        require: 'ngModel',
        link: function(scope, element, attrs, ngModelCtrl) {
            function formatViewValue(value) {
                return value ? $filter('number')(parseFloat(value), 2) : ''; // Ensure it's a valid float
            }

            // Convert formatted value back to number when updating model
            ngModelCtrl.$parsers.push(function(value) {
                return value ? parseFloat(value.replace(/,/g, '')) : null; // Convert back to clean number
            });

            // Format the value when loading data
            ngModelCtrl.$formatters.push(function(value) {
                return formatViewValue(value);
            });

            // Format on blur
            element.bind('blur', function() {
                var formattedValue = formatViewValue(ngModelCtrl.$modelValue);
                element.val(formattedValue);
            });

            // Remove formatting when user focuses on input
            element.bind('focus', function() {
                element.val(ngModelCtrl.$modelValue);
            });
        }
    };
});