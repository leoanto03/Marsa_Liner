'use strict';
app.controller('provisionalAccountCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, 
        $modal, utilsService, sharedProperties, $state,$window) {

    $scope.pageCounters = [14, 16, 17, 18, 150, 500, 1000 ];

    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.initial = {}; 
    $scope.isAdd = true; 
    $scope.hideDownloadIcon= false;
    $scope.hideUploadIcon=true;
    $scope.hideAddIcon=true;
    $scope.hideEditIcon=true;
    
    
    
    
    $scope.getSavedAllocationList = function() {
       
        $http.get('app/disbursementinvoice/getSavedAllocationList').success(function(data) {
           if (data.success == true && !utilsService.isUndefinedOrNull(data.lProvisionalAllocationList)) {
                $scope.rowCollection = $scope.rowCollection.concat(data.lProvisionalAllocationList);
                console.log($scope.rowCollection);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };

  //  $scope.getSavedAllocationList();
    
    $scope.getAgentDisbursementList = function() {
        debugger;
        $http.get('app/disbursementinvoice/getAgentDisbList').success(function(result) {
           
           if (result.success == true && !utilsService.isUndefinedOrNull(result.lDisbursementInvoiceList)) {
             $scope.rowCollection = $scope.rowCollection.concat(result.lDisbursementInvoiceList);
                
            }
        }).error(function(result) {
            logger.logError("Error Please Try Again");
        });
    };

    $scope.getAgentDisbursementList();


    
    /**
     * print journal voucher 
     */
    $scope.printJournalVoucherDiv = function(journalNo){
        var url = 'app/journalVoucher/print?journalNo=' + journalNo;
        var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        wnd.print();   
     }
    
  $scope.add = function() {
      $scope.isAdd  = true;
      $location.path("/controlscreen/provisionalAccountsAdd");
      
  };
 /* $scope.viewMonthlyDisbVoyageList = function(agent,month) {
      $location.path("/controlscreen/provisionalAccounts/voyagewise?agent="+agent+"&month="+month);
  };*/
  $scope.viewMonthlyDisbList = function(agent) {
      $state.go('app.finance.controlscreen.provisionalAllocationMontly',{agent:agent});
  };
  
});







app.controller('provisionalAccountMonthlyCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, 
        $modal, utilsService, sharedProperties, $state,$window,$stateParams) {

    $scope.pageCounters = [14, 16, 17, 18, 150, 500, 1000 ];

    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.initial = {}; 
    $scope.isAdd = true; 
    $scope.hideDownloadIcon= true;
    debugger;
    $scope.getSavedAllocationList = function() {
       
        $http.get('app/disbursementinvoice/getSavedAllocationList').success(function(data) {
           if (data.success == true && !utilsService.isUndefinedOrNull(data.lProvisionalAllocationList)) {
                $scope.rowCollection = $scope.rowCollection.concat(data.lProvisionalAllocationList);
                console.log($scope.rowCollection);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };

  //  $scope.getSavedAllocationList();
    $scope.agent=$stateParams.agent;
    $scope.getMonthlyDisbursementList = function() {
        
        $http.get('app/disbursementinvoice/getMonthlyDisbList?agent='+$scope.agent).success(function(data) {
            console.log(data.lDisbursementInvoiceList);
           if (data.success == true && !utilsService.isUndefinedOrNull(data.lDisbursementInvoiceList)) {
                $scope.rowCollection = $scope.rowCollection.concat(data.lDisbursementInvoiceList);
                console.log($scope.rowCollection);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };

    $scope.getMonthlyDisbursementList();


    
    /**
     * print journal voucher 
     */
    $scope.printJournalVoucherDiv = function(journalNo){
        var url = 'app/journalVoucher/print?journalNo=' + journalNo;
        var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        wnd.print();   
     }
    
  $scope.add = function() {
      $scope.isAdd  = true;
      $location.path("/controlscreen/provisionalAccountsAdd");
      
  };
  $scope.back = function() {
      $location.path("/controlscreen/provisionalAccounts");
  };

 /* $scope.viewMonthlyDisbVoyageList = function(agent,month) {
      $location.path("/controlscreen/provisionalAccounts/voyagewise?agent="+agent+"&month="+month);
  };*/
  $scope.viewMonthlyDisbVoyageList = function(agent,month) {
      $state.go('app.finance.controlscreen.provisionalAllocationVoyage',{agent:agent,month:month});
  };
  
});




app.controller('provisionalAccountMonthlyVoyageCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $stateParams,
        $modal, utilsService, sharedProperties, $state,$window,disbursementService) {

    $scope.pageCounters = [14, 16, 17, 18, 150, 500, 1000 ];

    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.initial = {}; 
    $scope.isAdd = true; 
    $scope.hideDownloadIcon= true;
    
    $scope.provisionalAllocation = {
            agentCode:'',
            agentName:'',
            vessleCode : '',
            voyageCode : '',
            portCode : '',
            sectorCode : '',
            sectorNme : '',
            approveType:'',
            monthOfYear:'',
            disTcAmountTotal:0.0,
            disBcAmountTotal:0.0,
            estBcAmountTotal:0.0,
            approvedAmtTotal:0.0,
            provisionalList:[],
            otherProvisionalList:[]
        }
    
   
    $scope.agent=$stateParams.agent;
    $scope.month=$stateParams.month;
    $scope.getMonthlyDisbursementVoyageList = function() {
        
        $http.get('app/disbursementinvoice/getMonthlyDisbVoyageList?agent='+$scope.agent+'&month='+$scope.month).success(function(data) {
            console.log(data.lDisbursementAccountingBeanList);
           if (data.success == true && !utilsService.isUndefinedOrNull(data.lDisbursementAccountingBeanList)) {
                $scope.rowCollection = $scope.rowCollection.concat(data.lDisbursementAccountingBeanList);
                console.log($scope.rowCollection);
                if(data.lDisbursementAccountingBeanList.length>0){
                    $scope.provisionalAllocation.agentName=data.lDisbursementAccountingBeanList[0].supplierName;
                    $scope.provisionalAllocation.monthOfYear=data.lDisbursementAccountingBeanList[0].monthOfYear;
                }
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };

    $scope.getMonthlyDisbursementVoyageList();

    $scope.back = function() {
         $state.go('app.finance.controlscreen.provisionalAllocationMontly',{agent:$scope.agent});
     };
   
     $scope.provisionalInvoicePrint = function(piaNo) {
         var url = 'app/disbursementinvoice/print?invoiceNo=' + piaNo;
         var wnd = $window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
         wnd.print(); 
     } 
     
     $scope.view = function(disbursementNo,index) {
         $scope.isAdd  = false;
         $location.path("/controlscreen/voyageProvisonalAllocationView/"+disbursementNo);
     };
  $scope.viewDisProvision = function(obj) {
      console.log("monthly voyge dis list");
      console.log(obj);
      disbursementService.setObject(obj);
      $location.path("/controlscreen/provisionalAccountsAdd");
      
  };

});

app.controller('provisionalAccountAddCtrl', function($scope, $rootScope,$filter, $http, $location, logger, utilsService, ngDialog, $state, sharedProperties, $window, $timeout,disbursementService,$injector,toaster,$controller) {

    $scope.currentURL = $location.protocol() + '://' + $location.host() + ':' + $location.port() + "/#" + $location.path();

    // Check if a tab is already open
    if (localStorage.getItem('isTabOpen') || window.localStorage.getItem('ivgenerate') == $scope.currentURL) {
      // Tab is already open, so close the current tab
      window.close();
      window.location.href = 'error.jsp';
      setTimeout(window.close(), 10);
    } else {
      // Tab is not open, set the flags and continue
      localStorage.setItem('isTabOpen', true);
      window.localStorage.setItem('ivgenerate', $scope.currentURL);

      // Add an event listener to clear the flags when the tab is closed
      window.addEventListener('beforeunload', function () {
        localStorage.removeItem('isTabOpen');
        localStorage.removeItem('ivgenerate');
      });
    }
    
    $scope.vesselList = [];
    $scope.voyageList = [];
    $scope.portList = [];
    $scope.isApprove = false;
    $scope.rowCollection=[];
    $scope.approveTypeList=[{id:'A',text:'Allocate'},{id:'P',text:'Partial Allocate'}];
    $scope.provisionalAllocation = {
        agentCode:'',
        agentName:'',
        vessleCode : '',
        vesselName:'',
        voyageCode : '',
        portCode : '',
        portSeq:'',
        sectorCode : '',
        sectorNme : '',
        approveType:'',
        monthOfYear:'',
        disDate:'',
        currency:'',
        acctHeadCode:'',
        companyCode:'',
        exchangeRate:0,
        disTcAmountTotal:0.0,
        disBcAmountTotal:0.0,
        estBcAmountTotal:0.0,
        approvedTcAmtTotal:0.0,
        approvedBcAmtTotal:0.0,
        provisionalList:[
            
            { portChargeList:[],
            agencyChargeList:[],
            otherChargeList:[],
            thcChargeList:[],
            tsthcChargeList:[]
            }
            
        ],
        otherProvisionalList:[],
        files:[],
        shortProvision:false,
        excessProvision:false
    }
    
    
    $scope.disbursementAlloc = {
            
            portChargeList:[] ,
            agencyChargeList:[],
            otherChargeList:[],
            thcChargeList:[],
            tsthcChargeList:[]
            
    }
    
    
    $('#tb_disDate').datetimepicker({
        format : 'DD/MM/YYYY',  
        defaultDate: new Date()
    });
    

    $scope.cancel = function() {
        $location.path("/controlscreen/provisionalAccounts");
    };
    $scope.back = function() {
       // $location.path("/controlscreen/provisionalAccounts/voyagewise");
        $state.go('app.finance.controlscreen.provisionalAllocationVoyage',{agent:$scope.provisionalAllocation.agentCode,month:$scope.provisionalAllocation.monthOfYear});
    };
  
    $http.get('app/commonUtility/getAgentList').success(function(datas) {
        $scope.agentList = datas;
    }).error(function(datas) {
    });

    $http.get('app/commonUtility/getVesselList').success(function(datas) {
        $scope.vesselList = datas;
    }).error(function(datas) {
    });

    $scope.$watch('provisionalAllocation.vesselCode', function(newValue, oldValue) {
        $scope.provisionalAllocation.sectorName = ''
        $scope.provisionalAllocation.sectorCode = ''
        $scope.voyageList = [];
        if (newValue != '') {
            if ($scope.provisionalAllocation.vesselCode != null && $scope.provisionalAllocation.vesselCode != '') {
                $scope.getVoyage($scope.provisionalAllocation.vesselCode);
            }
        }
    });

    $scope.getVoyage = function() {
        $http.get('app/commonUtility/voyageList?vesselCode='+$scope.provisionalAllocation.vesselCode).success(function(resultBean) {
           /* if (resultBean.success == false) {
                logger.logError(resultBean.message);
            } else {*/
                $scope.voyageList = resultBean;
           // }
        }).error(function(data) {
            logger.logError("Please try again later.");
        });
    };

    $scope.$watch('provisionalAllocation.voyageCode', function(newValue, oldValue) {
        $scope.provisionalAllocation.sectorName = ''
        $scope.provisionalAllocation.sectorCode = ''
        $scope.portList = [];

        if (newValue != '') {
            $scope.getPort();
        }
    });
    /*$http.get('app/invoice/lpo/getAccountList').success(function(datas) {
        $scope.accountList = datas;
        //$scope.accountListData.push($scope.accountList);
        }).error(function(datas) {
    });*/
    $scope.getPort = function() {
        if ($scope.provisionalAllocation.voyageCode != null && $scope.provisionalAllocation.voyageCode != '') {
            $http.post('app/estimates/port', $scope.provisionalAllocation.voyageCode).success(function(result) {
                $scope.portList = result;
            }).error(function(data) {
                logger.logError("Please try again later.");
            });
        }
    };
    
    $http.get('app/purchaseinvoice/getCurrencyList').success(function(datas) {
        $scope.currencyList = datas;
        }).error(function(datas) {
    });
    
    $scope.$watch('provisionalAllocation.currency', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.get('app/commonUtility/getDefaultExchangeRate?currencyCode='+newValue).success(function(data) {
              
                $scope.provisionalAllocation.exchangeRate=data;
              
                $scope.calculateTotalAmount($scope.provisionalAllocation.provisionalList);
            }).error(function(data) {
            });
            $http.get('app/commonUtility/getExchangeRateWithCurrency?currencyCode='+newValue).success(function(data) {
                //$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].exchangeRate=data;
                if(data.success){
                    $scope.fromCurrency=data.fromCurrency;
                    $scope.toCurrency=data.toCurrency;
                   // $scope.exchangeRate=data.exchangeRate;    
                }else{
                    $scope.fromCurrency=0;
                    $scope.toCurrency=0;
                }
            }).error(function(data) {
            });     
        }
    });
    
    
    $scope.calculateEst2 = function(list,row1) {
        
        var estimateAct=0;
        var estimateActCorrect=0;
        
        angular.forEach(list, function(row, index) {
            if(row.select){
                estimateAct=estimateAct+row.bcAmount;
                estimateActCorrect=estimateActCorrect+row.bcAmountCorrected;
            }
         });
        
        $scope.popupTotal=parseFloat(estimateAct.toFixed(2));
        $scope.popupTotalCorrect=parseFloat(estimateActCorrect.toFixed(2));

        if(estimateAct != undefined && estimateAct != '' && estimateAct > 0)
            row1.estBcAmount=parseFloat(estimateAct.toFixed(2));
        
        if(estimateActCorrect != undefined && estimateActCorrect != '' && estimateActCorrect > 0)
            row1.sysBcAmount=parseFloat(estimateActCorrect.toFixed(2));
        
        
        
        row1.portChargeList=list;
        
        ngDialog.close();
        
    };
    
    
 $scope.agencycalculateEst2 = function(list,row1) {
        
        var estimateAct=0;
        var estimateActCorrect=0;
        
        angular.forEach(list, function(row, index) {
            if(row.select){
                estimateAct=estimateAct+row.bcAmount;
                estimateActCorrect=estimateActCorrect+row.bcAmountCorrected;
            }
         });
        
        $scope.agencypopupTotal=parseFloat(estimateAct.toFixed(2));
        $scope.agencypopupTotalCorrect=parseFloat(estimateActCorrect.toFixed(2));

        if(estimateAct != undefined && estimateAct != '' && estimateAct > 0)
            row1.estBcAmount=parseFloat(estimateAct.toFixed(2));
        
        if(estimateActCorrect != undefined && estimateActCorrect != '' && estimateActCorrect > 0)
            row1.sysBcAmount=parseFloat(estimateActCorrect.toFixed(2));
        
        
        
        row1.agencyChargeList=list;
        
        ngDialog.close();
        
    };
    
    
    
$scope.othercalculateEst2 = function(list,row1) {
        
        var estimateAct=0;
        var estimateActCorrect=0;
        
        angular.forEach(list, function(row, index) {
            if(row.select){
                estimateAct=estimateAct+row.bcAmount;
                estimateActCorrect=estimateActCorrect+row.bcAmountCorrected;
            }
         });
        
        $scope.otherpopupTotal=parseFloat(estimateAct.toFixed(2));
        $scope.otherpopupTotalCorrect=parseFloat(estimateActCorrect.toFixed(2));

        if(estimateAct != undefined && estimateAct != '' && estimateAct > 0)
            row1.estBcAmount=parseFloat(estimateAct.toFixed(2));
        
        if(estimateActCorrect != undefined && estimateActCorrect != '' && estimateActCorrect > 0)
            row1.sysBcAmount=parseFloat(estimateActCorrect.toFixed(2));
        
        
        
        row1.otherChargeList=list;
        
        ngDialog.close();
        
    };
    
    
$scope.THCcalculateEst2 = function(list,row1) {
        
        var estimateAct=0;
        var estimateActCorrect=0;
        
        angular.forEach(list, function(row, index) {
            if(row.select){
                estimateAct=estimateAct+row.bcAmount;
                estimateActCorrect=estimateActCorrect+row.bcAmountCorrected;
            }
         });
        
        $scope.THCpopupTotal=parseFloat(estimateAct.toFixed(2));
        $scope.THCpopupTotalCorrect=parseFloat(estimateActCorrect.toFixed(2));

        if(estimateAct != undefined && estimateAct != '' && estimateAct > 0)
            row1.estBcAmount=parseFloat(estimateAct.toFixed(2));
        
        if(estimateActCorrect != undefined && estimateActCorrect != '' && estimateActCorrect > 0)
            row1.sysBcAmount=parseFloat(estimateActCorrect.toFixed(2));
        
        row1.thcChargeList=list;
        
        ngDialog.close();
        
    };
    
  $scope.TSTHCcalculateEst2 = function(list,row1) {
        
        var estimateAct=0;
        var estimateActCorrect=0;
        
        angular.forEach(list, function(row, index) {
            if(row.select){
                estimateAct=estimateAct+row.bcAmount;
                estimateActCorrect=estimateActCorrect+row.bcAmountCorrected;
            }
         });
        
        $scope.TSTHCpopupTotal=parseFloat(estimateAct.toFixed(2));
        $scope.TSTHCpopupTotalCorrect=parseFloat(estimateActCorrect.toFixed(2));

        if(estimateAct != undefined && estimateAct != '' && estimateAct > 0)
            row1.estBcAmount=parseFloat(estimateAct.toFixed(2));
        
        if(estimateActCorrect != undefined && estimateActCorrect != '' && estimateActCorrect > 0)
            row1.sysBcAmount=parseFloat(estimateActCorrect.toFixed(2));
        
        row1.tsthcChargeList=list;
        
        ngDialog.close();
        
    };
    
    
        $scope.calculateEst = function(list) {
            
            var estimateAct=0;
            var estimateActCorrect=0;
            angular.forEach(list, function(row, index) {
                if(row.select){
                    estimateAct=estimateAct+row.bcAmount;
                    estimateActCorrect=estimateActCorrect+row.bcAmountCorrected;
                }
             });
            
            $scope.popupTotal=parseFloat(estimateAct.toFixed(2));
            $scope.popupTotalCorrect=parseFloat(estimateActCorrect.toFixed(2));

            $scope.provisionalAllocation.provisionalList[$scope.estimateRowSelected].estBcAmount=parseFloat(estimateAct.toFixed(2));
            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.estimateRowSelected].sysBcAmount = $scope.popupTotalCorrect;
            
            $scope.provisionalAllocation.provisionalList[$scope.estimateRowSelected].portChargeList=list;
            
            ngDialog.close();
            
        };
        
        
      $scope.calculateEstPopup = function(list) {
            
            var estimateAct=0;
            var estimateActCorrect=0;
            
            angular.forEach(list, function(row, index) {
                if(row.select){
                    estimateAct=estimateAct+row.bcAmount;
                    estimateActCorrect=estimateActCorrect+row.bcAmountCorrected;
                }
             });
            
            $scope.popupTotal=parseFloat(estimateAct.toFixed(2));
            $scope.popupTotalCorrect=parseFloat(estimateActCorrect.toFixed(2));
            
            $scope.provisionalAllocation.provisionalList[$scope.estimateRowSelected].estBcAmount=parseFloat(estimateAct.toFixed(2));
            $scope.provisionalAllocation.provisionalList[$scope.estimateRowSelected].sysBcAmount = $scope.popupTotalCorrect;
            
            $scope.provisionalAllocation.provisionalList[$scope.estimateRowSelected].portChargeList=list;
            
           // ngDialog.close();
            
        };
        
        
    $scope.calculateEstPopupAgency = function(list) {
            
            var estimateAct=0;
            var estimateActCorrect=0;
            
            angular.forEach(list, function(row, index) {
                if(row.select){
                    estimateAct=estimateAct+row.bcAmount;
                    estimateActCorrect=estimateActCorrect+row.bcAmountCorrected;
                }
             });
            
            $scope.agencypopupTotal=parseFloat(estimateAct.toFixed(2));
            $scope.agencypopupTotalCorrect=parseFloat(estimateActCorrect.toFixed(2));
            
            $scope.provisionalAllocation.provisionalList[$scope.estimateRowSelectedAgency].estBcAmount=parseFloat(estimateAct.toFixed(2));
            $scope.provisionalAllocation.provisionalList[$scope.estimateRowSelectedAgency].sysBcAmount = $scope.agencypopupTotalCorrect;
            
            $scope.provisionalAllocation.provisionalList[$scope.estimateRowSelectedAgency].agencyChargeList=list;
            
           // ngDialog.close();
            
        };
        
     $scope.calculateEstPopupOther = function(list) {
            
            var estimateAct=0;
            var estimateActCorrect=0;
            
            angular.forEach(list, function(row, index) {
                if(row.select){
                    estimateAct=estimateAct+row.bcAmount;
                    estimateActCorrect=estimateActCorrect+row.bcAmountCorrected;
                }
             });
            
            $scope.otherpopupTotal=parseFloat(estimateAct.toFixed(2));
            $scope.otherpopupTotalCorrect=parseFloat(estimateActCorrect.toFixed(2));
            
            $scope.provisionalAllocation.provisionalList[$scope.estimateRowSelectedOther].estBcAmount=parseFloat(estimateAct.toFixed(2));
            $scope.provisionalAllocation.provisionalList[$scope.estimateRowSelectedOther].sysBcAmount = $scope.otherpopupTotalCorrect;
            
            $scope.provisionalAllocation.provisionalList[$scope.estimateRowSelectedOther].otherChargeList=list;
            
           // ngDialog.close();
            
        };
        
       $scope.calculateEstPopupTHC = function(list) {
            
            var estimateAct=0;
            var estimateActCorrect=0;
            
            angular.forEach(list, function(row, index) {
                if(row.select){
                    estimateAct=estimateAct+row.bcAmount;
                    estimateActCorrect=estimateActCorrect+row.bcAmountCorrected;
                }
             });
            
            $scope.THCpopupTotal=parseFloat(estimateAct.toFixed(2));
            $scope.THCpopupTotalCorrect=parseFloat(estimateActCorrect.toFixed(2));
            
            $scope.provisionalAllocation.provisionalList[$scope.estimateRowSelectedTHC].estBcAmount=parseFloat(estimateAct.toFixed(2));
            $scope.provisionalAllocation.provisionalList[$scope.estimateRowSelectedTHC].sysBcAmount = $scope.THCpopupTotalCorrect;
            
            $scope.provisionalAllocation.provisionalList[$scope.estimateRowSelectedTHC].thcChargeList=list;
            
            
        };
        
       $scope.calculateEstPopupTSTHC = function(list) {
            
            var estimateAct=0;
            var estimateActCorrect=0;
            
            angular.forEach(list, function(row, index) {
                if(row.select){
                    estimateAct=estimateAct+row.bcAmount;
                    estimateActCorrect=estimateActCorrect+row.bcAmountCorrected;
                }
             });
            
            $scope.TSTHCpopupTotal=parseFloat(estimateAct.toFixed(2));
            $scope.TSTHCpopupTotalCorrect=parseFloat(estimateActCorrect.toFixed(2));
            
            $scope.provisionalAllocation.provisionalList[$scope.estimateRowSelectedTSTHC].estBcAmount=parseFloat(estimateAct.toFixed(2));
            $scope.provisionalAllocation.provisionalList[$scope.estimateRowSelectedTSTHC].sysBcAmount = $scope.TSTHCpopupTotalCorrect;
            $scope.provisionalAllocation.provisionalList[$scope.estimateRowSelectedTSTHC].tsthcChargeList=list;
            
            
        };
        
        
        $scope.popupCancel = function() {
            ngDialog.close();
        };
        
       /*$scope.popupOk = function(list) {
            
            var estimateAct=0;
            
            angular.forEach(list, function(row, index) {
                if(row.select){
                    estimateAct=estimateAct+row.bcAmount;
                }
             });
            
            $scope.provisionalAllocation.provisionalList[$scope.estimateRowSelected].estBcAmount=parseFloat(estimateAct.toFixed(2));
            
        };*/
        
    
        $scope.estimateRowSelected=0;
    $scope.chargesOprInfo = function(disbursementAccount,trIndex) {
    //    $rootScope.estTotal = 0;
        ngDialog.close();
        
        
        if(true){
            
            ngDialog.open({
                scope : $scope,
                template : 'views/finance/invoice/purchaseinvoice/DisbursementAccountingEstimateSplit',
                controller : $controller('DisbursementAccountingEstimateSplitCtrl', {
                    $scope : $scope,
                    purchaseObject : $scope.purchaseInvoiceData
                }),
                className : 'ngdialog-theme-plain',
                showClose : false,
                closeByDocument : false,
                closeByEscape : true
              
            });
            
            $scope.estimateRowSelected=trIndex;
        }
        
           
      };
      
      
      $scope.estimateRowSelectedAgency=0;
      $scope.chargesOprAgencyInfo = function(disbursementAccount,trIndex) {
          //    $rootScope.estTotal = 0;
              ngDialog.close();
              
              
              if(true){
                  
                  ngDialog.open({
                      scope : $scope,
                      template : 'views/finance/invoice/purchaseinvoice/DisbursementAccountingEstimateSplitAgency',
                      controller : $controller('DisbursementAccountingEstimateSplitCtrl', {
                          $scope : $scope,
                          purchaseObject : $scope.purchaseInvoiceData
                      }),
                      className : 'ngdialog-theme-plain',
                      showClose : false,
                      closeByDocument : false,
                      closeByEscape : true
                    
                  });
                  
                  $scope.estimateRowSelectedAgency=trIndex;
              }
              
                 
            };
            
            $scope.estimateRowSelectedOther=0;
            $scope.chargesOprOtherInfo = function(disbursementAccount,trIndex) {
                //    $rootScope.estTotal = 0;
                    ngDialog.close();
                    
                    
                    if(true){
                        
                        ngDialog.open({
                            scope : $scope,
                            template : 'views/finance/invoice/purchaseinvoice/DisbursementAccountingEstimateSplitOtherExp',
                            controller : $controller('DisbursementAccountingEstimateSplitCtrl', {
                                $scope : $scope,
                                purchaseObject : $scope.purchaseInvoiceData
                            }),
                            className : 'ngdialog-theme-plain',
                            showClose : false,
                            closeByDocument : false,
                            closeByEscape : true
                          
                        });
                        
                        $scope.estimateRowSelectedOther=trIndex;
                    }
                    
                       
                  };
                  
                  
                  $scope.estimateRowSelectedTHC=0;
                  $scope.chargesOprTHCInfo = function(disbursementAccount,trIndex) {
                          ngDialog.close();
                          if(true){
                              
                              ngDialog.open({
                                  scope : $scope,
                                  template : 'views/finance/invoice/purchaseinvoice/DisbursementAccountingEstimateSplitTHCExp',
                                  controller : $controller('DisbursementAccountingEstimateSplitCtrl', {
                                      $scope : $scope,
                                      purchaseObject : $scope.purchaseInvoiceData
                                  }),
                                  className : 'ngdialog-theme-plain',
                                  showClose : false,
                                  closeByDocument : false,
                                  closeByEscape : true
                                
                              });
                              
                              $scope.estimateRowSelectedTHC=trIndex;
                          }
                             
                        };
                        
                        $scope.estimateRowSelectedTSTHC=0;
                        $scope.chargesOprTSTHCInfo = function(disbursementAccount,trIndex) {
                                ngDialog.close();
                                if(true){
                                    
                                    ngDialog.open({
                                        scope : $scope,
                                        template : 'views/finance/invoice/purchaseinvoice/DisbursementAccountingEstimateSplitTSTHCExp',
                                        controller : $controller('DisbursementAccountingEstimateSplitCtrl', {
                                            $scope : $scope,
                                            purchaseObject : $scope.purchaseInvoiceData
                                        }),
                                        className : 'ngdialog-theme-plain',
                                        showClose : false,
                                        closeByDocument : false,
                                        closeByEscape : true
                                      
                                    });
                                    
                                    $scope.estimateRowSelectedTSTHC=trIndex;
                                }
                                   
                              };
   
       
    
    $scope.setApproveAmountDefauldt = function(objTranslationItem,index) {
        if(objTranslationItem.select ){
            
            if(objTranslationItem.estBcAmount>0 || objTranslationItem.expenseName=="OTHER EXPENSES APPROVED BY PRINCIPAL"){
                if(objTranslationItem.exchangeRate>0){
                    objTranslationItem.approvedBcAmount=objTranslationItem.disBcAmount;
                    objTranslationItem.approvedTcAmount=(objTranslationItem.disBcAmount*objTranslationItem.exchangeRate).toFixed(2);
                } else {
                    objTranslationItem.approvedBcAmount=0;
                    objTranslationItem.approvedTcAmount=0;
                }
            }
            
        }else{
            objTranslationItem.select=false;
            objTranslationItem.approvedBcAmount=0;
            objTranslationItem.approvedTcAmount=0;
        }
        $scope.calculateTotalAmount($scope.provisionalAllocation.provisionalList);
        //$scope.amountCalculationBCTable(objTranslationItem.approvedBcAmount,index,objTranslationItem);
    };
   
    $scope.setBalanceAmt = function(objTranslationItem) {
        if(objTranslationItem.allocType){
            objTranslationItem.balanceAmount= objTranslationItem.estBcAmount-objTranslationItem.approvedBcAmount;
        }else{
            objTranslationItem.allocType=false;
            objTranslationItem.balanceAmount=0;
            objTranslationItem.balanceToKeptAmount=0;
        }
    };
   
    
    var disObj=disbursementService.getObject();
    
    var vesselCodeNew =$location.search().vesselCode;
    
    if(vesselCodeNew !=undefined){
        
        disObj.vesselCode=vesselCodeNew;
    }
    console.log("get provisiton allocation");
    console.log(disObj);
    $scope.getProvisionalList =function(allocType){
        console.log("get provisiton allocation");
        console.log(disObj);
       /* if(allocType=='provision'){
            disObj.voyageNo=null;
        }*/
        if(disObj.vesselCode!=null && disObj.vesselCode!=undefined){            
          /*  $http.get('app/commonUtility/getVesselList').success(function(datas) {
                $scope.vesselList = datas;
                $scope.provisionalAllocation.vesselCode=disObj.vesselCode;
            }).error(function(datas) {
            });*/


                    var vesselCodeNew =$location.search().vesselCode;
                       
                           if(vesselCodeNew !=undefined){
                           
                           
                           $scope.provisionalAllocation.vesselName=$location.search().vesselName;
                           $scope.provisionalAllocation.vessleCode=$location.search().vessleCode;
                           $scope.provisionalAllocation.voyageCode=$location.search().voyageNo;
                           $scope.provisionalAllocation.agentCode=$location.search().supplierCode;      
                           $scope.provisionalAllocation.agentName=$location.search().supplierName;   
                           $scope.provisionalAllocation.portCode=$location.search().portCode;
                           $scope.provisionalAllocation.monthOfYear=$location.search().monthOfYear;
                           $scope.provisionalAllocation.exchangeRate=$location.search().exchangeRate;
                           $scope.provisionalAllocation.files=$location.search().files;
                       }
                       else{
                           
                           $scope.provisionalAllocation.vesselName=disObj.vesselName;
                           $scope.provisionalAllocation.vessleCode=disObj.vessleCode;
                           $scope.provisionalAllocation.voyageCode=disObj.voyageNo;
                           $scope.provisionalAllocation.agentCode=disObj.supplierCode;      
                           $scope.provisionalAllocation.agentName=disObj.supplierName;   
                           $scope.provisionalAllocation.portCode=disObj.portCode;
                           $scope.provisionalAllocation.monthOfYear=disObj.monthOfYear;
                           $scope.provisionalAllocation.exchangeRate=disObj.exchangeRate;
                           $scope.provisionalAllocation.files=disObj.files;
                       }
                       
            
                        
            $http.post('app/purchaseinvoice/getSupplierCur', $scope.provisionalAllocation.agentCode).success(function(datas) {
                $scope.supplierCur = datas;
                $scope.provisionalAllocation.currency = $scope.supplierCur[0].currency;
                //$scope.provisionalAllocation.exchangeRate=$scope.supplierCur[0].exchangeRate;
                console.log($scope.supplierCur[0].exchangeRate);
            }).error(function(datas) {
                logger.logError("Error Please Try Again");
            });
            
            
        }
        
        $scope.rejectEnable = false;
        
        if($scope.provisionalAllocation.portCode !='' && $scope.provisionalAllocation.portCode !=''){
            if($scope.provisionalAllocation.voyageCode !='' && $scope.provisionalAllocation.voyageCode !=''){
                if($scope.provisionalAllocation.agentCode !='' && $scope.provisionalAllocation.agentCode !=''){
                    $http.post('app/disbursementinvoice/getDisbEstAmount', $scope.provisionalAllocation).success(function(result) {
                        console.log("getDisbEstAmount ");
                        $scope.rejectEnable = true;
                        console.log(result);
                        $scope.provisionalAllocation.provisionalList =result;
                        $scope.provisionalAllocation.companyCode=result[0].companyCode;                     
                        $scope.provisionalAllocation.exchangeRate=result[0].exchangeRate;
                        console.log(result[0].exchangeRate);
                        console.log('get disburse aand est amount');
                        console.log(result);
                        angular.forEach($scope.provisionalAllocation.provisionalList, function(row1, index) {                    
                            row1.exchangeRate=$scope.provisionalAllocation.exchangeRate;
                          var expenses=  row1.expenseName;
                          var accountHead=row1.acctHeadName;
                          if(expenses=='PORT EXPENSES'){
                            
                           var str =   $scope.provisionalAllocation.portCode;
                           var res = str.split("-");
                            
                           $scope.provisionalAllocation.portSeq=res[0];
                            
                           $http.post('app/disbursementinvoice/getDisPortCostSplit',$scope.provisionalAllocation).success(function(result1) {
                               
                               if(result1.lDisbursementInvoiceList.length>0 && result1.lDisbursementInvoiceList!=undefined){
                                   row1.portChargeStatus=true;
                                   }else{
                                       
                                       row1.portChargeStatus=false;  
                                       row1.sysBcAmount=parseFloat(result1.total.toFixed(2));
                                   }  
                                
                                $scope.disbursementAlloc.portChargeList=result1.lDisbursementInvoiceList; 
                                
                                angular.forEach($scope.disbursementAlloc.portChargeList, function(row, index) { 
                                    
                                    if(row.status=='Approved'){
                                        row.select=false;
                                      }
                                    else{
                                        
                                        row.select=true;
                                    }
                                    
                                });
                                
                                
                                $scope.calculateEst2($scope.disbursementAlloc.portChargeList,row1);
                                
                                
                            }).error(function(data) {
                                logger.logError("Please try again later.");
                            });
                            
                        }else if(expenses=='AGENCY CHARGES'){
                            
                            var str =   $scope.provisionalAllocation.portCode;
                            var res = str.split("-");
                             
                            $scope.provisionalAllocation.portSeq=res[0];
                             
                            $http.post('app/disbursementinvoice/getDisAgencyCostSplit',$scope.provisionalAllocation).success(function(result1) {
                                
                                   if(result1.lDisbursementInvoiceList.length>0 && result1.lDisbursementInvoiceList!=undefined){
                                    row1.agencyChargeStatus=true;
                                    }
                                    else{
                                       
                                       row1.agencyChargeStatus=false;  
                                       row1.sysBcAmount=parseFloat(result1.total.toFixed(2));
                                   } 
                                 
                                 $scope.disbursementAlloc.agencyChargeList=result1.lDisbursementInvoiceList; 
                                 
                                 angular.forEach($scope.disbursementAlloc.agencyChargeList, function(row, index) { 
                                     
                                     if(row.status=='Approved'){
                                         row.select=false;
                                       }
                                     else{
                                         
                                         row.select=true;
                                     }
                                     
                                 });
                                 
                                 
                                 $scope.agencycalculateEst2($scope.disbursementAlloc.agencyChargeList,row1);
                                 
                                 
                             }).error(function(data) {
                                 logger.logError("Please try again later.");
                             });
                             
                         }
                          
                          //other expenses
                          
                            else if(accountHead=='ACCRUALS - OTHER EXPENSES'){
                            
                            var str =   $scope.provisionalAllocation.portCode;
                            var res = str.split("-");
                            $scope.provisionalAllocation.port=str;
                            $scope.provisionalAllocation.portSeq=res[0];
                             
                            $http.post('app/disbursementinvoice/getDisOtherCostSplit',$scope.provisionalAllocation).success(function(result1) {
                              
                                   if(result1.lDisbursementInvoiceList.length>0 && result1.lDisbursementInvoiceList!=undefined){
                                    row1.otherChargeStatus=true;
                                    }
                                    else{
                                       
                                       row1.otherChargeStatus=false;  
                                       if(result1.total>0){
                                       row1.sysBcAmount=parseFloat(result1.total.toFixed(2));
                                       }
                                       
                                       
                                   } 
                                 
                                 $scope.disbursementAlloc.otherChargeList=result1.lDisbursementInvoiceList; 
                                 
                                 angular.forEach($scope.disbursementAlloc.otherChargeList, function(row, index) { 
                                     
                                     
                                     if(row.bcAmountCorrected==0){
                                         
                                         row.bcAmountCorrected=row.bcAmount;
                                     }
                                     
                                     
                                     if(row.status=='Approved'){
                                         row.select=false;
                                       }
                                     else{
                                         
                                         row.select=true;
                                     }
                                     
                                 });
                                 
                                 
                                 $scope.othercalculateEst2($scope.disbursementAlloc.otherChargeList,row1);
                                 
                                 
                             }).error(function(data) {
                                 logger.logError("Please try again later.");
                             });
                             
                         }
                          
                            else if(accountHead=='ACCRUALS - THC' && ($scope.provisionalAllocation.portCode.indexOf("PSA") > -1 
                                    || $scope.provisionalAllocation.portCode.indexOf("CNXMN") > -1
                                    || $scope.provisionalAllocation.portCode.indexOf("CNHUA") > -1
                                    || $scope.provisionalAllocation.portCode.indexOf("CNSHA") > -1
                                    || $scope.provisionalAllocation.portCode.indexOf("CNDCB") > -1
                                    || $scope.provisionalAllocation.portCode.indexOf("CNNGB") > -1
                                    || $scope.provisionalAllocation.portCode.indexOf("KRINC") > -1
                                    || $scope.provisionalAllocation.portCode.indexOf("KRPUS") > -1
                                    || $scope.provisionalAllocation.portCode.indexOf("KRKAN") > -1
                                    || $scope.provisionalAllocation.portCode.indexOf("CNTSN") > -1
                                    || $scope.provisionalAllocation.portCode.indexOf("CNTAO") > -1
                                    || $scope.provisionalAllocation.portCode.indexOf("CNSHK") > -1
                                    || $scope.provisionalAllocation.portCode.indexOf("CNXGG") > -1
                                    || $scope.provisionalAllocation.portCode.indexOf("SOBBO") > -1
                                    || $scope.provisionalAllocation.portCode.indexOf("ESBST") > -1
                                    || $scope.provisionalAllocation.portCode.indexOf("ESBCN") > -1
                                    || $scope.provisionalAllocation.portCode.indexOf("THLCH") > -1
                                    || $scope.provisionalAllocation.portCode.indexOf("CNNSA") > -1
                                    || $scope.provisionalAllocation.portCode.indexOf("INCCU") > -1)){
                                
                                var str =   $scope.provisionalAllocation.portCode;
                                var res = str.split("-");
                                $scope.provisionalAllocation.port=str;
                                $scope.provisionalAllocation.portSeq=res[0];
                                 
                                $http.post('app/disbursementinvoice/getDisTHCCostSplit',$scope.provisionalAllocation).success(function(result1) {
                                    
                                       if(result1.lDisbursementInvoiceList.length>0 && result1.lDisbursementInvoiceList!=undefined){
                                        row1.THCChargeStatus=true;
                                        }
                                        else{
                                           
                                           row1.THCChargeStatus=false;  
                                           row1.sysBcAmount=parseFloat(result1.total.toFixed(2));
                                       } 
                                     
                                     $scope.disbursementAlloc.thcChargeList=result1.lDisbursementInvoiceList; 
                                     
                                     angular.forEach($scope.disbursementAlloc.thcChargeList, function(row, index) { 
                                         
                                         if(row.bcAmountCorrected==0){
                                             
                                             row.bcAmountCorrected=row.bcAmount;
                                         }
                                         
                                         if(row.status=='Approved'){
                                             row.select=false;
                                           }
                                         else{
                                             
                                             row.select=true;
                                         }
                                         
                                     });
                                     
                                     
                                     $scope.THCcalculateEst2($scope.disbursementAlloc.thcChargeList,row1);
                                     
                                     
                                 }).error(function(data) {
                                     logger.logError("Please try again later.");
                                 });
                                 
                             }
                          
                           /* else if(accountHead=='ACCRUALS FOR T/S THC' && ($scope.provisionalAllocation.portCode.indexOf("SARGT") > -1 
                                    || $scope.provisionalAllocation.portCode.indexOf("SASCT") > -1
                                    || $scope.provisionalAllocation.portCode.indexOf("NCT") > -1
                                    || $scope.provisionalAllocation.portCode.indexOf("SAJED") > -1)){
                                
                                var str =   $scope.provisionalAllocation.portCode;
                                var res = str.split("-");
                                $scope.provisionalAllocation.port=str;
                                $scope.provisionalAllocation.portSeq=res[0];
                                 
                                $http.post('app/disbursementinvoice/getDisTSTHCCostSplit',$scope.provisionalAllocation).success(function(result1) {
                                    
                                       if(result1.lDisbursementInvoiceList.length>0 && result1.lDisbursementInvoiceList!=undefined){
                                        row1.TSTHCChargeStatus=true;
                                        }
                                        else{
                                           
                                           row1.TSTHCChargeStatus=false;  
                                           row1.sysBcAmount=parseFloat(result1.total.toFixed(2));
                                       } 
                                     
                                     $scope.disbursementAlloc.tsthcChargeList=result1.lDisbursementInvoiceList; 
                                     
                                     angular.forEach($scope.disbursementAlloc.tsthcChargeList, function(row, index) { 
                                         
                                         if(row.status=='Approved'){
                                             row.select=false;
                                           }
                                         else{
                                             
                                             row.select=true;
                                         }
                                         
                                     });
                                     
                                     
                                     $scope.TSTHCcalculateEst2($scope.disbursementAlloc.tsthcChargeList,row1);
                                     
                                     
                                 }).error(function(data) {
                                     logger.logError("Please try again later.");
                                 });
                                 
                             }*/
                          
                          
                          
                          
                        });
                    }).error(function(data) {
                        logger.logError("Please try again later.");
                    });
                }else{
                    logger.logError("Please select agent");
                }
            }else{
                logger.logError("Please select Voyage");
            }
        }else{
            logger.logError("Please select port");
        }
       
    }
    if(disObj.vesselCode!=null && disObj.vesselCode!=undefined){
        $scope.getProvisionalList('disbursement');
    }
    
    $scope.downloadNewFile = function(id) {
        debugger;
        $("#tbnewExport" + id).bind('click', function() {
            // alert('clicked');

        });
        $("#tbnewExport" + id).simulateClick('click');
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
    
    $scope.rejectAllocation = function(objTranslationItem){
        var checkAtleastOne=false;
        angular.forEach($scope.provisionalAllocation.provisionalList, function(row, index) {
           if(row.select){
               checkAtleastOne=true;
           }
        });
        if(checkAtleastOne){
            $scope.callDialog($scope, $scope.provisionalAllocation, $http, ngDialog, logger, $injector, sharedProperties, toaster, $rootScope);
        }else{
            logger.logError("Please select atleast one row!.");
        }
    }
    
    $scope.callDialog = function($scope, provisionalAllocation, $http, ngDialog, logger, $injector, sharedProperties, toaster, $rootScope) {
        ngDialog.open({
            scope : $scope,
            template : 'views/finance/controlscreen/provisionalAllocation/provisionalAllocReject',
            controller : $controller('provisionalAllocRejectCtrl', {
                $scope : $scope,
                provisionalAllocation : provisionalAllocation,
                $http : $http,
                ngDialog : ngDialog,
                logger : logger,
                $injector : $injector,
                sharedProperties : sharedProperties,
                toaster : toaster,
                $rootScope : $rootScope
            }),
            className : 'ngdialog-theme-plain',
            showClose : false,
            closeByDocument : false,
            closeByEscape : false,
            //preCloseCallback : $scope.getList
        });
    };
    

    $scope.exchangeRateValidation= function(exchagerate,index,row){
        if(exchagerate>0){
            if(parseFloat(exchagerate) < $scope.fromCurrency || parseFloat(exchagerate) > $scope.toCurrency){
                logger.logError("Row "+(index+1)+" : Please Enter Exchange Rate Between "+$scope.fromCurrency+" and "+
                        $scope.toCurrency);      
                row.exchangeRate=0;
            //    row.approvedTcAmount=0;
                row.approvedBcAmount=0;
                row.select=false;
            }else{
                row.approvedBcAmount=parseFloat( (row.approvedTcAmount/row.exchangeRate).toFixed(2));
                $scope.calculateTotalAmount($scope.provisionalAllocation.provisionalList);

                row.select=true;
            }
            
        }else{
            row.exchangeRate=0;
       //     row.approvedTcAmount=0;
            row.approvedBcAmount=0;
            row.select=false;
        }
    }
    
    
    /*
    $scope.onSubmit = function(purchaseInvoiceForm,purchaseInvoiceData) {
        console.log($scope.purchaseInvoiceData);
        $scope.purchaseInvoiceData.puchaseInvoiceDate = $('#purchase_invoice_date').val();
        $scope.purchaseInvoiceData.partyInvoiceDate = $('#party_invoice_date').val();
        $scope.purchaseInvoiceData.dueDate = $('#due_date').val();
        $scope.isSuccess=true;
        if (new validationService().checkFormValidity($scope.purchaseInvoiceForm)) {
            angular.forEach($scope.purchaseInvoiceData.purchaseInvoiceDetail, function(row, index) {
                if(row.estAmount == 0){
                    $scope.isSuccess= false
                    
                }
            });
            if($scope.isSuccess){
                $scope.save();
            }else{
                logger.logError(" Estimation amount should greater than 0")
            }
            
        } else {
            toaster.pop('error', "Please fill the required fields", 
                    logger.getErrorHtmlNew($scope.purchaseInvoiceForm.$validationSummary), 5000, 'trustedHtml');
        }
    };
    
    *//**
     * save and update functionality
     * 
     * after validation submit - $scope.onSubmit(purchaseInvoiceForm,purchaseInvoiceData);
     *//*
    
    $scope.save = function(){
        var isExgRateValid = $scope.validateExchangeRate($scope.purchaseInvoiceData);
        if(isExgRateValid){
        if(!$scope.edit){
            console.log($scope.purchaseInvoiceData);
            if((parseFloat($scope.totalBCAmount)==parseFloat($scope.purchaseInvoiceData.bcAmount))){
                   
                 $http.post('app/disbursementinvoice/allocateInvoice', $scope.purchaseInvoiceData).success(function(result) {
                    if (result.success) {
                        
                        $location.path("/controlscreen/voyageProvisonalAllocation");
                        logger.logSuccess("Allocated successfully");
                    } else {
                        logger.logError(" Unable to allocate Exist");
                    }
 
                }).
 
                error(function(data) {
                    console.log(data);
                });
            }
            else
                logger.logError("Amount Should Be Same");
        }else{
            logger.logError("Unable to save.Please try again");
        }
        }else{
            logger.logError($scope.logValidExgRateErrorMessage);
        }
    }
});

    */
    $scope.callDialog1 = function($scope, provisionalAlloction1, $http, ngDialog, logger,  toaster, $rootScope) {
        debugger
        ngDialog.open({
            scope : $scope,
            template : 'views/finance/controlscreen/provisionalAllocation/provisionalAccPopList',
            controller : $controller('provisionalAccPopCtrl', {
                $scope : $scope,
                provisionalAllocation1 : provisionalAlloction1,
                $http : $http,
                ngDialog : ngDialog,
                logger : logger,
                toaster : toaster,
                $rootScope : $rootScope
            }),
            className : 'ngdialog-theme-plain',
            showClose : false,
            closeByDocument : false,
            closeByEscape : false,
            //preCloseCallback : $scope.getList
        });
    };
    $scope.approvePop =function(rowData){
        var obj1 = $filter('filter')($scope.provisionalAllocation.provisionalList, {
            select : true
            }, true);
        $scope.provisionalAllocation.disDate = $('#disDate').val();
        //    alert( $scope.provisionalAllocation.disDate);
            console.log($scope.provisionalAllocation);
            if($scope.provisionalAllocation.disDate==''){
                logger.logError("Please select Date");
            }else if($scope.provisionalAllocation.disDate != null && $scope.provisionalAllocation.disDate != '' && $scope.provisionalAllocation.disDate != undefined){
                $http.get('app/cashbankreceipt/getloggedcompany1?closingDate='+$scope.provisionalAllocation.disDate+"&company="+$scope.provisionalAllocation.companyCode).success(function(datas) {
                    if(datas){
                        var res = $scope.provisionalAllocation.disDate.split("/");
                        logger.logError("Account closed for year"+'\n'+res[2]);
                    }else{
                        $scope.callDialog1($scope, obj1, $http, ngDialog, logger, toaster, $rootScope); 
                    }  
                })
            }
    }
    
    
    $scope.provisionalAllocation.shortProvision=false;
    $scope.provisionalAllocation.excessProvision=false;
    $scope.approve =function(rowData){
        debugger
       /* for(var i=0; i<$scope.provisionalAllocation.provisionalList.length;i++){
            var row=$scope.provisionalAllocation.provisionalList[i];
            if(row.select == true){
                $scope.provisionalAlloction1 = row;
        }
        }*/
     
        $scope.provisionalAllocation.shortProvision=false;
        $scope.provisionalAllocation.excessProvision=false;
        console.log("Approve data");
        console.log($scope.provisionalAllocation);
        if($scope.provisionalAllocation.provisionalList.length>0){
            $scope.provisionalAllocation.companyCode=$scope.provisionalAllocation.provisionalList[0].companyCode;
        }
        var checkAtleastOne=false;
        var checkEstAmount=false;
        var estAmountMsg="";
        debugger;
//        angular.forEach($scope.provisionalAllocation.provisionalList, function(row, index) {
        for(var i=0; i<$scope.provisionalAllocation.provisionalList.length;i++){
           var row=$scope.provisionalAllocation.provisionalList[i];
           if(row.select){
               checkAtleastOne=true;
               checkEstAmount=true;
              /* if((row.expenseName.includes("Agency Crc") || row.expenseName.includes("Tally") || row.expenseName.includes("Stevedore") || row.acctHeadCode == "20050002")){
                   checkEstAmount=true;
               }
               else if(row.estBcAmount>0 || row.expenseName=="OTHER EXPENSES APPROVED BY PRINCIPAL" || (row.companyCode=="C0003" && row.acctHeadCode == "20050002") || (row.companyCode=="C0003" && row.expenseDesc == "LASHING & UNLASHING") || row.companyCode=="C0003"){
                   checkEstAmount=true;
               }else{
                   estAmountMsg="Estimate amount should be greater than '0' in Row "+(i+1);
                   break;
               }*/
           }
           
        }
//        }); 
        $scope.provisionalAllocation.disDate = $('#disDate').val();
    //    alert( $scope.provisionalAllocation.disDate);
        console.log($scope.provisionalAllocation);
        if($scope.provisionalAllocation.disDate==''){
            logger.logError("Please select Date");
        }
        else {
            
           
           
                angular.forEach($scope.provisionalAllocation.provisionalList, function(row, index) {
                   
                         /*   if(row.estBcAmount < row.approvedBcAmount && !$scope.provisionalAllocation.shortProvision){
                                $scope.provisionalAllocation.shortProvision=true;
                              
                            }
                           */ 
                   // alert("alloc="+row.allocType);
                            var estAmt=row.sysBcAmount;
                            var allowAmt=0;
                            if(parseFloat(row.approvedBcAmount)>0){
                                allowAmt=(row.sysBcAmount*10)/100;
                            }
 //alert(allowAmt);       
 //alert((estAmt+allowAmt).toFixed(2)+" < "+row.approvedBcAmount);
 //alert((estAmt-allowAmt).toFixed(2)+" > "+row.approvedBcAmount);
                            if(!row.allocType || row.sysBcAmount<parseFloat(row.approvedBcAmount)){
                                if(row.sysBcAmount==parseFloat(row.approvedBcAmount)){
                                    
                                } else if(row.sysBcAmount<parseFloat(row.approvedBcAmount)){
                                        if((estAmt+allowAmt).toFixed(2) < parseFloat(row.approvedBcAmount) && !$scope.provisionalAllocation.shortProvision){
                                            $scope.provisionalAllocation.shortProvision=true;
                                        }
                                 }else{
                                        
                                        if((estAmt).toFixed(2)< parseFloat(row.approvedBcAmount) && !$scope.provisionalAllocation.excessProvision){
                                            $scope.provisionalAllocation.excessProvision=true;
                                        }
                                 }
                            }
                  
                            if(Math.floor(row.sysBcAmount) == Math.floor(row.approvedBcAmount)){
                                $scope.provisionalAllocation.excessProvision = false;
                                $scope.provisionalAllocation.shortProvision = false;
                           }
                });
                        
             //   alert( $scope.provisionalAllocation.shortProvision);
              //  alert( $scope.provisionalAllocation.excessProvision);
              //  checkAtleastOne=false;
            
            if(parseFloat($scope.provisionalAllocation.approvedBcAmtTotal)>0){
                if(checkAtleastOne){
                    console.log("Short provision");
                    console.log($scope.provisionalAllocation);
                    if(checkEstAmount){
                        $http.post('app/disbursementinvoice/saveDisAllocation', $scope.provisionalAllocation).success(function(result) {
                            if(result.success){
                               
                                if(result.code!=''){
                                    logger.logSuccess("Approved successfully");
                                    var url = 'app/disbursementinvoice/print?invoiceNo=' + result.code;
                                    var wnd = $window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
                                    wnd.print(); 
                                }else{
                                    logger.logSuccess("Saved successfully in Draft");
                                }
                                $scope.back();
                            }else{
                                logger.logError("Unable to Allocate");
                            }
                            console.log($scope.rowCollection);
                        }).error(function(data) {
                            logger.logError("Please try again later.");
                        });
                    } else 
                        logger.logError(estAmountMsg);
                    
                }else{
                    logger.logError("Please select atleast one row!.");
                }
            }else{
                logger.logError("Approved total amount greater than '0'");
            }
        }
        ngDialog.close();
    }
    
    $scope.checkDuplicate = function(){
        
        var checkAtleastOne=false;
        var checkEstAmount=false;
        var duplicateFlag = true;
        
        for(var i=0; i<$scope.provisionalAllocation.provisionalList.length;i++){
            var row=$scope.provisionalAllocation.provisionalList[i];
            if(row.select){
                checkAtleastOne=true;
                checkEstAmount=true;
                
                // duplicate PDA or PIA logic
                if (row.acctHeadCode != '' && row.acctHeadCode != undefined && $scope.provisionalAllocation.voyageCode != '' && $scope.provisionalAllocation.voyageCode != undefined && $scope.provisionalAllocation.portCode != '' && $scope.provisionalAllocation.portCode != undefined) {
                    $http.post('app/disbursementinvoice/checkDraft?acctHead=' + row.acctHeadCode + '&voyage=' + $scope.provisionalAllocation.voyageCode + '&port=' + $scope.provisionalAllocation.portCode + '&invoiceNo=""').success(function(result) {
                        if (result.success) {

                           /* if($scope.provisionalAllocation.provisionalList.length == i){
                                $scope.approveDA(checkAtleastOne, checkEstAmount, duplicateFlag);   
                            }*/
                        } else {
                            if (result.message == "PA") {
                                duplicateFlag = false;
                                
                                /*if($scope.provisionalAllocation.provisionalList.length == i){
                                    $scope.approveDA(checkAtleastOne, checkEstAmount, duplicateFlag);   
                                }*/
                                
                            } else if(result.message != "PIA"){
                                duplicateFlag = false;
                                
                               /* if($scope.provisionalAllocation.provisionalList.length == i){
                                    $scope.approveDA(checkAtleastOne, checkEstAmount, duplicateFlag);   
                                }*/
                            }
                            
                        }

                    }).error(function(data) {
                        console.log(data);
                    });
                }
                
                
            }
            
            
            
         }
        
        $scope.approveDA(checkAtleastOne, checkEstAmount, duplicateFlag);   
        
        
    }
    
    $scope.approveDA =function(checkAtleastOne, checkEstAmount, duplicateFlag){
        debugger
     
        $scope.provisionalAllocation.shortProvision=false;
        $scope.provisionalAllocation.excessProvision=false;
        console.log("Approve data");
        console.log($scope.provisionalAllocation);
        if($scope.provisionalAllocation.provisionalList.length>0){
            $scope.provisionalAllocation.companyCode=$scope.provisionalAllocation.provisionalList[0].companyCode;
        }
        var estAmountMsg="";
        debugger;
//        angular.forEach($scope.provisionalAllocation.provisionalList, function(row, index) {
//        }); 
        $scope.provisionalAllocation.disDate = $('#disDate').val();
    //    alert( $scope.provisionalAllocation.disDate);
        console.log($scope.provisionalAllocation);
        if($scope.provisionalAllocation.disDate==''){
            logger.logError("Please select Date");
        }
        else {
            
           
           
                angular.forEach($scope.provisionalAllocation.provisionalList, function(row, index) {
                    if(row.select){
                         /*   if(row.estBcAmount < row.approvedBcAmount && !$scope.provisionalAllocation.shortProvision){
                                $scope.provisionalAllocation.shortProvision=true;
                              
                            }
                           */ 
                   // alert("alloc="+row.allocType);
                            var estAmt=row.estBcAmount;
                            var allowAmt=0;
                            if(parseFloat(row.approvedBcAmount)>0){
                                allowAmt=(row.estBcAmount*10)/100;
                            }
 //alert(allowAmt);       
 //alert((estAmt+allowAmt).toFixed(2)+" < "+row.approvedBcAmount);
 //alert((estAmt-allowAmt).toFixed(2)+" > "+row.approvedBcAmount);
                            if(!row.allocType || row.estBcAmount<parseFloat(row.approvedBcAmount)){
                                if(row.estBcAmount==parseFloat(row.approvedBcAmount)){
                                    
                                } else if(row.estBcAmount<parseFloat(row.approvedBcAmount)){
                                        if((estAmt+allowAmt).toFixed(2) < parseFloat(row.approvedBcAmount) && !$scope.provisionalAllocation.shortProvision){
                                            $scope.provisionalAllocation.shortProvision=true;
                                        }
                                 }else{
                                        
                                        if((estAmt).toFixed(2)< parseFloat(row.approvedBcAmount) && !$scope.provisionalAllocation.excessProvision){
                                            $scope.provisionalAllocation.excessProvision=true;
                                        }
                                 }
                            }
                            
                            
                            var diffAmt = 0 , diffPer = 0;
                            
                            if(parseFloat(row.sysBcAmount) > parseFloat(row.estBcAmount)){
                                
                                diffAmt = parseFloat(row.sysBcAmount) - parseFloat(row.estBcAmount)
                            }else{
                                
                                diffAmt = parseFloat(row.estBcAmount) - parseFloat(row.sysBcAmount)
                            }
                            
                            
                            if(parseFloat(row.estBcAmount) > 0)
                                diffPer = (diffAmt / parseFloat(row.estBcAmount)) * 100;
                            else
                                diffPer =100;
                            
//                            if (parseFloat(diffAmt) > 5000 && parseFloat(diffPer) > 25) {
//                                $scope.provisionalAllocation.shortProvision = true;
//                                $scope.provisionalAllocation.excessProvision = true;
//                            }
                            
                            var diffAmt1 = 0 , diffPer1 = 0;
                            
                            if(parseFloat(row.estBcAmount) > parseFloat(row.bcAmount)){
                                
                                diffAmt1 = parseFloat(row.estBcAmount) - parseFloat(row.bcAmount);
                                
                            }else{
                                
                                diffAmt1 = parseFloat(row.bcAmount) - parseFloat(row.estBcAmount);
                            }
                         
                            
//                            if (parseFloat(diffAmt1) > 1000) {
//                                $scope.purchaseInvoiceData.shortProvision = true;
//                                $scope.purchaseInvoiceData.excessProvision = true;
//                            }
                            
                            
                            
                }
                  
                });
                        
             //   alert( $scope.provisionalAllocation.shortProvision);
              //  alert( $scope.provisionalAllocation.excessProvision);
              //  checkAtleastOne=false;
            
            if(parseFloat($scope.provisionalAllocation.approvedBcAmtTotal)>0){
                if(checkAtleastOne){
                    console.log("Short provision");
                    console.log($scope.provisionalAllocation);
                    if(checkEstAmount){
                        if(duplicateFlag){
                            $http.post('app/disbursementinvoice/saveDisAllocation', $scope.provisionalAllocation).success(function(result) {
                                if(result.success){
                                   
                                    if(result.code!=''){
                                        
                                       // ADDED BY SUNDAR 
                                        
                                        if(result.disbursementCode!= null && result.disbursementCode!=''){
                                            
                                            if ($scope.files.length > 0) {
                                                
                                                angular.forEach($scope.files, function(files, index) {
                                                    var frmData = new FormData();
                                                    frmData.append("file", files);
                                                    frmData.append("piano", result.code);
                                                    frmData.append("dacode", result.disbursementCode);
                                                    $.ajax({
                                                        type : "POST",
                                                        url : "app/disbursementinvoice/saveuploadfilefordisbursement",
                                                        data : frmData,
                                                        contentType : false,
                                                        processData : false,
                                                        success : function(result) {
                                                            logger.logSuccess("Uploaded successfully!");
                                                        }
                                                    });
                                                });
                                                
                                            }
                                            
                                        }
                                        
                                        // END
                                        
                                        logger.logSuccess("Approved successfully");
                                        var url = 'app/disbursementinvoice/print?invoiceNo=' + result.code;
                                        var wnd = $window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
                                        wnd.print(); 
                                    }else{
                                        logger.logSuccess("Saved successfully in Draft");
                                    }
                                    $scope.back();
                                }else{
                                    logger.logError("Unable to Allocate");
                                }
                                console.log($scope.rowCollection);
                            }).error(function(data) {
                                logger.logError("Please try again later.");
                            });
                        }else{
                            logger.logError("Draft (PDA) Already Exists! for the selected account head ,voyage and port");
                            
                        }
                    } else 
                        logger.logError(estAmountMsg);
                    
                }else{
                    logger.logError("Please select atleast one row!.");
                }
            }else{
                logger.logError("Approved total amount greater than '0'");
            }
        }
        ngDialog.close();
    }
    
    
    $scope.partialApprove =function(rowData){
        console.log($scope.provisionalAllocation)
    };
    
    $scope.addRow = function(otherProvisionalList) {
        var len = otherProvisionalList.length;
        
        var table = {                
                acctHeadCode:'',
                acctHeadName:'',
                disTcAmount:0.0,
                disBcAmount:0.0,
                estTcAmount:0.0,
                estBcAmount:0.0,
                approvedTcAmount:0.0,
                approvedBcAmount:0.0,
                balanceAmount:0.0,
                allocType:false,
                remarks:''
             };
        table.siNo = len+1;
        $scope.provisionalAllocation.otherProvisionalList.push(table);
        
    };

    /**
     * LPO Detail Table - remove Row
     */
    $scope.removeRow = function(otherProvisionalList) {
        $scope.tablerow = [];
        angular.forEach(otherProvisionalList, function(row, index) {
            var check = row.select;
            console.log(index);
            if (check == undefined || check == "") {
                $scope.tablerow.push(row);
            } else {

            }
        });
        $scope.provisionalAllocation.otherProvisionalList = $scope.tablerow;

    };
    $scope.exchangeRateCalcAmount = function(){
        debugger;
        var totalBCAmount=0.0,totalTCAmount=0.0;
        angular.forEach($scope.provisionalAllocation.provisionalList, function(row, index) {
            debugger;
            row.approvedBcAmount=parseFloat( (row.approvedTcAmount/row.exchangeRate).toFixed(2));
            totalBCAmount = totalBCAmount+row.approvedBcAmount;
            totalTCAmount = totalTCAmount+parseFloat(row.approvedTcAmount);          
                
            $scope.setBalanceAmt(row);
        });
        $scope.provisionalAllocation.approvedTcAmtTotal = totalTCAmount.toFixed(2);
        $scope.provisionalAllocation.approvedBcAmtTotal = totalBCAmount.toFixed(2);
    };
    
  /*  $scope.exchangeRateCalcAmountDtl = function(approvedBcAmount,index,row){
        if(row.exchangeRate>0){
            row.approvedBcAmount=parseFloat( (row.approvedTcAmount/row.exchangeRate).toFixed(2));
        }else{
            row.approvedBcAmount=0;
            row.approvedTcAmount=0;
            row.exchangeRate=0;
        }
    };*/
    
    $scope.amountCalculationBCTable= function(approvedBcAmount,index,row){
        debugger;
        //row.exchangeRate = (Math.floor((parseFloat(row.approvedTcAmount)/parseFloat(approvedBcAmount, 10))*100)/100).toFixed(3);
        row.exchangeRate = (((parseFloat(row.approvedTcAmount)/parseFloat(approvedBcAmount, 10))*100)/100).toFixed(3);      
        $scope.calculateTotalAmount($scope.provisionalAllocation.provisionalList);
 
    }

    $scope.amountCalculationexchange = function(exchagerate, index, row) {
        debugger;
        if (row.isDisabled) {
            $scope.amountCalcBctoTc(exchagerate, index, row);
        } else {
            if (exchagerate > 0) {

                if (isNaN(parseFloat(row.approvedTcAmount, 10))) {
                    if (isNaN(parseFloat(row.approvedBcAmount, 10))) {
                        var bcAmt = (isNaN(parseFloat(row.approvedTcAmount, 10)) ? 0 : row.approvedTcAmount) / parseFloat(exchagerate);
                        var tcAmt = (isNaN(parseFloat(row.approvedBcAmount, 10)) ? 0 : row.approvedBcAmount) * parseFloat(exchagerate);

                        row.approvedBcAmount = parseFloat(bcAmt).toFixed(2);
                        row.approvedTcAmount = parseFloat(tcAmt).toFixed(2);
                    } else {
                        var tcAmt = (isNaN(parseFloat(row.approvedBcAmount, 10)) ? 0 : row.approvedBcAmount) * parseFloat(exchagerate);
                        row.approvedTcAmount = parseFloat(tcAmt).toFixed(2);
                    }
                } else {
                    var bcAmt = (isNaN(parseFloat(row.approvedTcAmount, 10)) ? 0 : row.approvedTcAmount) / parseFloat(exchagerate);
                    row.approvedBcAmount = parseFloat(bcAmt).toFixed(2);
                }

               

                $scope.calculateTotalAmount($scope.provisionalAllocation.provisionalList);
            } else {
                row.actualbcAmount = 0;
                $scope.calculateTotalAmount($scope.provisionalAllocation.provisionalList);
            }
        }
    }

    $scope.amountCalcBctoTc = function(exchagerate, index, row) {
        debugger;
        if (exchagerate > 0) {

            if (!isNaN(parseFloat(row.approvedBcAmount, 10))) {

                var tcAmt = (isNaN(parseFloat(row.approvedBcAmount, 10)) ? 0 : row.approvedBcAmount) * parseFloat(exchagerate);
                row.approvedTcAmount = parseFloat(tcAmt).toFixed(2);

            } else {

                row.approvedBcAmount = 0;
                row.approvedTcAmount = 0;
            }
          

            $scope.calculateTotalAmount($scope.provisionalAllocation.provisionalList);
        } else {
            row.approvedTcAmount = 0;
            $scope.calculateTotalAmount($scope.provisionalAllocation.provisionalList);
        }
    }

    
    
    
    
    $scope.amountCalculationBCTableOld= function(approvedBcAmount,index,row){
        debugger;
        // $scope.provisionalAllocation.exchangeRate = Math.floor((parseFloat(row.approvedTcAmount)/parseFloat(bcamount, 10))*100)/100;
        // $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);
         if(approvedBcAmount>0){
             if(row.exchangeRate!=0 && row.exchangeRate!="" && row.estBcAmount>0){
             //    row.approvedTcAmount =($scope.provisionalAllocation.exchangeRate*parseFloat(approvedBcAmount)).toFixed(2);                 
              //   $scope.calculateTotalAmount($scope.provisionalAllocation.provisionalList);
            
             if(approvedBcAmount==0 ||approvedBcAmount==''){
                 row.approvedTcAmount=0;
                 row.approvedBcAmount = 0;
                 row.select=false;
                 $scope.calculateTotalAmount($scope.provisionalAllocation.provisionalList);
             }
             if(row.approvedTcAmount==0 ||row.approvedTcAmount==''){
                 row.approvedTcAmount=0;
                 row.approvedTcAmount = (parseFloat(approvedBcAmount) * row.exchangeRate).toFixed(2);
                 row.select=true;
                 $scope.setBalanceAmt(row);
                 $scope.calculateTotalAmount($scope.provisionalAllocation.provisionalList);
             }
             else{
                 row.approvedTcAmount =(row.exchangeRate*parseFloat(approvedBcAmount)).toFixed(2);
                 row.select=true;
                 $scope.setBalanceAmt(row);
                 $scope.calculateTotalAmount($scope.provisionalAllocation.provisionalList);
             }
             if(row.estBcAmount==0){
                 $scope.calculateTotalAmount($scope.provisionalAllocation.provisionalList);
             //    logger.logError("Estimate amount shold be greater than '0'");
                 row.balanceAmount =0; 
                 row.approvedBcAmount=0;
                 row.approvedTcAmount=0;
                 row.balanceAmount=0;
                 row.balanceToKeptAmount=0;
                 row.select=false;
             }
            /* if(row.estBcAmount>=row.approvedBcAmount){
              //   row.balanceAmount = row.estBcAmount- row.approvedBcAmount;
             }else{
                 $scope.calculateTotalAmount($scope.provisionalAllocation.provisionalList);
                 logger.logError(row.approvedBcAmount +": Approved amount shold be less than or equal to Estimate amount!");
                 row.balanceAmount =0; 
                 row.approvedBcAmount=0;
                 row.approvedTcAmount=0;
             }*/
         }else{
             row.balanceAmount =0; 
             row.approvedBcAmount=0;
             row.approvedTcAmount=0;
             row.balanceAmount=0;
             row.balanceToKeptAmount=0;
             row.select=false;
             if(row.estBcAmount==0){
                 logger.logError("Estimate amount should be greater than '0'");
             }
             $scope.calculateTotalAmount($scope.provisionalAllocation.provisionalList);
         }
    }else{
        row.balanceAmount =0; 
        row.approvedBcAmount=0;
        row.approvedTcAmount=0;
        row.balanceAmount=0;
        row.balanceToKeptAmount=0;
        row.select=false;
        if(row.estBcAmount==0){
            logger.logError("Estimate amount should be greater than '0'");
        }
        $scope.calculateTotalAmount($scope.provisionalAllocation.provisionalList);
         }
     }
     
     //tc to bc amt on detail
    /* $scope.amountCalculationTCTable= function(approvedTcAmount,index,row){
         //row.approvedBcAmount = Math.floor((parseFloat(tcamount, 10) / parseFloat($scope.provisionalAllocation.exchangeRate))*100)/100
         //$scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);
        console.log("amountCalculationTCTable: "+row.estBcAmount);
        debugger;
         
        if((row.exchangeRate!=0 && row.exchangeRate!="") && (row.expenseName.includes("Agency Crc") || row.expenseName.includes("Tally") || row.expenseName.includes("Stevedore") || row.acctHeadCode == "20050002")){
    
            if(approvedTcAmount>0){
                if(row.approvedBcAmount==0 ||row.approvedBcAmount==''){
                    row.approvedBcAmount=0;
                    console.log(approvedTcAmount);
                    console.log(row.exchangeRate);
                    row.approvedBcAmount = (parseFloat(approvedTcAmount)/ row.exchangeRate).toFixed(2);
                    row.select=true;
                    $scope.setBalanceAmt(row);
                    $scope.calculateTotalAmount($scope.provisionalAllocation.provisionalList);
                }else{
                    var bcAmt = (parseFloat(approvedTcAmount) / row.exchangeRate).toFixed(2);
                    row.approvedBcAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
                    row.select=true;
                    $scope.setBalanceAmt(row);
                    $scope.calculateTotalAmount($scope.provisionalAllocation.provisionalList);
                    if(row.estBcAmount>=row.approvedBcAmount){
                        row.balanceAmount = row.estBcAmount- row.approvedBcAmount;
                    }else{
                        row.balanceAmount =0; 
                        row.approvedBcAmount=0;
                        row.approvedTcAmount=0;
                        $scope.calculateTotalAmount($scope.provisionalAllocation.provisionalList);
                        logger.logError(row.approvedBcAmount +": Approved amount shold be less than or equal to Estimate amount!");
                      
                    }
                }
                }else{
                    row.balanceAmount =0; 
                    row.approvedBcAmount=0;
                    row.approvedTcAmount=0;
                    row.balanceAmount=0;
                    row.balanceToKeptAmount=0;
                    row.select=false;
                  //  logger.logError("Estimate amount shold be greater than '0'");
                    $scope.calculateTotalAmount($scope.provisionalAllocation.provisionalList);
                }
        }else if(row.exchangeRate!=0 && row.exchangeRate!="" && row.estBcAmount>0  || ($scope.provisionalAllocation.companyCode=="C0003" && row.acctHeadCode == "10120001") || ($scope.provisionalAllocation.companyCode=="C0003" && row.acctHeadCode == "20050002") || $scope.provisionalAllocation.companyCode=="C0003"){
             if(approvedTcAmount>0){
             if(row.approvedBcAmount==0 ||row.approvedBcAmount==''){
                 row.approvedBcAmount=0;
                 console.log(approvedTcAmount);
                 console.log(row.exchangeRate);
                 row.approvedBcAmount = (parseFloat(approvedTcAmount)/ row.exchangeRate).toFixed(2);
                 row.select=true;
                 $scope.setBalanceAmt(row);
                 $scope.calculateTotalAmount($scope.provisionalAllocation.provisionalList);
             }else{
                 var bcAmt = (parseFloat(approvedTcAmount) / row.exchangeRate).toFixed(2);
                 row.approvedBcAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
                 row.select=true;
                 $scope.setBalanceAmt(row);
                 $scope.calculateTotalAmount($scope.provisionalAllocation.provisionalList);
                 if(row.estBcAmount>=row.approvedBcAmount){
                     row.balanceAmount = row.estBcAmount- row.approvedBcAmount;
                 }else{
                     row.balanceAmount =0; 
                     row.approvedBcAmount=0;
                     row.approvedTcAmount=0;
                     $scope.calculateTotalAmount($scope.provisionalAllocation.provisionalList);
                     logger.logError(row.approvedBcAmount +": Approved amount shold be less than or equal to Estimate amount!");
                   
                 }
             }
             }else{
                 row.balanceAmount =0; 
                 row.approvedBcAmount=0;
                 row.approvedTcAmount=0;
                 row.balanceAmount=0;
                 row.balanceToKeptAmount=0;
                 row.select=false;
               //  logger.logError("Estimate amount shold be greater than '0'");
                 $scope.calculateTotalAmount($scope.provisionalAllocation.provisionalList);
             }
         }
         
         
     else{
         row.balanceAmount =0; 
         row.approvedBcAmount=0;
         row.approvedTcAmount=0;
         row.balanceAmount=0;
         row.balanceToKeptAmount=0;
         row.select=false;
       //  logger.logError("Estimate amount shold be greater than '0'");
         $scope.calculateTotalAmount($scope.provisionalAllocation.provisionalList);
     }
 }
         else{
             row.balanceAmount =0; 
             row.approvedBcAmount=0;
             row.approvedTcAmount=0;
             row.balanceAmount=0;
             row.balanceToKeptAmount=0;
             row.select=false;
             if(row.estBcAmount==0){
                 logger.logError("Estimate amount should be greater than '0'");
             }
             $scope.calculateTotalAmount($scope.provisionalAllocation.provisionalList);
         }
     }*/
     
     //tc to bc amt on detail
     $scope.amountCalculationTCTable= function(approvedTcAmount,index,row){
        console.log("amountCalculationTCTable: "+row.estBcAmount);
        debugger;
         
        if(row.exchangeRate!=0 && row.exchangeRate!=""){
    
            if(approvedTcAmount>0){
                if(row.approvedBcAmount==0 ||row.approvedBcAmount==''){
                    row.approvedBcAmount=0;
                    console.log(approvedTcAmount);
                    console.log(row.exchangeRate);
                    row.approvedBcAmount = (parseFloat(approvedTcAmount)/ row.exchangeRate).toFixed(2);
                    row.select=true;
                    $scope.setBalanceAmt(row);
                    $scope.calculateTotalAmount($scope.provisionalAllocation.provisionalList);
                }else{
                    var bcAmt = (parseFloat(approvedTcAmount) / row.exchangeRate).toFixed(2);
                    row.approvedBcAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
                    row.select=true;
                    $scope.setBalanceAmt(row);
                    $scope.calculateTotalAmount($scope.provisionalAllocation.provisionalList);
                }
                }else{
                    row.balanceAmount =0; 
                    row.approvedBcAmount=0;
                    row.approvedTcAmount=0;
                    row.balanceAmount=0;
                    row.balanceToKeptAmount=0;
                    row.select=false;
                    $scope.calculateTotalAmount($scope.provisionalAllocation.provisionalList);
                }
        }else{
             row.balanceAmount =0; 
             row.approvedBcAmount=0;
             row.approvedTcAmount=0;
             row.balanceAmount=0;
             row.balanceToKeptAmount=0;
             row.select=false;
             $scope.calculateTotalAmount($scope.provisionalAllocation.provisionalList);
         }
     }
     
     $scope.calculateTotalAmount = function(provisionalList){
         var totalBCAmount=0.0,totalTCAmount=0.0;
         angular.forEach(provisionalList, function(row, index) {
             totalBCAmount = totalBCAmount+parseFloat(row.approvedBcAmount);
             totalTCAmount = totalTCAmount+parseFloat(row.approvedTcAmount);
             
         });
         $scope.provisionalAllocation.approvedTcAmtTotal = totalTCAmount.toFixed(2);
         $scope.provisionalAllocation.approvedBcAmtTotal = totalBCAmount.toFixed(2);
     };
     
     $scope.calculateBalanceTotalAmount = function(purchanceInvoiceDetail){
         var balanceAmount=0.0;
         angular.forEach(purchanceInvoiceDetail, function(row, index) {
             balanceAmount = balanceAmount+parseFloat($scope.checkIsNaN(row.balanceAmount));
         });
         $scope.balanceTotalAmount = balanceAmount.toFixed(2);
        
     };
     $scope.checkIsNaN = function(value){
         if(isNaN(value))
             value = 0
             
         return value;
     }
    
    
    $scope.totalCalc = function() {
        
        var    disTcAmountTotal=0.0, disBcAmountTotal=0.0,estBcAmountTotal=0.0,approvedAmtTotal=0.0;
        angular.forEach($scope.provisionalAllocation.provisionalList, function(row, index) {
            var disTcAmount=0,disBcAmount=0,estBcAmt=0,approvedAmt=0;
            if(isNaN(row.disTcAmount)){
                disTcAmount=0;
            }else{
                disTcAmount=row.disTcAmount;
            }
            
            if(isNaN(row.disBcAmount)){
                disBcAmount=0;
            }else{
                disBcAmount=row.disBcAmount;
            }
            if(isNaN(row.estBcAmount)){
                estBcAmt=0;
            }else{
                estBcAmt=row.estBcAmount;
            }
            if(isNaN(row.approvedBcAmount)){
                approvedAmt=0;
            }else{
                approvedAmt=row.approvedBcAmount;
            }
           
            disTcAmountTotal = disTcAmountTotal+parseFloat(disTcAmount);
            disBcAmountTotal = disBcAmountTotal+parseFloat(disBcAmount);
            estBcAmountTotal = estBcAmountTotal+parseFloat(estBcAmt);
            approvedAmtTotal = approvedAmtTotal+parseFloat(approvedAmt);
        });
        angular.forEach($scope.provisionalAllocation.otherProvisionalList, function(row, index) {
            var disTcAmount=0,disBcAmount=0,estBcAmt=0;
            if(isNaN(row.disTcAmount)){
                disTcAmount=0;
            }else{
                disTcAmount=row.disTcAmount;
            }
            
            if(isNaN(row.disBcAmount)){
                disBcAmount=0;
            }else{
                disBcAmount=row.disBcAmount;
            }
            if(isNaN(row.estBcAmount)){
                estBcAmt=0;
            }else{
                estBcAmt=row.estBcAmount;
            }
            
            disTcAmountTotal = disTcAmountTotal+parseFloat(disTcAmount);
            disBcAmountTotal = disBcAmountTotal+parseFloat(disBcAmount);
            estBcAmountTotal = estBcAmountTotal+parseFloat(estBcAmt);
        });
        $scope.provisionalAllocation.disTcAmountTotal = disTcAmountTotal.toFixed(2);
        $scope.provisionalAllocation.disBcAmountTotal = disBcAmountTotal.toFixed(2);
        $scope.provisionalAllocation.estBcAmountTotal = estBcAmountTotal.toFixed(2);
        $scope.provisionalAllocation.approvedAmtTotal = approvedAmtTotal.toFixed(2);
    }
    
   // ADDED BY SUNDAR
    
    $rootScope.uploadFile = function(element) {
        $scope.excelfile = element.files[0];
    }
    
    
    $scope.files=[];
    $scope.adduploadfiles = function() {
        var obj = []

        if ($scope.checkundefined($scope.excelfile)) {
            logger.logError("Please select the file");
        } else {
            
            //special character with file name changes //
            
            var blob = $scope.excelfile.slice(0, $scope.excelfile.size, ''); 
            $scope.excelfile = new File([blob], $scope.excelfile.name.replaceAll("#","_"), {type: ''});
            console.log($scope.excelfile);
            
            if($scope.provisionalAllocation.files==null){
                $scope.provisionalAllocation.files = [];
            }
            
            obj = $filter('filter')($scope.provisionalAllocation.files, {
                filename : $scope.excelfile.name
            }, true);
        }

        if (obj != undefined && obj.length > 0) {
            logger.logError($scope.excelfile.name + " same file already added");
        } else {
            $scope.files.push($scope.excelfile);
            $scope.provisionalAllocation.files.push({
                filename : $scope.excelfile.name,
                filepath : '',
                piaNo : ''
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

        angular.forEach($scope.provisionalAllocation.files, function(row, index) {
            if (filename != row.filename) {
                $scope.tempfilename.push(row);
            }

        });
        $scope.files = $scope.tempfiles;
        $scope.provisionalAllocation.files = $scope.tempfilename;

    }
    
    
    $scope.checkundefined = function(value) {
        var invalid = false;
        if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
            invalid = true;
        }
        return invalid;

    }
    
    // END
    
});


app.controller('disAllocTableCtrl', function($scope,$http, $filter,logger){
    $scope.$watch('provisionalAllocation.provisionalList[trIndex].acctHeadCode', function(newValue, oldValue) {   
        if ((newValue != ''|| newValue != null) &&  newValue != undefined) {
            $scope.provisionalAllocation.acctHeadCode= $scope.provisionalAllocation.provisionalList[$scope.$index].acctHeadCode;
               $http.post('app/disbursementinvoice/getDisbEstAmountOthers', $scope.provisionalAllocation).success(function(result) {
                   $scope.provisionalAllocation.provisionalList[$scope.$index].estBcAmount = result;
               }).error(function(data) {
                   logger.logError("Please try again later.");
               });
        }
              
    });
});

app.controller('paTableCtrl', function($scope,$http, $filter,logger){
    $scope.$watch('provisionalAllocation.otherProvisionalList[trIndex].accountHeadCode', function(newValue, oldValue) {      
        if (newValue != '' && newValue != undefined) {
            /*console.log("acct head code="+newValue);
                if(newValue == '10080001'){
                    $http.get('app/commonUtility/getSubAccountCodeListTradeDebtors').success(function(datas) {
                        debugger;
                        $scope.lpoData.lpoDetail[$scope.$index].subAccountCodeList = datas;
                        $scope.lpoData.lpoDetail[$scope.$index].isSubAccountCode =true;
                        }).error(function(datas) {
                    });
                }else if(newValue == '20010001'){
                    $http.get('app/commonUtility/getSubAccountCodeListTradeCreditors').success(function(datas) {
                        $scope.lpoData.lpoDetail[$scope.$index].subAccountCodeList = datas;
                        $scope.lpoData.lpoDetail[$scope.$index].isSubAccountCode=true;
                        }).error(function(datas) {
                    });   
                }else if(newValue == '10070001'){
                    $http.get('app/commonUtility/getStaffListForAdvances').success(function(datas) {
                        $scope.lpoData.lpoDetail[$scope.$index].subAccountCodeList = datas;
                        $scope.lpoData.lpoDetail[$scope.$index].isSubAccountCode=true;
                        }).error(function(datas) {
                    });   
                }else{
                    $scope.lpoData.lpoDetail[$scope.$index].isSubAccountCode=false;
                }
            
              
         
        }else{
            $scope.lpoData.lpoDetail[$scope.$index].subAccountCodeList = [];
        }*/
        /*$scope.$watch('provisionalAllocation.otherProvisionalList[trIndex].currency', function(newValue, oldValue) {
            if (newValue != '' && newValue != undefined) {
                // get exchange rate for currency
                $http.get('app/commonUtility/getExchangeRate?currencyCode='+newValue).success(function(data) {
                    $scope.provisionalAllocation.otherProvisionalList[$scope.$index].exchangeRate=data;
                }).error(function(data) {
                });
                
            }
        });*/
        }
    });
});

app.controller('provisionalAllocRejectCtrl', function($scope, provisionalAllocation, $http, ngDialog, logger, $injector, sharedProperties, toaster, $rootScope){
    
    $scope.cancelPopup=function(){
        ngDialog.close();
    }
    
    $scope.reject={
        cc:'',
        remarks:''
    }
    
    function validateEmails(string) {
        var regex = /^([\w-\.]+@([\w-]+\.)+[\w-]{2,4})?$/;
        var result = string.replace(/\s/g, "").split(/,|;/);        
        for(var i = 0;i < result.length;i++) {
            if(!regex.test(result[i])) {
                return false;
            }
        }       
        return true;
    }
    
    $scope.updatePopup=function(){
        if($scope.reject.remarks!="" && $scope.reject.remarks!=undefined){
            var emailValidate = validateEmails($scope.reject.cc);
            if(emailValidate){
                provisionalAllocation.cc=$scope.reject.cc;
                provisionalAllocation.remarks=$scope.reject.remarks;
                $http.post('app/disbursementinvoice/rejectDisAllocation', provisionalAllocation).success(function(result) {
                    if(result.success){
                        logger.logSuccess("Rejected Successfully..");
                        $scope.back();
                        $scope.cancelPopup();
                    }else{
                        logger.logError("Unable to Reject");
                    }
                }).error(function(data) {
                    logger.logError("Please try again later.");
                });
            }else{
                logger.logError("Please enter the valid email ids with comma separated");
            }
        }else{
            logger.logError("Please enter remarks");
        }
    }
    
});

app.controller('provisionalAccPopCtrl', function($scope, provisionalAllocation1, $http, ngDialog, logger,toaster, $rootScope,$filter){
    debugger
    $scope.cancelPopup1=function(){
        ngDialog.close();
    }
    $scope.provisionalAllocation1=provisionalAllocation1;
    /*$scope.popList={
        cc:'',
        remarks:''
    }*/
   /* $scope.provisionalAllocation1 = {
            agentCode:'',
            agentName:'',
            approveType:'',
            monthOfYear:'',
            disDate:'',
            currency:'',
            acctHeadCode:'',
            companyCode:'',
            exchangeRate:0,
            disTcAmountTotal:0.0,
            disBcAmountTotal:0.0,
            estBcAmountTotal:0.0,
            approvedTcAmtTotal:0.0,
            approvedBcAmtTotal:0.0,
            provisionalList1:[],
           
        }
    */
    function validateEmails(string) {
        var regex = /^([\w-\.]+@([\w-]+\.)+[\w-]{2,4})?$/;
        var result = string.replace(/\s/g, "").split(/,|;/);        
        for(var i = 0;i < result.length;i++) {
            if(!regex.test(result[i])) {
                return false;
            }
        }       
        return true;
    }
    
    /*$scope.updatePopup1=function(){
        if($scope.reject.remarks!="" && $scope.reject.remarks!=undefined){
            var emailValidate = validateEmails($scope.reject.cc);
            if(emailValidate){
                provisionalAllocation.cc=$scope.reject.cc;
                provisionalAllocation.remarks=$scope.reject.remarks;
                $http.post('app/disbursementinvoice/rejectDisAllocation', provisionalAllocation).success(function(result) {
                    if(result.success){
                        logger.logSuccess("Rejected Successfully..");
                        $scope.back();
                        $scope.cancelPopup1();
                    }else{
                        logger.logError("Unable to Reject");
                    }
                }).error(function(data) {
                    logger.logError("Please try again later.");
                });
            }else{
                logger.logError("Please enter the valid email ids with comma separated");
            }
        }else{
            logger.logError("Please enter remarks");
        }
    }*/
    
});


app.controller('DisbursementAccountingEstimateSplitCtrl', function($scope, $http, ngDialog, logger,toaster, $rootScope,$filter){
    
    debugger

    $scope.seldel = function(calculateEstPopup,selectAll){
        
        angular.forEach(calculateEstPopup, function(row,index) { 
            
            if(row.status!='Approved'){
                
                if(selectAll){
                    
                    row.select=true; 
                }else{
                    row.select=false; 
                }
                
            }else{
                row.select=false; 
            }
            
        });
        }
    
});
