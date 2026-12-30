'use strict';
app.controller('ThcDetailListCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService, $controller) {
	
	
	$scope.itemsByPage = 150;
    $scope.porttariff = {
        vessel : null,
        voyage : null,
        port : null,
        portseq : null,
        jvCreatedDate : ''
    };
    
    $scope.rowCollection = [];
    $scope.refershdata=function(){
		logger.clearNew();
        if($scope.porttariff.voyage.id ==undefined){
            logger.logErrorNew("Please select voyage");
                return false;
        }
        if($scope.porttariff.vessel.id ==undefined){
            logger.logErrorNew("Please select vessel");
            return false;
        }
        
        var url = 'app/portTariffDetails/thcCalc?voyage=' + $scope.porttariff.voyage.id +'&vessel=' + $scope.porttariff.vessel.id ;
        $http.get(url).success(function(data) {
            console.log("THC Cost Details");
            console.log(data);
            if (data.success == true) {
                $scope.pushTranslationListUtil(data);
                logger.logSuccess("Refreshed successfully");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

    }
    
    $scope.exportportTariffData = function() {
		logger.clearNew();
        if($scope.porttariff.voyage.id ==undefined){
            logger.logErrorNew("Please select voyage");
            return false;
        }
        if($scope.porttariff.vessel.id ==undefined){
            logger.logErrorNew("Please select vessel");
            return false;
        }
        $scope.manaulCalcParam="-";
        var url = 'app/portTariffDetails/portTariffExcelExport?voyage=' + $scope.porttariff.voyage.id +'&vessel=' + $scope.porttariff.vessel.id+'&manaulCalcParam=' + $scope.manaulCalcParam  ;
        $http.get(url).success(function(data) {
            if (data.success == true) {
                logger.logSuccess("Report Exported successfully!");
                //$('#exportXl').append('<a id="tbExcelExport" stype="display:none" href="filePath/PortTariffDetails.xls" download="PortTariffDetails.xls"></a>');
                $("#tbExcelExport").bind('click', function() {
                 });
                 $('#tbExcelExport').simulateClick('click');
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

        }
        
    $scope.onSearch = function($item) {
		logger.clearNew();
        if($scope.porttariff.voyage.id ==undefined){
            logger.logErrorNew("Please select voyage");
                return false;
        }
        if($scope.porttariff.vessel.id ==undefined){
            logger.logErrorNew("Please select vessel");
            return false;
        }
        
        var url = 'app/portTariffDetails/thcCalc?voyage=' + $scope.porttariff.voyage.id +'&vessel=' + $scope.porttariff.vessel.id ;
        $http.get(url).success(function(data) {
            console.log("THC Cost Details");
            console.log(data);
            if (data.success == true) {
                $scope.pushTranslationListUtil(data);
                logger.logSuccess("Refreshed successfully");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

    };

    $scope.getDropdownvalue = function() {
        $scope.defaultvoyageList = [];
        $http.get('app/portTariffDetails/vessel?formCode='+$('#form_code_id').val()).success(function(datas) {
            $scope.vesselList = datas.lPortTariffBean;
            $scope.defaultvesselList = datas.lPortTariffBean;
        }).error(function(data) {

        });
        $scope.$watch('porttariff.vessel', function(newValue, oldValue) {
            var tempvoyagelist = [];
            if (newValue != '' && newValue != undefined) {

                $http.get('app/commonUtility/voyageList?vesselCode='+newValue.id).success(function(datas) {
                    $scope.voyageList = datas;
                }).error(function(data) {

                });

                $scope.voyage = '';
            } else {

                $scope.voyageList = [];
                $scope.voyage = '';
                $scope.porttariff.voyage = ''
                $scope.porttariff.port = '';
                $scope.port = '';
                $scope.portList = [];
            }
        });
  
        $scope.$watch('porttariff.voyage', function(newValue, oldValue) {
            if (newValue != '' && newValue != undefined) {
                $http.post('app/portTariffDetails/port', newValue.id).success(function(datas) {
                    $scope.portList = datas.lPortTariffBean;
                }).error(function(data) {

                });
               // $scope.vessel = newValue.vessel;
                $scope.porttariff.port = '';

            } else {
 
                
                $scope.porttariff.port = '';
                $scope.port = '';
                $scope.portList = [];
            }
        });

        $scope.$watch('porttariff.port', function(newValue, oldValue) {
            if (newValue != '' && newValue != undefined) {

            } else {

            }
        });
        //$scope.onSearch('firstload');
    }
    $scope.getDropdownvalue();

    $scope.resetValue = function() {
        $scope.vessel = '';
        $scope.porttariff.vessel = '';
        $scope.voyageList = [];
        $scope.porttariff.port = '';
        $scope.port = '';
        $scope.portList = [];
        $scope.voyage = '';
        $scope.porttariff.voyage = ''
    }
    $scope.onSelectVoyage = function($item) {
        $scope.portList = [];
        $http.post('app/portTariffDetails/port', $item.voyageCode).success(function(datas) {
            $scope.portList = datas.lPortTariffBean;
        }).error(function(data) {

        });
    };
    
    $scope.openDatePopup = function(objPorttariffItem){
        $scope.poplist=objPorttariffItem; 
         $('#approvebutton').attr('disabled', true);
              ngDialog.open({
                scope : $scope,
                template : 'estimateacctposting',
                controller : $controller('estimatesDateCtrl', {
                    $scope : $scope
                }),
                className : 'ngdialog-theme-plain',
                showClose : false,
                closeByDocument : false,
                closeByEscape : false,
                preCloseCallback : $scope.getList
            });
         }
    
    $scope.approveRow=function(poplists){
        $http.post('app/portTariffDetails/saveEstimateTHC',$scope.poplists).success(function(datas) {
            if(datas.success){                
                logger.logSuccess(datas.message);
            }else{
                logger.logError(datas.message);
            }         
        }).error(function(data) {

        });
    }
    $scope.onSelectPort = function($item) {
        $scope.obj = {
            voyageCode : $scope.porttariff.voyage.voyageCode,
            portCode : $item.portCode
        }
        $scope.portseqList = [];
        $http.post('app/portTariffDetails/portSeq', $scope.obj).success(function(datas) {
            $scope.portseqList = datas.lPortTariffBean;
        }).error(function(data) {

        });
    };

    $scope.addPortTariff = function() {
        $location.path('/portTariffDetails/add');

    }
    $scope.testCal = function() {
        $location.path('/portTariffDetails/test');

    }
    $scope.testCalold = function() {
        $location.path('/portTariffDetails/testold');

    }
    $scope.editRowBtn = function(tariffcode) {
        $location.path('/portTariffDetails/edit/' + tariffcode);

    }
    $scope.deleteRow = function(tariffcode, index) {

        ngDialog.openConfirm().then(function() {
            var myURL = 'app/thcdetail/deletePortTariff';
            $http({
                url : myURL,
                data : tariffcode,
                method : 'post',
                dataType : 'json',
                headers : {
                    'Accept' : 'application/json',
                    'Content-Type' : 'application/json'
                }
            }).success(function(data) {
                if (data == true) {
                    var tableData = $scope.rowCollection;
                    $scope.rowCollection.splice(index, 1);
                    logger.logSuccess("Port Tariff Deleted Successfully");
                } else {
                    logger.logSuccess("Error in Delete Port Tariff!");
                }
            }).error(function(data) {
                logger.logSuccess("Error in Delete Port Tariff!");
            });
        }, function(reason) {
            console.log('Modal promise rejected. Reason: ', reason);
        });

    };
    $scope.pushTranslationListUtil = function(data) {
        if (utilsService.isUndefinedOrNull(data.lCalcTariffBean)) {

            $scope.showEmptyLabel = true;

        } else {

            $scope.rowCollection=[];
            $scope.rowCollection = $scope.rowCollection.concat(data.lCalcTariffBean);

        }
    };

});


app.controller('estimatesDateCtrl', function($scope, $rootScope,sharedProperties, 
        logger,$http,$filter, $location,$stateParams, validationService, toaster, $window,ngDialog, $timeout) {
    $timeout(function() {
        $('#estimate_approve_Date').datetimepicker({
            format : 'DD/MM/YYYY',
            pickTime: false
        });
        }, 500);
    
   $scope.confirm = function(){
		logger.clearNew();
        $scope.porttariff.jvCreatedDate=$('#approvedDt').val();
        if( $scope.porttariff.jvCreatedDate=='' ||  $scope.porttariff.jvCreatedDate==null){
            logger.logErrorNew("Please select date.");
//          $('#approvebutton').attr('disabled', false);
        } else if ($scope.poplist.calcUsd >= 500 && $scope.poplist.pendingWPRClosed) {
			logger.logErrorNew("Pending WPR Closed for the voyage. Amount 500 USD is not allowed");
		}
        else{
            var res=$scope.porttariff.jvCreatedDate.split("/");
            $http.get('app/cashbankreceipt/getloggedcompany2?closingDate='+$scope.porttariff.jvCreatedDate+ '&voyage=' +$scope.poplist.voyage).success(function(datas) {
                  if(datas){
                       logger.logError("Account closed for year"+'\n'+res[2]);
//                     $scope.agencyTariff.jvCreatedDate= today;
                  }else{
                        $scope.poplists = {
                                chargeType : $scope.poplist.chargeType,
                                port : $scope.poplist.port,
                                portSequence : $scope.poplist.portSequence,
//                              agencyTariffCode : $scope.poplist.agencyTariffCode,
                                vesselName : $scope.poplist.vesselName,
                                voyage : $scope.poplist.voyage,
                                calcUsd : $scope.poplist.calcUsd,
                                jvCreatedDate : $scope.porttariff.jvCreatedDate
                         }
                        $scope.approveRow($scope.poplists);
                        ngDialog.close();
                 }
           });
            
        }
    }
    $scope.closePopup = function(){
        ngDialog.close();
        $('#approvebutton').attr('disabled', false);
    }
});

app.controller('estimatesDateCtrlOther', function($scope, $rootScope,sharedProperties, 
        logger,$http,$filter, $location,$stateParams, validationService, toaster, $window,ngDialog, $timeout) {
    $timeout(function() {
        $('#estimate_approve_Date').datetimepicker({
            format : 'DD/MM/YYYY',
            pickTime: false
        });
        }, 500);
    
   $scope.confirm = function(){
		logger.clearNew();
        $scope.porttariff.jvCreatedDate=$('#approvedDt').val();
        if( $scope.porttariff.jvCreatedDate=='' ||  $scope.porttariff.jvCreatedDate==null){
            logger.logErrorNew("Please select date.");
//          $('#approvebutton').attr('disabled', false);
        }
        else{
            var res=$scope.porttariff.jvCreatedDate.split("/");
            $http.get('app/cashbankreceipt/getloggedcompany2?closingDate='+$scope.porttariff.jvCreatedDate+ '&voyage=' +$scope.poplist.voyage).success(function(datas) {
                  if(datas){
                       logger.logErrorNew("Account closed for year"+'\n'+res[2]);
//                     $scope.agencyTariff.jvCreatedDate= today;
                  } else if ($scope.poplist.calcUsd >= 500 && $scope.poplist.pendingWPRClosed) {
					logger.logErrorNew("Pending WPR Closed for the voyage. Amount greater than 500 USD is not allowed");
				  }
					else{
                        $scope.poplists = {
                                chargeType : $scope.poplist.chargeType,
                                port : $scope.poplist.port,
                                portSequence : $scope.poplist.portSeq,
//                              agencyTariffCode : $scope.poplist.agencyTariffCode,
                                vesselName : $scope.poplist.vesselName,
                                voyage : $scope.poplist.voyage,
                                calcUsd : $scope.poplist.calcUsd,
                                jvCreatedDate : $scope.porttariff.jvCreatedDate
                         }
                        $scope.approveRow($scope.poplists);
                        ngDialog.close();
                 }
           });
            
        }
    }
    $scope.closePopup = function(){
        ngDialog.close();
        $('#approvebutton').attr('disabled', false);
    }
});

app.controller('otherCostDetailCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService,$controller) {
    $scope.porttariff = {
        vessel : null,
        voyage : null,
        port : null,
        portseq : null,
        jvCreatedDate : ''
    };
    
    $scope.rowCollection = [];
    $scope.refershdata=function(){
		logger.clearNew();
        if($scope.porttariff.voyage.id ==undefined){
            logger.logErrorNew("Please select voyage");
                return false;
        }
        if($scope.porttariff.vessel.id ==undefined){
            logger.logErrorNew("Please select vessel");
            return false;
        }
        
        var url = 'app/portTariffDetails/otherCostCalc?voyage=' + $scope.porttariff.voyage.id +'&vessel=' + $scope.porttariff.vessel.id ;
        $http.get(url).success(function(data) {
            console.log("Other Cost Details");
            console.log(data);
            if (data.success == true) {
                $scope.pushTranslationListUtil(data);
                logger.logSuccess("Refreshed successfully");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

    }
    
    $scope.userDetails = {};
    
    $http.post('app/dashboard/getUserObj').success(function(datas) { 
        $scope.userDetails=datas;
    }).error(function(datas) {
    });
    
    $scope.optimizedrefershdata=function(){
		logger.clearNew();
        if($scope.porttariff.voyage.id ==undefined){
            logger.logErrorNew("Please select voyage");
                return false;
        }
        if($scope.porttariff.vessel.id ==undefined){
            logger.logErrorNew("Please select vessel");
            return false;
        }
        
        var url = 'app/otherCostDetails/otherCostCalcOptimized?voyage=' + $scope.porttariff.voyage.id +'&vessel=' + $scope.porttariff.vessel.id ;
        $http.get(url).success(function(data) {
            console.log("Other Cost Details");
            console.log(data);
            if (data.success == true) {
                $scope.pushTranslationListUtil(data);
                logger.logSuccess("Refreshed successfully");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

    }
    
    $scope.exportportTariffData = function() {
		logger.clearNew();
        if($scope.porttariff.voyage.id ==undefined){
            logger.logErrorNew("Please select voyage");
            return false;
        }
        if($scope.porttariff.vessel.id ==undefined){
            logger.logErrorNew("Please select vessel");
            return false;
        }
        $scope.manaulCalcParam="-";
        var url = 'app/portTariffDetails/portTariffExcelExport?voyage=' + $scope.porttariff.voyage.id +'&vessel=' + $scope.porttariff.vessel.id+'&manaulCalcParam=' + $scope.manaulCalcParam  ;
        $http.get(url).success(function(data) {
            if (data.success == true) {
                logger.logSuccess("Report Exported successfully!");
                //$('#exportXl').append('<a id="tbExcelExport" stype="display:none" href="filePath/PortTariffDetails.xls" download="PortTariffDetails.xls"></a>');
                $("#tbExcelExport").bind('click', function() {
                 });
                 $('#tbExcelExport').simulateClick('click');
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

        }
    $scope.onSearch = function($item) {
		logger.clearNew();
        if($scope.porttariff.voyage.id ==undefined){
            logger.logErrorNew("Please select voyage");
                return false;
        }
        if($scope.porttariff.vessel.id ==undefined){
            logger.logErrorNew("Please select vessel");
            return false;
        }
        
        var url = 'app/portTariffDetails/otherCostCalc?voyage=' + $scope.porttariff.voyage.id +'&vessel=' + $scope.porttariff.vessel.id ;
        $http.get(url).success(function(data) {
            console.log("Other Cost Details");
            console.log(data);
            if (data.success == true) {
                $scope.pushTranslationListUtil(data);
                logger.logSuccess("Refreshed successfully");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

    };
    
    $scope.optimizedrefershdata=function(){
		logger.clearNew();
        if($scope.porttariff.voyage.id ==undefined){
            logger.logErrorNew("Please select voyage");
                return false;
        }
        if($scope.porttariff.vessel.id ==undefined){
            logger.logErrorNew("Please select vessel");
            return false;
        }
        
        var url = 'app/otherCostDetails/otherCostCalcOptimized?voyage=' + $scope.porttariff.voyage.id +'&vessel=' + $scope.porttariff.vessel.id ;
        $http.get(url).success(function(data) {
            console.log("Other Cost Details");
            console.log(data);
            if (data.success == true) {
                $scope.pushTranslationListUtil(data);
                logger.logSuccess("Refreshed successfully");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

    }

    $scope.getDropdownvalue = function() {
        $scope.defaultvoyageList = [];
        $http.get('app/portTariffDetails/vessel?formCode='+$('#form_code_id').val()).success(function(datas) {
            $scope.vesselList = datas.lPortTariffBean;
            $scope.defaultvesselList = datas.lPortTariffBean;
        }).error(function(data) {

        });
        $scope.$watch('porttariff.vessel', function(newValue, oldValue) {
            var tempvoyagelist = [];
            if (newValue != '' && newValue != undefined) {

                $http.get('app/commonUtility/voyageList?vesselCode='+newValue.id).success(function(datas) {
                    $scope.voyageList = datas;
                }).error(function(data) {

                });

                $scope.voyage = '';
            } else {

                $scope.voyageList = [];
                $scope.voyage = '';
                $scope.porttariff.voyage = ''
                $scope.porttariff.port = '';
                $scope.port = '';
                $scope.portList = [];
            }
        });
  
        $scope.$watch('porttariff.voyage', function(newValue, oldValue) {
            if (newValue != '' && newValue != undefined) {
                $http.post('app/portTariffDetails/port', newValue.id).success(function(datas) {
                    $scope.portList = datas.lPortTariffBean;
                }).error(function(data) {

                });
               // $scope.vessel = newValue.vessel;
                $scope.porttariff.port = '';

            } else {
 
                
                $scope.porttariff.port = '';
                $scope.port = '';
                $scope.portList = [];
            }
        });

        $scope.$watch('porttariff.port', function(newValue, oldValue) {
            if (newValue != '' && newValue != undefined) {

            } else {

            }
        });
        //$scope.onSearch('firstload');
    }
    $scope.getDropdownvalue();

    $scope.resetValue = function() {
        $scope.vessel = '';
        $scope.porttariff.vessel = '';
        $scope.voyageList = [];
        $scope.porttariff.port = '';
        $scope.port = '';
        $scope.portList = [];
        $scope.voyage = '';
        $scope.porttariff.voyage = ''
    }
    $scope.onSelectVoyage = function($item) {
        $scope.portList = [];
        $http.post('app/portTariffDetails/port', $item.voyageCode).success(function(datas) {
            $scope.portList = datas.lPortTariffBean;
        }).error(function(data) {

        });
    };
    
    $scope.openDatePopup = function(objPorttariffItem){
        $scope.poplist=objPorttariffItem; 
         $('#approvebutton').attr('disabled', true);
              ngDialog.open({
                scope : $scope,
                template : 'estimateacctposting',
                controller : $controller('estimatesDateCtrlOther', {
                    $scope : $scope
                }),
                className : 'ngdialog-theme-plain',
                showClose : false,
                closeByDocument : false,
                closeByEscape : false,
                preCloseCallback : $scope.getList
            });
         }
    
    $scope.approveRow=function(poplists){
        $http.post('app/portTariffDetails/saveEstimateOtherCost',$scope.poplists).success(function(datas) {
            if(datas.success){                
                logger.logSuccess(datas.message);
            }else{
                logger.logError(datas.message);
            }         
        }).error(function(data) {

        });
    }
    $scope.onSelectPort = function($item) {
        $scope.obj = {
            voyageCode : $scope.porttariff.voyage.voyageCode,
            portCode : $item.portCode
        }
        $scope.portseqList = [];
        $http.post('app/portTariffDetails/portSeq', $scope.obj).success(function(datas) {
            $scope.portseqList = datas.lPortTariffBean;
        }).error(function(data) {

        });
    };

    $scope.addPortTariff = function() {
        $location.path('/portTariffDetails/add');

    }
    $scope.testCal = function() {
        $location.path('/portTariffDetails/test');

    }
    $scope.testCalold = function() {
        $location.path('/portTariffDetails/testold');

    }
    $scope.editRowBtn = function(tariffcode) {
        $location.path('/portTariffDetails/edit/' + tariffcode);

    }
    $scope.deleteRow = function(tariffcode, index) {

        ngDialog.openConfirm().then(function() {
            var myURL = 'app/portTariffDetails/deletePortTariff';
            $http({
                url : myURL,
                data : tariffcode,
                method : 'post',
                dataType : 'json',
                headers : {
                    'Accept' : 'application/json',
                    'Content-Type' : 'application/json'
                }
            }).success(function(data) {
                if (data == true) {
                    var tableData = $scope.rowCollection;
                    $scope.rowCollection.splice(index, 1);
                    logger.logSuccess("Port Tariff Deleted Successfully");
                } else {
                    logger.logSuccess("Error in Delete Port Tariff!");
                }
            }).error(function(data) {
                logger.logSuccess("Error in Delete Port Tariff!");
            });
        }, function(reason) {
            console.log('Modal promise rejected. Reason: ', reason);
        });

    };
    $scope.pushTranslationListUtil = function(data) {
        if (utilsService.isUndefinedOrNull(data.lCalcTariffBean)) {

            $scope.showEmptyLabel = true;

        } else {

            $scope.rowCollection =[];
            $scope.rowCollection = $scope.rowCollection.concat(data.lCalcTariffBean);

        }
    };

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


