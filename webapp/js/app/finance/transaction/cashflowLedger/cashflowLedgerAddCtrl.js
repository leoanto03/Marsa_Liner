'use strict';
app.controller('cashflowLedgerAddCtrl', function($scope, $rootScope, $http, $location, logger,utilsService,$state,sharedProperties,$window,validationService,toaster,$stateParams,$filter) {
    
    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.edit = true;
    $scope.checkOpen = false;
    
    //model
    $scope.cashflowLedgermodel ={
            date : '',
            vendorCode : '',
            expenseCode : '',
            amountKsh : '',
            amountUsd :'',
            exchangeRate : '',
            paymode:'',
            checkNo:'',
            currencyCode :'',
            companyCode :'',
            voucherNo :''           
            
    };
    
    $scope.paymodeList = [ {id:"0",text:"Bank"},
             {id:"1",text:"Cash"},
             {id:"2",text:"Cheque"}];
    
    
    $scope.$watch('cashflowLedgermodel.paymode', function(newValue, oldValue) {
        if (newValue != undefined && newValue != null && newValue != '') {
            if(newValue == '2'){
                $scope.checkOpen = true;                
            }else if(newValue == '0'){
//              Bank Payment
                $scope.checkOpen = false;
                $scope.cashflowLedgermodel.checkNo ='';
            }else if(newValue == '1'){
//              Cash Payment
                $scope.checkOpen = false;
                $scope.cashflowLedgermodel.checkNo ='';
            }
        }
    })
    
    var today = new Date();
    var dd = today.getDate();
    var mm = today.getMonth() + 1; // January is 0!
    var yyyy = today.getFullYear();

    if (dd < 10) {
        dd = '0' + dd;
    }
    if (mm < 10) {
        mm = '0' + mm;
    }
    $('#dependentDob').datetimepicker({
        format : 'DD/MM/YYYY'
    })
    var today = dd + '/' + mm + '/' + yyyy;
    $scope.cashflowLedgermodel.date = today;
    $scope.currenttodayDate = today;
    
 
    
   
 
    $scope.reset = function() {
        if ($scope.edit == true) {
            $scope.cashflowLedgermodel.date = '';
            $scope.cashflowLedgermodel.vendorCode = '';
            $scope.cashflowLedgermodel.expenseCode = '';
            $scope.cashflowLedgermodel.amountKsh = '';
            $scope.cashflowLedgermodel.amountUsd = '';
            $scope.cashflowLedgermodel.exchangeRate = '';
            $scope.cashflowLedgermodel.paymode = '';
            $scope.cashflowLedgermodel.checkNo = '';
                        
        } else {     
            $scope.cashflowLedgermodel.date = '';
            $scope.cashflowLedgermodel.vendorCode = '';
            $scope.cashflowLedgermodel.expenseCode = '';
            $scope.cashflowLedgermodel.amountKsh = '';
            $scope.cashflowLedgermodel.amountUsd = '';
            $scope.cashflowLedgermodel.exchangeRate = '';
            $scope.cashflowLedgermodel.paymode = '';
            $scope.cashflowLedgermodel.checkNo = '';
            $scope.cashflowLedgermodel.companyCode = '';
            $scope.cashflowLedgermodel.currencyCode = '';
            
             var editid = $location.search().rowid;    
                var test = parseInt(editid);
                     $http.post('app/cashflowledger/edit',test).success(function(result) {
                            console.log(result);
                            $scope.cashflowLedgermodel = result;  
                             $scope.cashflowLedgermodel.date = result.legderDate;
                            
                            
                        });     
                     
                     
        }
    };
    
   //selectivity for Supplier and BP List
    $scope.localtionList=[];
    $scope.paymentList  =[];
    $scope.test1=function(){
        
 
        $http.get('app/cashflowledger/paymentList').success(function(datas) {
         
            $scope.paymentList = datas.paymentList;
            }).error(function(datas) {
                $scope.paymentList = [];
        });
        
        $http.get('app/cashflowledger/supplier').success(function(datas) {
            
            $scope.localtionList = datas.selectivitybean1;
          
            }).error(function(datas) {
                $scope.localtionList = [];
        });
        
        
    }
    $scope.test1();  
    
    
    //get expenseList save and get list
    $scope.expenseList=[];
    $scope.test2=function(){
        $http.get('app/cashflowledger/expenseType').success(function(datas) {
            console.log(datas);
            $scope.expenseList = datas.listString;  
        }).error(function(data) {
            logger.logError("Unable to fetch");
        });
        
     
    }
    $scope.test2();  
    
    
    //get company list
    $scope.test3=function(){
    var formId ='F3575';
    
    $http.get('app/usermaster/getCompanyList?formCode='+formId).success(function(datas) {
        debugger;
        $scope.tempCompanyList = datas;
        $scope.companyList = datas;
        var foundItemDest = $filter('filter')($scope.companyList, { baseCompany:  1 })[0];
        $scope.cashflowLedgermodel.companyCode = foundItemDest.id;
        }).error(function(datas) {
    });
    
    }
    $scope.test3();  
   
    
   
    //cancel
    $scope.cancel = function(){
        $state.go("app.finance.transaction.cashflowLedger.list");
    };
    
    //save and update
    $scope.validate = function(cashflowLedgerForm) {
        if (new validationService().checkFormValidity(cashflowLedgerForm)) {
            if($scope.edit){
                
                $scope.save($scope.cashflowLedgermodel,cashflowLedgerForm);
            }else{              
                $scope.update($scope.cashflowLedgermodel,cashflowLedgerForm);
            }
        } else {
            toaster.pop('error', "Please fill the required fields",
                    logger.getErrorHtmlNew(stateMasterForm.$validationSummary),5000, 'trustedHtml');
        }
    };
    
    //save
    $scope.save = function(cashflowLedgermodel,cashflowLedgerForm) {
         $http.post('app/cashflowledger/save', $scope.cashflowLedgermodel).success(function(result) {       
            
             if (result == 1) {
                 logger.logSuccess("Saved Successfully!");
                 $state.go("app.finance.transaction.cashflowLedger.list");
             } else {
                 logger.logError("Not Saved");
             }             
         });     
    };
    
    //update
    $scope.update = function(cashflowLedgermodel,cashflowLedgerForm) {
     $http.post('app/cashflowledger/update', $scope.cashflowLedgermodel).success(function(result) {     
         
            if (result == 1) {
                logger.logSuccess("Update Successfully!");
                $state.go("app.finance.transaction.cashflowLedger.list");
            } else {
                logger.logError("Error in Update");
            }             
        });        
   }; 
    
    
    //edit
    var editid = $location.search().rowid;    
    var test = parseInt(editid);
    if(test){
        debugger
        $scope.edit = false;
         $http.post('app/cashflowledger/edit',test).success(function(result) {
                console.log(result);
                $scope.cashflowLedgermodel = result;  
                 $scope.cashflowLedgermodel.date = result.legderDate;
                
            });     
    }
    
    //currentDate    
    $scope.$watch('cashflowLedgermodel.date', function(newValue, oldValue) {
        if (newValue != undefined && newValue != null && newValue != '') {
     
                var toDate = newValue;
                toDate = toDate.split("/");
                toDate = new Date(toDate[2], toDate[1] - 1, toDate[0]);
                var currentDate = $scope.currenttodayDate;
                currentDate = currentDate.split("/");
                currentDate = new Date(currentDate[2], currentDate[1] - 1, currentDate[0]);
                if(toDate >  currentDate){
            logger.logError("Date Cannot be greater than Current Date");
        }
           
                }
    })
    
    //get amount and date
   /* $scope.$watch('cashflowLedgermodel.vendorCode', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            
            var foundItemDest = $filter('filter')($scope.localtionList, newValue)[0];
            var supId = foundItemDest.company;
            
            var voucherNo  = $scope.cashflowLedgermodel.voucherNo;
        $http.get('app/cashflowledger/getPaymentDtlsSupplier?supplierCode=' + supId + '&voucherNo=' + voucherNo).success(function(datas) {            
                                
            if(datas.supplierListdp1.length > 0){
                $scope.cashflowLedgermodel.date = datas.supplierListdp1[0].date;
                $scope.cashflowLedgermodel.amountUsd = datas.supplierListdp1[0].amountUsd;
            }else{
                $scope.cashflowLedgermodel.date = '';
                $scope.cashflowLedgermodel.amountUsd = '';  
            }
                    
                    
                    
        }).error(function(datas) {
            logger.logError("Error Please Try Again");
        });
    }else{
        $scope.paymentDtls = [];
        $scope.cashflowLedgermodel.date = '';
        $scope.cashflowLedgermodel.id = '';
    }
  });*/
    
    $scope.$watch('cashflowLedgermodel.voucherNo', function(newValue, oldValue) {
         if (newValue != '' && newValue != undefined) {
             $http.post('app/cashflowledger/getPaymentDtls', newValue).success(function(datas) {
                 debugger;
                 
                   
                 if(datas.supplierListdp[0].amountUsd !='' && datas.supplierListdp[0].amountUsd != null ){
                     $scope.cashflowLedgermodel.date = datas.supplierListdp[0].date;                   
                     $scope.cashflowLedgermodel.amountUsd = datas.supplierListdp[0].amountUsd;
                   
                   }
                  /* else if(datas.vouchervalue !='' && datas.vouchervalue != null ){
                       
                       $scope.cashflowLedgermodel.date = $scope.localtionList[0].date;                      
                       $scope.cashflowLedgermodel.amountUsd=$scope.localtionList[0].amountUsd;
                       
                       
                   }*/
             }).error(function(datas) {
                 logger.logError("Error Please Try Again");
             });
         }else{
             $scope.paymentDtls = [];
             $scope.cashflowLedgermodel.date = '';
             $scope.cashflowLedgermodel.id = '';
         }
       });
    
    /* $http.get('app/exchangerate/getCurrencyList').success(function(datas) {
        
        $scope.currencyList = datas.currencyList;
        }).error(function(datas) {
            $scope.currencyList = [];
    });*/
    
    
   
        
    
});



