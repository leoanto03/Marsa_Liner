'use strict';

app.controller('ContraEntryCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, sharedProperties, $state) {
    
    $scope.pageCounters = [14, 16, 17, 18, 150, 500, 1000 ];

    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.initial = {}; 
    $scope.isAdd = true; 
    $scope.cncode='';
    $scope.objContraBean = {
            contraNo :'',
            contraDate :'',
            payerName :'',
            payerCode :'',
            company:'',
           
         };
    $scope.objbtn=false;
   
  
    $scope.getContraEntryList = function() {
       
        $http.get('app/cashbankreceipt/getContraEntryList').success(function(data) {
           if (data.success == true && !utilsService.isUndefinedOrNull(data.lContraList)) {
               debugger;
                $scope.rowCollection = $scope.rowCollection.concat(data.lContraList);
            }else{
                logger.logError("No Data found");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };

    $scope.getContraEntryList();
    
    
    $scope.search = function() {
        var code=$scope.cncode;
        
        if(code == undefined || code == ''){
	logger.logError("Please Select 	Contra Code");
} else {

        $http.get('app/cashbankreceipt/getContraEntrySearchList?contraNo='+code).success(function(data) {
           if (data.success == true && !utilsService.isUndefinedOrNull(data.lContraList)) {
               debugger;
                $scope.rowCollection = data.lContraList;
            }else{
                logger.logError("No Data found");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        }
    };
    
    $scope.viewall = function() {
       
        $http.get('app/cashbankreceipt/getContraEntryViewList').success(function(data) {
           if (data.success == true && !utilsService.isUndefinedOrNull(data.lContraList)) {
               debugger;
                $scope.rowCollection = data.lContraList;
            }else{
                logger.logError("No Data found");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };

   
    
    
    $('#cncode').selectivity({
        ajax : {
            url : 'app/cashbankreceipt/getCnCode',
            dataType : 'json',
            minimumInputLength : 3,
            maximumInputLength : 10,
            quietMillis : 250,

            params : function(term, offset) {
                if (!isNaN(Number(term)) || term.length <= 20) {
                    return {
                        cncode : term,
                        page : 1 + Math.floor(offset / 30)
                    };
                } else {

                }

            },
            processItem : function(item) {
                return {
                    id : item.id,
                    text : item.text                  
                };
            },
           
            results : function(data, offset) {
                return {
                    results : data.lBean,
                    more :  (offset + data.lBean.length > data.total_count)
                   
                };
            }
        },
        allowClear : true,
        placeholder : ' ',
        showSearchInputInDropdown : false,
        templates : {
            resultItem : function(item) {
                return ('<div class="selectivity-result-item"  data-item-id="' + item.id + '">' + '<l>' + escape(item.text) + '</l>' + '</div>');
            }
        }
    });

    $('#cncode').on('selectivity-selected', function(obj) {
        $scope.cncode = obj.id;
    });
    $('#cncode').find(':text').blur(function() {
        var value = $(this).val();
        if (!angular.isDefined(value)) {
            $scope.crcode = '';
        }
    });

    //** ********Add,Edit and Delete******** *//*
  $scope.add = function() {
      $scope.isAdd  = true;
      $location.path("/transaction/contraEntry/contraEntryAdd");
      
  };
 
  
 // Redirecting Page For View Functionality
    $scope.view = function(voucherNo,index) {
        $scope.isAdd  = false;
        $location.path("/transaction/contraEntry/contraEntryView/"+voucherNo);
    };
    
    $scope.exportExcelBean = {
            frmDate : '',
            toDate : ''
        }

    $scope.excel=function(){
           console.log("rowCollection");
           console.log($scope.excelBean);
           
            if($scope.exportExcelBean.frmDate == undefined || $scope.exportExcelBean.frmDate == ''){
	logger.logError("Please Select From Date");
} else if($scope.exportExcelBean.toDate == undefined || $scope.exportExcelBean.toDate == ''){
	logger.logError("Please Select To Date");
}else{
          
                                 $http.post("app/cashbankreceipt/generateExcelContra", $scope.exportExcelBean).success(function(response) {
                                $('#exportXl').append('<a id="tbExcelExport" stype="display:none" href="filePath/Contra.xls" download="Contra.xls"></a>');
                                         $("#tbExcelExport").bind('click', function() {
                                         });
                                         $('#tbExcelExport').simulateClick('click');
                         
                                  }).error(function(result) {
                                      logger.logError("Error Please Try Again");
                                  });
                                                $.fn.simulateClick = function() {   return this.each(function() {
                                              if ('createEvent' in document) {
                                                  var doc = this.ownerDocument, evt = doc.createEvent('MouseEvents');
                                                  evt.initMouseEvent('click', true, true, doc.defaultView, 1, 0, 0, 0, 0, false, false, false, false, 0, null);
                                                   this.dispatchEvent(evt);
                                               } else {
                                                  this.click(); // IE
                                              }
                                          });
                                      }

                                 
                 
             }
             }
});


app.controller('ContraEntryAddCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, sharedProperties, $state,$filter) {

    $scope.invoiceAllocation={
            receiptCode:'',
            customerCode:'',
            balanceAmount:'',
            accountCode : '',
            company : '',
                invcompanyCode : ''
    }
    $scope.viewDisable=false;
    $scope.payerDisputedRevenue =0.0;
    
    $scope.getDropdownValues = function(){
        debugger;
        $http.get('app/commonUtility/getSubAccountCodeListTradeDebtorsCR').success(function(datas) {
            $scope.customerList = datas;
            }).error(function(datas) {
        });

    }
    
    $scope.getDropdownValues();
    
    
    $scope.accountList = [];

    $scope.getAccountsList = function() {
        var data = {};
        data["id"] = "80000001";
        data["text"] = "80000001 - EXCHANGE LOSS";
        $scope.accountList.push(data);

        data = {};
        data["id"] = "70000002";
        data["text"] = "70000002 - EXCHANGE GAIN";
        $scope.accountList.push(data);
        
        data = {};
        data["id"] = "60170001";
        data["text"] = "60170001 - BANK CHARGES";
        $scope.accountList.push(data);

        data = {};
        data["id"] = "20020006";
        data["text"] = "20020006 - DISPUTED REVENUE";
        $scope.accountList.push(data);
       
        

    }

    $scope.getAccountsList();
    
  
    $http.get('app/usermaster/getCompanyList?formCode=' + 'F0379').success(function(datas) {
        $scope.companyList = datas;
        console.log("Kathir Check Data")
        console.log(datas);
        var foundItemDest = $filter('filter')($scope.companyList, { baseCompany:  1 })[0];
        $scope.invoiceAllocation.company=foundItemDest.id;
        }).error(function(datas) {
    });   
    
 /*   if($scope.invoiceAllocation.customerCode == ""  || $scope.invoiceAllocation.customerCode== undefined){
        //logger.logError("Please Select Payer");
    }else{

    }*/
    
    $scope.$watch('invoiceAllocation.company', function(newValue, oldValue) {
     

        if (newValue != '' && newValue != undefined) {
           // $scope.invoiceAllocation.customerCode = '';
            $scope.invoiceAllocation.invcompanyCode = newValue;
        }
    });
    
    $scope.$watch('invoiceAllocation.customerCode', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
        
            $http.get('app/cashbankreceipt/getIAReceiptList?customerCode='+$scope.invoiceAllocation.customerCode + '&companyCode=' +  $scope.invoiceAllocation.company).success(function(datas) {
        debugger;
        $scope.receiptList = datas.lReceiptList;
        $scope.pendingInvoices = datas.lPendingInvoice;
        $scope.rowCollection = datas.lPendingInvoice;
        }).error(function(datas) {
    });
      
        }
    });
    
    $scope.$watch('invoiceAllocation.invcompanyCode', function(newValue, oldValue) {
     
        if (newValue != '' && newValue != undefined) {
            if ($scope.invoiceAllocation.company != '' && $scope.invoiceAllocation.company != undefined) {
                $http.get('app/cashbankreceipt/getIAReceiptList?customerCode=' + $scope.invoiceAllocation.customerCode + '&companyCode=' + $scope.invoiceAllocation.invcompanyCode).success(function(datas) {
                    debugger;
                    $scope.receiptList = datas.lReceiptList;
                    $scope.pendingInvoices = datas.lPendingInvoice;
                    $scope.rowCollection = datas.lPendingInvoice;
                }).error(function(datas) {
                });
            } else {
                $scope.invoiceAllocation.customerCode = ''
                logger.logError("Please select Company and payer first!..");
            }
        }
    });
    
    /**
     * AED local amount for a Contra Entry / set-off row, for ANY transaction currency.
     *  - When the transaction currency IS AED, local == TC exactly (TC is already the AED
     *    amount), so the TC and Local-AED columns always agree.
     *  - Otherwise local AED = the BC amount being set off x the fixed AED peg 3.6725.
     * Uses the literal 3.6725 (NOT a server-fetched rate), matching every other money page.
     */
    $scope.ceLocalAmtAed = function(tcVal, bcVal, currency) {
        var tc = parseFloat(tcVal);
        if (String(currency).toUpperCase().indexOf('AED') >= 0 && !isNaN(tc) && tc != 0) {
            return parseFloat(tc.toFixed(2));
        }
        var bc = parseFloat(bcVal);
        return parseFloat(((isNaN(bc) ? 0 : bc) * 3.6725).toFixed(2));
    };

    $scope.calculateBCAmountForIA =function(rowData){
        debugger;
        // Cap TC to 2 decimals (covers paste of a 3+ decimal value). Typing up to
        // 2 decimals is left untouched so this doesn't fight the cursor on keyup.
        var tcStr = String(rowData.paidTCAmount);
        var dotIdx = tcStr.indexOf('.');
        if (dotIdx >= 0 && tcStr.length - dotIdx - 1 > 2) {
            rowData.paidTCAmount = parseFloat(rowData.paidTCAmount).toFixed(2);
        }
        rowData.paidBCAmount=(parseFloat(rowData.paidTCAmount)/parseFloat(rowData.exchangeRate)).toFixed(2);
        // TC is the entered source -> set Local AED from it directly (3.6725).
        rowData.localAmount = $scope.ceLocalAmtAed(rowData.paidTCAmount, rowData.paidBCAmount, rowData.currencyCode);
        $scope.calculateTotalAmountForIA();
    }

    $scope.calculateTCAmountForIA =function(rowData){
        debugger;
       rowData.paidTCAmount =(parseFloat(rowData.paidBCAmount)*parseFloat(rowData.exchangeRate)).toFixed(2);
       // BC is the entered source -> set Local AED from it directly (3.6725).
       rowData.localAmount = $scope.ceLocalAmtAed(rowData.paidTCAmount, rowData.paidBCAmount, rowData.currencyCode);
       $scope.calculateTotalAmountForIA();
    }
    
    $scope.cancel = function() {
        $state.go("app.finance.transaction.contraEntry");
    }
    
    $scope.calculateTotalAmountForIA =function(){
        debugger;
        $scope.totalBCAmount=0.0;
        $scope.totalTCAmount=0.0;
        angular.forEach($scope.displayedCollection, function(row, index) {
            var check =row.select;
            if (check ==true) {
                console.log(row);
                $scope.totalBCAmount=parseFloat($scope.totalBCAmount)+parseFloat(row.paidBCAmount);
                $scope.totalTCAmount=parseFloat($scope.totalTCAmount)+parseFloat(row.paidTCAmount);
            }else{
                
            }
        });
        $scope.totalBCAmount =($scope.totalBCAmount -$scope.payerDisputedRevenue).toFixed(2)
       // $scope.totalBCAmount=$scope.totalBCAmount.toFixed(2);
        $scope.totalTCAmount=$scope.totalTCAmount.toFixed(2);
    }
    
    $scope.setOff =function(tableList){
    	 $scope.viewDisable=true;
        if($scope.totalBCAmount == 0){
            $scope.objbtn=true;
            $scope.viewDisable=true;
            $scope.totalAmount=0.0;
            var isFlag =true;
            $scope.tablerow=[];
            angular.forEach(tableList, function(row, index) {
                if(isFlag){
                var check =row.select;
                if (check ==true) {
                    if(row.paidBCAmount == 0 || row.paidBCAmount == null){
                        isFlag =false;
                        logger.logError("Amount should be greater than 0 for selected row ");
                    }else{
                        isFlag =true;
                        $scope.tablerow.push(row);
                    }
                }
                }
               
            });
            
            if($scope.tablerow.length>0 && isFlag ){
                $scope.invoiceAllocation ={
                       lPendingInvoice:$scope.tablerow,
                       payerCode:$scope.invoiceAllocation.customerCode,
                       payerDisputedRevenue:$scope.payerDisputedRevenue,
                       accountCode:$scope.invoiceAllocation.accountCode,
                       invcompanyCode:$scope.invoiceAllocation.invcompanyCode,

                }
                $http.post('app/cashbankreceipt/setOff',$scope.invoiceAllocation).success(function(datas) {
                    if(datas == true){
                        logger.logSuccess("Saved successfully");
                        $scope.objbtn=false;
                        $scope.viewDisable=false;
                        $state.go("app.finance.transaction.contraEntry");
                    }else{
                        logger.logError("Unable to save.Please try again ");
                        $scope.objbtn=false;
                        $scope.viewDisable=false;
                    }
                    }).error(function(datas) {
                });
            }else{
                $scope.objbtn=false;
                $scope.viewDisable=false;
                logger.logError("Please select atleast 2 rows to set off!..");
            }
        }else{
            logger.logError("Total BC Amount shoul be 0");
            $scope.viewDisable=false;
        }
        
    }
    
   

});

app.controller('ContraEntryViewCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, sharedProperties, $state, $stateParams) {

    $scope.invoiceAllocation={
            receiptCode:'',
            customerCode:'',
            balanceAmount:''
    }
   
    var voucherNo=$stateParams.voucherNo;
    
    console.log(voucherNo);
    $http.get('app/cashbankreceipt/getContraView?contraNo='+voucherNo).success(function(datas) {
        debugger;
        console.log(datas);
        $scope.rowCollection = datas;
        $scope.payerName = $scope.rowCollection[0].payerName;
        $scope.company = $scope.rowCollection[0].company;
        $scope.contraDate = $scope.rowCollection[0].contraDate;
        $scope.contraNo = $scope.rowCollection[0].contraNo;
        
        }).error(function(datas) {
    });
    
    $scope.cancel = function() {
        $state.go("app.finance.transaction.contraEntry");
    }
    
    
});
