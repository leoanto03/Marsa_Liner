'use strict';
app.controller('loadingWOlistctrl', function(LoadingSummaryService,$scope, $timeout, $stateParams,sharedProperties,toaster,
        $filter, $rootScope, $http, $location, logger, $state, ngDialog,$controller,$injector,validationService,$modal) {
    $scope.itemsByPage = 150;

    $scope.loadinglist = {
        vessel : '',
        voyage : '',
        pol : '',
        pod : '',
        mlo:''
    }
    $scope.loadinglistClone = {
            vessel : '',
            voyage : '',
            pol : '',
            pod : '',
            mlo:''
        }
    $scope.defaultvesselist = [];
    $scope.defaultvoyageList = [];
    $scope.customerList = [];
    $scope.mlomastershortname = [];
    
    
    $scope.isAdd=true; 
    
    $scope.getVesselList = function() {
        // Get Vessel dropDown
        var formCode = $('#form_code_id').val();
        $http.post('portCosting/vessel', formCode).success(function(data) {
            $scope.defaultvesselist = data.vesselList;
            $scope.vesselist = data.vesselList;
        });
    };
    $scope.getVesselList();
   
    $http.get('app/commonUtility/getCustomerList').success(function(datas) {
        $scope.customerList = datas;
    }).error(function(datas) {
        $scope.customerList = [];
    });
    
    $scope.$watch('loadingSummarylist.vessel', function(newValue, oldValue) {
        if (newValue != null && newValue != '' && newValue != undefined) {
            $scope.getVoyage(newValue.id);
            $scope.voyage = '';
        } else {
            $scope.voyageList = $scope.defaultvoyageList;
            $scope.voyage = '';
            $scope.loadinglist.voyage = ''
        }
    });
    $scope.$watch('vessel', function(newValue, oldValue) {
        if (newValue != null && newValue != '' && newValue != undefined) {

        } else {
            $scope.voyage = '';
            $scope.loadinglist.voyage = ''
        }
    });
    
    $scope.$watch('voyage', function(newValue, oldValue) {
        if (newValue != null && newValue != '' && newValue != undefined) {
            $scope.getVessel(newValue.id);
            $scope.getVoyagePort(newValue.id);
        } else {
            $scope.vessel = '';
            $scope.loadinglist.vessel = '';
            $scope.voyageList = $scope.defaultvoyageList;
        }
    });
    $scope.$watch('loadinglist.vessel', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $scope.getVoyage(newValue.id);
            $scope.voyage = '';
        } else {
            $scope.voyageList = $scope.defaultvoyageList;
            $scope.voyage = '';
            $scope.loadinglist.voyage = ''
        }
    });
    $scope.getVoyage = function(vesselCode) {
        LoadingSummaryService.voyageList(vesselCode).then(function(result) {
            $scope.voyageList = result.data;
        });

    }
    $scope.getVoyagePort = function(voyageCode) {
        LoadingSummaryService.port(voyageCode).then(function(result) {
            $scope.voyagePolList = result.data.listPolList;
            $scope.voyagePodList = result.data.listPodList;
        });

    }
    $scope.getVessel = function(voyageCode) {
        LoadingSummaryService.vesseldropdown(voyageCode).then(function(result) {
           /* $scope.vessel1 = result.data[0].id.toString();
            $scope.vessel = $scope.vessel1;*/
        });
    }
    LoadingSummaryService.dropDownList().then(function(result) {
        $scope.defaultvoyageList = result.data.voyageList;
        $scope.voyageList = result.data.voyageList;
        $scope.slotList = result.data.slotList;

        $http.get('booking/summary/stack').success(function(datas) {
            $scope.stackList = datas.stackList;
        });

    });
    $scope.rowCollectionS = [];
   /* $scope.getLoadingList = function() {
        $http.get('app/loadingWorkorder/list').success(function(datas) {
        console.log(datas);
        $scope.rowCollectionS = datas;        
        }).error(function(datas) {
    });
    };
    $scope.getLoadingList();*/

    $scope.getLoadingSearchList = function(loadingWOListForm,bean) {
        if ($scope.loadinglist.vessel != null && $scope.loadinglist.vessel != undefined && $scope.loadinglist.vessel != '') {
            if ($scope.loadinglist.voyage != null && $scope.loadinglist.voyage != undefined && $scope.loadinglist.voyage != '') {
                if ($scope.loadinglist.pol != null && $scope.loadinglist.vessel.id != undefined && $scope.loadinglist.pol != '') {
        var vessel = $scope.loadinglist.vessel.id;
        var vesselID = $scope.loadinglist.vessel;
        var voyageID = $scope.loadinglist.voyage;
        var pol = $scope.loadinglist.pol;
        var pod = $scope.loadinglist.pod;
        var customer = $scope.loadinglist.mlo;
        
        $scope.loadinglistClone = $scope.loadinglist;
        $scope.loadinglistClone.vessel = $scope.loadinglist.vessel.id;
        $http.post('app/loadingWorkorder/search', $scope.loadinglistClone).success(function(result) {
            $scope.rowCollectionS = [];
            if (result.length > 0) {
                $scope.rowCollectionS = result;  
                $scope.vessel = vessel; 
                $scope.loadinglist.vessel = vesselID; 
                $scope.loadinglist.voyage = voyageID; 
                $scope.loadinglist.pol = pol; 
                $scope.loadinglist.pod = pod; 
                $scope.loadinglist.mlo = customer;
            } else {
                logger.logError("Data Not Available!");
                $scope.rowCollectionS = result;  
                $scope.vessel = vessel; 
                $scope.loadinglist.vessel = vesselID; 
                $scope.loadinglist.voyage = voyageID; 
                $scope.loadinglist.pol = pol; 
                $scope.loadinglist.pod = pod; 
                $scope.loadinglist.mlo = customer;
            }
            }).error(function(result) {
                console.log("data" + result);
            });
                } else{
                    logger.logError("Please select POL!");
                }
            } else{
                logger.logError("Please select voyage!");
            }
        } else{
            logger.logError("Please select vessel!");
        }
    };

    
     $scope.update = function(bean,loadingID) { 
       //  if (new validationService().checkFormValidity(objTranslationItem)) {
             $http.post('app/loadingWorkorder/update', bean).success(function(result) {
                  console.log("result")
                  console.log(result)
                  if (result.success) {
                      logger.logSuccess("Updated successfully!");
                      ngDialog.close();
				  } else {
					  if (result.message != null && result.message != '' && result.message != undefined) {
						  logger.logError(result.message);
					  } else {
						  logger.logError("Cannot update!");
					  }
                  }
              }).error(function(result) {
                  console.log("data" + result);
              });
          //}
       /*  else{
             toaster.pop('error', "Please fill the required fields", 
                     logger.getErrorHtmlNew($scope.objTranslationItem.$validationSummary), 555000, 'trustedHtml');
               }*/
     }
   
     
     
     
    
       $scope.clickInvoiceFunction = function(printinvoicevalue, selection, index) {
           $scope.printInvoice(printinvoicevalue, selection, index);
       }
       
       $scope.printInvoice = function(detentionCode) {
               var url = $stateParams.tenantid+'/app/detection/print?detentionCode=' + detentionCode;
               var wnd = window.open(url, 'Shipping', 'height=400,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
               wnd.print();
       };
       $scope.printInvoiceExport = function(detentionCode) {
           var url = $stateParams.tenantid+'/app/detection/printExport?detentionCode=' + detentionCode;
           var wnd = window.open(url, 'Shipping', 'height=400,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
           wnd.print();
   };
    

    
    /*$scope.editBooking = function(bookingNo ) {
        $location.url($stateParams.tenantid+'/vesselarrival/add?vesselName='+vesselName);
    }*/
    

    $scope.editRow = function(detentioncode) {
        $location.url($stateParams.tenantid + '/invoice/detectioninvoice/edit?detentioncode='+ detentioncode);
    }
    

    
     $scope.exportExcel = function(){
         $http.post($stateParams.tenantid+'/app/detentionreport/ExportExcel', $scope.detention).success(function(response) {

                    if(response){
                        debugger;
                        $("#bookingreport").bind('click', function() {
                        });
                        $('#bookingreport').simulateClick('click');
                        logger.logSuccess("Exported successfully!");
                    }else{
                        logger.logError("Failed to export");
                    }
                    
                }).error(function(response) {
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
      
});



app.factory('LoadingSummaryService', function($http) {

    return {
        dropDownList : function() {
            return $http.get('app/loadingSummary/dropDownList').then(function(result) {
                return result;
            });
        },
        voyageList : function(vesselCode) {
            var url = 'app/commonUtility/voyageList?vesselCode=' + vesselCode;
            return $http.get(url).then(function(result) {
                return result;
            });
        },
        vesseldropdown : function(voyageCode) {
            var url = 'app/loadingSummary/vesselList?voyageCode=' + voyageCode;
            return $http.get(url).then(function(result) {
                return result;
            });
        },
        port : function(voyageCode) {
            var url = 'app/loadingSummary/voyagePort?voyageCode=' + voyageCode;
            return $http.get(url).then(function(result) {
                return result;
            });
        }
    }

});



