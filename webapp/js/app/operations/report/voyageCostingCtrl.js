'use strict';
app.controller('voyageCostingCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService,$state,$window, $controller,$stateParams) {
    
    $scope.voyageCosting = {
        vesselId : '',
        vesselName : '',
        voyageNo : '',
        fileName :'',
        isEdit : false,
        isCheck : false
    };

    $scope.voyageCostingRVCReviewButton = {
            hodReviewed : 'N',
            captReviewed :'N'
    };
    
    $scope.voyageCostingRVCReviewDtl = {
            vesselId:'',
            voyageNo :'',
            portRotation :'',
            review :'',
            command : ''
    };
	
	// ADDED TO GET USER RIGHTS DYNAMICALLY
	
	$scope.draftRvcExportUsers = [];
	$scope.voyageWithoutApproveRvcUsers = [];
	
	
	$scope.getButtonsUserRights = function () {
		const url = 'voyageCosting/getButtonsUserRights';
		$http.get(url).success((data) => {
			if(data.success) {
				$scope.draftRvcExportUsers = data.draftRvcExportUsers;
				$scope.voyageWithoutApproveRvcUsers = data.voyageWithoutApproveRvcUsers;
			}
		}).error((err) => {
			logger.logError("Error while getting user rights");
		});
		
	}
	

	$scope.getButtonsUserRights();
	
	// --------------------------------------------
	

	$http.post('app/dashboard/getUserObj').success(function(datas){
	    $scope.userId = datas.userId;
	});
	
	//----------------------------------------------
    
    
    $scope.getDropdownvalue = function() {

        
        //Get Vessel dropDown
        var formCode = $('#form_code_id').val();
        var url = 'voyageCosting/vessel?formCode='+$('#form_code_id').val();
        $http.get(url).success(function(data) {
       // $http.post('voyageCosting/vessel', formCode).success(function(data) {
            $scope.vesselList = data.vesselList;
        });

    };
    
    $scope.$watch('voyageCosting.vesselId', function(newValue, oldValue) {
        $scope.voyageCosting.voyageNo = ''
        $scope.voyageList = [];
        if(newValue != ''){
            $scope.onChangeVesselNew($scope.voyageCosting.vesselId);
        }
    });
    
    
    // voyage costing remarks
    
    $scope.voyageCostingRemarks = function(voyage) {
        
        if( voyage!=null && voyage!=undefined &&  voyage!=''){ 
        $state.go('app.operations.report.voyageCostingRemarks', {
            voyageCode : voyage,
        });
        }else{
            
            logger.logError("Please select Voyage!");
        }
    }
    
    //Get Voyage dropDown
    $scope.onChangeVesselNew = function(vesselId) {
        $http.get('app/commonUtility/voyageList?vesselCode='+vesselId).success(function(data) {
            $scope.voyageList = data;
            console.log( $scope.voyageList);
            $('#voyageNo').on('selectivity-selected',function(obj){
                $scope.voyageCosting.voyageNo = obj.item.id;
            });
        });
    };  
    
  //Get Voyage dropDown
    $scope.onChangeVessel = function(vesselId) {
        $http.get('app/commonUtility/voyageList?vesselCode='+vesselId).success(function(data) {
            $scope.voyageList = data;
            console.log( $scope.voyageList);
            $('#voyageNo').on('selectivity-selected',function(obj){
                $scope.voyageCosting.voyageNo = obj.item.id;
            });
        });
    };  
    
    $scope.getDropdownvalue();    
    
    $scope.resetAll = function(){
        $('#vesselId').find('.fa-remove').click();
        $('#voyageNo').find('.fa-remove').click();
    }
    
    $scope.enableExcelButton = function() {
        $scope.voyageCosting.isCheck = false;
    }

    $scope.exportData = function() {
        
        $scope.voyageCosting.isCheck = true;
        
     if($scope.voyageCosting.voyageNo!=null && $scope.voyageCosting.voyageNo!=undefined && $scope.voyageCosting.voyageNo!=''){
        
        
        var url = 'voyageCosting/checkNextVoyageArrivalReport?voyage=' + $scope.voyageCosting.voyageNo  ;
       $http.get(url).success(function(data) {
           console.log(data);
           console.log(data.fileName);
           var str = "M001,E046,E402,E1134,E108,E826,E977,E1034,E897,E1061,E367,E868,E1009,E1449,E1448,E1282,E1283,E1305,E1310,E1209,E1100,E1461";

           if (data.success == true) {
               if (data.status == false) {
                   var statuscheck = str.includes(data.userId);
                    if(statuscheck ==  true){
                   ngDialog.openConfirm({
                       template : ' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12"> ' + ' Voyage is not closed .Do you want to Generate Report ..? ' + '    </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' +

                       '    <button class="btn btn-info" type="button" ng-click="confirm()">YES</button>' + '   <button class="btn btn-danger" ng-click="closeThisDialog(); enableExcelButton();">NO</button>' + '  </div>',
                       plain : true,
                       scope : $scope
                   }).then(function(value) {
                       console.log(value);
                       $scope.checkTdrApproved();
                   }, function(reject) {
                       console.log(reject);
                       $scope.voyageCosting.isCheck = false
                   });
                   }else{
                       
                       ngDialog.openConfirm({
                           template : ' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12"> ' + ' Voyage is not closed .Voyage Costing Cannot Be Generated ..! ' + '    </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' +

                           ' <button class="btn btn-danger" ng-click="closeThisDialog(); enableExcelButton();">Close</button>' + '  </div>',
                           plain : true,
                           scope : $scope
                       }).then(function(value) {
                           console.log(value);
                           $scope.checkTdrApproved();
                       }, function(reject) {
                           console.log(reject);
                           $scope.voyageCosting.isCheck = false
                       });
                   }    
               }else{
                   $scope.checkTdrApproved();
               }
               
           }else{
               $scope.checkTdrApproved();
           }
       }).error(function(data) {
           logger.logError("Error Please Try Again");
           $scope.voyageCosting.isCheck = false;
       });
       
    }else{
        logger.logError("Please select the Voyage!");
        $scope.voyageCosting.isCheck = false;
    }
   
   }

    $scope.enableExcelButtonOpt = function() {
        $scope.voyageCosting.isCheckOpt = false;
    }

    $scope.exportDataOpt = function() {
        $scope.voyageCosting.isCheckOpt = true;
     if($scope.voyageCosting.voyageNo!=null && $scope.voyageCosting.voyageNo!=undefined && $scope.voyageCosting.voyageNo!=''){
        var url = 'voyageCosting/checkNextVoyageArrivalReport?voyage=' + $scope.voyageCosting.voyageNo  ;
       $http.get(url).success(function(data) {
           console.log(data);
           console.log(data.fileName);
           //var str = "M001,E046,E402,E1134,E108,E826,E977,E1034,E897,E1061,E367,E868,E1009,E582,E1070,E1282,E1163,E1283,E1305,E1310,E1209,E1100";
           var str = $scope.draftRvcExportUsers;
           if (data.success == true) {
               if (data.status == false) {
                   var statuscheck = str.includes(data.userId);
                    if(statuscheck ==  true){
                   ngDialog.openConfirm({
                       template : ' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12"> ' + ' Voyage is not closed .Do you want to Generate Report ..? ' + '    </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' +
                       '    <button class="btn btn-info" type="button" ng-click="confirm()">YES</button>' + '   <button class="btn btn-danger" ng-click="closeThisDialog(); enableExcelButtonOpt();">NO</button>' + '  </div>',
                       plain : true,
                       scope : $scope
                   }).then(function(value) {
                       console.log(value);
                       $scope.checkTdrApprovedOpt();
                   }, function(reject) {
                       console.log(reject);
                       $scope.voyageCosting.isCheckOpt = false
                   });
                   }else{
                       ngDialog.openConfirm({
                           template : ' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12"> ' + ' Voyage is not closed .Voyage Costing Cannot Be Generated ..! ' + '    </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' +
                           ' <button class="btn btn-danger" ng-click="closeThisDialog(); enableExcelButton();">Close</button>' + '  </div>',
                           plain : true,
                           scope : $scope
                       }).then(function(value) {
                           console.log(value);
                           $scope.checkTdrApprovedOpt();
                       }, function(reject) {
                           console.log(reject);
                           $scope.voyageCosting.isCheckOpt = false
                       });
                   }    
               }else{
                   $scope.checkTdrApprovedOpt();
               }
           }else{
               $scope.checkTdrApprovedOpt();
           }
       }).error(function(data) {
           logger.logError("Error Please Try Again");
           $scope.voyageCosting.isCheckOpt = false
       });
    }else{
        logger.logError("Please select the Voyage!");
        $scope.voyageCosting.isCheckOpt = false;
    }
   }
     
   $scope.checkTdrApprovedOpt = function() {
        var url = 'voyageCosting/checkTdrApproved?voyage=' + $scope.voyageCosting.voyageNo  ;
       $http.get(url).success(function(data) {
           console.log(data);
           console.log(data.fileName);
           if (data.success == true) {
               if (data.tdrApproveStatus != '') {
                   ngDialog.openConfirm({
                       template : ' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12"> ' + ' Loadings are not approved in these port '+ data.tdrApproveStatus +' .Do you want to Generate Report ..? ' + '    </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' +
                       '    <button class="btn btn-info" type="button" ng-click="confirm()">YES</button>' + '   <button class="btn btn-danger" ng-click="closeThisDialog(); enableExcelButtonOpt();">NO</button>' + '  </div>',
                       plain : true,
                       scope : $scope
                   }).then(function(value) {
                       console.log(value);
                       $scope.exportVoyageCostingOpt();
                   }, function(reject) {
                       console.log(reject);
                       $scope.voyageCosting.isCheckOpt = false;
                   });                       
               }else{
                   $scope.exportVoyageCostingOpt();
               }
             }else{
               $scope.exportVoyageCostingOpt();
           }
       }).error(function(data) {
           logger.logError("Error Please Try Again");
           $scope.voyageCosting.isCheckOpt = false;
       });
   }
    $scope.exportVoyageCostingOpt = function() {
        var url = 'voyageCosting/checkRVCReviewVoyageApproval?voyage=' + $scope.voyageCosting.voyageNo;
        $http.get(url).success(function(data) {
           //var hodorCapt = "M001,E046,E402,E1134,E875,E367,E868,E403,E844,E1283";
            var hodorCapt = $scope.voyageWithoutApproveRvcUsers;
            //var vslPlanner = "E780,E767,E582,E585,E826,E837,E809,E794,E828,E414,E752,E845,E935,E973,E974,E977,E1003,E1034,E985,E1056,E1057,E1058,E1076,E897,E1061,E877,E312,E1095,E1137,E1002,E1009,E1059,E1152,E108,E1070,E1235,E961,E1014,E1247,E1282,E1163,E821,E1295,E1303,E1304,E1305,E1306,E1307,E1308,E1309,E1310,E1209,E1100,E1356";
            if (data.success == true) {
                if (data.status == false) {
                    var statusHODCapt = hodorCapt.includes(data.userId);
                    //var statusvslPlanner = vslPlanner.includes(data.userId);
                    if (statusHODCapt == true) {
                        var url = 'voyageCosting/getCostDetails?voyage=' + $scope.voyageCosting.voyageNo;
                        $http.get(url).success(function(data1) {
                            if (data1.success) {
                                if (data1.costList.length > 0) {
                                    ngDialog.close(); 
                                    $scope.costList = data1.costList;
                                    ngDialog.open({
                                        scope : $scope,
                                        template : 'views/finance/controlscreen/estimates/costList',
                                        controller : $controller('VoyageCostingCostDraftCtrl', {
                                            $scope : $scope,
                                        }),
                                        className : 'ngdialog-theme-plain',
                                        showClose : false,
                                        closeByDocument : false,
                                        closeByEscape : true
                                    });
                                }
                            }
                        }).error(function(data) {
                            logger.logError("Error Please Try Again");
                        });
                    } else {
                        ngDialog.openConfirm({
                            template : ' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12"> ' + ' Voyage is not Approved for RVC generation! Please check with Manager. ' + '    </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' + ' <button class="btn btn-danger" ng-click="closeThisDialog(); enableExcelButtonOpt();">Close</button>' + '  </div>',
                            plain : true,
                            scope : $scope
                        }).then(function(value) {
                            console.log(value);
                            $scope.checkTdrApprovedOpt();
                        }, function(reject) {
                            console.log(reject);
                        });
                    }
                } else {
                    var url = 'voyageCosting/getCostDetails?voyage=' + $scope.voyageCosting.voyageNo;
                    $http.get(url).success(function(data1) {
                        if (data1.success) {
                            if (data1.costList.length > 0) {
                                ngDialog.close();
                                $scope.costList = data1.costList;
                                ngDialog.open({
                                    scope : $scope,
                                    template : 'views/finance/controlscreen/estimates/costList',
                                    controller : $controller('VoyageCostingCostCtrl', {
                                        $scope : $scope,
                                    }),
                                    className : 'ngdialog-theme-plain',
                                    showClose : false,
                                    closeByDocument : false,
                                    closeByEscape : true
                                });
                            }
                        }
                    }).error(function(data) {
                        logger.logError("Error Please Try Again");
                    });
                }
            } else {
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }
    

    $scope.exportDraftRVC = function() {
        $scope.voyageCosting.filePathOpt = "filePath/Draft_VoyageCosting-" + $scope.voyageCosting.voyageNo + ".xlsx";
        $scope.voyageCosting.fileNameOpt = "Draft_VoyageCosting-" + $scope.voyageCosting.voyageNo + ".xlsx";
        if ($scope.voyageCosting.voyageNo != 'ARNI-0080') {
            var url = 'voyageCostingOptmzd/refreshCosting?voyage=' + $scope.voyageCosting.voyageNo + '&vessel=' + $scope.voyageCosting.vesselId + '&writeExcelCheck=' + false;
            $http.get(url).success(function(datas) {
                var url = 'voyageCosting/refresh?voyage=' + $scope.voyageCosting.voyageNo;
                $http.get(url).success(function(datass) {
                    $scope.voyageCosting.isCheckOpt = true;
                    var url = 'voyageCostingOptmzd/exportExcelOptmzd?voyage=' + $scope.voyageCosting.voyageNo + '&revenueParam=FALSE';
                    $http.get(url).success(function(data) {
                        console.log(data);
                        console.log(data.fileName);
                        if (data.success == true) {
                            $scope.voyageCosting.isCheckOpt = false;
                            logger.logSuccess("Report Exported successfully!");
                            $("#voyCostXLExportOpt").bind('click', function() {
                            });
                            $('#voyCostXLExportOpt').simulateClick('click');
                        }
                    }).error(function(data) {
                        logger.logError("Error Please Try Again");
                        $scope.voyageCosting.isCheckOpt = false;
                    });
                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                    $scope.voyageCosting.isCheckOpt = false;
                });
            }).error(function(data) {
                logger.logError("Error Please Try Again");
                $scope.voyageCosting.isCheckOpt = false;
            });
        } else {
            var url = 'app/agencyTariffDetails/refreshCosting?voyage=' + $scope.voyageCosting.voyageNo;
            $http.get(url).success(function(datass) {
                $scope.voyageCosting.isCheckOpt = true;
                var url = 'voyageCostingOptmzd/exportExcelOptmzd?voyage=' + $scope.voyageCosting.voyageNo + '&revenueParam=FALSE';
                $http.get(url).success(function(data) {
                    console.log(data);
                    console.log(data.fileName);
                    if (data.success == true) {
                        $scope.voyageCosting.isCheckOpt = false;
                        logger.logSuccess("Report Exported successfully!");
                        $("#voyCostXLExportOpt").bind('click', function() {
                        });
                        $('#voyCostXLExportOpt').simulateClick('click');
                    }
                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                    $scope.voyageCosting.isCheckOpt = false;
                });
            }).error(function(data) {
                logger.logError("Error Please Try Again");
                $scope.voyageCosting.isCheckOpt = false;
            });
        }
    }

    $scope.exportRVC = function() {
        $scope.voyageCosting.filePathOpt = "filePath/VoyageCosting-" + $scope.voyageCosting.voyageNo + ".xlsx";
        $scope.voyageCosting.fileNameOpt = "VoyageCosting-" + $scope.voyageCosting.voyageNo + ".xlsx";
        if ($scope.voyageCosting.voyageNo != 'ARNI-0080') {
            var url = 'voyageCostingOptmzd/refreshCosting?voyage=' + $scope.voyageCosting.voyageNo + '&vessel=' + $scope.voyageCosting.vesselId + '&writeExcelCheck=' + false;
            $http.get(url).success(function(datas) {
                var url = 'voyageCosting/refresh?voyage=' + $scope.voyageCosting.voyageNo;
                $http.get(url).success(function(datass) {
                    $scope.voyageCosting.isCheckOpt = true;
                    var url = 'voyageCostingOptmzd/exportExcelOptmzd?voyage=' + $scope.voyageCosting.voyageNo + '&revenueParam=FALSE';
                    $http.get(url).success(function(data) {
                        console.log(data);
                        console.log(data.fileName);
                        if (data.success == true) {
                            $scope.voyageCosting.isCheckOpt = false;
                            logger.logSuccess("Report Exported successfully!");
                            $("#voyCostXLExportOpt").bind('click', function() {
                            });
                            $('#voyCostXLExportOpt').simulateClick('click');
                        }
                    }).error(function(data) {
                        logger.logError("Error Please Try Again");
                        $scope.voyageCosting.isCheckOpt = false;
                    });
                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                    $scope.voyageCosting.isCheckOpt = false;
                });
            }).error(function(data) {
                logger.logError("Error Please Try Again");
                $scope.voyageCosting.isCheckOpt = false;
            });
        } else {
            var url = 'app/agencyTariffDetails/refreshCosting?voyage=' + $scope.voyageCosting.voyageNo;
            $http.get(url).success(function(datass) {
                $scope.voyageCosting.isCheckOpt = true;
                var url = 'voyageCostingOptmzd/exportExcelOptmzd?voyage=' + $scope.voyageCosting.voyageNo + '&revenueParam=FALSE';
                $http.get(url).success(function(data) {
                    console.log(data);
                    console.log(data.fileName);
                    if (data.success == true) {
                        $scope.voyageCosting.isCheckOpt = false;
                        logger.logSuccess("Report Exported successfully!");
                        $("#voyCostXLExportOpt").bind('click', function() {
                        });
                        $('#voyCostXLExportOpt').simulateClick('click');
                    }
                }).error(function(data) {
                    $scope.voyageCosting.isCheckOpt = false;
                    logger.logError("Error Please Try Again");
                });
            }).error(function(data) {
                logger.logError("Error Please Try Again");
                $scope.voyageCosting.isCheckOpt = false;
            });
        }
    }
    
        //  Optimized Export To Excel
   
    $scope.exportDataOptimized = function() {
        $scope.voyageCosting.isCheckOpt = true;
     if($scope.voyageCosting.voyageNo!=null && $scope.voyageCosting.voyageNo!=undefined && $scope.voyageCosting.voyageNo!=''){
        var url = 'voyageCosting/checkNextVoyageArrivalReport?voyage=' + $scope.voyageCosting.voyageNo  ;
       $http.get(url).success(function(data) {
           console.log(data);
           console.log(data.fileName);
           //var str = "M001,E046,E402,E1134,E108,E826,E977,E1034,E897,E1061,E367,E868,E1009,E582,E1070,E1282,E1163,E1283,E1305,E1310,E1209,E1100";
           var str = $scope.draftRvcExportUsers;
           if (data.success == true) {
               if (data.status == false) {
                   var statuscheck = str.includes(data.userId);
                    if(statuscheck ==  true){
                   ngDialog.openConfirm({
                       template : ' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12"> ' + ' Voyage is not closed .Do you want to Generate Report ..? ' + '    </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' +
                       '    <button class="btn btn-info" type="button" ng-click="confirm()">YES</button>' + '   <button class="btn btn-danger" ng-click="closeThisDialog(); enableExcelButtonOpt();">NO</button>' + '  </div>',
                       plain : true,
                       scope : $scope
                   }).then(function(value) {
                       console.log(value);
                       $scope.checkTdrApprovedOptimized();
                   }, function(reject) {
                       console.log(reject);
                       $scope.voyageCosting.isCheckOpt = false
                   });
                   }else{
                       ngDialog.openConfirm({
                           template : ' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12"> ' + ' Voyage is not closed .Voyage Costing Cannot Be Generated ..! ' + '    </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' +
                           ' <button class="btn btn-danger" ng-click="closeThisDialog(); enableExcelButton();">Close</button>' + '  </div>',
                           plain : true,
                           scope : $scope
                       }).then(function(value) {
                           console.log(value);
                           $scope.checkTdrApprovedOptimized();
                       }, function(reject) {
                           console.log(reject);
                           $scope.voyageCosting.isCheckOpt = false
                       });
                   }    
               }else{
                   $scope.checkTdrApprovedOptimized();
               }
           }else{
               $scope.checkTdrApprovedOptimized();
           }
       }).error(function(data) {
           logger.logError("Error Please Try Again");
           $scope.voyageCosting.isCheckOpt = false
       });
    }else{
        logger.logError("Please select the Voyage!");
        $scope.voyageCosting.isCheckOpt = false;
    }
   }
   
   $scope.checkTdrApprovedOptimized = function() {
        var url = 'voyageCosting/checkTdrApproved?voyage=' + $scope.voyageCosting.voyageNo  ;
       $http.get(url).success(function(data) {
           console.log(data);
           console.log(data.fileName);
           if (data.success == true) {
               if (data.tdrApproveStatus != '') {
                   ngDialog.openConfirm({
                       template : ' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12"> ' + ' Loadings are not approved in these port '+ data.tdrApproveStatus +' .Do you want to Generate Report ..? ' + '    </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' +
                       '    <button class="btn btn-info" type="button" ng-click="confirm()">YES</button>' + '   <button class="btn btn-danger" ng-click="closeThisDialog(); enableExcelButtonOpt();">NO</button>' + '  </div>',
                       plain : true,
                       scope : $scope
                   }).then(function(value) {
                       console.log(value);
                       $scope.exportVoyageCostingOptimized();
                   }, function(reject) {
                       console.log(reject);
                       $scope.voyageCosting.isCheckOpt = false;
                   });                       
               }else{
                   $scope.exportVoyageCostingOptimized();
               }
             }else{
               $scope.exportVoyageCostingOptimized();
           }
       }).error(function(data) {
           logger.logError("Error Please Try Again");
           $scope.voyageCosting.isCheckOpt = false;
       });
   }
   
   $scope.exportVoyageCostingOptimized = function() {
        var url = 'voyageCosting/checkRVCReviewVoyageApproval?voyage=' + $scope.voyageCosting.voyageNo;
        $http.get(url).success(function(data) {
           //var hodorCapt = "M001,E046,E402,E1134,E875,E367,E868,E403,E844,E1283";
            var hodorCapt = $scope.voyageWithoutApproveRvcUsers;
            //var vslPlanner = "E780,E767,E582,E585,E826,E837,E809,E794,E828,E414,E752,E845,E935,E973,E974,E977,E1003,E1034,E985,E1056,E1057,E1058,E1076,E897,E1061,E877,E312,E1095,E1137,E1002,E1009,E1059,E1152,E108,E1070,E1235,E961,E1014,E1247,E1282,E1163,E821,E1295,E1303,E1304,E1305,E1306,E1307,E1308,E1309,E1310,E1209,E1100,E1356";
            if (data.success == true) {
                if (data.status == false) {
                    var statusHODCapt = hodorCapt.includes(data.userId);
                    //var statusvslPlanner = vslPlanner.includes(data.userId);
                    if (statusHODCapt == true) {
                        var url = 'voyageCosting/getCostDetails?voyage=' + $scope.voyageCosting.voyageNo;
                        $http.get(url).success(function(data1) {
                            if (data1.success) {
                                if (data1.costList.length > 0) {
                                    ngDialog.close();
                                    $scope.costList = data1.costList;
                                    ngDialog.open({
                                        scope : $scope,
                                        template : 'views/finance/controlscreen/estimates/costList',
                                        controller : $controller('VoyageCostingCostDraftOptimizedCtrl', {
                                            $scope : $scope,
                                        }),
                                        className : 'ngdialog-theme-plain',
                                        showClose : false,
                                        closeByDocument : false,
                                        closeByEscape : true
                                    });
                                }
                            }
                        }).error(function(data) {
                            logger.logError("Error Please Try Again");
                        });
                    } else {
                        ngDialog.openConfirm({
                            template : ' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12"> ' + ' Voyage is not Approved for RVC generation! Please check with Manager. ' + '    </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' + ' <button class="btn btn-danger" ng-click="closeThisDialog(); enableExcelButtonOpt();">Close</button>' + '  </div>',
                            plain : true,
                            scope : $scope
                        }).then(function(value) {
                            console.log(value);
                            $scope.checkTdrApprovedOptimized();
                        }, function(reject) {
                            console.log(reject);
                        });
                    }
                } else {
                    var url = 'voyageCosting/getCostDetails?voyage=' + $scope.voyageCosting.voyageNo;
                    $http.get(url).success(function(data1) {
                        if (data1.success) {
                            if (data1.costList.length > 0) {
                                ngDialog.close();
                                $scope.costList = data1.costList;
                                ngDialog.open({
                                    scope : $scope,
                                    template : 'views/finance/controlscreen/estimates/costList',
                                    controller : $controller('VoyageCostingCostOptimizedCtrl', {
                                        $scope : $scope,
                                    }),
                                    className : 'ngdialog-theme-plain',
                                    showClose : false,
                                    closeByDocument : false,
                                    closeByEscape : true
                                });
                            }
                        }
                    }).error(function(data) {
                        logger.logError("Error Please Try Again");
                    });
                }
            } else {
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }
    
    $scope.exportDraftOptimizedRVC = function() {
        $scope.voyageCosting.filePathOpt = "filePath/Draft_VoyageCosting-" + $scope.voyageCosting.voyageNo + ".xlsx";
        $scope.voyageCosting.fileNameOpt = "Draft_VoyageCosting-" + $scope.voyageCosting.voyageNo + ".xlsx";
        if ($scope.voyageCosting.voyageNo != 'ARNI-0080') {
            var url = 'voyageCostingOptmzd/refreshCosting?voyage=' + $scope.voyageCosting.voyageNo + '&vessel=' + $scope.voyageCosting.vesselId + '&writeExcelCheck=' + false;
            $http.get(url).success(function(datas) {
                var url = 'voyageCosting/refresh?voyage=' + $scope.voyageCosting.voyageNo;
                $http.get(url).success(function(datass) {
                    $scope.voyageCosting.isCheckOpt = true;
                    var url = 'voyageCostingOptmzdMax/exportExcelOptmzd?voyage=' + $scope.voyageCosting.voyageNo + '&revenueParam=FALSE';
                    $http.get(url).success(function(data) {
                        console.log(data);
                        console.log(data.fileName);
                        if (data.success == true) {
                            $scope.voyageCosting.isCheckOpt = false;
                            logger.logSuccess("Report Exported successfully!");
                            $("#voyCostXLExportOpt").bind('click', function() {
                            });
                            $('#voyCostXLExportOpt').simulateClick('click');
                        }
                    }).error(function(data) {
                        logger.logError("Error Please Try Again");
                        $scope.voyageCosting.isCheckOpt = false;
                    });
                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                    $scope.voyageCosting.isCheckOpt = false;
                });
            }).error(function(data) {
                logger.logError("Error Please Try Again");
                $scope.voyageCosting.isCheckOpt = false;
            });
        } else {
            var url = 'app/agencyTariffDetails/refreshCosting?voyage=' + $scope.voyageCosting.voyageNo;
            $http.get(url).success(function(datass) {
                $scope.voyageCosting.isCheckOpt = true;
                var url = 'voyageCostingOptmzdMax/exportExcelOptmzd?voyage=' + $scope.voyageCosting.voyageNo + '&revenueParam=FALSE';
                $http.get(url).success(function(data) {
                    console.log(data);
                    console.log(data.fileName);
                    if (data.success == true) {
                        $scope.voyageCosting.isCheckOpt = false;
                        logger.logSuccess("Report Exported successfully!");
                        $("#voyCostXLExportOpt").bind('click', function() {
                        });
                        $('#voyCostXLExportOpt').simulateClick('click');
                    }
                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                    $scope.voyageCosting.isCheckOpt = false;
                });
            }).error(function(data) {
                logger.logError("Error Please Try Again");
                $scope.voyageCosting.isCheckOpt = false;
            });
        }
    }
    
    $scope.exportOptimizedRVC = function() {
        $scope.voyageCosting.filePathOpt = "filePath/VoyageCosting-" + $scope.voyageCosting.voyageNo + ".xlsx";
        $scope.voyageCosting.fileNameOpt = "VoyageCosting-" + $scope.voyageCosting.voyageNo + ".xlsx";
        if ($scope.voyageCosting.voyageNo != 'ARNI-0080') {
            var url = 'voyageCostingOptmzd/refreshCosting?voyage=' + $scope.voyageCosting.voyageNo + '&vessel=' + $scope.voyageCosting.vesselId + '&writeExcelCheck=' + false;
            $http.get(url).success(function(datas) {
                var url = 'voyageCosting/refresh?voyage=' + $scope.voyageCosting.voyageNo;
                $http.get(url).success(function(datass) {
                    $scope.voyageCosting.isCheckOpt = true;
                    var url = 'voyageCostingOptmzdMax/exportExcelOptmzd?voyage=' + $scope.voyageCosting.voyageNo + '&revenueParam=FALSE';
                    $http.get(url).success(function(data) {
                        console.log(data);
                        console.log(data.fileName);
                        if (data.success == true) {
                            $scope.voyageCosting.isCheckOpt = false;
                            logger.logSuccess("Report Exported successfully!");
                            $("#voyCostXLExportOpt").bind('click', function() {
                            });
                            $('#voyCostXLExportOpt').simulateClick('click');
                        }
                    }).error(function(data) {
                        logger.logError("Error Please Try Again");
                        $scope.voyageCosting.isCheckOpt = false;
                    });
                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                    $scope.voyageCosting.isCheckOpt = false;
                });
            }).error(function(data) {
                logger.logError("Error Please Try Again");
                $scope.voyageCosting.isCheckOpt = false;
            });
        } else {
            var url = 'app/agencyTariffDetails/refreshCosting?voyage=' + $scope.voyageCosting.voyageNo;
            $http.get(url).success(function(datass) {
                $scope.voyageCosting.isCheckOpt = true;
                var url = 'voyageCostingOptmzdMax/exportExcelOptmzd?voyage=' + $scope.voyageCosting.voyageNo + '&revenueParam=FALSE';
                $http.get(url).success(function(data) {
                    console.log(data);
                    console.log(data.fileName);
                    if (data.success == true) {
                        $scope.voyageCosting.isCheckOpt = false;
                        logger.logSuccess("Report Exported successfully!");
                        $("#voyCostXLExportOpt").bind('click', function() {
                        });
                        $('#voyCostXLExportOpt').simulateClick('click');
                    }
                }).error(function(data) {
                    $scope.voyageCosting.isCheckOpt = false;
                    logger.logError("Error Please Try Again");
                });
            }).error(function(data) {
                logger.logError("Error Please Try Again");
                $scope.voyageCosting.isCheckOpt = false;
            });
        }
    }
      
    $http.post('app/dashboard/getUserObj').success(function(datas) { 
        $scope.userDetails=datas;
    }).error(function(datas) {
    });

    $scope.approveButton = function(voyageCosting) {
     if($scope.voyageCosting.voyageNo!=null && $scope.voyageCosting.voyageNo!=undefined && $scope.voyageCosting.voyageNo!=''){
        var url = 'voyageCosting/getVoyagePortRotation?voyage=' + $scope.voyageCosting.voyageNo;
        $http.get(url).success(function(data) {
            if (data.portRotation != null && data.portRotation != '' && data.portRotation != undefined) {
				$scope.voyageCostingRVCReviewDtl.portRotation = data.portRotation;
        		$scope.voyageCostingRVCReviewDtl.voyageNo = voyageCosting.voyageNo;
        		$scope.voyageCostingRVCReviewDtl.vesselId = voyageCosting.vesselId;
		 		ngDialog.open({
            		scope : $scope,
            		template : 'views/operations/report/voyageCostingRVCApprove',
            		controller : $controller('voyageCostingRVSApprove', {
                	$stateParams :$stateParams,
                	$scope : $scope, 
                	$rootScope :$rootScope, 
                	$http:$http, 
                	$location:$location,
                	logger:logger, 
                	utilsService:utilsService, 
                	$state:$state, 
                	$window:$window
            	}),
            	showClose : false,
            	closeByDocument : false,
            	closeByEscape : false,
            	preCloseCallback : $scope.getTranslationListUtil
        		});
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
               
    }else{
        logger.logError("Please select the Voyage!");
    }
   
   } 
    $scope.rvcReviewHOD = function(voyageCosting) {
     if($scope.voyageCosting.voyageNo!=null && $scope.voyageCosting.voyageNo!=undefined && $scope.voyageCosting.voyageNo!=''){
        var url = 'voyageCosting/getVoyagePortRotation?voyage=' + $scope.voyageCosting.voyageNo;
        $http.get(url).success(function(data) {
            if (data.portRotation != null && data.portRotation != '' && data.portRotation != undefined) {
				$scope.voyageCostingRVCReviewDtl.portRotation = data.portRotation;
        		$scope.voyageCostingRVCReviewDtl.voyageNo = voyageCosting.voyageNo;
        		$scope.voyageCostingRVCReviewDtl.vesselId = voyageCosting.vesselId;
		 		ngDialog.open({
            		scope : $scope,
            		template : 'views/operations/report/voyageCostingRVCReview',
            		controller : $controller('voyageCostingRVSReviewHOD', {
                	$stateParams :$stateParams,
                	$scope : $scope, 
                	$rootScope :$rootScope, 
                	$http:$http, 
                	$location:$location,
                	logger:logger, 
                	utilsService:utilsService, 
                	$state:$state, 
                	$window:$window
            	}),
            	showClose : false,
            	closeByDocument : false,
            	closeByEscape : false,
            	preCloseCallback : $scope.getTranslationListUtil
        		});
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
               
    }else{
        logger.logError("Please select the Voyage!");
    }
   
   } 
	
    $scope.rvcReviewCapt = function(voyageCosting) {
        
     if($scope.voyageCosting.voyageNo!=null && $scope.voyageCosting.voyageNo!=undefined && $scope.voyageCosting.voyageNo!=''){
        var url = 'voyageCosting/getVoyagePortRotation?voyage=' + $scope.voyageCosting.voyageNo;
        $http.get(url).success(function(data) {
            if (data.portRotation != null && data.portRotation != '' && data.portRotation != undefined) {
				$scope.voyageCostingRVCReviewDtl.portRotation = data.portRotation;
        		$scope.voyageCostingRVCReviewDtl.voyageNo = voyageCosting.voyageNo;
        		$scope.voyageCostingRVCReviewDtl.vesselId = voyageCosting.vesselId;
		 		ngDialog.open({
            		scope : $scope,
            		template : 'views/operations/report/voyageCostingRVCReview',
            		controller : $controller('voyageCostingRVSReviewCapt', {
                	$stateParams :$stateParams,
                	$scope : $scope, 
                	$rootScope :$rootScope, 
                	$http:$http, 
                	$location:$location,
                	logger:logger, 
                	utilsService:utilsService, 
                	$state:$state, 
                	$window:$window
            	}),
            	showClose : false,
            	closeByDocument : false,
            	closeByEscape : false,
            	preCloseCallback : $scope.getTranslationListUtil
        		});
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
               
    }else{
        logger.logError("Please select the Voyage!");
    }
   
   } 

   $scope.checkTdrApproved = function() {
       
        var url = 'voyageCosting/checkTdrApproved?voyage=' + $scope.voyageCosting.voyageNo  ;
       $http.get(url).success(function(data) {
           console.log(data);
           console.log(data.fileName);
           if (data.success == true) {
               if (data.tdrApproveStatus != '') {
                   ngDialog.openConfirm({
                       template : ' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12"> ' + ' Loadings are not approved in these port '+ data.tdrApproveStatus +' .Do you want to Generate Report ..? ' + '    </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' +

                       '    <button class="btn btn-info" type="button" ng-click="confirm()">YES</button>' + '   <button class="btn btn-danger" ng-click="closeThisDialog(); enableExcelButton();">NO</button>' + '  </div>',
                       plain : true,
                       scope : $scope
                   }).then(function(value) {
                       console.log(value);
                       $scope.exportVoyageCosting();
                   }, function(reject) {
                       console.log(reject);
                       $scope.voyageCosting.isCheck = false;
                   });
                       
               }else{
                   $scope.exportVoyageCosting();
               }
               
           }else{
               $scope.exportVoyageCosting();
           }
       }).error(function(data) {
           logger.logError("Error Please Try Again");
           $scope.voyageCosting.isCheck = false;
       });
   
   }
       
   $scope.voyageCosting.isCheck = false;
    
    $scope.exportVoyageCosting = function() {
        
        $scope.voyageCosting.isCheck = true;
        
	
        var url = 'voyageCosting/checkRVCReviewVoyageApproval?voyage=' + $scope.voyageCosting.voyageNo  ;
       $http.get(url).success(function(data) {
           	var hodorCapt = "M001,E046,E402,E1134,E875,E367,E868,E403,E844,E1283";
           	var vslPlanner = "E780,E767,E582,E585,E826,E837,E809,E794,E828,E414,E752,E845,E935,E973,E974,E977,E1003,E1034,E985,E1056,E1057,E1058,E1076,E897,E1061,E877,E312,E1095,E1137,E1002,E1009,E1449,E1448,E1059,E1152,E108,E1070,E1235,E961,E1014,E1282,E1163,E821,E1295,E1396,E1412,E1406,E1303,E1304,E1305,E1461,E1306,E1307,E1308,E1309,E1427,E1310,E1209,E1100,E1357";
           if (data.success == true) {
               if (data.status == false) {
                   var statusHODCapt = hodorCapt.includes(data.userId);
                   var statusvslPlanner = vslPlanner.includes(data.userId);
                    if(statusHODCapt ==  true || statusvslPlanner ==  true){
        $scope.voyageCosting.filePath="filePath/Draft_VoyageCosting-"+$scope.voyageCosting.voyageNo+".xlsx";
        $scope.voyageCosting.fileName="Draft_VoyageCosting-"+$scope.voyageCosting.voyageNo+".xlsx";
        
        if($scope.voyageCosting.voyageNo != 'ARNI-0080'){
            
         var url = 'app/portTariffDetails/refreshCosting?voyage=' + $scope.voyageCosting.voyageNo +'&vessel=' + $scope.voyageCosting.vesselId ;
            $http.get(url).success(function(datas) {
               
                var url ='voyageCosting/refresh?voyage='+$scope.voyageCosting.voyageNo;
                $http.get(url).success(function(datass) {  
                    
                    $scope.voyageCosting.isCheck = true;
            
             var url = 'voyageCosting/exportExcel?voyage=' + $scope.voyageCosting.voyageNo +'&revenueParam=FALSE' ;
            $http.get(url).success(function(data) {
                console.log(data);
                console.log(data.fileName);
                if (data.success == true) {
                    
                    $scope.voyageCosting.isCheck = false;
                    logger.logSuccess("Report Exported successfully!");
                    $("#voyCostXLExport").bind('click', function() {
                    });
                    $('#voyCostXLExport').simulateClick('click');
                   
                }
           }).error(function(data) {
                logger.logError("Error Please Try Again");
                $scope.voyageCosting.isCheck = false;
            });
             }).error(function(data) {
                logger.logError("Error Please Try Again");
                $scope.voyageCosting.isCheck = false;
            }); 
            }).error(function(data) {
                logger.logError("Error Please Try Again");
                $scope.voyageCosting.isCheck = false;
            }); 
        }  else {
            
                 var url ='app/agencyTariffDetails/refreshCosting?voyage='+$scope.voyageCosting.voyageNo;
                $http.get(url).success(function(datass) {   
            
                    $scope.voyageCosting.isCheck = true;
                    
             var url = 'voyageCosting/exportExcel?voyage=' + $scope.voyageCosting.voyageNo +'&revenueParam=FALSE' ;
            $http.get(url).success(function(data) {
                console.log(data);
                console.log(data.fileName);
                if (data.success == true) {
                    
                    $scope.voyageCosting.isCheck = false;
                    
                    logger.logSuccess("Report Exported successfully!");
                    $("#voyCostXLExport").bind('click', function() {
                    });
                    $('#voyCostXLExport').simulateClick('click');
                }
            }).error(function(data) {
                logger.logError("Error Please Try Again");
                $scope.voyageCosting.isCheck = false;
            });
             }).error(function(data) {
                logger.logError("Error Please Try Again");
                $scope.voyageCosting.isCheck = false;
            }); 
            
        }
                   }else{
                       ngDialog.openConfirm({
                           template : ' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12"> ' + ' Voyage is not Approved for RVC generation! Please check with Manager. ' + '    </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' +

                           ' <button class="btn btn-danger" ng-click="closeThisDialog(); enableExcelButton();">Close</button>' + '  </div>',
                           plain : true,
                           scope : $scope
                       }).then(function(value) {
                           console.log(value);
                           $scope.checkTdrApproved();
                       }, function(reject) {
                           console.log(reject);
                       });
                   }    
               }else{
        $scope.voyageCosting.filePath="filePath/VoyageCosting-"+$scope.voyageCosting.voyageNo+".xlsx";
        $scope.voyageCosting.fileName="VoyageCosting-"+$scope.voyageCosting.voyageNo+".xlsx";
        
        if($scope.voyageCosting.voyageNo != 'ARNI-0080'){
            
         /*   var url = 'app/portTariffDetails/refreshCosting?voyage=' + $scope.voyageCosting.voyageNo +'&vessel=' + $scope.voyageCosting.vesselId ;
            $http.get(url).success(function(datas) {*/
               
                var url ='voyageCosting/refresh?voyage='+$scope.voyageCosting.voyageNo;
                $http.get(url).success(function(datass) {  
                    
                    $scope.voyageCosting.isCheck=true;
            
             var url = 'voyageCosting/exportExcel?voyage=' + $scope.voyageCosting.voyageNo +'&revenueParam=FALSE' ;
            $http.get(url).success(function(data) {
                console.log(data);
                console.log(data.fileName);
                if (data.success == true) {
                    
                    $scope.voyageCosting.isCheck=false;
                    
                    logger.logSuccess("Report Exported successfully!");
                    $("#voyCostXLExport").bind('click', function() {
                    });
                    $('#voyCostXLExport').simulateClick('click');
                    
                    
                }
           }).error(function(data) {
                logger.logError("Error Please Try Again");
                $scope.voyageCosting.isCheck=false;
            });
             }).error(function(data) {
                logger.logError("Error Please Try Again");
                $scope.voyageCosting.isCheck = false;
            }); 
          /*  }).error(function(data) {
                logger.logError("Error Please Try Again");
            }); */
        }  else {
            
                 var url ='app/agencyTariffDetails/refreshCosting?voyage='+$scope.voyageCosting.voyageNo;
                $http.get(url).success(function(datass) { 
                    
                    $scope.voyageCosting.isCheck=true;
            
             var url = 'voyageCosting/exportExcel?voyage=' + $scope.voyageCosting.voyageNo +'&revenueParam=FALSE' ;
            $http.get(url).success(function(data) {
                console.log(data);
                console.log(data.fileName);
                if (data.success == true) {
                    
                    $scope.voyageCosting.isCheck=false;
                    
                    logger.logSuccess("Report Exported successfully!");
                    $("#voyCostXLExport").bind('click', function() {
                    });
                    $('#voyCostXLExport').simulateClick('click');
                 
                }
            }).error(function(data) {
                
                $scope.voyageCosting.isCheck=false;
                logger.logError("Error Please Try Again");
            });
             }).error(function(data) {
                logger.logError("Error Please Try Again");
                $scope.voyageCosting.isCheck = false;
            }); 
            
        }
       
               }
               
           }else{
           }
       }).error(function(data) {
           logger.logError("Error Please Try Again");
       });
    }
    
    
 $scope.refreshCosting = function() {
     var url = 'app/portTariffDetails/refreshCosting?voyage=' + $scope.voyageCosting.voyageNo +'&vessel=' + $scope.voyageCosting.vesselId ;
     $http.get(url).success(function(datas) {
         var url ='voyageCosting/refresh?voyage='+$scope.voyageCosting.voyageNo;
         $http.get(url).success(function(datass) { 
             
        var url = 'voyageCosting/exportExcel?voyage=' + $scope.voyageCosting.voyageNo +'&revenueParam=FALSE' ;
        $http.get(url).success(function(data) {
            console.log(data);
            console.log(data.fileName);
            if (data.success == true) {
                logger.logSuccess("Refreshed successfully!");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
     }).error(function(data) {
         logger.logError("Error Please Try Again");
     }); 
}).error(function(data) {
    logger.logError("Error Please Try Again");
});
        
    }
    
    $scope.exportagencyTariffData = function() {
        var url = 'voyageCosting/getCostDetails?voyage=' + $scope.voyageCosting.voyageNo;
        $http.get(url).success(function(data1) {
            if (data1.success) {
                if (data1.costList.length > 0) {
                    ngDialog.close();
                    $scope.costList = data1.costList;
                    ngDialog.open({
                        scope : $scope,
                        template : 'views/finance/controlscreen/estimates/agencyCostList',
                        controller : $controller('VoyageCostingAgencyTariffCtrl', {
                            $scope : $scope,
                        }),
                        className : 'ngdialog-theme-plain',
                        showClose : false,
                        closeByDocument : false,
                        closeByEscape : true
                    });
                }
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }

    $scope.exportAgencyTariff = function() {
		$scope.voyageCosting.filePath = "filePath/AgencyTariffDetails-" + $scope.voyageCosting.voyageNo + ".xlsx";
		$scope.voyageCosting.fileName = "AgencyTariffDetails-" + $scope.voyageCosting.voyageNo + ".xlsx";
        var url = 'app/agencyTariffDetails/agencyTariffExcelExport?voyage=' + $scope.voyageCosting.voyageNo;
        $http.get(url).success(function(data) {
            if (data.success == true) {
                logger.logSuccess("Report Exported successfully!");
                $("#tbagencyExcelExport").bind('click', function() {
                });
                $('#tbagencyExcelExport').simulateClick('click');
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }
    
	$scope.exportfrighttaxbreakupData = function() {
		if ($scope.voyageCosting.vesselId != undefined && $scope.voyageCosting.vesselId != '') {
			if ($scope.voyageCosting.voyageNo != undefined && $scope.voyageCosting.voyageNo != '') {
				var url = 'voyageCostingOptmzd/frighttaxExcelExport?voyage=' + $scope.voyageCosting.voyageNo;
				$http.get(url).success(function(data) {
					if (data.success == true) {
						logger.logSuccess("Report Exported successfully!");
						$("#tbfrighttaxExcelExport").bind('click', function() {
						});
						$('#tbfrighttaxExcelExport').simulateClick('click');
					}
				}).error(function(data) {
					logger.logError("Error Please Try Again");
				});
			} else {
				logger.logError("Please Select the Voyage Code");
			}
		} else {
			logger.logError("Please Select the Vessel Code");
		}
	}
	
	$scope.exportrebatebreakupData = function() {
		$scope.voyageCosting.filePathrebatebreakup = "filePath/Rebate_Calculation_Breakup_Details-" + $scope.voyageCosting.voyageNo + ".xlsx";
        $scope.voyageCosting.fileNamerebatebreakup = "Rebate_Calculation_Breakup_Details-" + $scope.voyageCosting.voyageNo + ".xlsx";
		if ($scope.voyageCosting.vesselId != undefined && $scope.voyageCosting.vesselId != '') {
			if ($scope.voyageCosting.voyageNo != undefined && $scope.voyageCosting.voyageNo != '') {
				var url = 'voyageCostingOptmzd/rebateExcelExport?voyage=' + $scope.voyageCosting.voyageNo;
				$http.get(url).success(function(data) {
					if (data.success == true) {
						logger.logSuccess("Report Exported successfully!");
						$("#tbrebateExcelExport").bind('click', function() {
						});
						$('#tbrebateExcelExport').simulateClick('click');
					}
				}).error(function(data) {
					logger.logError("Error Please Try Again");
				});
			} else {
				logger.logError("Please Select the Voyage Code");
			}
		} else {
			logger.logError("Please Select the Vessel Code");
		}
	}
	
	$scope.exportBunkerConsumptionData = function() {
		$scope.voyageCosting.isCheckOpt = true;
        $scope.voyageCosting.filePathBunker = "filePath/BunkerConsumption_Details-" + $scope.voyageCosting.voyageNo + ".xlsx";
        $scope.voyageCosting.fileNameBunker = "BunkerConsumption_Details-" + $scope.voyageCosting.voyageNo + ".xlsx";
		if ($scope.voyageCosting.vesselId != undefined && $scope.voyageCosting.vesselId != '') {
			if ($scope.voyageCosting.voyageNo != undefined && $scope.voyageCosting.voyageNo != '') {
				var url = 'voyageCostingOptmzd/bunkerConsumptionExportExcel?voyage=' + $scope.voyageCosting.voyageNo;
				$http.get(url).success(function(data) {
					if (data.success == true) {
						$scope.voyageCosting.isCheckOpt =false;
						logger.logSuccess("Report Exported successfully!");
						$("#tbBunkerConsumptionExcelExport").bind('click', function() {
						});
						$('#tbBunkerConsumptionExcelExport').simulateClick('click');
					}
				}).error(function(data) {
					logger.logError("Error Please Try Again");
					$scope.voyageCosting.isCheckOpt = false;
				});
			} else {
				logger.logError("Please Select the Voyage Code");
				$scope.voyageCosting.isCheckOpt = false;
			}
		} else {
			logger.logError("Please Select the Vessel Code");
			$scope.voyageCosting.isCheckOpt = false;
		}
	}
    
    $scope.exportportTariffData = function() {
        var url = 'voyageCosting/getCostDetails?voyage=' + $scope.voyageCosting.voyageNo;
        $http.get(url).success(function(data1) {
            if (data1.success) {
                if (data1.costList.length > 0) {
                    ngDialog.close();
                    $scope.costList = data1.costList;
                    ngDialog.open({
                        scope : $scope,
                        template : 'views/finance/controlscreen/estimates/portCostList',
                        controller : $controller('VoyageCostingPortTariffCtrl', {
                            $scope : $scope,
                        }),
                        className : 'ngdialog-theme-plain',
                        showClose : false,
                        closeByDocument : false,
                        closeByEscape : true
                    });
                }
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }
    
	$scope.exportPortTariff = function() {
		$scope.manaulCalcParam = "-";
		$scope.voyageCosting.filePath = "filePath/PortTariffDetails-" + $scope.voyageCosting.voyageNo + ".xls";
		$scope.voyageCosting.fileName = "PortTariffDetails-" + $scope.voyageCosting.voyageNo + ".xls";
		var url = 'app/portTariffDetails/portTariffExcelExport?voyage=' + $scope.voyageCosting.voyageNo + '&vessel=' + $scope.voyageCosting.vesselId + '&manaulCalcParam=' + $scope.manaulCalcParam;
		$http.get(url).success(function(data) {
			console.log(data);
			console.log(data.fileName);
			if (data.success == true) {
				logger.logSuccess("Report Exported successfully!");
				//$('#exportXl').append('<a id="tbExcelExport" stype="display:none" href="filePath/PortTariffDetails.xls" download="PortTariffDetails.xls"></a>');

				// $('#portexportXl').append('<a id="tbExcelExport" stype="display:none" href="filePath/PortTariffDetails.xls" download="PortTariffDetails.xls"></a>');
				$("#tbPortExcelExport").bind('click', function() {
				});
				$('#tbPortExcelExport').simulateClick('click');
			}
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});
    }
    
 $scope.clearData=function(obj){
        if(obj=='VESSEL'){
            $scope.voyageCosting.vesselId='';
            $('#vesselId .selectivityId').click();
        }
        else if(obj=='VOYAGE'){
            $scope.voyageCosting.voyageNo='';
            $('#voyageNo .selectivityId').click();
        }
    }
    
	$scope.isTHCCostExporting = false;
    $scope.exportTHCCost = function() {
	if ($scope.voyageCosting.vesselId != undefined && $scope.voyageCosting.vesselId != '') {
		$scope.isTHCCostExporting = true;
        var d = new Date();
        var n = d.getMinutes();
        var s = d.getSeconds();
        var mon=Number(d.getMonth())+1;
        var day=d.getDate();
        var yr=d.getFullYear();
        var ms=d.getMilliseconds();
       $scope.filename="THCUQRCOST"+day+""+mon+""+yr+""+n+""+s+""+ms+".xls";
       $scope.filenames="THCUQRCOST"+day+""+mon+""+yr+""+n+""+s+""+ms;
var url = 'app/thcatuqr/check?voyage=' + $scope.voyageCosting.voyageNo  ;
        $http.get(url).success(function(data){
        
        if(data.check=="true"){
            logger.logError(data.message);
        }
      }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        var url = 'app/thcatuqr/excel?voyage=' + $scope.voyageCosting.voyageNo +'&vessel=' + $scope.voyageCosting.vesselId+'&filename='+ $scope.filenames ;
        $http.get(url).success(function(data) {
            
            $('#sexportXl').remove();
            $('.test').append('<div id="sexportXl"></div>');
          var file='<a id="tbExcelExport" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
                
                   $('#sexportXl').append(file);
                   $("#tbExcelExport").bind('click', function() {
                   });
                   $('#tbExcelExport').simulateClick('click');
        $scope.isTHCCostExporting = false;
        }).error(function(data) {
            logger.logError("Error Please Try Again");
            $scope.isTHCCostExporting = false;
        });
        
    }else{
	logger.logError("Please Select the Vessel Code");
			$scope.isTHCCostExporting = false;
	}
    }
    
    $scope.exportTHCCostTWF = function() {

        var d = new Date();
        var n = d.getMinutes();
        var s = d.getSeconds();
        var mon=Number(d.getMonth())+1;
        var day=d.getDate();
        var yr=d.getFullYear();
        var ms=d.getMilliseconds();
       $scope.filename="THCUQRCOST_TWF"+day+""+mon+""+yr+""+n+""+s+""+ms+".xls";
       $scope.filenames="THCUQRCOST_TWF"+day+""+mon+""+yr+""+n+""+s+""+ms;
       var url = 'app/thcatuqr/check?voyage=' + $scope.voyageCosting.voyageNo  ;
        $http.get(url).success(function(data){
        
        if(data.check=="true"){
            logger.logError(data.message);
        }
      }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        var url = 'app/thcatuqr/excelTWF?voyage=' + $scope.voyageCosting.voyageNo +'&vessel=' + $scope.voyageCosting.vesselId+'&filename='+ $scope.filenames ;
        $http.get(url).success(function(data) {
            
            $('#sexportXl').remove();
            $('.testTwf').append('<div id="sexportXl"></div>');
          var file='<a id="twfExcelExport" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
                
                   $('#sexportXl').append(file);
                   $("#twfExcelExport").bind('click', function() {
                   });
                   $('#twfExcelExport').simulateClick('click');
        
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        
    }
	$scope.isExporting = false;
    $scope.exportExcel = function(){
	if ($scope.voyageCosting.vesselId != undefined && $scope.voyageCosting.vesselId != '') {
	
	if ($scope.isExporting) {
        return; // Prevent multiple clicks
    }
	$scope.isExporting = true;
        var url = 'app/thcatuqr/check1?voyage=' + $scope.voyageCosting.voyageNo  ;
        $http.get(url).success(function(data){
        
        if(data.check=="true"){
            if(data.message!=null && data.message1==null){
                logger.logError(data.message);
              }
            else  if(data.message==null && data.message1!=null){
                logger.logError(data.message1);
              }
            else if(data.message!=null && data.message1!=null){
                  logger.logError(data.message);
                  logger.logError(data.message1);  
              }
      $scope.isExporting = false;
      return;
            
        }
	
      }).error(function(response) {
          logger.logError("Error Please Try Again");
          $scope.isExporting = false;
 
      });

        $http.post('app/thcatuqr/ExportExcel', $scope.voyageCosting).success(function(response) {
            if(response){
                debugger;
                $("#containerExport").bind('click', function() {
                });
                $('#containerExport').simulateClick('click');
                logger.logSuccess("Exported successfully!");
            }else{
                logger.logError("Failed to export");
            }
	$scope.isExporting = false;
        }).error(function(response) {
            logger.logError("Error Please Try Again");
            $scope.isExporting = false;

        }); 
        

		}else{
			
			logger.logError("Please Select the Vessel Code");
			$scope.isExporting = false;
			
		}
		}
		    
    
   
     
     
    $scope.exportSlotCost = function() {

        var d = new Date();
        var n = d.getMinutes();
        var s = d.getSeconds();
        var mon=Number(d.getMonth())+1;
        var day=d.getDate();
        var yr=d.getFullYear();
        var ms=d.getMilliseconds();
        
        $scope.filename="SLOTCOST-"+$scope.voyageCosting.voyageNo+"-"+day+""+mon+""+yr+""+n+""+s+""+ms+".xlsx";
        
        $scope.filenames="SLOTCOST-"+$scope.voyageCosting.voyageNo+"-"+day+""+mon+""+yr+""+n+""+s+""+ms;
        
        var url = 'app/thcatuqr/check2?voyage=' + $scope.voyageCosting.voyageNo  ;
        $http.get(url).success(function(data){
        
        if(data.check=="true"){
            logger.logError(data.message);

        }

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        

        var url = 'app/thcatuqr/excelSlot?voyage=' + $scope.voyageCosting.voyageNo +'&vessel=' + $scope.voyageCosting.vesselId+'&filename='+ $scope.filenames ;
        $http.get(url).success(function(data) {
            
            $('#sexportXl').remove();
            $('.test').append('<div id="sexportXl"></div>');
          var file='<a id="tbExcelExport" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
                
                   $('#sexportXl').append(file);
                   $("#tbExcelExport").bind('click', function() {
                   });
                   $('#tbExcelExport').simulateClick('click');
  }).error(function(response) {
      logger.logError("Error Please Try Again");
  }); 
  
    }
 // Export Terminal Stevedore
    
    $scope.exportTerminalstevedore = function(){
        if($scope.voyageCosting.voyageNo!=null && $scope.voyageCosting.voyageNo!=undefined && $scope.voyageCosting.voyageNo!=''){
        $http.post('voyageCosting/terminalStevedore', $scope.voyageCosting).success(function(response) {

                   if(response){
                       debugger;
                       $("#terminalStevedore").bind('click', function() {
                       });
                       $('#terminalStevedore').simulateClick('click');
                       logger.logSuccess("Exported successfully!");
                   }else{
                       logger.logError("Failed to export");
                   }
                   
               }).error(function(response) {
                   logger.logError("Error Please Try Again");
               });
        }else{
            logger.logError("Please select the Voyage!");
        }
       
       }
	   
	   $scope.openRvcClose = function() {
			$location.path("/operations/report/voyageRvcClose");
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


app.controller('voyageCostingRemarksCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService,$state,$window,$stateParams) {

    
    $scope.voyageremarks = {
            voyage : '',
            vesselOperator : '',
            activity : '',
            sectorName :'',
            portRotation : '',
            summaryList : []
        };
        

   if( $stateParams.voyageCode!=null && $stateParams.voyageCode!=undefined){
       
       
       $http.post('voyageCosting/getRvcRemarks',$stateParams.voyageCode).success(function(data) {
     
           if (data.success == true) {
               
               $scope.voyageremarks=data;
        
               if(data.summaryList.length>0){
                   
                   $scope.voyageremarks.summaryList=data.summaryList;
                   
               }else{
                   logger.logError("Record not found!, Please refresh the Voyage costing report and try again"); 
               }
           } else {
             
               logger.logError("Error Please Try Again");
           }
       }).error(function(data) {
           logger.logError("Error Please Try Again");
       });
       
   }
   
   $scope.updateRemarks = function(voyageBean){
       
       $scope.updateBean = {
               voyage : voyageBean.voyage,
               vesselOperator : voyageBean.vesselOperator,
               activity : voyageBean.activity,
               sectorName :voyageBean.sectorName,
               portRotation : voyageBean.portRotation,
               summaryList : voyageBean.summaryList
           };
           
   
   $http.post('voyageCosting/updateRemarks',$scope.updateBean).success(function(data) {
       
       if (data.success == true) {
       
           logger.logSuccess("Remarks successfully Updated");
           $location.path("/operations/report/voyageCosting");
           
       } else {
         
           logger.logError("Error Please Try Again");
       }
   }).error(function(data) {
       logger.logError("Error Please Try Again");
   });
   
   }
    
 $scope.cancel = function(voyageBean){
      
   $location.path("/operations/report/voyageCosting");
  
 }
    
});



app.controller('voyageCostingRVSReviewHOD', function($stateParams , $scope , $rootScope, $http, $location,logger, utilsService, $state, $window,ngDialog) {
    $scope.cancel = function() {
        ngDialog.close();    
    };
    $scope.submit = function(objItem) {
        if(objItem.review != null && objItem.review != undefined && objItem.review != ''){
        	if(objItem.command != null && objItem.command != undefined && objItem.command != ''){
            $http.post('voyageCosting/updateRVCReviewHOD',objItem).success(function(response) {
               if(response.success){
                   logger.logSuccess('Successfully Updated');
                   ngDialog.close();  
					$scope.voyageCostingRVCReviewDtl = {
            			vesselId:'',
            			voyageNo :'',
            			portRotation :'',
            			review :'',
            			command : ''
    				};	
               }else{
                   logger.logError('Not Submitted');
					if (response.message != null && response.message != '' && response.message != undefined) {
                   		logger.logError(response.message);
					}
                   	ngDialog.close();
					$scope.voyageCostingRVCReviewDtl = {
            			vesselId:'',
            			voyageNo :'',
            			portRotation :'',
            			review :'',
            			command : ''
    				};	
               }
            });
        	}else{
            	logger.logError('Please enter Command...!');
        	}
        }else{
            logger.logError('Please enter Review...!');
        }
    }
  
});

app.controller('voyageCostingRVSApprove', function($stateParams , $scope , $rootScope, $http, $location,logger, utilsService, $state, $window,ngDialog) {
    $scope.cancel = function() {
        ngDialog.close();    
    };
    $scope.approveVoyage = function(objItem) {
            $http.post('voyageCosting/approveVoyage',objItem).success(function(response) {
               if(response.success){
                   logger.logSuccess('Successfully Updated');
                   ngDialog.close();  
					$scope.voyageCostingRVCReviewDtl = {
            			vesselId:'',
            			voyageNo :'',
            			portRotation :'',
            			review :'',
            			command : ''
    				};	
               }else{
                   logger.logError('Not Submitted');
					if (response.message != null && response.message != '' && response.message != undefined) {
                   		logger.logError(response.message);
					}
                   	ngDialog.close();
					$scope.voyageCostingRVCReviewDtl = {
            			vesselId:'',
            			voyageNo :'',
            			portRotation :'',
            			review :'',
            			command : ''
    				};	
               }
            });
    }
  
});



app.controller('voyageCostingRVSReviewCapt', function($stateParams , $scope , $rootScope, $http, $location,logger, utilsService, $state, $window,ngDialog) {
    $scope.cancel = function() {
        ngDialog.close();    
    };
    $scope.submit = function(objItem) {
        if(objItem.review != null && objItem.review != undefined && objItem.review != ''){
        	if(objItem.command != null && objItem.command != undefined && objItem.command != ''){
            $http.post('voyageCosting/updateRVCReviewCapt',objItem).success(function(response) {
               if(response.success){
                   logger.logSuccess('Successfully Updated');
                   ngDialog.close();  
					$scope.voyageCostingRVCReviewDtl = {
            			vesselId:'',
            			voyageNo :'',
            			portRotation :'',
            			review :'',
            			command : ''
    				};	
               }else{
                   logger.logError('Not Submitted');
					if (response.message != null && response.message != '' && response.message != undefined) {
                   		logger.logError(response.message);
					}
                   	ngDialog.close();
					$scope.voyageCostingRVCReviewDtl = {
            			vesselId:'',
            			voyageNo :'',
            			portRotation :'',
            			review :'',
            			command : ''
    				};	
               }
            });
        	}else{
            	logger.logError('Please enter Command...!');
        	}
        }else{
            logger.logError('Please enter Review...!');
        }
    }
    
    
    $scope.submitandapprove = function(objItem) {
        if(objItem.review != null && objItem.review != undefined && objItem.review != ''){
            if(objItem.command != null && objItem.command != undefined && objItem.command != ''){
            $http.post('voyageCosting/updateRVCReviewCapt',objItem).success(function(response) {
               if(response.success){
                   logger.logSuccess('Successfully Updated');
                   ngDialog.close();  
                    $scope.voyageCostingRVCReviewDtl = {
                        vesselId:'',
                        voyageNo :'',
                        portRotation :'',
                        review :'',
                        command : ''
                    };  
                   
                    $scope.approveVoyage(objItem);
                    
               }else{
                   logger.logError('Not Submitted');
                    if (response.message != null && response.message != '' && response.message != undefined) {
                        logger.logError(response.message);
                    }
                    ngDialog.close();
                    $scope.voyageCostingRVCReviewDtl = {
                        vesselId:'',
                        voyageNo :'',
                        portRotation :'',
                        review :'',
                        command : ''
                    };  
               }
            });
            }else{
                logger.logError('Please enter Command...!');
            }
        }else{
            logger.logError('Please enter Review...!');
        }
    }
    
    $scope.approveVoyage = function(objItem) {
        $http.post('voyageCosting/approveVoyage',objItem).success(function(response) {
           if(response.success){
               logger.logSuccess('Voyage Approve Successfully');
               ngDialog.close();  
                $scope.voyageCostingRVCReviewDtl = {
                    vesselId:'',
                    voyageNo :'',
                    portRotation :'',
                    review :'',
                    command : ''
                };  
           }else{
               logger.logError('Not Submitted');
                if (response.message != null && response.message != '' && response.message != undefined) {
                    logger.logError(response.message);
                }
                ngDialog.close();
                $scope.voyageCostingRVCReviewDtl = {
                    vesselId:'',
                    voyageNo :'',
                    portRotation :'',
                    review :'',
                    command : ''
                };  
           }
        });
}
  
});

app.controller('VoyageCostingCostCtrl', function($scope, $http, ngDialog, logger,toaster, $rootScope,$filter){
    debugger
    $scope.popupCancel = function() {
        ngDialog.close();
        $scope.voyageCosting.isCheckOpt = false;
    };
    $scope.exportRVCReport = function(){
        ngDialog.close();
        $scope.exportRVC();
    }
});

app.controller('VoyageCostingCostDraftCtrl', function($scope, $http, ngDialog, logger,toaster, $rootScope,$filter){
    debugger
    $scope.popupCancel = function() {
        ngDialog.close();
        $scope.voyageCosting.isCheckOpt = false;
    };
    $scope.exportRVCReport = function(){
        ngDialog.close();
        $scope.exportDraftRVC();
    }
});

app.controller('VoyageCostingCostOptimizedCtrl', function($scope, $http, ngDialog, logger,toaster, $rootScope,$filter){
    debugger
    $scope.popupCancel = function() {
        ngDialog.close();
        $scope.voyageCosting.isCheckOpt = false;
    };
    $scope.exportRVCReport = function(){
        ngDialog.close();
        $scope.exportOptimizedRVC();
    }
});

app.controller('VoyageCostingCostDraftOptimizedCtrl', function($scope, $http, ngDialog, logger,toaster, $rootScope,$filter){
    debugger
    $scope.popupCancel = function() {
        ngDialog.close();
        $scope.voyageCosting.isCheckOpt = false;
    };
    $scope.exportRVCReport = function(){
        ngDialog.close();
        $scope.exportDraftOptimizedRVC();
    }
});

app.controller('VoyageCostingAgencyTariffCtrl', function($scope, $http, ngDialog, logger,toaster, $rootScope,$filter){
    debugger
    $scope.popupCancel = function() {
        ngDialog.close();
    };
    $scope.exportAgencyReport = function(){
        ngDialog.close();
        $scope.exportAgencyTariff();
    }
});

app.controller('VoyageCostingPortTariffCtrl', function($scope, $http, ngDialog, logger,toaster, $rootScope,$filter){
    debugger
    $scope.popupCancel = function() {
        ngDialog.close();
    };
    $scope.exportPortReport = function(){
        ngDialog.close();
        $scope.exportPortTariff();
    }
        
});
    
