'use strict';
app.controller('reStowCostbudgetApproveListCtrl', function($scope, ngDialog, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window, validationService, toaster, $controller, $stateParams,$timeout) {

    $scope.emptyobject = {};
    $scope.isAdd = true;
    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.emptyObject = {};
    
	$scope.vesselList = [];
	$scope.voyageList = [];
	$scope.sectorList = [];
	$scope.portList=[];
	
	$(document).on('focus', "#datepicker", function() {
		$(this).datepicker({
			format: 'yyyy-mm-dd',
			autoclose: true
		});
	});

	
	
	$scope.getDropdownvalue = function() {
        $http.get('app/miscellaneousApprove/getVesselList').success(function(datas) {
            $scope.vesselList = datas.vesselList;
        });
    }
    $scope.getDropdownvalue();

    $scope.$watch('reStowCostbudgetApprove_scr.vesselCode', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.get('app/miscellaneousApprove/getVoyageList?vesselCode=' + newValue).success(function(datas) {
                $scope.voyageList = datas.getVoyageList;
            }).error(function(data) {

            });
        }
    });
    
      $scope.$watch('reStowCostbudgetApprove_scr.voyageCode', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.post('app/agencyTariffDetails/port', newValue).success(function(datas) {
				$scope.cleardata('portListDropdown');
                $scope.portList = datas.lAgencyTariffDetailBean;
                generateSelectivity('portListDropdown');
            }).error(function(data) {

            });
        } 
    });
    
     $http.get('app/commonUtility/getSector').success(function(datas) {
        $scope.sectorList = datas.commonUtilityBean;
    }).error(function(datas) {
    });

    $http.post('app/dashboard/getUserObj').success(function(datas) {
        $scope.userDetails = datas;
    }).error(function(datas) {
    });
    
	$scope.getDropdownvalueport = function() {
		$http.get("app/commonUtility/getPort").success(function(data) {
			$scope.cleardata('portListDropdown');
			$scope.portList = data.commonUtilityBean;
			generateSelectivity('portListDropdown');
		}).error(function(err) {
			console.log("Error while getting port list");
		});
	}
	$scope.getDropdownvalueport();

    $scope.add = function() {
        $state.go('app.operations.voyage.reStowCostbudgetapprove.add');
    };

    $scope.view = function(reStowCostNo) {
        $location.url('/operations/voyage/reStowCostbudgetapprove/view?reStowCostNo=' + reStowCostNo);
    }

/*$scope.reStowCostbudgetApprove = {
        vesselCode : '',
        voyageCode : '',
        portCode : '',
        expenseCode : '',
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
        review : '',
        command : '',
        firstLevelStatus : ''
        
    };*/

    $scope.reStowCostbudgetApprove = {
        vesselCode : '',
        voyageCode : '',
        portCode : '',
        expenseCode : '',
        bcAmount : '',
        review : '',
        command : ''
    };
    
    $scope.reStowCostbudgetApprove_scr = {
			vesselCode: '',
			voyageCode: '',
			portCode: '',
			fromDate:'',
			sectorCode:'',
			toDate:'',
		};
    
	$scope.reset = function() {
		$scope.reStowCostbudgetApprove_scr = {
			vesselCode: '',
			voyageCode: '',
			portCode: '',
			fromDate:'',
			sectorCode:'',
			toDate:'',
		};
		$scope.voyageList = [];
		$scope.getDropdownvalueport();
	}

    $scope.getTranslationList = function() {
        var url = 'app/reStowCostbudgetApprove/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.get(url).success(function(data) {
            if (data.success == true && !utilsService.isUndefinedOrNull(data.lReStowCostbudgetApproveBean)) {
                $scope.rowCollection = $scope.rowCollection.concat(data.lReStowCostbudgetApproveBean);
                sharedProperties.setObject($scope.emptyobject);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        $scope.offsetCount = $scope.offsetCount + $scope.limitCount;
        sharedProperties.setObject($scope.emptyObject);
    };

    $scope.getTranslationList();

    $scope.confirmFirstLevel = function(reStowCostbudgetApprove) {
        $scope.reStowCostbudgetApprove.portCode = reStowCostbudgetApprove.portCode;
        $scope.reStowCostbudgetApprove.voyageCode = reStowCostbudgetApprove.voyageCode;
        $scope.reStowCostbudgetApprove.vesselCode = reStowCostbudgetApprove.vesselCode;
        $scope.reStowCostbudgetApprove.expenseCode = reStowCostbudgetApprove.expenseCode;
        $scope.reStowCostbudgetApprove.bcAmount = reStowCostbudgetApprove.bcAmount;
        $scope.reStowCostbudgetApprove.reStowCostNo = reStowCostbudgetApprove.reStowCostNo;
        $scope.reStowCostbudgetApprove.chargeType = reStowCostbudgetApprove.chargeType;
        ngDialog.open({
            scope : $scope,
            template : 'views/operations/voyage/reStowCostbudget/reStowCostbudgetApproveFirstLevel',
            controller : $controller('reStowCostbudgetApproveFirstLevel', {
                $stateParams : $stateParams,
                $scope : $scope,
                $rootScope : $rootScope,
                $http : $http,
                $location : $location,
                logger : logger,
                utilsService : utilsService,
                $state : $state,
                $window : $window
            }),
            showClose : false,
            closeByDocument : false,
            closeByEscape : false,
            preCloseCallback : $scope.getTranslationListUtil
        });
    }

    /*$scope.confirmSecondLevel = function(miscellaneousApprove) {
        $scope.miscellaneousApprove.portCode = miscellaneousApprove.portCode;
        $scope.miscellaneousApprove.voyageCode = miscellaneousApprove.voyageCode;
        $scope.miscellaneousApprove.vesselCode = miscellaneousApprove.vesselCode;
        $scope.miscellaneousApprove.expenseCode = miscellaneousApprove.expenseCode;
        $scope.miscellaneousApprove.currencyCode = miscellaneousApprove.currencyCode;
        $scope.miscellaneousApprove.exchangeRate = miscellaneousApprove.exchangeRate;
        $scope.miscellaneousApprove.tcAmount = miscellaneousApprove.tcAmount;
        $scope.miscellaneousApprove.bcAmount = miscellaneousApprove.bcAmount;
        $scope.miscellaneousApprove.currencyCode = miscellaneousApprove.currencyCode;
        $scope.miscellaneousApprove.exchangeRate = miscellaneousApprove.exchangeRate;
        $scope.miscellaneousApprove.miscNo = miscellaneousApprove.miscNo;
        ngDialog.open({
            scope : $scope,
            template : 'views/operations/voyage/miscellaneousapprove/miscellaneousApproveSecondLevel',
            controller : $controller('reStowCostbudgetApproveFirstLevel', {
                $stateParams : $stateParams,
                $scope : $scope,
                $rootScope : $rootScope,
                $http : $http,
                $location : $location,
                logger : logger,
                utilsService : utilsService,
                $state : $state,
                $window : $window
            }),
            showClose : false,
            closeByDocument : false,
            closeByEscape : false,
            preCloseCallback : $scope.getTranslationListUtil
        });

    }*/

    /*$scope.deleteRow = function(miscNo, index) {
        ngDialog.openConfirm().then(function() {
            var myURL = 'app/miscellaneousApprove/delete';
            $http({
                method : 'post',
                url : myURL,
                data : miscNo,
            }).success(function(result) {
                if (result != null && result != undefined && result != '') {
                    var tableData = $scope.rowCollection;
                    $scope.rowCollection.splice(index, 1);
                    $state.reload();
                }
            }).error(function(result) {
                logger.logSuccess("Error in Delete!");
            });
        });

    };*/
    
    $scope.infoList = [];

    $scope.infoDetails = function(row) {
        ngDialog.close();
        ngDialog.open({
            template : 'allocatedInfo',
            scope : $scope
        });
        $http.post('app/reStowCostbudgetApprove/getAllocatedInfo', row).success(function(response) {
            $scope.infoList = response;
        });
    }
    
    $scope.closeDialog = function() {
        ngDialog.close();
	};
	
	 $scope.cleardata = function (id) {
			$timeout(function () {
				//  $("#"+id).multiselect('deselectAll', false);
				$("#" + id).multiselect('updateButtonText');
				$("#" + id).multiselect('rebuild');

			}, 2, false);
		};

	function generateSelectivity(id) {

		$timeout(function() {

			$("#" + id).multiselect({
				maxHeight: 200,
				includeSelectAllOption: true,
				selectAllText: 'Select All',
				enableFiltering: true,
				enableCaseInsensitiveFiltering: true,
				filterPlaceholder: 'Search',
				onDropdownHide: function(event) {

				}
			});

			$("#" + id).multiselect('refresh');
			$("#" + id).parent().find('.btn-group button').addClass('width_100 input-sm line-height-5');

		}, 0);
	};
	
	$scope.reStowCostbudgetApprove.isCheckOpt = false;
	
	$scope.export = function(reStowCostbudgetApprove) {
		/*if (reStowCostbudgetApprove.vesselCode != '' || reStowCostbudgetApprove.voyageCode != '' || reStowCostbudgetApprove.portCode != '' || 
			reStowCostbudgetApprove.fromDate != '' || reStowCostbudgetApprove.sectorCode != '' || reStowCostbudgetApprove.toDate != '') {*/

			if (reStowCostbudgetApprove.portCode != '') {
				$scope.reStowCostbudgetApprove_scr.portCode = reStowCostbudgetApprove.portCode.join(",");
			}


			$scope.reStowCostbudgetApprove.isCheckOpt = true;
			$scope.reStowCostbudgetApprove.filePath = "rstcApprovePath/reStowCostbudget_Details.xlsx";
			$scope.reStowCostbudgetApprove.fileName = "reStowCostbudget_Details.xlsx";
			/*if ($scope.reStowCostbudgetApprove.portCode != undefined && $scope.reStowCostbudgetApprove.portCode != '') {*/
				var url = 'app/reStowCostbudgetApprove/reStowCostbudgetApproveExportExcel';
				$http.post(url, reStowCostbudgetApprove).success(function(data) {
					if (data.success == true) {
						$scope.reStowCostbudgetApprove.isCheckOpt = false;
						logger.logSuccess("Report Exported successfully!");
						$("#tbReStowCostbudgetApproveExcelExport").bind('click', function() {
						});
						$('#tbReStowCostbudgetApproveExcelExport').simulateClick('click');
					}else{
						$scope.reStowCostbudgetApprove.isCheckOpt = false;
					}
				}).error(function(data) {
					logger.logError("Error Please Try Again");
					$scope.reStowCostbudgetApprove.isCheckOpt = false;
				});
			/*} else {
				logger.logError("Please Select the Voyage Code");
				$scope.reStowCostbudgetApprove.isCheckOpt = false;
			}*/
		/*} else {
			logger.logError('Please select aleast one field...!');
		}*/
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
       
        $scope.openReStowCostSt = function() {
			$location.path("/operations/voyage/reStowCostbudgetapprove/reStowCostStatistics");
	   }

});

app.controller('reStowCostbudgetApproveFirstLevel', function($stateParams, $scope, $rootScope, $http, $location, logger, utilsService, $state, $window, ngDialog) {
    $scope.cancelDialog = function() {
        ngDialog.close();
    };
    $scope.approveFirstLevel = function(objItem) {
        if (objItem.review != null && objItem.review != undefined && objItem.review != '') {
//            if (objItem.command != null && objItem.command != undefined && objItem.command != '') {
                $http.post('app/reStowCostbudgetApprove/approveFirstLevel', objItem).success(function(response) {
                    if (response.success) {
                        logger.logSuccess('HOD Approved SuccessFully...!!!');
                        ngDialog.close();
                        $state.reload();
                    } else {
                        if (response.message != null && response.message != '' && response.message != undefined) {
                            logger.logError(response.message);
                        }
                        ngDialog.close();
                    }
                });
//            } else {
//                logger.logError('Please enter First Level Approve Command...!');
//            }
        } else {
            logger.logError('Please enter HOD Approve Remark...!');
        }
    }
    $scope.rejectFirstLevel = function(objItem) {
        if (objItem.review != null && objItem.review != undefined && objItem.review != '') {
//            if (objItem.command != null && objItem.command != undefined && objItem.command != '') {
                $http.post('app/reStowCostbudgetApprove/rejectFirstLevel', objItem).success(function(response) {
                    if (response.success) {
                        logger.logSuccess('HOD Rejected SuccessFully...!!!');
                        ngDialog.close();
                        $state.reload();
                    } else {
                        if (response.message != null && response.message != '' && response.message != undefined) {
                            logger.logError(response.message);
                        }
                        ngDialog.close();
                    }
                });
//            } else {
//                logger.logError('Please enter First Level Reject Command...!');
//            }
        } else {
            logger.logError('Please enter HOD Reject Remark...!');
        }
    }
   
});

/*app.controller('miscellaneousApproveSecondLevel', function($stateParams, $scope, $rootScope, $http, $location, logger, utilsService, $state, $window, ngDialog) {
    $scope.cancelDialog = function() {
        ngDialog.close();
    };
    $scope.approveSecondLevel = function(objItem) {
        if (objItem.review != null && objItem.review != undefined && objItem.review != '') {
//            if (objItem.command != null && objItem.command != undefined && objItem.command != '') {
                $http.post('app/miscellaneousApprove/approveSecondLevel', objItem).success(function(response) {
                    if (response.success) {
                        logger.logSuccess('Second Level Approved SuccessFully...!!!');
                        ngDialog.close();
                        $state.reload();
                    } else {
                        if (response.message != null && response.message != '' && response.message != undefined) {
                            logger.logError(response.message);
                        }
                        ngDialog.close();
                    }
                });
//            } else {
//                logger.logError('Please enter Second Level Approve Command...!');
//            }
        } else {
            logger.logError('Please enter Second Level Approve Remark...!');
        }
    }
    $scope.rejectSecondLevel = function(objItem) {
        if (objItem.review != null && objItem.review != undefined && objItem.review != '') {
//            if (objItem.command != null && objItem.command != undefined && objItem.command != '') {
                $http.post('app/miscellaneousApprove/rejectSecondLevel', objItem).success(function(response) {
                    if (response.success) {
                        logger.logSuccess('Second Level Rejected SuccessFully...!!!');
                        ngDialog.close();
                        $state.reload();
                    } else {
                        if (response.message != null && response.message != '' && response.message != undefined) {
                            logger.logError(response.message);
                        }
                        ngDialog.close();
                    }
                });
//            } else {
//                logger.logError('Please enter Second Level Reject Command...!');
//            }
        } else {
            logger.logError('Please enter Second Level Reject Remark...!');
        }
    }
});*/

app.controller('reStowCostbudgetApproveViewCtrl', function($scope, ngDialog, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window, validationService, toaster, $controller, $stateParams, $timeout) {

   $scope.reStowCostbudgetApprove = {
        vesselCode : '',
        voyageCode : '',
        portCode : '',
        expenseCode : '',
        bcAmount : '',
        bcAmountEx:'',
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
	   	reeferPluginrate: 0,
	   	reeferPluginExamount: 0,
	   	gstcheckflag: false,
	   	gstPercentage: 0,
	   	gstPercentageExamount: 0,
	   	istarifflistflag: false,
	   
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
	   comOptcheckflag: false,
	   stabReqcheckflag: false,
	   planMischeckflag: false,
	   comOptremarks: '',
	   stabReqremarks: '',
	   planMisremarks: '',
        review : '',
        command : '',
        firstLevelStatus : ''
        
    };
    
    $scope.chargeTypeList = [
			{ id: 'Via Quay', text: 'Via Quay' },
			{ id: 'OOG', text: 'OOG' },
			{ id: 'On-Board', text: 'On-Board' },
			{ id: 'Reefer Plug in charges', text: 'Reefer Plug in charges' }
		];

    $scope.cancel = function() {
        $state.go("app.operations.voyage.reStowCostbudgetapprove");
    };

    $http.post('app/dashboard/getUserObj').success(function(datas) {
        $scope.userDetails = datas;
    }).error(function(datas) {
    });

    var reStowCostNo = $location.search().reStowCostNo;

    $scope.getPendingRecordDetails = function(reStowCostNo) {
        if (reStowCostNo != undefined) {
            $http.get('app/reStowCostbudgetApprove/getReStowCostView?reStowCostNo=' + reStowCostNo).success(function(data) {
                console.log('View Data:::::::::::::::::');
                console.log(data);
                $scope.reStowCostbudgetApprove = data.lReStowCostbudgetApproveBean[0];
                $scope.reStowCostbudgetApprove.fileList = data.fileList;
                generateSelectivity('chargeTypeDropdown');
            }).error(function(data) {
                logger.logError("Unable to Get Data");
            });

        }
    }

    $scope.getPendingRecordDetails(reStowCostNo);

    $scope.approveFirstLevel = function(objItem) {
        if (objItem.review != null && objItem.review != undefined && objItem.review != '') {
//            if (objItem.command != null && objItem.command != undefined && objItem.command != '') {
                $http.post('app/reStowCostbudgetApprove/approveFirstLevel', objItem).success(function(response) {
                    if (response.success) {
                        logger.logSuccess('HOD Approved SuccessFully...!!!');
                        $state.go('app.operations.voyage.reStowCostbudgetapprove');
                    } else {
                        if (response.message != null && response.message != '' && response.message != undefined) {
                            logger.logError(response.message);
                        }
                    }
                });
//            } else {
//                logger.logError('Please enter First Level Approve Command...!');
//            }
        } else {
            logger.logError('Please enter HOD Approve Remark...!');
        }
    }

/*    $scope.approveSecondLevel = function(objItem) {
        if (objItem.review != null && objItem.review != undefined && objItem.review != '') {
//            if (objItem.command != null && objItem.command != undefined && objItem.command != '') {
                $http.post('app/miscellaneousApprove/approveSecondLevel', objItem).success(function(response) {
                    if (response.success) {
                        logger.logSuccess('Second Level Approved SuccessFully...!!!');
                        $state.go('app.operations.voyage.miscellaneousapprove');
                    } else {
                        if (response.message != null && response.message != '' && response.message != undefined) {
                            logger.logError(response.message);
                        }
                        ngDialog.close();
                    }
                });
//            } else {
//                logger.logError('Please enter Second Level Approve Command...!');
//            }
        } else {
            logger.logError('Please enter Second Level Approve Remark...!');
        }
    }*/

	$scope.rejectFirstLevel = function(objItem) {
		if (objItem.review != null && objItem.review != undefined && objItem.review != '') {
			//            if (objItem.command != null && objItem.command != undefined && objItem.command != '') {
			$http.post('app/reStowCostbudgetApprove/rejectFirstLevel', objItem).success(function(response) {
				if (response.success) {
					logger.logSuccess('HOD Rejected SuccessFully...!!!');
					$state.go('app.operations.voyage.reStowCostbudgetapprove');
					//ngDialog.close();
					//$state.reload();
				} else {
					if (response.message != null && response.message != '' && response.message != undefined) {
						logger.logError(response.message);
					}
					//ngDialog.close();
				}
			});
			//            } else {
			//                logger.logError('Please enter First Level Reject Command...!');
			//            }
		} else {
			logger.logError('Please enter HOD Reject Remark...!');
		}
	}

   /* $scope.rejectSecondLevel = function(objItem) {
        if (objItem.review != null && objItem.review != undefined && objItem.review != '') {
//            if (objItem.command != null && objItem.command != undefined && objItem.command != '') {
                $http.post('app/miscellaneousApprove/rejectSecondLevel', objItem).success(function(response) {
                    if (response.success) {
                        logger.logSuccess('Second Level Rejected SuccessFully...!!!');
                        ngDialog.close();
                        $state.reload();
                    } else {
                        if (response.message != null && response.message != '' && response.message != undefined) {
                            logger.logError(response.message);
                        }
                        ngDialog.close();
                    }
                });
//            } else {
//                logger.logError('Please enter Second Level Reject Command...!');
//            }
        } else {
            logger.logError('Please enter Second Level Reject Remark...!');
        }
    }*/
    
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
