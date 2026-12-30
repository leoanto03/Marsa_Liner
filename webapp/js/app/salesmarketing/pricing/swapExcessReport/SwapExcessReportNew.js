'use strict';
app.controller('swapExcessReportNewCtrl', function($scope, $rootScope,$controller, $stateParams, $timeout, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService) {


	$scope.swapExcessReport = {
		swapDec: '',
		cycles: '',
		customer: '',
		filePath: '',
		fileName: '',
		sector: '',
		voyage: '',
		partner : '',
		basedOn: 'MARSALINER'
	};

	$scope.swapList = [];
	$scope.mloList = [];
	$scope.cycleList = [];
	$scope.sectorList = [];
	$scope.voyageList = [];
	$scope.partnersList = [];
	$scope.rowCollection = [];

	$scope.getswap = function() {

		$http.post('app/swapDecNew/getSwapList').success(function(data) {
			$scope.swapList = data;

		}).error(function(data) {
		});

	};
	$scope.getswap();


	$scope.$watch('swapExcessReport.basedOn', function(newValue, oldValue) {
		if (newValue != undefined && newValue != "") {
			$scope.swapExcessReport = {
				swapDec: '',
				cycles: '',
				customer: '',
				filePath: '',
				fileName: '',
				sector: '',
				voyage: '',
				partner: '',
				basedOn: newValue
			};

			$scope.mloList = [];
			$scope.sectorList = [];
			$scope.voyageList = [];
			$scope.cycleList = [];
			$scope.partnersList = [];
			$scope.rowCollection = [];

		}
	});

	$scope.$watch('swapExcessReport.swapDec', function(newValue, oldValue) {
		if (newValue != undefined && newValue != "") {
			$http.post('app/swapDecNew/getSwapCyclePartnerList?swapdec=' + newValue + '&basedOn=' + $scope.swapExcessReport.basedOn).success(function(data) {
				$scope.mloList = data.partnersList;
				$scope.cycleList = data.cyclesList;
				$scope.sectorList = data.secList;
				$scope.voyageList = data.voyList;
			}).error(function(data) {
			});
		}
	});

	/*$http.post('app/commonUtility/getSector').success(function(data) {
			$scope.sectorList = data.lCommonUtilityBean;
		}).error(function(data) {
		});
		
		$scope.$watch('swapExcessReport.sector',function(newValue,oldValue){
		if(newValue != undefined && newValue != ""){
		$http.post('app/commonUtility/getVoyageService?service='+newValue).success(function(data) {
			$scope.voyageList = data;
		}).error(function(data) {
		});
		}
	});*/



	$scope.getSwapExcessReport = function() {

		if ($scope.swapExcessReport.swapDec != undefined && $scope.swapExcessReport.swapDec != '') {
			$http.post('app/swapExcessReport/excessList', $scope.swapExcessReport).success(function(data) {
				if (data.success == true) {
					$scope.rowCollection = data.beanList;
				}
			}).error(function(data) {
				logger.logError("Error Please Try Again");
			});
		} else {
			logger.logError("Please Select Swap!");
		}
	}

	$scope.swapExcessExcelExport = function() {

		if ($scope.swapExcessReport.swapDec != undefined && $scope.swapExcessReport.swapDec != '') {
			$http.post('app/swapExcessReport/excessExport', $scope.swapExcessReport).success(function(data) {
				if (data.success == true) {
					logger.logSuccess("Report Exported successfully!");
					$scope.swapExcessReport.filePath = "filePath/" + data.fileName;
					$scope.swapExcessReport.fileName = data.fileName;
					$timeout(function() { $('#excelExportSwap').simulateClick('click') }, 100);
				}else{
					if(data.message != ""){
						logger.logError(data.message);
					}else{
						logger.logError("Error while Export!");
					}
				}
			}).error(function(data) {
				logger.logError("Error Please Try Again");
			});
		} else {
			logger.logError("Please Select Swap!");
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
	
	
	
	
	$scope.openDatePopup = function(trxIndex, objBean, cycle){
		 $scope.poplist = {
			 jvcycle: cycle,
			 trxInd: trxIndex,
			 jvDate:''
		 }; 
         $('#approvebutton').attr('disabled', true);
              ngDialog.open({
                scope : $scope,
                template : 'estimateacctposting',
                controller : $controller('swapJVpopupCtrl', {
                    $scope : $scope
                }),
                className : 'ngdialog-theme-plain',
                showClose : false,
                closeByDocument : false,
                closeByEscape : false,
                preCloseCallback : $scope.getList
            });
         }
});

app.controller('swapJVpopupCtrl', function($scope, $rootScope,$controller,sharedProperties, 
        logger,$http,$filter, $location,$stateParams, validationService, toaster, $window,ngDialog, $timeout) {
    $timeout(function() {
        $('#estimate_approve_Date').datetimepicker({
            format : 'DD/MM/YYYY',
            pickTime: false
        });
        }, 500);
    
   $scope.confirm = function(){
        $scope.poplist.jvDate=$('#approvedDt').val();
        if( $scope.poplist.jvDate=='' ||  $scope.poplist.jvDate==null){
            logger.logError("Please select date.");
        }
		else {
			var res = $scope.poplist.jvDate.split("/");
			$scope.excessJv($scope.poplist.jvDate);
			ngDialog.close();
                 }
            
        }
        $scope.excessJv = function(jvDate) {
	     $scope.swapExcessReport.jvDate = jvDate;

		if ($scope.swapExcessReport.swapDec != undefined && $scope.swapExcessReport.swapDec != '') {
			$http.post('app/swapExcessReport/excessJv', $scope.swapExcessReport).success(function(data) {
				if (data.success == true) {
					logger.logSuccess(data.message);
				}else{
					if(data.message != null && data.message != ''){
						logger.logError(data.message);
					}else{
						logger.logError("Error in JV Posting");
					}
				}
			}).error(function(data) {
				logger.logError("Error Please Try Again");
			});
		} else {
			logger.logError("Please Select Swap!");
		}
	}
    
    
    /*$scope.jvPost = function(trxIndex, jvDate, cycle) {

		$scope.checkJVFlag = false;
		$scope.noncheckJVFlag = false;
		$scope.swapDeclar.jvCycle = cycle;
		$scope.swapDeclar.jvDate = jvDate;

		angular.forEach($scope.swapDeclar.swapDeclarList, function(row, index) {
			if (trxIndex == index) {
				angular.forEach(row.charges[0].gfscharges, function(chargeDet, cindex) {
					angular.forEach(chargeDet.chargesDetails, function(charge, trindex) {
						angular.forEach(charge.voyageDetails, function(objcharge, vindex) {
							if (objcharge.gfsvoyage == 'BLANK VOYAGE') {

							} else {
								if (objcharge.gfsswapValue != null && objcharge.gfsswapValue != 0 && objcharge.gfsswapValue != '') {
									$scope.checkJVFlag = true;
								} else {
									$scope.checkJVFlag = false;
								}
							}
						});
					});
				});

				
			}
		});

		if ($scope.checkJVFlag) {
			$http.post('app/swapDecNew/swapJvPost', $scope.swapDeclar).success(function(data) {
				if (data.success) {
					logger.logSuccess("JV posted Successfully!");
					$location.path('/swapdeclaration/list');
				} else {
					logger.logError("Error while posting JV!");
				}
			}).error(function(data) {
			});
		} else {
			logger.logError("Please check that any of the swap value is zero or empty before posting JV!");
		}

	};*/
	
	
    $scope.closePopup = function(){
        ngDialog.close();
        $('#approvebutton').attr('disabled', false);
    }
});