'use strict';

 

app.controller('agencyTariffDetailCtrl', function($scope, ngDialog, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window,AGFService,$controller) {

    $scope.emptyobject = {};

    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.agencyTariff = {
            voyage : '',
            vessel : '',
            port:'',
            jvCreatedDate : ''
         }
    

    $http.get('app/agencyTariffDetails/vessel').success(function(datas) {
        $scope.vesselList = datas.lAgencyTariffDetailBean;
      //  $scope.defaultvesselList = datas.lPortTariffBean;
        $scope.tab = 0;
    }).error(function(data) {

    });
    $scope.$watch('agencyTariff.vessel', function(newValue, oldValue) {
        var tempvoyagelist = [];
        if (newValue != '' && newValue != undefined) {
            $http.get('app/commonUtility/voyageList?vesselCode='+newValue).success(function(datas) {
                console.log(datas);
                $scope.voyageList = datas;
            }).error(function(data) {

            });
        }

    });
    $scope.$watch('agencyTariff.voyage', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.post('app/agencyTariffDetails/port', newValue).success(function(datas) {
                $scope.portList = datas.lAgencyTariffDetailBean;
            }).error(function(data) {

            });
            $scope.vessel = newValue.vessel;
            $scope.agencyTariff.port = '';

        } 
    });
    $scope.onSearch=function(agencyTariff){
	logger.clearNew();
	if($scope.agencyTariff.vessel != undefined  && $scope.agencyTariff.vessel != ' '){
        $http.post('app/agencyTariffDetails/search', agencyTariff).success(function(datas) {
            if (datas.success == true) {
                console.log(datas)
                $scope.rowCollection=datas.lAgencyTariffDetailBean;
            }
        }).error(function(datas) {
    
        });
        }else{
	logger.logErrorNew("Please Select Vessel");
}
    }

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
		logger.clearNew();
        $http.post('app/agencyTariffDetails/checkShiftBooking',$scope.poplists).success(function(datas) {
        if(datas.success){
            $http.post('app/agencyTariffDetails/saveEstimate',$scope.poplists).success(function(datas) {
                if(datas.success){                
                    logger.logSuccess(datas.message);
                }else{
                    logger.logErrorNew(datas.message);
                }         
            }).error(function(data) {

            });  
        }else{
            logger.logErrorNew("Can't Approve, Port sequence mismatch between Plan Voyage and loading summary.."); 
        }
        }).error(function(data) {
    
        });  
    }
    
    $scope.viewRowBtn=function(agencyTariffCode){
        $state.go('app.finance.controlscreen.tariff.agencytariffdetail.view',{agencyTariffCode:agencyTariffCode});
    }
   
    $scope.refreshdata=function(agencyTariffObj){
        logger.clearNew();
        if(agencyTariffObj.vessel== undefined || agencyTariffObj.vessel==''){
            logger.logErrorNew("Select Vessel..!");
            return false;
        }
        if(agencyTariffObj.voyage== undefined || agencyTariffObj.voyage==''){
            logger.logErrorNew("Select voyage..!");
            return false;
        }
        
        var url ='app/agencyTariffDetails/refresh?voyage='+agencyTariffObj.voyage;
		
		if(agencyTariffObj.port != undefined && agencyTariffObj.port != null && agencyTariffObj.port.trim() != '') {
           url = 'app/agencyTariffDetails/refreshPort?voyage=' + agencyTariffObj.voyage + '&port=' + agencyTariffObj.port;
       }
        
        $http.get(url).success(function(datas) {
            if(datas.success){                
                logger.logSuccess("voyage successfully Refreshed..!");
            }else{
                logger.logErrorNew(datas.message);
            }         
        }).error(function(data) {

        });
    }
       
        
        $rootScope.$on('$stateChangeStart', 
                function(event, toState, toParams, fromState, fromParams){ 
            console.log("from state");
                    console.log(fromState);
                    console.log(toState);
                    if(  fromState.url=="/controlscreen/tariff/agencytariffdetailview/:agencyTariffCode" || toState.url=="/controlscreen/tariff/agencytariffdetailview/:agencyTariffCode"){
                        console.log("loscal if");
                    
                       
                    }else{
                        console.log("else local");
                        $scope.agencyTariff = {
                                voyage : '',
                                vessel : '',
                                port:''
                            }
                        AGFService.setObject($scope.agencyTariff);
                    }
                });
        
    
    
    $scope.getAGFList = function(){
         
            var obj=AGFService.getObject();
            console.log("SEarch service");
            
            console.log(obj);
            if(obj.vessel!=''){
                $scope.agencyTariff=obj;
            }else{
                AGFService.setObject($scope.agencyTariff);
            }
            
           // $scope.onSearch($scope.agencyTariff);
           /* $scope.arrivalReportList = ARRIVALREPORT.getArrivalReportList($scope.agencyTariff);
            $scope.arrivalReportList.then(function(data){
                $scope.arrivalReportList = data;
                $scope.rowCollection = [];
                    $scope.rowCollection = $scope.rowCollection.concat(data);
            });*/
        };
        
        $scope.getAGFList();
        
        $scope.agencyComm=function(){
            $location.path('controlscreen/tariff/agencyCommission')
        }
        
	$scope.exportagencyTariffData = function() {
		var url = 'voyageCosting/getCostDetails?voyage=' + $scope.agencyTariff.voyage;
		$http.get(url).success(function(data1) {
			if (data1.success) {
				if (data1.costList.length > 0) {
					ngDialog.close();
					$scope.costList = data1.costList;
					ngDialog.open({
						scope: $scope,
						template: 'views/finance/controlscreen/estimates/agencyCostList',
						controller: $controller('VoyageCostingAgencyTariffCtrl', {
							$scope: $scope,
						}),
						className: 'ngdialog-theme-plain',
						showClose: false,
						closeByDocument: false,
						closeByEscape: true
					});
				}
			}
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});
	}
	
	$scope.exportAgencyTariff = function() {
		$scope.agencyTariff.filePath = "filePath/AgencyTariffDetails-" + $scope.agencyTariff.voyage + ".xlsx";
		$scope.agencyTariff.fileName = "AgencyTariffDetails-" + $scope.agencyTariff.voyage + ".xlsx";
		var url = 'app/agencyTariffDetails/agencyTariffExcelExport?voyage=' + $scope.agencyTariff.voyage;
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
	$http.post('app/dashboard/getUserObj').success(function(datas) {
		$scope.userDetails = datas;
	}).error(function(datas) {
	});
     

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
        $scope.agencyTariff.jvCreatedDate=$('#approvedDt').val();
        if( $scope.agencyTariff.jvCreatedDate=='' ||  $scope.agencyTariff.jvCreatedDate==null){
            logger.logErrorNew("Please select date.");
//          $('#approvebutton').attr('disabled', false);
        } else if ($scope.poplist.amount >= 500 && $scope.poplist.pendingWPRClosed) {
			logger.logErrorNew("Pending WPR Closed for the voyage. Amount greater than 500 USD is not allowed");
		}
        else{
            var res=$scope.agencyTariff.jvCreatedDate.split("/");
            $http.get('app/cashbankreceipt/getloggedcompany2?closingDate='+$scope.agencyTariff.jvCreatedDate+ '&voyage=' +$scope.poplist.voyage).success(function(datas) {
                  if(datas){
                       logger.logErrorNew("Account closed for year"+'\n'+res[2]);
//                     $scope.agencyTariff.jvCreatedDate= today;
                  }else{
                        $scope.poplists = {
                               portCode : $scope.poplist.portCode,
                               portseq : $scope.poplist.portseq,
                               agencyTariffCode : $scope.poplist.agencyTariffCode,
                               vessel : $scope.poplist.vessel,
                               voyage : $scope.poplist.voyage,
                               amount : $scope.poplist.amount,
                               jvCreatedDate : $scope.agencyTariff.jvCreatedDate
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

app.controller('agencyTariffDetailViewCtrl', function($scope, ngDialog, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window) {
    var agencyTariffCode= $state.params.agencyTariffCode;
    $scope.rowCollection=[];
    $scope.agencyTariffView={
             vessel:'',
             voyage:'',
             emptyImport:'',
             emptyImportRates:'',
             totalEmptyImport:'',
             emptyExport:'',
             emptyExportRates:'',
             totalEmptyExport:'',
             ladenImport:'',
             ladenImportRates:'',
             totalLadenImport:'',
             ladenExport:'',
             ladenExportRates:'',
             totalLadenExport:'',
             total:''
    }
    $http.post('app/agencyTariffDetails/edit', agencyTariffCode).success(function(datas) {
        if (datas.success == true) {
            $scope.agencyTariffView=datas.lAgencyTariffDetailViewBean[0];
            $scope.agencyTariffViewNextVoyList=datas.lAgencyTariffDetailViewBeanNextVoyage;
            $scope.agencyTariffViewNextVoy=datas.lAgencyTariffDetailViewBeanNextVoyage[0];
        }
    }).error(function(datas) {

    });
    $scope.cancel=function(){
        $state.go('app.finance.controlscreen.tariff.agencytariffdetail');
    }
    /*$scope.viewbreakUp=function(agencyTariffView){
        debugger;
        var data =agencyTariffView.port+"_"+agencyTariffView.voyage;
        $location.path("/controlscreen/tariff/agencytariffbreakupCalc/"+data);
    }*/
    $scope.viewbreakUp=function(agencyTariffView){
        debugger;
        var agencyTariffCode =agencyTariffView.port+"_"+agencyTariffView.voyage;
    $state.go('app.finance.controlscreen.tariff.agencytariffdetail.view1',{agencyTariffCode:agencyTariffCode});
    }
});


app.controller('agencyTariffBreakUpCtrl', function($scope, ngDialog, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window) {
  debugger;
  var agencyTariffCode= $state.params.agencyTariffCode;
    console.log(agencyTariffCode);
    $scope.rowCollection=[];
    $scope.agencyTariffView={
             vessel:'',
             voyage:'',
             emptyImport:'',
             emptyImportRates:'',
             totalEmptyImport:'',
             emptyExport:'',
             emptyExportRates:'',
             totalEmptyExport:'',
             ladenImport:'',
             ladenImportRates:'',
             totalLadenImport:'',
             ladenExport:'',
             ladenExportRates:'',
             totalLadenExport:'',
             total:''
    }
    $http.post('app/agencyTariffDetails/viewBreakUp', agencyTariffCode).success(function(datas) {
        if (datas.success == true) {
            $scope.agencyTariffView=datas.lAgencyTariffDetailViewBean[0];
            $scope.agencyTariffViewNextVoyList=datas.lAgencyTariffDetailViewBeanNextVoyage;
            $scope.agencyTariffViewNextVoy=datas.lAgencyTariffDetailViewBeanNextVoyage[0];
        }
    }).error(function(datas) {

    }); 
    $scope.cancel=function(){
        $state.go('app.finance.controlscreen.tariff.agencytariffdetail');
    }
  
    
});


app.controller('agencyTariffCommissionCtrl', function($scope, ngDialog, $rootScope, $http, $location, logger, utilsService, 
        $state, sharedProperties, $window, $timeout) {
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    
    $('#mnthYear').datetimepicker({
        format: "MMMM-YYYY",
        viewMode: "months", 
          
})


//  $scope.voyHubList = [ {"id" : "C0001","text" : "DUBAI"},{"id" : "C0028","text" : "SINGAPORE"}];
    
    $scope.traiffComObj={fromDate:'',toDate:'',pol:'', agentNotRequired : false,sector:''};
    $scope.polList =[];
    $scope.voyHubList = [];
    $scope.sectorList = [];
    
//    $http.get('app/agencyTariff/pol').success(function(result) {
//        $scope.polList=result.polList;
//        console.log(result)
//    })
   /* $scope.dropDownList = function() {
        $http.post('app/agencyTariff/getAgentList').success(function(result) {
            $scope.agentList=result.agentList;
            console.log(result);
        }).error(function(result) {
            console.log("data" + result);
        });
        
		$http.post('app/commonUtility/getPortList').success(function(result) {
            $scope.polList = result;
            console.log(result);
        }).error(function(result) {
            console.log("data" + result);
        });
        
      	$http.post('app/commonUtility/getSectorList').success(function(result) {
            $scope.sectorList = result;
            console.log(result);
        }).error(function(result) {
            console.log("data" + result);
        });
    };*/
    
    $scope.dropDownList = function() {
    $http.post('app/agencyTariff/getAgentList').success(function(result) {
        $scope.agentList = result.agentList;
        $scope.cleardata('agency_id');
        generateSelectivity('agency_id');
        console.log(result);
    }).error(function(result) {
        console.log("Error: " + result);
    });

    $http.post('app/commonUtility/getPortList').success(function(result) {
        $scope.polList = result;
        $scope.cleardata('pol_id');
        generateSelectivity('pol_id');
        console.log(result);
    }).error(function(result) {
        console.log("Error: " + result);
    });

    $http.post('app/commonUtility/getSectorList').success(function(result) {
        $scope.sectorList = result;
        $scope.cleardata('sector_id');
        generateSelectivity('sector_id');
        console.log(result);
    }).error(function(result) {
        console.log("Error: " + result);
    });
};


	$scope.dropDownList();
	
	$scope.cleardata = function (id) {
			$timeout(function () {
				//  $("#"+id).multiselect('deselectAll', false);
				$("#" + id).multiselect('updateButtonText');
				$("#" + id).multiselect('rebuild');
 
			}, 2, false);
		};
	/*$scope.cleardata('agency_id');
	generateSelectivity('agency_id');
	
	$scope.cleardata('pol_id');
    generateSelectivity('pol_id');
    
    
	$scope.cleardata('sector_id');
    generateSelectivity('sector_id');*/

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
                    // Optional callback
                }
            });
            $("#" + id).multiselect('refresh');
            $("#" + id).parent().find('.btn-group button').addClass('width_100 input-sm line-height-5');
        }, 0);
    }

    
    $scope.agencyTariffComm = function() {
	logger.clearNew();
        $scope.traiffComObj.monthYear = $('#mnthYear').find(':text').val();
        var submit=true;
        if(($scope.traiffComObj.monthYear!=null && $scope.traiffComObj.monthYear!=undefined &&$scope.traiffComObj.monthYear!='' )&&(($scope.traiffComObj.fromDate!=null && $scope.traiffComObj.fromDate!=undefined && $scope.traiffComObj.fromDate!='' ) || ($scope.traiffComObj.toDate!=null && $scope.traiffComObj.toDate!=undefined && $scope.traiffComObj.toDate!=''))){
            logger.logErrorNew("Please select either month based or date based!");
            submit=false;
            $scope.traiffComObj.fromDate='';$scope.traiffComObj.toDate='';
        }
		if (submit == true) {

			/*if ($scope.traiffComObj.agentCode != '' && $scope.traiffComObj.agentCode !=undefined && $scope.traiffComObj.agentCode !=null) {
				$scope.traiffComObj.agentCode = $scope.traiffComObj.agentCode.join(",");
			}
			if ($scope.traiffComObj.pol != '' && $scope.traiffComObj.pol !=undefined && $scope.traiffComObj.pol !=null) {
				$scope.traiffComObj.pol = $scope.traiffComObj.pol.join(",");
			}
			if ($scope.traiffComObj.sector != '' && $scope.traiffComObj.sector !=undefined && $scope.traiffComObj.sector !=null) {
				$scope.traiffComObj.sector = $scope.traiffComObj.sector.join(",");
			}*/
			
			if ($scope.traiffComObj.agentCode && Array.isArray($scope.traiffComObj.agentCode)) {
				$scope.traiffComObj.agentCode = $scope.traiffComObj.agentCode.join(",");
			}
			if ($scope.traiffComObj.pol && Array.isArray($scope.traiffComObj.pol)) {
				$scope.traiffComObj.pol = $scope.traiffComObj.pol.join(",");
			}
			if ($scope.traiffComObj.sector && Array.isArray($scope.traiffComObj.sector)) {
				$scope.traiffComObj.sector = $scope.traiffComObj.sector.join(",");
			}
	
            $http.post('app/agencyTariff/getAgencyCommissionList', $scope.traiffComObj).success(function(result) {
                $scope.rowCollection=result.agencyCommissionList;
            }).error(function(result) {
                console.log("data" + result);
            });
        }
    };
    $scope.agencyTariffComm();
    
	logger.clearNew();

        $scope.exportData = function(obj) {
        debugger;
        $scope.traiffComObj.monthYear = $('#mnthYear').find(':text').val();
        if ($scope.traiffComObj.agentCode != null && $scope.traiffComObj.agentCode != '' && $scope.traiffComObj.agentCode != undefined) {
	
			if (obj.agentCode && Array.isArray(obj.agentCode)) {
				obj.agentCode = obj.agentCode.join(",");
			}
			if (obj.pol && Array.isArray(obj.pol)) {
				obj.pol = obj.pol.join(",");
			}
			if (obj.sector && Array.isArray(obj.sector)) {
				obj.sector = obj.sector.join(",");
			}


            var url = 'app/agencyTariff/getAgencyCommissionListReport';
            $http.post(url, obj).success(function(data) {
                if (data.success) {
                    $("#BQExport").bind('click', function() {
                    });
                    $('#BQExport').simulateClick('click');
                    logger.logSuccess("Exported successfully!");
                } else if ($scope.traiffComObj.agentCode != null && ($scope.traiffComObj.voyageHub != null && $scope.traiffComObj.voyageHub != '' && $scope.traiffComObj.voyageHub != undefined) && ($scope.traiffComObj.pol != null && $scope.traiffComObj.pol != '' && $scope.traiffComObj.pol != undefined) && ($scope.traiffComObj.monthYear != null && $scope.traiffComObj.monthYear != '' && $scope.traiffComObj.monthYear != undefined) && ($scope.traiffComObj.fromDate == null || $scope.traiffComObj.fromDate == '' || $scope.traiffComObj.fromDate == undefined) && ($scope.traiffComObj.toDate == null || $scope.traiffComObj.toDate == '' || $scope.traiffComObj.toDate == undefined) && ($scope.traiffComObj.sector == null || $scope.traiffComObj.sector == '' || $scope.traiffComObj.sector == undefined)) {
                    logger.logErrorNew("There is no data's in the Month period for the selected port and Company");
                } else if ($scope.traiffComObj.agentCode != null && ($scope.traiffComObj.voyageHub != null && $scope.traiffComObj.voyageHub != '' && $scope.traiffComObj.voyageHub != undefined) && ($scope.traiffComObj.pol != null && $scope.traiffComObj.pol != '' && $scope.traiffComObj.pol != undefined) && ($scope.traiffComObj.monthYear == null || $scope.traiffComObj.monthYear == '' || $scope.traiffComObj.monthYear == undefined) && ($scope.traiffComObj.fromDate != null && $scope.traiffComObj.fromDate != '' && $scope.traiffComObj.fromDate != undefined) && ($scope.traiffComObj.toDate != null && $scope.traiffComObj.toDate != '' && $scope.traiffComObj.toDate != undefined) && ($scope.traiffComObj.sector == null || $scope.traiffComObj.sector == '' || $scope.traiffComObj.sector == undefined)) {
                    logger.logErrorNew("There is no data's in the Date period for the selected port and Company");
                } else if ($scope.traiffComObj.agentCode != null && ($scope.traiffComObj.voyageHub != null && $scope.traiffComObj.voyageHub != '' && $scope.traiffComObj.voyageHub != undefined) && ($scope.traiffComObj.pol != null && $scope.traiffComObj.pol != '' && $scope.traiffComObj.pol != undefined) && ($scope.traiffComObj.monthYear != null && $scope.traiffComObj.monthYear != '' && $scope.traiffComObj.monthYear != undefined) && ($scope.traiffComObj.fromDate != null && $scope.traiffComObj.fromDate != '' && $scope.traiffComObj.fromDate != undefined) && ($scope.traiffComObj.toDate != null && $scope.traiffComObj.toDate != '' && $scope.traiffComObj.toDate != undefined) && ($scope.traiffComObj.sector == null || $scope.traiffComObj.sector == '' || $scope.traiffComObj.sector == undefined)) {
                    logger.logErrorNew("There is no data's in the Month & Date period for the selected port and Company");
                } else if ($scope.traiffComObj.agentCode != null && ($scope.traiffComObj.voyageHub != null && $scope.traiffComObj.voyageHub != '' && $scope.traiffComObj.voyageHub != undefined) && ($scope.traiffComObj.pol != null && $scope.traiffComObj.pol != '' && $scope.traiffComObj.pol != undefined) && ($scope.traiffComObj.monthYear == null || $scope.traiffComObj.monthYear == '' || $scope.traiffComObj.monthYear == undefined) && ($scope.traiffComObj.fromDate == null || $scope.traiffComObj.fromDate == '' || $scope.traiffComObj.fromDate == undefined) && ($scope.traiffComObj.toDate == null || $scope.traiffComObj.toDate == '' || $scope.traiffComObj.toDate == undefined) && ($scope.traiffComObj.sector == null || $scope.traiffComObj.sector == '' || $scope.traiffComObj.sector == undefined)) {
                    logger.logErrorNew("There is no data's for the selected agent, company and port");
                } else if ($scope.traiffComObj.agentCode != null && ($scope.traiffComObj.voyageHub == null || $scope.traiffComObj.voyageHub == '' || $scope.traiffComObj.voyageHub == undefined) && ($scope.traiffComObj.pol != null && $scope.traiffComObj.pol != '' && $scope.traiffComObj.pol != undefined) && ($scope.traiffComObj.monthYear == null || $scope.traiffComObj.monthYear == '' || $scope.traiffComObj.monthYear == undefined) && ($scope.traiffComObj.fromDate == null || $scope.traiffComObj.fromDate == '' || $scope.traiffComObj.fromDate == undefined) && ($scope.traiffComObj.toDate == null || $scope.traiffComObj.toDate == '' || $scope.traiffComObj.toDate == undefined) && ($scope.traiffComObj.sector == null || $scope.traiffComObj.sector == '' || $scope.traiffComObj.sector == undefined)) {
                    logger.logErrorNew("There is no data's for the selected agent and port");
                } else if ($scope.traiffComObj.agentCode != null && ($scope.traiffComObj.voyageHub != null && $scope.traiffComObj.voyageHub != '' && $scope.traiffComObj.voyageHub != undefined) && ($scope.traiffComObj.pol == null || $scope.traiffComObj.pol == '' || $scope.traiffComObj.pol == undefined) && ($scope.traiffComObj.monthYear == null || $scope.traiffComObj.monthYear == '' || $scope.traiffComObj.monthYear == undefined) && ($scope.traiffComObj.fromDate == null || $scope.traiffComObj.fromDate == '' || $scope.traiffComObj.fromDate == undefined) && ($scope.traiffComObj.toDate == null || $scope.traiffComObj.toDate == '' || $scope.traiffComObj.toDate == undefined) && ($scope.traiffComObj.sector == null || $scope.traiffComObj.sector == '' || $scope.traiffComObj.sector == undefined)) {
                    logger.logErrorNew("There is no data's for the selected agent and company");
                } else if ($scope.traiffComObj.agentCode != null && ($scope.traiffComObj.voyageHub == null || $scope.traiffComObj.voyageHub == '' || $scope.traiffComObj.voyageHub == undefined) && ($scope.traiffComObj.pol == null || $scope.traiffComObj.pol == '' || $scope.traiffComObj.pol == undefined) && ($scope.traiffComObj.monthYear != null && $scope.traiffComObj.monthYear != '' && $scope.traiffComObj.monthYear != undefined) && ($scope.traiffComObj.fromDate == null || $scope.traiffComObj.fromDate == '' || $scope.traiffComObj.fromDate == undefined) && ($scope.traiffComObj.toDate == null || $scope.traiffComObj.toDate == '' || $scope.traiffComObj.toDate == undefined) && ($scope.traiffComObj.sector == null || $scope.traiffComObj.sector == '' || $scope.traiffComObj.sector == undefined)) {
                    logger.logErrorNew("There is no data's in the Month period for the selected agent");
                } else if ($scope.traiffComObj.agentCode != null && ($scope.traiffComObj.voyageHub == null || $scope.traiffComObj.voyageHub == '' || $scope.traiffComObj.voyageHub == undefined) && ($scope.traiffComObj.pol == null || $scope.traiffComObj.pol == '' || $scope.traiffComObj.pol == undefined) && ($scope.traiffComObj.monthYear == null || $scope.traiffComObj.monthYear == '' || $scope.traiffComObj.monthYear == undefined) && ($scope.traiffComObj.fromDate != null && $scope.traiffComObj.fromDate != '' && $scope.traiffComObj.fromDate != undefined) && ($scope.traiffComObj.toDate != null && $scope.traiffComObj.toDate != '' && $scope.traiffComObj.toDate != undefined) && ($scope.traiffComObj.sector == null || $scope.traiffComObj.sector == '' || $scope.traiffComObj.sector == undefined)) {
                    logger.logErrorNew("There is no data's in the Date period for the selected agent");
                } else if ($scope.traiffComObj.agentCode != null && ($scope.traiffComObj.voyageHub == null || $scope.traiffComObj.voyageHub == '' || $scope.traiffComObj.voyageHub == undefined) && ($scope.traiffComObj.pol == null || $scope.traiffComObj.pol == '' || $scope.traiffComObj.pol == undefined) && ($scope.traiffComObj.monthYear != null && $scope.traiffComObj.monthYear != '' && $scope.traiffComObj.monthYear != undefined) && ($scope.traiffComObj.fromDate != null && $scope.traiffComObj.fromDate != '' && $scope.traiffComObj.fromDate != undefined) && ($scope.traiffComObj.toDate != null && $scope.traiffComObj.toDate != '' && $scope.traiffComObj.toDate != undefined) && ($scope.traiffComObj.sector == null || $scope.traiffComObj.sector == '' || $scope.traiffComObj.sector == undefined)) {
                    logger.logErrorNew("There is no data's in the Month & Date period for the selected agent");
                } else if ($scope.traiffComObj.agentCode != null && ($scope.traiffComObj.voyageHub == null || $scope.traiffComObj.voyageHub == '' || $scope.traiffComObj.voyageHub == undefined) && ($scope.traiffComObj.pol != null && $scope.traiffComObj.pol != '' && $scope.traiffComObj.pol != undefined) && ($scope.traiffComObj.monthYear != null && $scope.traiffComObj.monthYear != '' && $scope.traiffComObj.monthYear != undefined) && ($scope.traiffComObj.fromDate == null || $scope.traiffComObj.fromDate == '' || $scope.traiffComObj.fromDate == undefined) && ($scope.traiffComObj.toDate == null || $scope.traiffComObj.toDate == '' || $scope.traiffComObj.toDate != undefined) && ($scope.traiffComObj.sector == null || $scope.traiffComObj.sector == '' || $scope.traiffComObj.sector == undefined)) {
                    logger.logErrorNew("There is no data's in the Month period for the selected port");
                } else if ($scope.traiffComObj.agentCode != null && ($scope.traiffComObj.voyageHub == null || $scope.traiffComObj.voyageHub == '' || $scope.traiffComObj.voyageHub == undefined) && ($scope.traiffComObj.pol != null && $scope.traiffComObj.pol != '' && $scope.traiffComObj.pol != undefined) && ($scope.traiffComObj.monthYear == null || $scope.traiffComObj.monthYear == '' || $scope.traiffComObj.monthYear == undefined) && ($scope.traiffComObj.fromDate != null && $scope.traiffComObj.fromDate != '' && $scope.traiffComObj.fromDate != undefined) && ($scope.traiffComObj.toDate != null && $scope.traiffComObj.toDate != '' && $scope.traiffComObj.toDate != undefined) && ($scope.traiffComObj.sector == null || $scope.traiffComObj.sector == '' || $scope.traiffComObj.sector == undefined)) {
                    logger.logErrorNew("There is no data's in the Date period for the selected port");
                } else if ($scope.traiffComObj.agentCode != null && ($scope.traiffComObj.voyageHub == null || $scope.traiffComObj.voyageHub == '' || $scope.traiffComObj.voyageHub == undefined) && ($scope.traiffComObj.pol != null && $scope.traiffComObj.pol != '' && $scope.traiffComObj.pol != undefined) && ($scope.traiffComObj.monthYear != null && $scope.traiffComObj.monthYear != '' && $scope.traiffComObj.monthYear != undefined) && ($scope.traiffComObj.fromDate != null && $scope.traiffComObj.fromDate != '' && $scope.traiffComObj.fromDate != undefined) && ($scope.traiffComObj.toDate != null && $scope.traiffComObj.toDate != '' && $scope.traiffComObj.toDate != undefined) && ($scope.traiffComObj.sector == null || $scope.traiffComObj.sector == '' || $scope.traiffComObj.sector == undefined)) {
                    logger.logErrorNew("There is no data's in the Month & Date period for the selected port");
                } else if ($scope.traiffComObj.agentCode != null && ($scope.traiffComObj.voyageHub != null && $scope.traiffComObj.voyageHub != '' && $scope.traiffComObj.voyageHub != undefined) && ($scope.traiffComObj.pol == null || $scope.traiffComObj.pol == '' || $scope.traiffComObj.pol == undefined) && ($scope.traiffComObj.monthYear != null && $scope.traiffComObj.monthYear != '' && $scope.traiffComObj.monthYear != undefined) && ($scope.traiffComObj.fromDate == null || $scope.traiffComObj.fromDate == '' || $scope.traiffComObj.fromDate == undefined) && ($scope.traiffComObj.toDate == null || $scope.traiffComObj.toDate == '' || $scope.traiffComObj.toDate != undefined) && ($scope.traiffComObj.sector == null || $scope.traiffComObj.sector == '' || $scope.traiffComObj.sector == undefined)) {
                    logger.logErrorNew("There is no data's in the Month period for the selected Company");
                } else if ($scope.traiffComObj.agentCode != null && ($scope.traiffComObj.voyageHub != null && $scope.traiffComObj.voyageHub != '' && $scope.traiffComObj.voyageHub != undefined) && ($scope.traiffComObj.pol == null || $scope.traiffComObj.pol == '' || $scope.traiffComObj.pol == undefined) && ($scope.traiffComObj.monthYear == null || $scope.traiffComObj.monthYear == '' || $scope.traiffComObj.monthYear == undefined) && ($scope.traiffComObj.fromDate != null && $scope.traiffComObj.fromDate != '' && $scope.traiffComObj.fromDate != undefined) && ($scope.traiffComObj.toDate != null && $scope.traiffComObj.toDate != '' && $scope.traiffComObj.toDate != undefined) && ($scope.traiffComObj.sector == null || $scope.traiffComObj.sector == '' || $scope.traiffComObj.sector == undefined)) {
                    logger.logErrorNew("There is no data's in the Date period for the selected Company");
                } else if ($scope.traiffComObj.agentCode != null && ($scope.traiffComObj.voyageHub != null && $scope.traiffComObj.voyageHub != '' && $scope.traiffComObj.voyageHub != undefined) && ($scope.traiffComObj.pol == null || $scope.traiffComObj.pol == '' || $scope.traiffComObj.pol == undefined) && ($scope.traiffComObj.monthYear != null && $scope.traiffComObj.monthYear != '' && $scope.traiffComObj.monthYear != undefined) && ($scope.traiffComObj.fromDate != null && $scope.traiffComObj.fromDate != '' && $scope.traiffComObj.fromDate != undefined) && ($scope.traiffComObj.toDate != null && $scope.traiffComObj.toDate != '' && $scope.traiffComObj.toDate != undefined) && ($scope.traiffComObj.sector == null || $scope.traiffComObj.sector == '' || $scope.traiffComObj.sector == undefined)) {
                    logger.logErrorNew("There is no data's in the Month & Date period for the selected Company");
                } else if ($scope.traiffComObj.agentCode != null && ($scope.traiffComObj.voyageHub != null && $scope.traiffComObj.voyageHub != '' && $scope.traiffComObj.voyageHub != undefined) && ($scope.traiffComObj.pol != null && $scope.traiffComObj.pol != '' && $scope.traiffComObj.pol != undefined) && ($scope.traiffComObj.monthYear != null && $scope.traiffComObj.monthYear != '' && $scope.traiffComObj.monthYear != undefined) && ($scope.traiffComObj.fromDate == null || $scope.traiffComObj.fromDate == '' || $scope.traiffComObj.fromDate == undefined) && ($scope.traiffComObj.toDate == null || $scope.traiffComObj.toDate == '' || $scope.traiffComObj.toDate == undefined) && ($scope.traiffComObj.sector != null && $scope.traiffComObj.sector != '' && $scope.traiffComObj.sector != undefined)) {
                    logger.logErrorNew("There is no data's in the Month period for the selected port, Company and Sector");
                } else if ($scope.traiffComObj.agentCode != null && ($scope.traiffComObj.voyageHub != null && $scope.traiffComObj.voyageHub != '' && $scope.traiffComObj.voyageHub != undefined) && ($scope.traiffComObj.pol != null && $scope.traiffComObj.pol != '' && $scope.traiffComObj.pol != undefined) && ($scope.traiffComObj.monthYear == null || $scope.traiffComObj.monthYear == '' || $scope.traiffComObj.monthYear == undefined) && ($scope.traiffComObj.fromDate != null && $scope.traiffComObj.fromDate != '' && $scope.traiffComObj.fromDate != undefined) && ($scope.traiffComObj.toDate != null && $scope.traiffComObj.toDate != '' && $scope.traiffComObj.toDate != undefined) && ($scope.traiffComObj.sector != null && $scope.traiffComObj.sector != '' && $scope.traiffComObj.sector != undefined)) {
                    logger.logErrorNew("There is no data's in the Date period for the selected port, Company and Sector");
                } else if ($scope.traiffComObj.agentCode != null && ($scope.traiffComObj.voyageHub != null && $scope.traiffComObj.voyageHub != '' && $scope.traiffComObj.voyageHub != undefined) && ($scope.traiffComObj.pol != null && $scope.traiffComObj.pol != '' && $scope.traiffComObj.pol != undefined) && ($scope.traiffComObj.monthYear != null && $scope.traiffComObj.monthYear != '' && $scope.traiffComObj.monthYear != undefined) && ($scope.traiffComObj.fromDate != null && $scope.traiffComObj.fromDate != '' && $scope.traiffComObj.fromDate != undefined) && ($scope.traiffComObj.toDate != null && $scope.traiffComObj.toDate != '' && $scope.traiffComObj.toDate != undefined) && ($scope.traiffComObj.sector != null && $scope.traiffComObj.sector != '' && $scope.traiffComObj.sector != undefined)) {
                    logger.logErrorNew("There is no data's in the Month & Date period for the selected port, Company and Sector");
                } else if ($scope.traiffComObj.agentCode != null && ($scope.traiffComObj.voyageHub != null && $scope.traiffComObj.voyageHub != '' && $scope.traiffComObj.voyageHub != undefined) && ($scope.traiffComObj.pol != null && $scope.traiffComObj.pol != '' && $scope.traiffComObj.pol != undefined) && ($scope.traiffComObj.monthYear == null || $scope.traiffComObj.monthYear == '' || $scope.traiffComObj.monthYear == undefined) && ($scope.traiffComObj.fromDate == null || $scope.traiffComObj.fromDate == '' || $scope.traiffComObj.fromDate == undefined) && ($scope.traiffComObj.toDate == null || $scope.traiffComObj.toDate == '' || $scope.traiffComObj.toDate == undefined) && ($scope.traiffComObj.sector != null && $scope.traiffComObj.sector != '' && $scope.traiffComObj.sector != undefined)) {
                    logger.logErrorNew("There is no data's for the selected agent, company, port and sector");
                } else if ($scope.traiffComObj.agentCode != null && ($scope.traiffComObj.voyageHub != null && $scope.traiffComObj.voyageHub != '' && $scope.traiffComObj.voyageHub != undefined) && ($scope.traiffComObj.pol == null || $scope.traiffComObj.pol == '' || $scope.traiffComObj.pol == undefined) && ($scope.traiffComObj.monthYear == null || $scope.traiffComObj.monthYear == '' || $scope.traiffComObj.monthYear == undefined) && ($scope.traiffComObj.fromDate == null || $scope.traiffComObj.fromDate == '' || $scope.traiffComObj.fromDate == undefined) && ($scope.traiffComObj.toDate == null || $scope.traiffComObj.toDate == '' || $scope.traiffComObj.toDate == undefined) && ($scope.traiffComObj.sector != null && $scope.traiffComObj.sector != '' && $scope.traiffComObj.sector != undefined)) {
                    logger.logErrorNew("There is no data's for the selected agent, company and sector");
                } else if ($scope.traiffComObj.agentCode != null && ($scope.traiffComObj.voyageHub != null && $scope.traiffComObj.voyageHub != '' && $scope.traiffComObj.voyageHub != undefined) && ($scope.traiffComObj.pol == null || $scope.traiffComObj.pol == '' || $scope.traiffComObj.pol == undefined) && ($scope.traiffComObj.monthYear != null && $scope.traiffComObj.monthYear != '' && $scope.traiffComObj.monthYear != undefined) && ($scope.traiffComObj.fromDate == null || $scope.traiffComObj.fromDate == '' || $scope.traiffComObj.fromDate == undefined) && ($scope.traiffComObj.toDate == null || $scope.traiffComObj.toDate == '' || $scope.traiffComObj.toDate != undefined) && ($scope.traiffComObj.sector != null && $scope.traiffComObj.sector != '' && $scope.traiffComObj.sector != undefined)) {
                    logger.logErrorNew("There is no data's in the Month period for the selected Company and Sector");
                } else if ($scope.traiffComObj.agentCode != null && ($scope.traiffComObj.voyageHub != null && $scope.traiffComObj.voyageHub != '' && $scope.traiffComObj.voyageHub != undefined) && ($scope.traiffComObj.pol == null || $scope.traiffComObj.pol == '' || $scope.traiffComObj.pol == undefined) && ($scope.traiffComObj.monthYear == null || $scope.traiffComObj.monthYear == '' || $scope.traiffComObj.monthYear == undefined) && ($scope.traiffComObj.fromDate != null && $scope.traiffComObj.fromDate != '' && $scope.traiffComObj.fromDate != undefined) && ($scope.traiffComObj.toDate != null && $scope.traiffComObj.toDate != '' && $scope.traiffComObj.toDate != undefined) && ($scope.traiffComObj.sector != null && $scope.traiffComObj.sector != '' && $scope.traiffComObj.sector != undefined)) {
                    logger.logErrorNew("There is no data's in the Date period for the selected Company and Sector");
                } else if ($scope.traiffComObj.agentCode != null && ($scope.traiffComObj.voyageHub != null && $scope.traiffComObj.voyageHub != '' && $scope.traiffComObj.voyageHub != undefined) && ($scope.traiffComObj.pol == null || $scope.traiffComObj.pol == '' || $scope.traiffComObj.pol == undefined) && ($scope.traiffComObj.monthYear != null && $scope.traiffComObj.monthYear != '' && $scope.traiffComObj.monthYear != undefined) && ($scope.traiffComObj.fromDate != null && $scope.traiffComObj.fromDate != '' && $scope.traiffComObj.fromDate != undefined) && ($scope.traiffComObj.toDate != null && $scope.traiffComObj.toDate != '' && $scope.traiffComObj.toDate != undefined) && ($scope.traiffComObj.sector != null && $scope.traiffComObj.sector != '' && $scope.traiffComObj.sector != undefined)) {
                    logger.logErrorNew("There is no data's in the Month & Date period for the selected Company and Sector");
                } else {
                    logger.logError("Error Please Try Again");
                }
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });

        } else {

            if (($scope.traiffComObj.voyageHub != null && $scope.traiffComObj.voyageHub != '') || ($scope.traiffComObj.pol != null && $scope.traiffComObj.pol != '')) {

				/*if (obj.agentCode != '' && obj.agentCode != null && obj.agentCode != undefined) {
					obj.agentCode = obj.agentCode.join(",");
				}
				if (obj.pol != '' && obj.pol != null && obj.pol != undefined) {
					obj.pol = obj.pol.join(",");
				}
				if (obj.sector != '' && obj.sector != null && obj.sector != undefined) {
					obj.sector = obj.sector.join(",");
				}*/

				if (obj.agentCode && Array.isArray(obj.agentCode)) {
					obj.agentCode = obj.agentCode.join(",");
				}
				if (obj.pol && Array.isArray(obj.pol)) {
					obj.pol = obj.pol.join(",");
				}
				if (obj.sector && Array.isArray(obj.sector)) {
					obj.sector = obj.sector.join(",");
				}

                var url = 'app/agencyTariff/getAgencyCommissionListReport';
                $http.post(url, obj).success(function(data) {
                    if (data.success) {
                        $("#BQExport").bind('click', function() {
                        });
                        $('#BQExport').simulateClick('click');
                        logger.logSuccess("Exported successfully!");
                    } else if ($scope.traiffComObj.agentCode == null && ($scope.traiffComObj.voyageHub != null && $scope.traiffComObj.voyageHub != '' && $scope.traiffComObj.voyageHub != undefined) && ($scope.traiffComObj.pol != null && $scope.traiffComObj.pol != '' && $scope.traiffComObj.pol != undefined) && ($scope.traiffComObj.monthYear != null && $scope.traiffComObj.monthYear != '' && $scope.traiffComObj.monthYear != undefined) && ($scope.traiffComObj.fromDate == null || $scope.traiffComObj.fromDate == '' || $scope.traiffComObj.fromDate == undefined) && ($scope.traiffComObj.toDate == null || $scope.traiffComObj.toDate == '' || $scope.traiffComObj.toDate == undefined) && ($scope.traiffComObj.sector == null || $scope.traiffComObj.sector == '' || $scope.traiffComObj.sector == undefined)) {
                        logger.logErrorNew("There is no data's in the Month period for the selected port and Company");
                    } else if ($scope.traiffComObj.agentCode == null && ($scope.traiffComObj.voyageHub != null && $scope.traiffComObj.voyageHub != '' && $scope.traiffComObj.voyageHub != undefined) && ($scope.traiffComObj.pol != null && $scope.traiffComObj.pol != '' && $scope.traiffComObj.pol != undefined) && ($scope.traiffComObj.monthYear == null || $scope.traiffComObj.monthYear == '' || $scope.traiffComObj.monthYear == undefined) && ($scope.traiffComObj.fromDate != null && $scope.traiffComObj.fromDate != '' && $scope.traiffComObj.fromDate != undefined) && ($scope.traiffComObj.toDate != null && $scope.traiffComObj.toDate != '' && $scope.traiffComObj.toDate != undefined) && ($scope.traiffComObj.sector == null || $scope.traiffComObj.sector == '' || $scope.traiffComObj.sector == undefined)) {
                        logger.logErrorNew("There is no data's in the Date period for the selected port and Company");
                    } else if ($scope.traiffComObj.agentCode == null && ($scope.traiffComObj.voyageHub != null && $scope.traiffComObj.voyageHub != '' && $scope.traiffComObj.voyageHub != undefined) && ($scope.traiffComObj.pol != null && $scope.traiffComObj.pol != '' && $scope.traiffComObj.pol != undefined) && ($scope.traiffComObj.monthYear != null && $scope.traiffComObj.monthYear != '' && $scope.traiffComObj.monthYear != undefined) && ($scope.traiffComObj.fromDate != null && $scope.traiffComObj.fromDate != '' && $scope.traiffComObj.fromDate != undefined) && ($scope.traiffComObj.toDate != null && $scope.traiffComObj.toDate != '' && $scope.traiffComObj.toDate != undefined) && ($scope.traiffComObj.sector == null || $scope.traiffComObj.sector == '' || $scope.traiffComObj.sector == undefined)) {
                        logger.logErrorNew("There is no data's in the Month & Date period for the selected port and Company");
                    } else if ($scope.traiffComObj.agentCode == null && ($scope.traiffComObj.voyageHub != null && $scope.traiffComObj.voyageHub != '' && $scope.traiffComObj.voyageHub != undefined) && ($scope.traiffComObj.pol != null && $scope.traiffComObj.pol != '' && $scope.traiffComObj.pol != undefined) && ($scope.traiffComObj.monthYear == null || $scope.traiffComObj.monthYear == '' || $scope.traiffComObj.monthYear == undefined) && ($scope.traiffComObj.fromDate == null || $scope.traiffComObj.fromDate == '' || $scope.traiffComObj.fromDate == undefined) && ($scope.traiffComObj.toDate == null || $scope.traiffComObj.toDate == '' || $scope.traiffComObj.toDate == undefined) && ($scope.traiffComObj.sector == null || $scope.traiffComObj.sector == '' || $scope.traiffComObj.sector == undefined)) {
                        logger.logErrorNew("There is no data's for the selected company and port");
                    } else if ($scope.traiffComObj.agentCode == null && ($scope.traiffComObj.voyageHub == null || $scope.traiffComObj.voyageHub == '' || $scope.traiffComObj.voyageHub == undefined) && ($scope.traiffComObj.pol != null && $scope.traiffComObj.pol != '' && $scope.traiffComObj.pol != undefined) && ($scope.traiffComObj.monthYear == null || $scope.traiffComObj.monthYear == '' || $scope.traiffComObj.monthYear == undefined) && ($scope.traiffComObj.fromDate == null || $scope.traiffComObj.fromDate == '' || $scope.traiffComObj.fromDate == undefined) && ($scope.traiffComObj.toDate == null || $scope.traiffComObj.toDate == '' || $scope.traiffComObj.toDate == undefined) && ($scope.traiffComObj.sector == null || $scope.traiffComObj.sector == '' || $scope.traiffComObj.sector == undefined)) {
                        logger.logErrorNew("There is no data's for the selected port");
                    } else if ($scope.traiffComObj.agentCode == null && ($scope.traiffComObj.voyageHub != null && $scope.traiffComObj.voyageHub != '' && $scope.traiffComObj.voyageHub != undefined) && ($scope.traiffComObj.pol == null || $scope.traiffComObj.pol == '' || $scope.traiffComObj.pol == undefined) && ($scope.traiffComObj.monthYear == null || $scope.traiffComObj.monthYear == '' || $scope.traiffComObj.monthYear == undefined) && ($scope.traiffComObj.fromDate == null || $scope.traiffComObj.fromDate == '' || $scope.traiffComObj.fromDate == undefined) && ($scope.traiffComObj.toDate == null || $scope.traiffComObj.toDate == '' || $scope.traiffComObj.toDate == undefined) && ($scope.traiffComObj.sector == null || $scope.traiffComObj.sector == '' || $scope.traiffComObj.sector == undefined)) {
                        logger.logErrorNew("There is no data's for the selected company");
                    } else if ($scope.traiffComObj.agentCode == null && ($scope.traiffComObj.voyageHub == null || $scope.traiffComObj.voyageHub == '' || $scope.traiffComObj.voyageHub == undefined) && ($scope.traiffComObj.pol != null && $scope.traiffComObj.pol != '' && $scope.traiffComObj.pol != undefined) && ($scope.traiffComObj.monthYear != null && $scope.traiffComObj.monthYear != '' && $scope.traiffComObj.monthYear != undefined) && ($scope.traiffComObj.fromDate == null || $scope.traiffComObj.fromDate == '' || $scope.traiffComObj.fromDate == undefined) && ($scope.traiffComObj.toDate == null || $scope.traiffComObj.toDate == '' || $scope.traiffComObj.toDate == undefined) && ($scope.traiffComObj.sector == null || $scope.traiffComObj.sector == '' || $scope.traiffComObj.sector == undefined)) {
                        logger.logErrorNew("There is no data's in the Month period for the selected port");
                    } else if ($scope.traiffComObj.agentCode == null && ($scope.traiffComObj.voyageHub == null || $scope.traiffComObj.voyageHub == '' || $scope.traiffComObj.voyageHub == undefined) && ($scope.traiffComObj.pol != null && $scope.traiffComObj.pol != '' && $scope.traiffComObj.pol != undefined) && ($scope.traiffComObj.monthYear == null || $scope.traiffComObj.monthYear == '' || $scope.traiffComObj.monthYear == undefined) && ($scope.traiffComObj.fromDate != null && $scope.traiffComObj.fromDate != '' && $scope.traiffComObj.fromDate != undefined) && ($scope.traiffComObj.toDate != null && $scope.traiffComObj.toDate != '' && $scope.traiffComObj.toDate != undefined) && ($scope.traiffComObj.sector == null || $scope.traiffComObj.sector == '' || $scope.traiffComObj.sector == undefined)) {
                        logger.logErrorNew("There is no data's in the Date period for the selected port");
                    } else if ($scope.traiffComObj.agentCode == null && ($scope.traiffComObj.voyageHub == null || $scope.traiffComObj.voyageHub == '' || $scope.traiffComObj.voyageHub == undefined) && ($scope.traiffComObj.pol != null && $scope.traiffComObj.pol != '' && $scope.traiffComObj.pol != undefined) && ($scope.traiffComObj.monthYear != null && $scope.traiffComObj.monthYear != '' && $scope.traiffComObj.monthYear != undefined) && ($scope.traiffComObj.fromDate != null && $scope.traiffComObj.fromDate != '' && $scope.traiffComObj.fromDate != undefined) && ($scope.traiffComObj.toDate != null && $scope.traiffComObj.toDate != '' && $scope.traiffComObj.toDate != undefined) && ($scope.traiffComObj.sector == null || $scope.traiffComObj.sector == '' || $scope.traiffComObj.sector == undefined)) {
                        logger.logErrorNew("There is no data's in the Month & Date period for the selected port");
                    } else if ($scope.traiffComObj.agentCode == null && ($scope.traiffComObj.voyageHub != null && $scope.traiffComObj.voyageHub != '' && $scope.traiffComObj.voyageHub != undefined) && ($scope.traiffComObj.pol == null || $scope.traiffComObj.pol == '' || $scope.traiffComObj.pol == undefined) && ($scope.traiffComObj.monthYear != null && $scope.traiffComObj.monthYear != '' && $scope.traiffComObj.monthYear != undefined) && ($scope.traiffComObj.fromDate == null || $scope.traiffComObj.fromDate == '' || $scope.traiffComObj.fromDate == undefined) && ($scope.traiffComObj.toDate == null || $scope.traiffComObj.toDate == '' || $scope.traiffComObj.toDate == undefined) && ($scope.traiffComObj.sector == null || $scope.traiffComObj.sector == '' || $scope.traiffComObj.sector == undefined)) {
                        logger.logErrorNew("There is no data's in the Month period for the selected Company");
                    } else if ($scope.traiffComObj.agentCode == null && ($scope.traiffComObj.voyageHub != null && $scope.traiffComObj.voyageHub != '' && $scope.traiffComObj.voyageHub != undefined) && ($scope.traiffComObj.pol == null || $scope.traiffComObj.pol == '' || $scope.traiffComObj.pol == undefined) && ($scope.traiffComObj.monthYear == null || $scope.traiffComObj.monthYear == '' || $scope.traiffComObj.monthYear == undefined) && ($scope.traiffComObj.fromDate != null && $scope.traiffComObj.fromDate != '' && $scope.traiffComObj.fromDate != undefined) && ($scope.traiffComObj.toDate != null && $scope.traiffComObj.toDate != '' && $scope.traiffComObj.toDate != undefined) && ($scope.traiffComObj.sector == null || $scope.traiffComObj.sector == '' || $scope.traiffComObj.sector == undefined)) {
                        logger.logErrorNew("There is no data's in the Date period for the selected Company");
                    } else if ($scope.traiffComObj.agentCode == null && ($scope.traiffComObj.voyageHub != null && $scope.traiffComObj.voyageHub != '' && $scope.traiffComObj.voyageHub != undefined) && ($scope.traiffComObj.pol == null || $scope.traiffComObj.pol == '' || $scope.traiffComObj.pol == undefined) && ($scope.traiffComObj.monthYear != null && $scope.traiffComObj.monthYear != '' && $scope.traiffComObj.monthYear != undefined) && ($scope.traiffComObj.fromDate != null && $scope.traiffComObj.fromDate != '' && $scope.traiffComObj.fromDate != undefined) && ($scope.traiffComObj.toDate != null && $scope.traiffComObj.toDate != '' && $scope.traiffComObj.toDate != undefined) && ($scope.traiffComObj.sector == null || $scope.traiffComObj.sector == '' || $scope.traiffComObj.sector == undefined)) {
                        logger.logErrorNew("There is no data's in the Month & Date period for the selected Company");
                    } else if ($scope.traiffComObj.agentCode == null && ($scope.traiffComObj.voyageHub != null && $scope.traiffComObj.voyageHub != '' && $scope.traiffComObj.voyageHub != undefined) && ($scope.traiffComObj.pol != null && $scope.traiffComObj.pol != '' && $scope.traiffComObj.pol != undefined) && ($scope.traiffComObj.monthYear != null && $scope.traiffComObj.monthYear != '' && $scope.traiffComObj.monthYear != undefined) && ($scope.traiffComObj.fromDate == null || $scope.traiffComObj.fromDate == '' || $scope.traiffComObj.fromDate == undefined) && ($scope.traiffComObj.toDate == null || $scope.traiffComObj.toDate == '' || $scope.traiffComObj.toDate == undefined) && ($scope.traiffComObj.sector != null && $scope.traiffComObj.sector != '' && $scope.traiffComObj.sector != undefined)) {
                        logger.logErrorNew("There is no data's in the Month period for the selected port, Company and Sector");
                    } else if ($scope.traiffComObj.agentCode == null && ($scope.traiffComObj.voyageHub != null && $scope.traiffComObj.voyageHub != '' && $scope.traiffComObj.voyageHub != undefined) && ($scope.traiffComObj.pol != null && $scope.traiffComObj.pol != '' && $scope.traiffComObj.pol != undefined) && ($scope.traiffComObj.monthYear == null || $scope.traiffComObj.monthYear == '' || $scope.traiffComObj.monthYear == undefined) && ($scope.traiffComObj.fromDate != null && $scope.traiffComObj.fromDate != '' && $scope.traiffComObj.fromDate != undefined) && ($scope.traiffComObj.toDate != null && $scope.traiffComObj.toDate != '' && $scope.traiffComObj.toDate != undefined) && ($scope.traiffComObj.sector != null && $scope.traiffComObj.sector != '' && $scope.traiffComObj.sector != undefined)) {
                        logger.logErrorNew("There is no data's in the Date period for the selected port, Company and Sector");
                    } else if ($scope.traiffComObj.agentCode == null && ($scope.traiffComObj.voyageHub != null && $scope.traiffComObj.voyageHub != '' && $scope.traiffComObj.voyageHub != undefined) && ($scope.traiffComObj.pol != null && $scope.traiffComObj.pol != '' && $scope.traiffComObj.pol != undefined) && ($scope.traiffComObj.monthYear != null && $scope.traiffComObj.monthYear != '' && $scope.traiffComObj.monthYear != undefined) && ($scope.traiffComObj.fromDate != null && $scope.traiffComObj.fromDate != '' && $scope.traiffComObj.fromDate != undefined) && ($scope.traiffComObj.toDate != null && $scope.traiffComObj.toDate != '' && $scope.traiffComObj.toDate != undefined) && ($scope.traiffComObj.sector != null && $scope.traiffComObj.sector != '' && $scope.traiffComObj.sector != undefined)) {
                        logger.logErrorNew("There is no data's in the Month & Date period for the selected port, Company and Sector");
                    } else if ($scope.traiffComObj.agentCode == null && ($scope.traiffComObj.voyageHub != null && $scope.traiffComObj.voyageHub != '' && $scope.traiffComObj.voyageHub != undefined) && ($scope.traiffComObj.pol != null && $scope.traiffComObj.pol != '' && $scope.traiffComObj.pol != undefined) && ($scope.traiffComObj.monthYear == null || $scope.traiffComObj.monthYear == '' || $scope.traiffComObj.monthYear == undefined) && ($scope.traiffComObj.fromDate == null || $scope.traiffComObj.fromDate == '' || $scope.traiffComObj.fromDate == undefined) && ($scope.traiffComObj.toDate == null || $scope.traiffComObj.toDate == '' || $scope.traiffComObj.toDate == undefined) && ($scope.traiffComObj.sector != null && $scope.traiffComObj.sector != '' && $scope.traiffComObj.sector != undefined)) {
                        logger.logErrorNew("There is no data's for the selected company, port and sector");
                    } else if ($scope.traiffComObj.agentCode == null && ($scope.traiffComObj.voyageHub != null && $scope.traiffComObj.voyageHub != '' && $scope.traiffComObj.voyageHub != undefined) && ($scope.traiffComObj.pol == null || $scope.traiffComObj.pol == '' || $scope.traiffComObj.pol == undefined) && ($scope.traiffComObj.monthYear == null || $scope.traiffComObj.monthYear == '' || $scope.traiffComObj.monthYear == undefined) && ($scope.traiffComObj.fromDate == null || $scope.traiffComObj.fromDate == '' || $scope.traiffComObj.fromDate == undefined) && ($scope.traiffComObj.toDate == null || $scope.traiffComObj.toDate == '' || $scope.traiffComObj.toDate == undefined) && ($scope.traiffComObj.sector != null && $scope.traiffComObj.sector != '' && $scope.traiffComObj.sector != undefined)) {
                        logger.logErrorNew("There is no data's for the selected company and sector");
                    } else if ($scope.traiffComObj.agentCode == null && ($scope.traiffComObj.voyageHub != null && $scope.traiffComObj.voyageHub != '' && $scope.traiffComObj.voyageHub != undefined) && ($scope.traiffComObj.pol == null || $scope.traiffComObj.pol == '' || $scope.traiffComObj.pol == undefined) && ($scope.traiffComObj.monthYear != null && $scope.traiffComObj.monthYear != '' && $scope.traiffComObj.monthYear != undefined) && ($scope.traiffComObj.fromDate == null || $scope.traiffComObj.fromDate == '' || $scope.traiffComObj.fromDate == undefined) && ($scope.traiffComObj.toDate == null || $scope.traiffComObj.toDate == '' || $scope.traiffComObj.toDate == undefined) && ($scope.traiffComObj.sector != null && $scope.traiffComObj.sector != '' && $scope.traiffComObj.sector != undefined)) {
                        logger.logErrorNew("There is no data's in the Month period for the selected Company and Sector");
                    } else if ($scope.traiffComObj.agentCode == null && ($scope.traiffComObj.voyageHub != null && $scope.traiffComObj.voyageHub != '' && $scope.traiffComObj.voyageHub != undefined) && ($scope.traiffComObj.pol == null || $scope.traiffComObj.pol == '' || $scope.traiffComObj.pol == undefined) && ($scope.traiffComObj.monthYear == null || $scope.traiffComObj.monthYear == '' || $scope.traiffComObj.monthYear == undefined) && ($scope.traiffComObj.fromDate != null && $scope.traiffComObj.fromDate != '' && $scope.traiffComObj.fromDate != undefined) && ($scope.traiffComObj.toDate != null && $scope.traiffComObj.toDate != '' && $scope.traiffComObj.toDate != undefined) && ($scope.traiffComObj.sector != null && $scope.traiffComObj.sector != '' && $scope.traiffComObj.sector != undefined)) {
                        logger.logErrorNew("There is no data's in the Date period for the selected Company and Sector");
                    } else if ($scope.traiffComObj.agentCode == null && ($scope.traiffComObj.voyageHub != null && $scope.traiffComObj.voyageHub != '' && $scope.traiffComObj.voyageHub != undefined) && ($scope.traiffComObj.pol == null || $scope.traiffComObj.pol == '' || $scope.traiffComObj.pol == undefined) && ($scope.traiffComObj.monthYear != null && $scope.traiffComObj.monthYear != '' && $scope.traiffComObj.monthYear != undefined) && ($scope.traiffComObj.fromDate != null && $scope.traiffComObj.fromDate != '' && $scope.traiffComObj.fromDate != undefined) && ($scope.traiffComObj.toDate != null && $scope.traiffComObj.toDate != '' && $scope.traiffComObj.toDate != undefined) && ($scope.traiffComObj.sector != null && $scope.traiffComObj.sector != '' && $scope.traiffComObj.sector != undefined)) {
                        logger.logErrorNew("There is no data's in the Month & Date period for the selected Company and Sector");
                    } else {
                        logger.logError("Error Please Try Again");
                    }
                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                });

            } else {
                logger.logErrorNew("Please select Company or Pol");
            }

        }

    }
    
//    $scope.exportData = function(obj) {
//    $http.post('app/agencyTariff/getAgencyCommissionListReport', obj).success(function(datas) {
//        $('#BQExport').remove();
//        $('.excelfile').append('<div id="exportXl"></div>');
//        var file = '<a id="tbExcelExport" stype="display:none" href="filePath/agencyCommission.xls" download="agencyCommission.xls"></a>'
//
//        $('#BQExport').append(file);
//        $("#tbExcelExport").bind('click', function() {
//        });
//        $('#tbExcelExport').simulateClick('click');
//
//    }).error(function(data) {
//        logger.logError("Error Please Try Again");
//    });
//    } 
//    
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
    
    // ADDED BY SUNDAR FOR VALIDATIONS
    
    $scope.$watch('traiffComObj.agentCode', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.get('app/agencyTariff/getCompanyList?agentCode=' + newValue).success(function(datas) {
                $scope.voyHubList = datas;
            });
            $http.get('app/agencyTariff/getPortList?agentCode=' + newValue).success(function(datas) {
                $scope.polList = datas;
                $scope.cleardata('pol_id');
           		generateSelectivity('pol_id');
            });
        }
    });
    
    $scope.$watch('traiffComObj.voyageHub', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.get('app/agencyTariff/getSectorList?companyCode=' + newValue).success(function(datas) {
                $scope.sectorList = datas;
            });
        }
    });
    
    $scope.openWithOutAgent = function(isChecked){
        if(isChecked){
           $scope.traiffComObj.agentCode = null;
           $scope.voyHubList = [ {"id" : "C0001","text" : "DUBAI"},{"id" : "C0028","text" : "SINGAPORE"}];
           $http.get('app/agencyTariff/pol').success(function(result) {
              $scope.polList=result.polList;
              console.log(result);
          });
        }else{
            $scope.voyHubList = '';
            $scope.polList = '';
            $scope.sectorList = '';
        }
    };
    
    // END
    
});
