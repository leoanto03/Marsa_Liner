app.controller('ChequeDepoCollectionCtrl', function($scope, $rootScope, sharedProperties,toaster,
        $controller,$injector, $http, logger, $log, ngDialog, $modal, $window,$location,$filter,$timeout,$stateParams,$state) {
   
    

    
    $scope.rowCollection = [];
    $scope.rowCollection2 = [];
    $scope.rowCollection1 = [];
    $scope.companyCode=[];
    $scope.payerCode =[];
    $scope.customerType=[];
    $scope.paymentCenter=[];
    $scope.service=[];
    $scope.list = {
            payerCode :'',
            payerName :'',
            remarks :''
    }


    $scope.chequeDepoObjs ={
            companyCode :'',
            companyCodes:'',
            payerCode:'',
            mlo : '',
            fromDate :'',
            toDate :'',
            payerName:'',
            customerType:'',
            service:'',
            paymentCenter:'',
            customerTypes:'',
            paymentCenters:'',
            payerCodes:'',
            services:'',
            remarks :''
            
    };
    
    $scope.chequeDepoObj={
            companyCode :'',
            companyCodes:'',
            payerCode:'',
            mlo : '',
            fromDate :'',
            toDate :'',
            payerName:'',
            customerType:'',
            service:'',
            paymentCenter:'',
            customerTypes:'',
            paymentCenters:'',
            payerCodes:'',
            services:'',
            countryCode : '',
            remarks :''
            
    };
    
    
    $scope.chequeDepositCollectionViewPage ;
    
    $scope.view = function(payerCode) {
        $scope.viewChqDepoCollReport;
        $scope.tempId=payerCode;
        ngDialog.open({
            template : 'views/finance/reports/receivables/chequeDepositCollectionViewPage',
            scope : $scope,
            controller : $controller('chequeDepoCollectionPdcCtrl', {
                $scope : $scope,
                data : $scope.rowCollection1,
                $http : $http,
                ngDialog : ngDialog,
                logger : logger,
                $injector : $injector,
                sharedProperties : sharedProperties,
                toaster : toaster,
                $rootScope : $rootScope
            }),
            closeByEscape : false,
})  

        
    }
    
        $scope.saveRemarks = function(reportObj) {
        $scope.fulllist = reportObj;
        debugger;
        ngDialog.open({
            template : 'views/finance/reports/receivables/chequeDepositCollectionRemarksviewPage',
            scope : $scope,
            controller : $controller('chequeDepoCollectionPdcCtrl', {
                $scope : $scope,
                data : $scope.fulllist,
                $http : $http,
                ngDialog : ngDialog,
                logger : logger,
                $injector : $injector,
                sharedProperties : sharedProperties,
                toaster : toaster,
                $rootScope : $rootScope
            }),
            closeByEscape : false,
})  
  
    }
        
    $('#cdcFromDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: false
    });
    $('#cdcToDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: false
    });
    $("#cdcFromDate").on("dp.change", function(e) {
        $scope.chequeDepoObj.fromDate=$("#txtFromDate").val();
    });
    $("cdcToDate").on("dp.change", function(e) {
        $scope.chequeDepoObj.toDate=$("#txtToDate").val();
    });
    
    $http.get('app/chqDepsit/getCountryList').success(function(datas) {
        $scope.countryList = datas;
    });
    
    $scope.sendSOA=function(reportObj){
        debugger;
        $scope.chequeDepoObjs = reportObj;
        $scope.chequeDepoObjs.companyCodes=$scope.chequeDepoObj.companyCodes;
       if($scope.chequeDepoObjs.companyCodes !='' && $scope.chequeDepoObjs.payerCode != '')
       {
          $http.post('app/chqDepsit/sendCheque', $scope.chequeDepoObjs).success(function(data) {
                if(data.success){
                    logger.logSuccess("Mail sent successfully!");
                }else{
                    logger.logError("Mail not Sent"); 
                }
                    
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }else{
            logger.logError("Please select company and payer!..");
        }
     };

     $scope.chequeview ;
     //new
     
     $scope.preview=function(reportObj){
        debugger;
        $scope.chequeDepoObjs = reportObj;
        $scope.chequeDepoObjs.companyCodes=$scope.chequeDepoObj.companyCodes;
        console.log("prevew")
        console.log( $scope.chequeDepoObjs)
       if($scope.chequeDepoObjs.companyCodes !='' && $scope.chequeDepoObjs.payerCode != '')
       {
           $http.post('app/chqDepsit/preview', $scope.chequeDepoObjs).success(function(data) {    
                  $scope.chequeview = data.som;
                  
                  console.log("data preview")
             console.log($scope.chequeview)  
                 ngDialog.openConfirm({template : 'chequeview' ,  preCloseCallback : 'preCloseCallbackOnScope',
                     scope : $scope}).then(function() {
                   
                 });
             
           }).error(function(data) {
               logger.logError("Error Please Try Again");
           });
       }else{
           logger.logError("Please select company and payer!..");
       }
           /*$state.go('app.finance.transaction.presentation.justview');*/
         
        }

     //saveRemarks
 
  $scope.previewafter = function(reportObj) {
      debugger;
      $scope.chequeDepoObjs = reportObj;
      $scope.chequeDepoObjs.companyCodes=$scope.chequeDepoObj.companyCodes;
      $scope.preview($scope.chequeDepoObjs);
  }
   //new
    $scope.getDropdownList = function(){
        
        $http.get('app/usermaster/getCompanyList?formCode='+$('#form_code_id').val()).success(function(data) {
            console.log("data")
            console.log(data)
            $scope.companyList = data;
            
            var defaultCompany = data.find(function(c) { return c.baseCompany === 1; });
            var defaultId = defaultCompany ? defaultCompany.id : (data.length ? data[0].id : null);
            if (defaultId) {
                $scope.companyCode = [defaultId];
                $scope.chequeDepoObj.companyCodes = defaultId;
            }

            $timeout(function() {
                
                $("#txtCompanyCode").multiselect({
                    maxHeight: 400,
                    includeSelectAllOption: true,
                    selectAllText: 'Select All',
                    enableFiltering: true,
                    enableCaseInsensitiveFiltering: true,
                    filterPlaceholder: 'Search',
                    onChange: function(element, checked) {
                        $timeout(function() {
                            var selectedValues = $("#txtCompanyCode").val() || [];
                            var cleanValues = selectedValues.map(function(v) { return v.replace('string:', ''); });
                            $scope.chequeDepoObj.companyCodes = cleanValues.join(",");
                            $scope.companyCode = cleanValues;
                        });
                    }
                  });
                
                $("#multiselect-button").addClass("width_100 input-sm line-height-5");
                
                }, 1000, false);
        }).error(function(data) {
        });
        
     
        //customer Type
        $scope.creditCategorylist =[{id:'C',text:'CREDIT',customerType:'CREDIT'},{id:'D',text:'DEPOSIT CHEQUE' , customerType :'DEPOSIT CHEQUE'},
                                    {id:'P',text:'PRIOR LOADING',customerType : 'PRIOR LOADING' }];


      $timeout(function() {

            $("#txtCustomerType").multiselect({
                maxHeight: 400,
                includeSelectAllOption: true,
                selectAllText: 'Select All',
                enableFiltering: true,
                enableCaseInsensitiveFiltering: true,
                filterPlaceholder: 'Search',
             
              });   
                 
         
            $('#txtCustomerType').multiselect('deselectAll', false);
            $('#txtCustomerType').multiselect('updateButtonText');
            $("#txtCustomerType").multiselect('rebuild');
            
            var arr=[];
            arr.push("string:D");
            $('#txtCustomerType').multiselect('select',arr);
            debugger;
            $scope.chequeDepoObj.customerTypes = 'D';
            }, 2, false);
        
        $http.get('app/receivable/getPaymentCentreList').success(function(data) {
            $scope.paymentList = data;           
            $timeout(function() {
                
                $("#txtpaymentCenter").multiselect({
                    maxHeight: 400,
                    includeSelectAllOption: true,
                    selectAllText: 'Select All',
                    enableFiltering: true,
                    enableCaseInsensitiveFiltering: true,
                    filterPlaceholder: 'Search',
                    onChange: function(element, checked) {

                      var paymentCenters = "", jvpShortNames="";
                      if($scope.paymentCenter.length>0){
                          angular.forEach($scope.paymentCenter, function (item, key) {
              
                              if($scope.paymentCenter.length>0){
                             
                                  if($scope.paymentCenter[key]!=undefined){
                                      
                                      var paymentCenter = item.id;
                                      
                                      if(paymentCenters==""){
                                          paymentCenters = item.id;
                                      }else{
                                          paymentCenters +=","+ item.id;
                                      }       
                                      $scope.chequeDepoObj.paymentCenters = paymentCenters;
                                  }                             
                              }                              
                          });
                      }else{
                          $scope.chequeDepoObj.paymentCenters = '';
                      }
                      console.log( $scope.chequeDepoObj.paymentCenters );
                    }
                  });
                
                $("#multiselect-button").addClass("width_100 input-sm line-height-5");
                
                }, 2, false);
       
        }).error(function(data) {
        });

        
        $("#txtservice").multiselect({
            maxHeight: 400,
            includeSelectAllOption: true,
            selectAllText: 'Select All',
            enableFiltering: true,
            enableCaseInsensitiveFiltering: true,
            filterPlaceholder: 'Search',
            onChange: function(element, checked) {

              var services = "", jvpShortNames="";
              if($scope.service.length>0){
                  angular.forEach($scope.service, function (item, key) {
           
                      if($scope.service.length>0){

                          if($scope.service[key]!=undefined){
                              
                              var service = item.id;
                              
                              if(services==""){
                                  services = item.id;
                              }else{
                                  services +=","+ item.id;
                              }       
                              $scope.chequeDepoObj.services = services;
                          }                             
                      }                              
                  });
              }else{
                  $scope.chequeDepoObj.services = '';
              }
              console.log( $scope.chequeDepoObj.services );
            }
          });
        
        $("#multiselect-button").addClass("width_100 input-sm line-height-5");
        
        
        //service
        $http.get('app/agencyTariff/service').success(function(datas) {
            $scope.serviceList = datas.serviceList;
            $timeout(function() {
                $('#txtservice').multiselect('deselectAll', false);
                $('#txtservice').multiselect('updateButtonText');
                $("#txtservice").multiselect('rebuild');
            
            }, 2, false);
        }).error(function(data) {
        });

        
        $("#txtpayerCode").multiselect({
            maxHeight: 400,
            includeSelectAllOption: true,
            selectAllText: 'Select All',
            enableFiltering: true,
            enableCaseInsensitiveFiltering: true,
            filterPlaceholder: 'Search',
            onChange: function(element, checked) {
   
              var payerCodes = "", jvpShortNames="";
              if($scope.payerCode.length>0){
                  angular.forEach($scope.payerCode, function (item, key) {
   
                      if($scope.payerCode.length>0){
           
                          if($scope.payerCode[key]!=undefined){
                              
                              var payerCode = item.id;
                              
                              if(payerCodes==""){
                                  payerCodes = item.id;
                              }else{
                                  payerCodes +=","+ item.id;
                              }       
                              $scope.chequeDepoObj.payerCodes = payerCodes;
                          }                             
                      }                              
                  });
              }else{
                  $scope.chequeDepoObj.payerCodes = '';
              }
              console.log( $scope.chequeDepoObj.payerCodes );
            }
          });
        
        $("#multiselect-button").addClass("width_100 input-sm line-height-5");
        
        
        
        $http.get('app/commonUtility/getSubAccountCodeListTradeDebtorsCR').success(function(datas) {
            $scope.payerList = [];
            $scope.payerList = datas;
            $timeout(function() {
                $('#txtpayerCode').multiselect('deselectAll', false);
                $('#txtpayerCode').multiselect('updateButtonText');
                $("#txtpayerCode").multiselect('rebuild');
            
            }, 2, false);
            }).error(function(datas) {
        });
    }
    $scope.getDropdownList(); 
    
 
    
    $scope.viewChqDepoCollReport = function(){
        console.log("send object")
        console.log($scope.chequeDepoObj);
        $scope.isConsolidated =false;
        
      
        if($scope.customerType.length>0){
            $scope.chequeDepoObj.customerTypes='';
            $scope.chequeDepoObj.customerTypes=$scope.customerType.join();
        }
        
  if( $scope.chequeDepoObj.companyCodes !='' ){
  
            $http.post('app/chqDepsit/getChqDepoCollReport', $scope.chequeDepoObj).success(function(data) {
                if(data.success){
                    debugger;
                    $scope.rowCollection = data.lChqDepoReportList;
                    angular.forEach(data.lChqDepoReportList, function(value, key) {
                  
                        var num=  value.creditLimitPayer;
                        $scope.rowCollection[key].creditLimitPayer= parseInt(num);
                        var num1=value.balance;
                        $scope.rowCollection[key].balance= parseInt(num1);
                        var num2=value.below15days;
                        $scope.rowCollection[key].below15days= parseInt(num2);
                        var num3=value.credit;
                        $scope.rowCollection[key].credit= parseInt(num3);
                        var num4=value.creditDays;
                        $scope.rowCollection[key].creditDays= parseInt(num4);
                        var num5=value.days0to30;
                        $scope.rowCollection[key].days0to30= parseInt(num5);
                        var num6=value.days30;
                        $scope.rowCollection[key].days30= parseInt(num6);
                        var num7=value.days30to45;
                        $scope.rowCollection[key].days30to45= parseInt(num7);
                        var num8=value.days45to60;
                        $scope.rowCollection[key].days45to60= parseInt(num8);
                        var num9=value.days60andabove;
                        $scope.rowCollection[key].days60andabove= parseInt(num9);
                        var num10=value.debit;

                        $scope.rowCollection[key].debit= parseInt(num10);
                        var num11=value.excessAmount;
                        $scope.rowCollection[key].excessAmount= parseInt(num11);
                        var num12=value.pdcamount;
                        $scope.rowCollection[key].pdcamount= parseInt(num12);
                       


                });
                    
//                    $scope.fulllist =  data.lChqDepoReportList;
                    console.log("pdcamount")
                    console.log(data.lChqDepoReportList)
                }else{
                    $scope.rowCollection = [];
                }
                
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
       }else{
           console.log("pdcamount")

                logger.logError("Please select Company ");
        }
    };
    
 
    $scope.isexportingexcel=false;
    $scope.exportChqDepoCollExcel=function(){
        debugger;
        if( $scope.chequeDepoObj.companyCodes !=''){
		$scope.isexportingexcel=true;
            $http.post('app/chqDepsit/exportChqDepoCollReport',$scope.chequeDepoObj).success(function(data) {
                if(data){
                    debugger;
                    $("#ChqDepoCollecExport").bind('click', function() {
                    });
                    $('#ChqDepoCollecExport').simulateClick('click');
                    logger.logSuccess("Exported successfully!");
                }else{
                    logger.logSuccess("Failed to export");
                }
                $scope.isexportingexcel=false;
            }).error(function(data) {
                logger.logError("Error Please Try Again");
                $scope.isexportingexcel=false;
            });
        }
            else{
                logger.logError("Please select Company");
        }
        

    }
    $scope.isExporting = false;
    $scope.exportChqDepoCollExcelUMQ_OTHER=function(){
	if ($scope.isExporting) {
        return; // Prevent multiple clicks
    }
        debugger;
        if( $scope.chequeDepoObj.companyCodes !=''){
			$scope.isExporting = true;
            $http.post('app/chqDepsit/exportChqDepoCollReportUMQ_OTHER',$scope.chequeDepoObj).success(function(data) {
                if(data){
                    debugger;
                    $("#ChqDepoCollecExport_UMQ").bind('click', function() {
                    });
                    $('#ChqDepoCollecExport_UMQ').simulateClick('click');
                    logger.logSuccess("Exported successfully!");
                }else{
                    logger.logSuccess("Failed to export");
                }
                 $scope.isExporting = false; 
            }).error(function(data) {
                logger.logError("Error Please Try Again");
                $scope.isExporting = false;
            });
        }
            else{
                logger.logError("Please select Company");
        }
        

    }
    
    $scope.returnEmptyForUndefined=function(value){
        if(value==undefined)
            value="";
        
        return value;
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
    
    
    
    
    
    
    
    
    

    app.controller('ChequeDepoCollectionViewCtrl', function($scope, $window, $rootScope, $location, $filter, $http, logger, 
            $log, ngDialog, $modal, utilsService, $stateParams,$timeout,validationService,toaster,$state) {
        
        $scope.chequeDepoObjs ={
                companyCode :'',
                companyCodes:'',
                payerCode:'',
                mlo : '',
                fromDate :'',
                toDate :'',
                payerName:'',
                customerType:'',
                service:'',
                paymentCenter:'',
                customerTypes:'',
                paymentCenters:'',
                payerCodes:'',
                services:'',
                chequeNo:'',
                voucherNo:'',
                pdcamount:''
                
        };
        
        $scope.chequeDepoObj={
                companyCode :'',
                companyCodes:'',
                payerCode:'',
                mlo : '',
                fromDate :'',
                toDate :'',
                payerName:'',
                customerType:'',
                service:'',
                paymentCenter:'',
                customerTypes:'',
                paymentCenters:'',
                payerCodes:'',
                services:'',
                countryCode : ''
                
        };

        $scope.viewDisable =true;
        var payerCode =$stateParams.pdcamount;
        if(payerCode == undefined || payerCode == null || payerCode ==""){
            $scope.viewDisable=false;
        }else{
         
                var url = 'app/chqDepsit/getViewData?payerCode=' + payerCode;
                $http.get(url).success(function(result) {
                    debugger;
                    console.log(result);
                    //$scope.chequeDepoObjs = result;
                    $scope.rowCollection = result.lChqDepoReportList;
                    console.log(result)
                    
                }).error(function(result) {
                    logger.logError("Error Please Try Again");
                }
                );
        }

        
      
    });

    
   
    
 /*   app.finance.reports.receivable.chequeDepositCollection.view*/
});






app.controller('chequeDepoCollectionPdcCtrl', function($scope, $timeout, $stateParams,
        $filter, $rootScope, $http, $location, logger, $state, ngDialog) {
    $scope.itemsByPage = 150;
     $http.get('app/chqDepsit/getViewData?payerCode=' + $scope.tempId).success(function(result) {
         $scope.rowCollection1 = result.lChqDepoReportList;
            
        })
        
        $scope.cancel = function() {
         $location.path("/reports/receivable/chequeDepoCollection");
     };
     $scope.saveRemarkvalue = function(reportObj) {
         debugger;
//         $scope.fulllist = reportObj;
         $scope.list.payerCode = reportObj.payerCode;
         $scope.list.payerName = reportObj.payerName;
         $scope.list.remarks = reportObj.remarks;
 
         if( $scope.list.remarks !='')
                 {
     
             $http.post('app/chqDepsit/saveremarks', $scope.list).success(function(data)
             {
                
            if(data.success)
                {
                logger.logSuccess("save successfully!");
                }
            else
                {
                logger.logError("Error occur Please try Again");
                }
             });
             
             }
//         else
//         {
//             logger.logError("Please create Remarks");
//             }
   }
/*
$scope.saveremarks = function(reportObj) {
    $scope.fulllist = reportObj;
    $scope.fulllist.payerCode = reportObj.payerCode;
  $scope.fulllist.payerName = reportObj.payerName;
  $scope.fulllist.remarks = reportObj.remarks;

  if( $scope.fulllist.remarks !='')
          {
      ngDialog.openConfirm({template : 'chequeview' ,  preCloseCallback : 'preCloseCallbackOnScope',
          scope : $scope}).then(function() {
        
      });
      $http.post('app/chqDepsit/saveremarks', $scope.chequeDepoObjs).success(function(data)
      {
          if(data.success)
          {
          logger.logSuccess("save successfully!");
          }
      else
          {
          logger.logError("Error occur Please try Again");
          }
       });   
      }
       
          }*/


});

/*app.controller('chequeDepoCollectionPreviewCtrl', function($scope, $rootScope, 
        $http, logger, $log, ngDialog, $modal, $window,$location,$filter,$timeout) {

console.log("Preview Page")

});*/
