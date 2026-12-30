'use strict';
app.controller('disbursementInvoiceCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, 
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
    
    
  
    $scope.getDisbursementInvoiceList = function() {
       
        $http.get('app/disbursementinvoice/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount + '&formCode='+$('#form_code_id').val()).success(function(data) {
           if (data.success == true && !utilsService.isUndefinedOrNull(data.lDisbursementInvoiceList)) {
               console.log(data.lDisbursementInvoiceList);
                $scope.rowCollection = $scope.rowCollection.concat(data.lDisbursementInvoiceList);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };

    $scope.getDisbursementInvoiceList();

    
  //** ********Add,Edit and Delete******** *//*
  $scope.add = function() {
      $scope.isAdd  = true;
      $location.path("/controlscreen/voyageProvisonalAllocationAdd");
  };

  $scope.view = function(disbursementNo,index) {
        $scope.isAdd  = false;
        $location.path("/controlscreen/voyageProvisonalAllocationView/"+disbursementNo);
    };
    
    $scope.editRow = function(disbursementNo,index) {
        $scope.isAdd  = false;
        $location.path("/controlscreen/voyageProvisonalAllocationEdit/"+disbursementNo);
    };
    
    $scope.editPIARow = function(disbursementNo,index) {
        $scope.isAdd  = false;
        $location.path("/controlscreen/voyageProvisonalAllocationPIAEdit/"+disbursementNo);
    };

    /**
     * print journal voucher 
     */
    $scope.printJournalVoucherDiv = function(journalNo){
        var url = 'app/journalVoucher/print?journalNo=' + journalNo;
        var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        wnd.print();   
     }
});


'use strict';
app.controller('disbursementInvoiceAddCtrl', function($scope, $rootScope,sharedProperties, 
        logger,$http,$filter, $location,$stateParams, validationService, toaster, $window, $timeout, ngDialog, $controller) {
        $scope.purchaseInvoiceData = {
               puchaseInvoiceNo :'',
               puchaseInvoiceDate :'',
               partyInvoiceNo :'',
               currency :'',
               description :'',
               supplier :'',
               partyInvoiceDate :'',
               exchangeRate:'',
               bcAmount:'',
               purchaseOrderNo :'',
               dueDate :'',
               isDueDate: false,
               company :'',
               tcAmount:'',
               balanceAmount:0,
               shortProvision:false,
               excessProvision:false,
               purchaseInvoiceDetail : [],
               isPartial:'',
        };
        $scope.isMultiDueDate=false;
        $scope.accountListData=[];
        $scope.subAccountListData=[];
        $scope.companyList = [];
        $scope.supplierList = [];
        $scope.purchaseOrderList = [];
        $scope.currencyList =[];
        $scope.supplierCur = [];
        $scope.purchaseCur = [];
        $scope.isEdit =false;
        $scope.isOnChange=false;
        
        // code added for attribute listing
        $scope.voyageList =[];
        $scope.vesselList =[];
        $scope.portList = [];


        $('#pi_date').datetimepicker({
            minDate: "01/01/2016",
            format : 'DD/MM/YYYY',
            pickTime: false
        });
        $('#party_date').datetimepicker({
            format : 'DD/MM/YYYY',
            pickTime: false
        });
         $('#du_date').datetimepicker({
            format : 'DD/MM/YYYY',
            pickTime: false
        });

         $scope.getCurrentDate=function(){
             var today = new Date();
             var dd = today.getDate();
             var mm = today.getMonth() + 1;

             var yyyy = today.getFullYear();
             if (dd < 10) {
                 dd = '0' + dd;
             }
             if (mm < 10) {
                 mm = '0' + mm;
             }
             var today = dd + '/' + mm + '/' + yyyy;
             $scope.purchaseInvoiceData.puchaseInvoiceDate = today;
             $scope.purchaseInvoiceData.partyInvoiceDate = today;
             $scope.purchaseInvoiceData.dueDate = today;
         }
         $scope.getCurrentDate();
        
        /**
         * load Detail Table
         */
        $scope.loadTable = function() {
              var table = {};
              table = {
                  siNo: 1,
                  subGrpCode :'',
                  accountHeadCode : '',
                  currency : '',
                  exchangeRate : '',
                  bcAmount : '',
                  tcAmount : '',
                  voyageCode : '',
                  vesselCode : '',
                  portCode:'',
                  estAmount:0,
                  status:'A',
                  allocType:false
               };

              $scope.purchaseInvoiceData.purchaseInvoiceDetail.push(table);
              
          }

          $scope.loadTable();


          $scope.addRow = function(purchaseInvoiceDetail) {
              var len = purchaseInvoiceDetail.length;
              var table = {
                      siNo: 1,
                      subGrpCode :'',
                      accountHeadCode : '',
                      currency : '',
                      exchangeRate : '',
                      bcAmount : '',
                      tcAmount : '',
                      voyageCode : '',
                      vesselCode : '',
                      portCode:'',
                      estAmount:0,
                      status:'A',
                      allocType:false
                   };
              table.siNo = len+1;
              purchaseInvoiceDetail.push(table);
              
          };


          $scope.removeRow = function(purchaseInvoiceDetail) {
              $scope.tablerow = [];
              angular.forEach(purchaseInvoiceDetail, function(row, index) {
                  var check = row.select;
                  console.log(index);
                  if (check == undefined || check == "") {
                      $scope.tablerow.push(row);
                  }
              });
              $scope.purchaseInvoiceData.purchaseInvoiceDetail = $scope.tablerow;

          };

        $scope.cancel = function() {
              $location.path("/controlscreen/voyageProvisonalAllocation");
        };


        $scope.$watch('purchaseInvoiceData.supplier', function(newValue, oldValue) {
            if(!$scope.edit){
            if (newValue != '' && newValue != undefined) {
                $http.post('app/purchaseinvoice/getSupplierCur', newValue).success(function(datas) {
                    $scope.supplierCur = datas;
                    $scope.purchaseInvoiceData.currency = $scope.supplierCur[0].currency;
                    $http.get('app/commonUtility/getDefaultExchangeRate?currencyCode='+$scope.purchaseInvoiceData.currency).success(function(data) {
                        $scope.purchaseInvoiceData.exchangeRate=data;
                    }).error(function(data) {
                    });
                }).error(function(datas) {
                    logger.logError("Error Please Try Again");
                });
            }else{
                $scope.supplierCur = [];
                $scope.purchaseInvoiceData.currency = '';
                $scope.purchaseInvoiceData.exchangeRate = '';
            }
            }
       });

        $scope.$watch('purchaseInvoiceData.company', function(newValue, oldValue) {
            if (newValue != '' && newValue != undefined) {
            $http.get('app/generalinvoice/getCompanyCurrency?CompanyCode='+newValue).success(function(datas) {
                $scope.companyCurrency=datas.CurrencyCode;
                }).error(function(datas) {
            });
            }
       });
        
       
        /**
         * Drop Down Functionality
         */

       $scope.getDropdownvalue = function() {
           $scope.approveList=[];
               var data = {};
               data["id"] = 'P';
               data["text"] = 'Partial Allocate';
               $scope.approveList.push(data);
               var data = {};
               data["id"] = 'A';
               data["text"] = 'Allocate';
               $scope.approveList.push(data);
               
           $http.get('app/usermaster/getCompanyList?formCode='+$('#form_code_id').val()).success(function(datas) {
               $scope.companyList = datas;
               console.log("Kathir Check Data" + $('#form_code_id').val())
               console.log(datas);
               var foundItemDest = $filter('filter')($scope.companyList, { baseCompany:  1 })[0];
               $scope.purchaseInvoiceData.company=foundItemDest.id;
               }).error(function(datas) {
           });
           
           $http.get('app/purchaseinvoice/getSupplierList').success(function(datas) {
               $scope.supplierList = datas;
               }).error(function(datas) {
           });
           
           $http.get('app/purchaseinvoice/getPurchaseNo').success(function(datas) {
               $scope.purchaseOrderList = datas;
               }).error(function(datas) {
           });

          $http.get('app/purchaseinvoice/getAccountList').success(function(datas) {
               $scope.accountList = datas;
               $scope.accountListData.push($scope.accountList);

               }).error(function(datas) {
           });

          $http.get('app/purchaseinvoice/getCurrencyList').success(function(datas) {
              $scope.currencyList = datas;
              }).error(function(datas) {
          });
         

          // code added for attribute dropdown list
          
          $http.get('app/commonUtility/getVoyageList').success(function(datas) {
              $scope.voyageList = datas;
              }).error(function(datas) {
          });

       };

       $scope.getDropdownvalue();

       /**
        * Calculation  BC, TC and Total Amount on header
        */
     
      // BC to TC Amt on header
       $scope.amountCalculation= function(bcamount){
           //$scope.purchaseInvoiceData.exchangeRate = ($scope.purchaseInvoiceData.tcAmount/((isNaN(parseFloat(localAmount, 10))?0:localAmount))).toFixed(3);
           
           
           if(bcamount!=undefined){
               //$scope.purchaseInvoiceData.bcAmount =  Math.floor(((isNaN(parseFloat(USDAmount, 10))?0:USDAmount) / parseFloat($scope.purchaseInvoiceData.exchangeRate))*100)/100;
               if($scope.purchaseInvoiceData.tcAmount!=0 && $scope.purchaseInvoiceData.tcAmount!="" && $scope.purchaseInvoiceData.tcAmount!=undefined){
                   $scope.purchaseInvoiceData.exchangeRate =($scope.purchaseInvoiceData.tcAmount/parseFloat(bcamount)).toFixed(3);
               }
               else if($scope.purchaseInvoiceData.exchangeRate!=0 && $scope.purchaseInvoiceData.exchangeRate!="" && $scope.purchaseInvoiceData.exchangeRate!=undefined){
                     var bcAmt = (parseFloat(bcamount) *  $scope.purchaseInvoiceData.exchangeRate);
                     $scope.purchaseInvoiceData.tcAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
                 }
                 else{
                     $scope.purchaseInvoiceData.exchangeRate=1.0;
                     var bcAmt = (parseFloat(bcamount) * $scope.purchaseInvoiceData.exchangeRate);
                     $scope.purchaseInvoiceData.tcAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
                 }
             }else{
                 $scope.purchaseInvoiceData.tcAmount = 0;
             }
           
           
           /*if(bcamount>0){
               if($scope.purchaseInvoiceData.exchangeRate!=0 && $scope.purchaseInvoiceData.exchangeRate!=""){
                   $scope.purchaseInvoiceData.exchangeRate =($scope.purchaseInvoiceData.tcAmount/parseFloat(bcamount)).toFixed(3);
               }if($scope.purchaseInvoiceData.tcAmount==0){
                   $scope.purchaseInvoiceData.exchangeRate=1;
                   $scope.purchaseInvoiceData.tcAmount = (parseFloat(bcamount) * $scope.purchaseInvoiceData.exchangeRate);
               }
               else{
                   $scope.purchaseInvoiceData.exchangeRate=1.0;
                   $scope.purchaseInvoiceData.exchangeRate = ($scope.purchaseInvoiceData.tcAmount/parseFloat(bcamount)).toFixed(3);
               }
           }else{
               //do nothing here...
           }*/
       }
       

       //TC to BC Amt on header
       $scope.amountLocalCalculation= function(tcAmount){
           debugger;
           if(tcAmount!=undefined){
             //$scope.purchaseInvoiceData.bcAmount =  Math.floor(((isNaN(parseFloat(USDAmount, 10))?0:USDAmount) / parseFloat($scope.purchaseInvoiceData.exchangeRate))*100)/100;
               if($scope.purchaseInvoiceData.exchangeRate!=0 && $scope.purchaseInvoiceData.exchangeRate!=""){
                   var bcAmt = (parseFloat(tcAmount) / $scope.purchaseInvoiceData.exchangeRate);
                   $scope.purchaseInvoiceData.bcAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
               }
               else{
                   $scope.purchaseInvoiceData.exchangeRate=1.0;
                   var bcAmt = (parseFloat(tcAmount) / $scope.purchaseInvoiceData.exchangeRate);
                   $scope.purchaseInvoiceData.bcAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
               }
           }else{
               $scope.purchaseInvoiceData.bcAmount = 0;
           }
           		
       }
       
       $scope.checkIsNaN = function(value){
           if(isNaN(value))
               value = 0
               
           return value;
       }
        
       
       /**
        * amount calculation on detail table
        */
       
       //BC to TC, exgRate on detail 
       $scope.amountCalculationBCTable= function(bcAmount,index,row){
          // row.exchangeRate = Math.floor((parseFloat(row.tcAmount)/parseFloat(bcamount, 10))*100)/100;
          // $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);
           
           if(bcAmount!=undefined){
               //$scope.purchaseInvoiceData.bcAmount =  Math.floor(((isNaN(parseFloat(USDAmount, 10))?0:USDAmount) / parseFloat($scope.purchaseInvoiceData.exchangeRate))*100)/100;
               if(row.tcAmount!=0 && row.tcAmount!=""  && row.tcAmount!=undefined){
                   row.exchangeRate =(row.tcAmount/parseFloat(bcAmount)).toFixed(3);
                   
                   $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);
               }
               else if(row.exchangeRate!=0 && row.exchangeRate!=""  && row.exchangeRate!=undefined){
                     var bcAmt = (parseFloat(bcAmount) *  row.exchangeRate);
                     row.tcAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
                     $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);
                 }
                 else{
                     row.exchangeRate=1.0;
                     var bcAmt = (parseFloat(bcAmount) * row.exchangeRate);
                     row.tcAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
                     $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);
                 }
             }else{
                 row.tcAmount =0;
             }
           
           
           
   /*        if(bcAmount>0){
               if(row.exchangeRate!=0 && row.exchangeRate!=""){
                   row.exchangeRate =(row.tcAmount/parseFloat(bcAmount)).toFixed(3);
                   
                   $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);
               }if(row.tcAmount==0){
                   row.exchangeRate=1;
                   row.tcAmount = (parseFloat(bcAmount) * row.exchangeRate);
                   $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);
               }
               else{
                   row.exchangeRate = 1.0;
                   row.exchangeRate = (row.tcAmount/parseFloat(bcAmount)).toFixed(3);
                   $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);
               }
           }else{
               //do nothing here...
           }*/
       }

       
       
       //tc to bc amt on detail
       $scope.amountCalculationTCTable= function(tcAmount,index,row){
           //row.bcAmount = Math.floor((parseFloat(tcamount, 10) / parseFloat(row.exchangeRate))*100)/100
           //$scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);
           
           if(row.exchangeRate!=0 && row.exchangeRate!=""){
               var bcAmt = (parseFloat(tcAmount) / row.exchangeRate);
               row.bcAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
               $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);
               /*if(row.estAmount>=row.bcAmount){*/
                   row.balanceAmount = (row.estAmount- row.bcAmount).toFixed(2);
               /*}else{
                   row.balanceAmount = 0;
                  // logger.logError(row.bcAmount +": Approved amount shold be less than or equal to Estimates amount!");
                //   row.balanceAmount =0; 
                 //  row.bcAmount=0;
                 //  row.tcAmount=0;
               } */
           }
           else{
               row.exchangeRate=1.0;
               var bcAmt  = (parseFloat(tcAmount) / row.exchangeRate);
               row.bcAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
               $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);
           }
       }
 
       
       
       
       
       $scope.amountCalculationexchange= function(exchagerate,index,row){
           if(exchagerate>0){
               if(parseFloat(exchagerate) < row.fromCurrency || parseFloat(exchagerate) > row.toCurrency){
                   logger.logError("Row "+row.siNo+" : Please Enter Exchange Rate Between "+row.fromCurrency+" and "+
                           row.toCurrency);      
                   row.exchangeRate=0;
               }else{
                   if(isNaN(parseFloat(row.tcAmount, 10))){
                       if(isNaN(parseFloat(row.bcAmount, 10))){
                           var bcAmt = ((isNaN(parseFloat(row.tcAmount, 10))?0:row.tcAmount) / parseFloat(exchagerate));
                           var tcAmt = ((isNaN(parseFloat(row.bcAmount, 10))?0:row.bcAmount) * parseFloat(exchagerate));
                           
                           row.bcAmount = parseFloat(bcAmt).toFixed(2);
                           row.tcAmount = parseFloat(tcAmt).toFixed(2);
                       }else{
                           var tcAmt =  ((isNaN(parseFloat(row.bcAmount, 10))?0:row.bcAmount) * parseFloat(exchagerate));
                           row.tcAmount = parseFloat(tcAmt).toFixed(2);
                       }
                   }else {
                       var bcAmt = ((isNaN(parseFloat(row.tcAmount, 10))?0:row.tcAmount) / parseFloat(exchagerate));
                       row.bcAmount = parseFloat(bcAmt).toFixed(2);
                   }
                
                   $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);
               }
               
           }else{
               row.bcAmount = 0;
               $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);
           }
       }
       
      
       
       $scope.calculateTotalAmount = function(purchanceInvoiceDetail){
           var totalBCAmount=0.0,totalTCAmount=0.0;
           angular.forEach(purchanceInvoiceDetail, function(row, index) {
               totalBCAmount = totalBCAmount+parseFloat(row.bcAmount);
               totalTCAmount = totalTCAmount+parseFloat(row.tcAmount);
           });
           $scope.totalTCAmount = totalTCAmount.toFixed(2);
           $scope.totalBCAmount = totalBCAmount.toFixed(2);
       };
       
       
       $scope.$watch('purchaseInvoiceData.currency', function(newValue, oldValue) {
           if (newValue != '' && newValue != undefined) {
               // get exchange rate for currency
               $http.get('app/commonUtility/getExchangeRateWithCurrency?currencyCode='+newValue).success(function(data){
                   if(data.success){
                       $scope.purchaseInvoiceData.exchangeRate=data.exchangeRate;
                       $scope.purchaseInvoiceData.fromCurrency=data.fromCurrency;
                       $scope.purchaseInvoiceData.toCurrency=data.toCurrency;  
						
                       $scope.exchageratehdr(data.exchangeRate);
                   }else{
                       $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].exchangeRate='';
                   }                
               }).error(function(data) {
               });
               
           }
       });
      
       $scope.exchageratehdr=function(excahgerate){
           debugger;
           if(excahgerate>0){
               if(parseFloat(excahgerate) < $scope.purchaseInvoiceData.fromCurrency || parseFloat(excahgerate) > $scope.purchaseInvoiceData.toCurrency){
                   logger.logError("Please Enter Exchange Rate Between "+$scope.purchaseInvoiceData.fromCurrency+" and "+
                           $scope.purchaseInvoiceData.toCurrency);       
                   $scope.purchaseInvoiceData.exchangeRate=0;
               }else{
                   if(isNaN(parseFloat($scope.purchaseInvoiceData.tcAmount, 10))){                   
                       if(isNaN(parseFloat($scope.purchaseInvoiceData.bcAmount, 10))){
                           var bcAmt = ((isNaN(parseFloat( $scope.purchaseInvoiceData.tcAmount, 10))?0: $scope.purchaseInvoiceData.tcAmount) / parseFloat(excahgerate));
                           var tcAmt = ((isNaN(parseFloat($scope.purchaseInvoiceData.bcAmount, 10))?0:$scope.purchaseInvoiceData.bcAmount) * parseFloat(excahgerate));
                           
                           $scope.purchaseInvoiceData.tcAmount = parseFloat(tcAmt).toFixed(2);
                           $scope.purchaseInvoiceData.bcAmount = parseFloat(bcAmt).toFixed(2);
                       }else{
                           var tcAmt = ((isNaN(parseFloat($scope.purchaseInvoiceData.bcAmount, 10))?0:$scope.purchaseInvoiceData.bcAmount) * parseFloat(excahgerate));
                           $scope.purchaseInvoiceData.tcAmount = parseFloat(tcAmt).toFixed(2);
                       }
                   }else {
                       var bcAmt = ((isNaN(parseFloat( $scope.purchaseInvoiceData.tcAmount, 10))?0: $scope.purchaseInvoiceData.tcAmount) / parseFloat(excahgerate));
                       $scope.purchaseInvoiceData.bcAmount = parseFloat(bcAmt).toFixed(2);
                   }
               } 
           }else{
               excahgerate=0;
               if(parseFloat(excahgerate) < $scope.purchaseInvoiceData.fromCurrency || parseFloat(excahgerate) > $scope.purchaseInvoiceData.toCurrency){
                   logger.logError("Please Enter Exchange Rate Between "+$scope.purchaseInvoiceData.fromCurrency+" and "+
                           $scope.purchaseInvoiceData.toCurrency);       
                   excahgerate=0;
               }else{
                   $scope.purchaseInvoiceData.bcAmount = parseFloat(0).toFixed(2);
               }             
           }           
        }
       
       $scope.logValidExgRateErrorMessage = "";
       
       $scope.validateExchangeRate = function(purchaseInvoiceData){
           debugger;
           var HdrLogErrMessage="",DtlLogErrMessage = "",loggerMsg="", isFlag=true;
           if(parseFloat(purchaseInvoiceData.exchangeRate) < purchaseInvoiceData.fromCurrency 
                   || parseFloat(purchaseInvoiceData.exchangeRate) > purchaseInvoiceData.toCurrency){
               HdrLogErrMessage="Header: Please Enter Exchange Rate Between "+purchaseInvoiceData.fromCurrency+" and "+
                       purchaseInvoiceData.toCurrency+"<br><br>";      
               purchaseInvoiceData.exchangeRate=0;
               isFlag = false;
             
           }
           var pinLength= purchaseInvoiceData.purchaseInvoiceDetail.length;
           if(pinLength>0){
               angular.forEach(purchaseInvoiceData.purchaseInvoiceDetail,function(row,index){
               
                   if(parseFloat(row.exchangeRate) < row.fromCurrency 
                           || parseFloat(row.exchangeRate) > row.toCurrency){
                       if(DtlLogErrMessage==""){
                           DtlLogErrMessage = "Row "+row.siNo+" : Please Enter Exchange Rate Between "+row.fromCurrency+" and "+
                           row.toCurrency+"<br>";      
                  
                           row.exchangeRate=0;
                           
                       }else{
                           DtlLogErrMessage += "Row "+row.siNo+" : Please Enter Exchange Rate Between "+row.fromCurrency+" and "+
                           row.toCurrency;
                           
                           row.exchangeRate=0;                           
                       }                       
                   }
               });   
               loggerMsg = HdrLogErrMessage+DtlLogErrMessage;
               if(loggerMsg !=""){
                   isFlag = false;
                   $scope.logValidExgRateErrorMessage = loggerMsg;                   
               }                   
           }         
          
           
           return isFlag;
       }
       
       $scope.purchaseInvoiceData.isPartial = 'N';
       $scope.setStatus = function(row) {
           if(row.allocType){
               row.status='P';
               $scope.purchaseInvoiceData.isPartial = 'Y';
           }
           if(!row.allocType){
               row.status='A'
               $scope.purchaseInvoiceData.isPartial = 'N';
           }
       }
       /**
        * save and update functionality
        * 
        * validation submit - $scope.onSubmit(purchaseInvoiceForm,purchaseInvoiceData);
        */
       
       $scope.onSubmit = function(purchaseInvoiceForm,purchaseInvoiceData) {
           debugger;
           console.log($scope.purchaseInvoiceData);
           $scope.purchaseInvoiceData.puchaseInvoiceDate = $('#purchase_invoice_date').val();
           $scope.purchaseInvoiceData.partyInvoiceDate = $('#party_invoice_date').val();
           $scope.purchaseInvoiceData.dueDate = $('#due_date').val();
           $scope.isSuccess=true;
           $scope.purchaseInvoiceData.shortProvision=false;
           $scope.purchaseInvoiceData.excessProvision=false;
           $scope.chkEstBcAmt = false;

           if(parseFloat($scope.purchaseInvoiceData.exchangeRate) < $scope.purchaseInvoiceData.fromCurrency || parseFloat($scope.purchaseInvoiceData.exchangeRate) > $scope.purchaseInvoiceData.toCurrency){
               logger.logError("Please Enter Exchange Rate Between "+$scope.purchaseInvoiceData.fromCurrency+" and "+
                       $scope.purchaseInvoiceData.toCurrency);
           }else{
           if (new validationService().checkFormValidity($scope.purchaseInvoiceForm)) {
               angular.forEach($scope.purchaseInvoiceData.purchaseInvoiceDetail, function(row, index) {
                   if(row.sysBcAmount == 0){
                       if(row.accountHeadCode=='20050001'||row.accountHeadCode=='20050002'
                           ||row.accountHeadCode=='20050003' ||row.accountHeadCode=='20050004'
                               ||row.accountHeadCode=='20050005'||row.accountHeadCode=='20050017'){
                           $scope.isSuccess= false
                       }
                   }else{
                       if(row.accountHeadCode=='20050001'||row.accountHeadCode=='20050002'
                           ||row.accountHeadCode=='20050003' ||row.accountHeadCode=='20050004'
                               ||row.accountHeadCode=='20050005'||row.accountHeadCode=='20050017'){
                           
                           if(row.status=='P'){
                               if(parseFloat(row.bcAmount) >= parseFloat(row.sysBcAmount)){                                   
                                   alert(row.sysBcAmount + row.bcAmount);
                                   $scope.isSuccess= false;
                                   $scope.chkEstBcAmt = true;
                                   logger.logError(" BC amount should be lesser than Estimation amount");
                               }
                           }
                           
                              // alert(row.estAmount+" "+row.bcAmount);
                               
                           var estAmt=row.sysBcAmount;
                           var allowAmt=0;
                           if(row.bcAmount>0){
                               allowAmt=(row.sysBcAmount*10)/100;
                           }
                           
                           //07-10-2016 - start
                           var spAmt = 0; 
                           var epAmt = 0;
                           spAmt = (parseFloat(estAmt)+allowAmt)/100;
                           epAmt = (parseFloat(estAmt)-allowAmt)/100;
                           
                           /*if(row.status=='P'){
                               $scope.purchaseInvoiceData.shortProvision = true;
                               $scope.purchaseInvoiceData.excessProvision = true;
                           }*/
                           
                           //alert("spAmt: "+spAmt+"  "+" epAmt: "+epAmt+" bcAMt: "+ ((row.bcAmount)/100) +" row.status: "+ row.status);
                           //alert(row.status);
                           if(row.status=='A' || parseFloat(row.sysBcAmount)<parseFloat(row.bcAmount)){
                               if(parseFloat(row.sysBcAmount)<parseFloat(row.bcAmount)){
                                      if((spAmt < ((parseFloat(row.bcAmount))/100)) && !$scope.purchaseInvoiceData.shortProvision){
                                          $scope.purchaseInvoiceData.shortProvision=true;
                                          //alert(row.status+"shortProvision");
                                      }
                               }else{                                      
                                      if((epAmt > ((parseFloat(row.bcAmount))/100))&& !$scope.purchaseInvoiceData.excessProvision){
                                          $scope.purchaseInvoiceData.excessProvision=true;
                                          //alert(row.status+"excessProvision");
                                      }
                               }
                          }
                           
                           var diffAmt = 0 , diffPer = 0;
                           
                           if(parseFloat(row.sysBcAmount) > parseFloat(row.estAmount)){
                               
                               diffAmt = parseFloat(row.sysBcAmount) - parseFloat(row.estAmount)
                           }else{
                               
                               diffAmt = parseFloat(row.estAmount) - parseFloat(row.sysBcAmount)
                           }
                           
                           if(parseFloat(row.estAmount) > 0)
                               diffPer = (diffAmt / parseFloat(row.estAmount)) * 100;
                           else
                               diffPer =100;
                           
                           if (parseFloat(diffAmt) > 5000 && parseFloat(diffPer) > 25) {
                               $scope.purchaseInvoiceData.shortProvision = true;
                               $scope.purchaseInvoiceData.excessProvision = true;
                           }
                           
                           var diffAmt1 = 0 , diffPer1 = 0;
                           
                           if(parseFloat(row.sysBcAmount) > parseFloat(row.bcAmount)){
                               
                               diffAmt1 = parseFloat(row.sysBcAmount) - parseFloat(row.bcAmount);
                               
                           }else{
                               
                               diffAmt1 = parseFloat(row.bcAmount) - parseFloat(row.sysBcAmount);
                           }
                        
                           
                           if (parseFloat(diffAmt1) > 1000) {
                               $scope.purchaseInvoiceData.shortProvision = true;
                               $scope.purchaseInvoiceData.excessProvision = true;
                           }
                           
                          /* if(!$scope.purchaseInvoiceData.shortProvision && !$scope.purchaseInvoiceData.excessProvision){
                               alert("not draft");
                           }else{
                               alert("draft");
                           }*/
                           
                           //alert(!$scope.purchaseInvoiceData.shortProvision);
                          // alert(!$scope.purchaseInvoiceData.excessProvision);
                          // if(!$scope.purchaseInvoiceData.shortProvision && !$scope.purchaseInvoiceData.excessProvision){
                              // alert("not draft");
                          // }
                         //07-10-2016 - end
                           
                          /* alert("spAmt: "+spAmt+"  "+" epAmt: "+epAmt+" bcAMt: "+ ((row.bcAmount)/100));
                           if(spAmt < ((row.bcAmount)/100)){
                               alert("shortProvision");
                           }else if(epAmt > ((row.bcAmount)/100)){
                               alert("excessProvision");
                           }else{
                               alert("nothing");
                           }*/   
                           
//alert(allowAmt);       
//alert((estAmt+allowAmt).toFixed(2)+" < "+row.bcAmount);//es > bc short
//alert((estAmt-allowAmt).toFixed(2)+" > "+row.bcAmount);//es < bc exc  
                         
                          /* if(row.status=='A' || row.estAmount<row.bcAmount){
                                if(row.estAmount<row.bcAmount){
                                       if((estAmt+allowAmt).toFixed(2) <= row.bcAmount && !$scope.purchaseInvoiceData.shortProvision){
                                           $scope.purchaseInvoiceData.shortProvision=true;
                                           alert("M>shortProvision");
                                       }
                                }else{
                                       
                                       if((estAmt-allowAmt).toFixed(2) >= row.bcAmount && !$scope.purchaseInvoiceData.excessProvision){
                                           $scope.purchaseInvoiceData.excessProvision=true;
                                           alert("M>excessProvision");
                                       }
                                }
                           }*/
                           
                           
                       }
                   }
               });
               if($scope.isSuccess){
                   console.log($scope.purchaseInvoiceData);
                   /*alert($scope.purchaseInvoiceData.shortProvision);
                   alert($scope.purchaseInvoiceData.excessProvision);*/
                  $scope.save();
               }else{
                   if(!$scope.chkEstBcAmt){
                       logger.logError(" Estimation amount should greater than 0")
                   }
                   
               }
               
           } else {
               toaster.pop('error', "Please fill the required fields", 
                       logger.getErrorHtmlNew($scope.purchaseInvoiceForm.$validationSummary), 5000, 'trustedHtml');
           }
          }
       };
       
       /**
        * save and update functionality
        * 
        * after validation submit - $scope.onSubmit(purchaseInvoiceForm,purchaseInvoiceData);
        */
       
       $scope.save = function(){
           var isExgRateValid = $scope.validateExchangeRate($scope.purchaseInvoiceData);
           if(isExgRateValid){
           if(!$scope.edit){
               console.log($scope.purchaseInvoiceData);
               if((parseFloat($scope.totalBCAmount)==parseFloat($scope.purchaseInvoiceData.bcAmount))){
                      
                    $http.post('app/disbursementinvoice/updateProvisionAlloc', $scope.purchaseInvoiceData).success(function(result) {
                       if (result.success) {
                           if(!$scope.purchaseInvoiceData.shortProvision && !$scope.purchaseInvoiceData.excessProvision){
                               if(result.code!=''){
                                  /* var url = 'app/disbursementinvoice/print?invoiceNo=' + result.code;
                                   var wnd = $window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
                                   wnd.print();*/
                               }
                               $location.path("/controlscreen/voyageProvisonalAllocation");
                               logger.logSuccess("Saved successfully");
                           }else{
                              /* $location.path("/controlscreen/voyageProvisonalAllocation");
                               logger.logSuccess("Saved successfully in draft mode");*/
                           }
                           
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


app.controller('disbursementInvoiceViewCtrl', function($scope, $rootScope,sharedProperties, 
        logger,$http,$filter, $location,$stateParams, validationService, toaster, $window) {

    var purchaseInvoiceNo=$stateParams.purchaseInvoiceNo;
    if(purchaseInvoiceNo == undefined || purchaseInvoiceNo == null || purchaseInvoiceNo ==""){
        $scope.edit=false;
    }
    // fetching edit details
    $scope.edit=true;
    $http.get('app/purchaseinvoice/getViewData?purInvNo='+purchaseInvoiceNo).success(function(data) {
        debugger;
        console.log("Kathir Check");
        console.log(data);
        $scope.purchaseInvoiceData = data;
        console.log($scope.purchaseInvoiceData);
    }).error(function(data) {
    });


    $scope.cancel = function() {
          $location.path("/invoice/purchaseinvoice/PurchaseInvoiceList");
    };
    
    $scope.approve= function(puchaseInvoiceNo){
        debugger;
        $http.get('app/disbursementinvoice/approve?purInvNo='+purchaseInvoiceNo).success(function(data) {
            debugger;
            if(data.success){
                logger.logSuccess("Approved successfully");
                var url = 'app/disbursementinvoice/print?invoiceNo=' + purchaseInvoiceNo;
                var wnd = $window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
                wnd.print();
            }else{
                logger.logError("Please try again later.");
            }
           
        }).error(function(data) {
        });
    }
    
    $scope.reject= function(puchaseInvoiceNo){
        $http.get('app/disbursementinvoice/reject?purInvNo='+purchaseInvoiceNo).success(function(data) {
            if(data.success){
                logger.logError("Rejected successfully");
            }
        }).error(function(data) {
        });
    }
    
    /**
     * print PIN...
     */
    $scope.printPurchaseInvoice= function(puchaseInvoiceNo){
        var url = 'app/purchaseinvoice/print?purInvNo=' + puchaseInvoiceNo;
        var wnd = $window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        wnd.print();   
     }
});

app.controller('disbursementInvoiceViewCtrl', function($scope, $rootScope,sharedProperties, 
        logger,$http,$filter, $location,$stateParams, validationService, toaster, $window) {

    var disbursementNo=$stateParams.disbursementNo;
    console.log(disbursementNo);
    debugger;
    if(disbursementNo == undefined || disbursementNo == null || disbursementNo ==""){
        logger.logError("Please try again later.");
    }else{
        debugger;
        $http.get('app/disbursementinvoice/getViewData?disbursementNo='+disbursementNo).success(function(data) {
            debugger;
            $scope.purchaseInvoiceData = data;
            console.log($scope.purchaseInvoiceData);
        }).error(function(data) {
            logger.logError("Please try again later.");
        });


        $scope.cancel = function() {
              $location.path("/controlscreen/voyageProvisonalAllocation");
        };
    }
    
    $scope.approve= function(puchaseInvoiceNo){
        debugger;
        $http.get('app/disbursementinvoice/approve?purInvNo='+puchaseInvoiceNo).success(function(data) {
            debugger;
            if(data.success){
                
                var url = 'app/disbursementinvoice/print?invoiceNo=' + data.code;
                var wnd = $window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
                wnd.print();
                logger.logSuccess("Approved successfully");
                $location.path("/controlscreen/voyageProvisonalAllocation");
            }else{
                logger.logError("Please try again later.");
            }
           
        }).error(function(data) {
        });
    }
    
    $scope.reject= function(puchaseInvoiceNo){
        $http.get('app/disbursementinvoice/reject?purInvNo='+puchaseInvoiceNo).success(function(data) {
            if(data.success){
                logger.logError("Rejected successfully");
                $location.path("/controlscreen/voyageProvisonalAllocation");
            }
        }).error(function(data) {
        });
    }
    
    $scope.print = function(InvoiceNo) {
        var url = 'app/disbursementinvoice/print?invoiceNo=' + InvoiceNo;
        var wnd = $window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        wnd.print();
  };
    
});




app.controller('disbursementInvoicePIAEditCtrl', function($scope, $rootScope,sharedProperties, 
        logger,$http,$filter, $location,$stateParams, validationService, toaster, $window, $timeout, ngDialog, $controller) {

    $scope.purchaseInvoiceData = {
            puchaseInvoiceNo :'',
            puchaseInvoiceDate :'',
            partyInvoiceNo :'',
            currency :'',
            description :'',
            supplier :'',
            partyInvoiceDate :'',
            exchangeRate:'',
            bcAmount:'',
            purchaseOrderNo :'',
            dueDate :'',
            isDueDate: false,
            company :'',
            tcAmount:'',
            balanceAmount:0,
            shortProvision:false,
            excessProvision:false,
            purchaseInvoiceDetail : [],
            isPartial:'',
     };
    $scope.purchaseInvoiceDataDft = {
            puchaseInvoiceNo :'',
            puchaseInvoiceDate :'',
            partyInvoiceNo :'',
            currency :'',
            description :'',
            supplier :'',
            partyInvoiceDate :'',
            exchangeRate:'',
            bcAmount:'',
            purchaseOrderNo :'',
            dueDate :'',
            isDueDate: false,
            company :'',
            tcAmount:'',
            balanceAmount:0,
            shortProvision:false,
            excessProvision:false,
            purchaseInvoiceDetail : [],
            isPartial:'',
     };
     $scope.isMultiDueDate=false;
     $scope.accountListData=[];
     $scope.subAccountListData=[];
     $scope.companyList = [];
     $scope.supplierList = [];
     $scope.purchaseOrderList = [];
     $scope.currencyList =[];
     $scope.supplierCur = [];
     $scope.purchaseCur = [];
     $scope.isEdit =false;
     $scope.isOnChange=false;
     $scope.exchangeRateDraft = "";
     $scope.supplierDraft = "";
     $scope.currencyDraft = "";
     $scope.fromCurrencyDraft = "";
     $scope.toCurrencyDraft = "";
     
     // code added for attribute listing
     $scope.voyageList =[];
     $scope.vesselList =[];
     $scope.portList = [];
    


     $('#pi_date').datetimepicker({
         minDate: "01/01/2016",
         format : 'DD/MM/YYYY',
         pickTime: false
     });
     $('#party_date').datetimepicker({
         format : 'DD/MM/YYYY',
         pickTime: false
     });
      $('#du_date').datetimepicker({
         format : 'DD/MM/YYYY',
         pickTime: false
     });

      $scope.getCurrentDate=function(){
          var today = new Date();
          var dd = today.getDate();
          var mm = today.getMonth() + 1;

          var yyyy = today.getFullYear();
          if (dd < 10) {
              dd = '0' + dd;
          }
          if (mm < 10) {
              mm = '0' + mm;
          }
          var today = dd + '/' + mm + '/' + yyyy;
          $scope.purchaseInvoiceData.puchaseInvoiceDate = today;
          $scope.purchaseInvoiceData.partyInvoiceDate = today;
          $scope.purchaseInvoiceData.dueDate = today;
      }
      $scope.getCurrentDate();
     
     /**
      * load Detail Table
      */
     $scope.loadTable = function() {
           var table = {};
           table = {
               siNo: 1,
               subGrpCode :'',
               accountHeadCode : '',
               currency : '',
               exchangeRate : '',
               bcAmount : '',
               tcAmount : '',
               voyageCode : '',
               vesselCode : '',
               portCode:'',
               estAmount:0,
               status:'A',
               allocType:false
            };

           $scope.purchaseInvoiceData.purchaseInvoiceDetail.push(table);
           
       }

       $scope.loadTable();


       $scope.addRow = function(purchaseInvoiceDetail) {
           var len = purchaseInvoiceDetail.length;
           var table = {
                   siNo: 1,
                   subGrpCode :'',
                   accountHeadCode : '',
                   currency : '',
                   exchangeRate : '',
                   bcAmount : '',
                   tcAmount : '',
                   voyageCode : '',
                   vesselCode : '',
                   portCode:'',
                   estAmount:0,
                   status:'A',
                   allocType:false
                };
           table.siNo = len+1;
           purchaseInvoiceDetail.push(table);
           
       };


       $scope.removeRow = function(purchaseInvoiceDetail) {
           $scope.tablerow = [];
           angular.forEach(purchaseInvoiceDetail, function(row, index) {
               var check = row.select;
               console.log(index);
               if (check == undefined || check == "") {
                   $scope.tablerow.push(row);
               }
           });
           $scope.purchaseInvoiceData.purchaseInvoiceDetail = $scope.tablerow;
           $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);
       };
       
    $scope.$watch('purchaseInvoiceData.supplier', function(newValue, oldValue) {
        if(!$scope.edit){
        if (newValue != '' && newValue != undefined) {
                debugger;
            if($scope.supplierDraft == newValue){
                $scope.purchaseInvoiceData.exchangeRate = $scope.exchangeRateDraft;
                $scope.purchaseInvoiceData.currency = $scope.currencyDraft;
                /*$scope.purchaseInvoiceData.fromCurrency = $scope.fromCurrencyDraft;
                $scope.purchaseInvoiceData.toCurrency = $scope.toCurrencyDraft;*/
                
                $scope.exchageratehdr(data.exchangeRate);
            }else{
                $http.post('app/purchaseinvoice/getSupplierCur', newValue).success(function(datas) {
                    $scope.supplierCur = datas;
                    $scope.purchaseInvoiceData.currency = $scope.supplierCur[0].currency;
                    $http.get('app/commonUtility/getDefaultExchangeRate?currencyCode='+$scope.purchaseInvoiceData.currency).success(function(data) {
                        $scope.purchaseInvoiceData.exchangeRate=data;
                    }).error(function(data) {
                    });
                }).error(function(datas) {
                    logger.logError("Error Please Try Again");
                });
            }
        }else{
            $scope.supplierCur = [];
            $scope.purchaseInvoiceData.currency = '';
            $scope.purchaseInvoiceData.exchangeRate = '';
        }
        }
   });

    $scope.$watch('purchaseInvoiceData.company', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
        $http.get('app/generalinvoice/getCompanyCurrency?CompanyCode='+newValue).success(function(datas) {
            $scope.companyCurrency=datas.CurrencyCode;
            }).error(function(datas) {
        });
        }
   });
    
   
    /**
     * Drop Down Functionality
     */

   $scope.getDropdownvalue = function() {
       $scope.approveList=[];
           var data = {};
           data["id"] = 'P';
           data["text"] = 'Partial Allocate';
           $scope.approveList.push(data);
           var data = {};
           data["id"] = 'A';
           data["text"] = 'Allocate';
           $scope.approveList.push(data);
           
       $http.get('app/usermaster/getCompanyList?formCode='+$('#form_code_id').val()).success(function(datas) {
           $scope.companyList = datas;
           console.log("Kathir Check Data")
           console.log(datas);
           var foundItemDest = $filter('filter')($scope.companyList, { baseCompany:  1 })[0];
           $scope.purchaseInvoiceData.company=foundItemDest.id;
           }).error(function(datas) {
       });
       
       $http.get('app/purchaseinvoice/getSupplierList').success(function(datas) {
           $scope.supplierList = datas;
           }).error(function(datas) {
       });
       
       $http.get('app/purchaseinvoice/getPurchaseNo').success(function(datas) {
           $scope.purchaseOrderList = datas;
           }).error(function(datas) {
       });

      $http.get('app/purchaseinvoice/getAccountList').success(function(datas) {
           $scope.accountList = datas;
           $scope.accountListData.push($scope.accountList);

           }).error(function(datas) {
       });

      $http.get('app/purchaseinvoice/getCurrencyList').success(function(datas) {
          $scope.currencyList = datas;
          }).error(function(datas) {
      });
     

      // code added for attribute dropdown list
      
      $http.get('app/commonUtility/getVoyageList').success(function(datas) {
          $scope.voyageList = datas;
          }).error(function(datas) {
      });

   };

   $scope.getDropdownvalue();

   /**
    * Calculation  BC, TC and Total Amount on header
    */
 
  // BC to TC Amt on header
   $scope.amountCalculation= function(bcamount){
       //$scope.purchaseInvoiceData.exchangeRate = ($scope.purchaseInvoiceData.tcAmount/((isNaN(parseFloat(localAmount, 10))?0:localAmount))).toFixed(3);
       
       
       if(bcamount!=undefined){
           //$scope.purchaseInvoiceData.bcAmount =  Math.floor(((isNaN(parseFloat(USDAmount, 10))?0:USDAmount) / parseFloat($scope.purchaseInvoiceData.exchangeRate))*100)/100;
           if($scope.purchaseInvoiceData.tcAmount!=0 && $scope.purchaseInvoiceData.tcAmount!="" && $scope.purchaseInvoiceData.tcAmount!=undefined){
               $scope.purchaseInvoiceData.exchangeRate =($scope.purchaseInvoiceData.tcAmount/parseFloat(bcamount)).toFixed(3);
           }
           else if($scope.purchaseInvoiceData.exchangeRate!=0 && $scope.purchaseInvoiceData.exchangeRate!="" && $scope.purchaseInvoiceData.exchangeRate!=undefined){
                 var bcAmt = (parseFloat(bcamount) *  $scope.purchaseInvoiceData.exchangeRate);
                 $scope.purchaseInvoiceData.tcAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
             }
             else{
                 $scope.purchaseInvoiceData.exchangeRate=1.0;
                 var bcAmt = (parseFloat(bcamount) * $scope.purchaseInvoiceData.exchangeRate);
                 $scope.purchaseInvoiceData.tcAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
             }
         }else{
             $scope.purchaseInvoiceData.tcAmount = 0;
         }
       
       
       /*if(bcamount>0){
           if($scope.purchaseInvoiceData.exchangeRate!=0 && $scope.purchaseInvoiceData.exchangeRate!=""){
               $scope.purchaseInvoiceData.exchangeRate =($scope.purchaseInvoiceData.tcAmount/parseFloat(bcamount)).toFixed(3);
           }if($scope.purchaseInvoiceData.tcAmount==0){
               $scope.purchaseInvoiceData.exchangeRate=1;
               $scope.purchaseInvoiceData.tcAmount = (parseFloat(bcamount) * $scope.purchaseInvoiceData.exchangeRate);
           }
           else{
               $scope.purchaseInvoiceData.exchangeRate=1.0;
               $scope.purchaseInvoiceData.exchangeRate = ($scope.purchaseInvoiceData.tcAmount/parseFloat(bcamount)).toFixed(3);
           }
       }else{
           //do nothing here...
       }*/
   }
   

   //TC to BC Amt on header
   $scope.amountLocalCalculation= function(tcAmount){
       debugger;
       if(tcAmount!=undefined){
         //$scope.purchaseInvoiceData.bcAmount =  Math.floor(((isNaN(parseFloat(USDAmount, 10))?0:USDAmount) / parseFloat($scope.purchaseInvoiceData.exchangeRate))*100)/100;
           if($scope.purchaseInvoiceData.exchangeRate!=0 && $scope.purchaseInvoiceData.exchangeRate!=""){
               var bcAmt = (parseFloat(tcAmount) / $scope.purchaseInvoiceData.exchangeRate);
               $scope.purchaseInvoiceData.bcAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
           }
           else{
               $scope.purchaseInvoiceData.exchangeRate=1.0;
               var bcAmt = (parseFloat(tcAmount) / $scope.purchaseInvoiceData.exchangeRate);
               $scope.purchaseInvoiceData.bcAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
           }
       }else{
           $scope.purchaseInvoiceData.bcAmount = 0;
       }       
   }
   $scope.checkIsNaN = function(value){
       if(isNaN(value))
           value = 0
           
       return value;
   }
    
   
   /**
    * amount calculation on detail table
    */
   
   //BC to TC, exgRate on detail 
   $scope.amountCalculationBCTable= function(bcAmount,index,row){
      // row.exchangeRate = Math.floor((parseFloat(row.tcAmount)/parseFloat(bcamount, 10))*100)/100;
      // $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);
       
       if(bcAmount!=undefined){
           //$scope.purchaseInvoiceData.bcAmount =  Math.floor(((isNaN(parseFloat(USDAmount, 10))?0:USDAmount) / parseFloat($scope.purchaseInvoiceData.exchangeRate))*100)/100;
           if(row.tcAmount!=0 && row.tcAmount!=""  && row.tcAmount!=undefined){
               row.exchangeRate =(row.tcAmount/parseFloat(bcAmount)).toFixed(3);
               
               $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);
           }
           else if(row.exchangeRate!=0 && row.exchangeRate!=""  && row.exchangeRate!=undefined){
                 var bcAmt = (parseFloat(bcAmount) *  row.exchangeRate);
                 row.tcAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
                 $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);
             }
             else{
                 row.exchangeRate=1.0;
                 var bcAmt = (parseFloat(bcAmount) * row.exchangeRate);
                 row.tcAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
                 $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);
             }
         }else{
             row.tcAmount =0;
         }
       
       
       
/*        if(bcAmount>0){
           if(row.exchangeRate!=0 && row.exchangeRate!=""){
               row.exchangeRate =(row.tcAmount/parseFloat(bcAmount)).toFixed(3);
               
               $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);
           }if(row.tcAmount==0){
               row.exchangeRate=1;
               row.tcAmount = (parseFloat(bcAmount) * row.exchangeRate);
               $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);
           }
           else{
               row.exchangeRate = 1.0;
               row.exchangeRate = (row.tcAmount/parseFloat(bcAmount)).toFixed(3);
               $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);
           }
       }else{
           //do nothing here...
       }*/
   }

   
   
   //tc to bc amt on detail
   $scope.amountCalculationTCTable= function(tcAmount,index,row){
       //row.bcAmount = Math.floor((parseFloat(tcamount, 10) / parseFloat(row.exchangeRate))*100)/100
       //$scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);
       
       if(row.exchangeRate!=0 && row.exchangeRate!=""){
           var bcAmt = (parseFloat(tcAmount) / row.exchangeRate);
           row.bcAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
           $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);
           /*if(row.estAmount>=row.bcAmount){*/
               row.balanceAmount = (row.estAmount- row.bcAmount).toFixed(2);
           /*}else{*/
               //row.balanceAmount = 0;
             /*  logger.logError(row.bcAmount +": Approved amount shold be less than or equal to Estimates amount!");
               row.balanceAmount =0; 
               row.bcAmount=0;
               row.tcAmount=0;*/
           /*}*/ 
       }
       else{
           row.exchangeRate=1.0;
           var bcAmt  = (parseFloat(tcAmount) / row.exchangeRate);
           row.bcAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
           $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);
       }
   }

   $scope.amountCalculationexchange= function(exchagerate,index,row){
       if(exchagerate>0){
           if(parseFloat(exchagerate) < row.fromCurrency || parseFloat(exchagerate) > row.toCurrency){
               logger.logError("Row "+row.siNo+" : Please Enter Exchange Rate Between "+row.fromCurrency+" and "+
                       row.toCurrency);      
               row.exchangeRate=0;
           }else{
               if(isNaN(parseFloat(row.tcAmount, 10))){
                   if(isNaN(parseFloat(row.bcAmount, 10))){
                       var bcAmt = ((isNaN(parseFloat(row.tcAmount, 10))?0:row.tcAmount) / parseFloat(exchagerate));
                       var tcAmt = ((isNaN(parseFloat(row.bcAmount, 10))?0:row.bcAmount) * parseFloat(exchagerate));
                       
                       row.bcAmount = parseFloat(bcAmt).toFixed(2);
                       row.tcAmount = parseFloat(tcAmt).toFixed(2);
                   }else{
                       var tcAmt =  ((isNaN(parseFloat(row.bcAmount, 10))?0:row.bcAmount) * parseFloat(exchagerate));
                       row.tcAmount = parseFloat(tcAmt).toFixed(2);
                   }
               }else {
                   var bcAmt = ((isNaN(parseFloat(row.tcAmount, 10))?0:row.tcAmount) / parseFloat(exchagerate));
                   row.bcAmount = parseFloat(bcAmt).toFixed(2);
               }
            
               $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);
           }
           
       }else{
           row.bcAmount = 0;
           $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);
       }
   }
   
  
   
   $scope.calculateTotalAmount = function(purchanceInvoiceDetail){
       var totalBCAmount=0.0,totalTCAmount=0.0;
       angular.forEach(purchanceInvoiceDetail, function(row, index) {
           totalBCAmount = totalBCAmount+parseFloat(row.bcAmount);
           totalTCAmount = totalTCAmount+parseFloat(row.tcAmount);
       });
       $scope.totalTCAmount = totalTCAmount.toFixed(2);
       $scope.totalBCAmount = totalBCAmount.toFixed(2);
   };
   
   
   $scope.$watch('purchaseInvoiceData.currency', function(newValue, oldValue) {
       if (newValue != '' && newValue != undefined) {
           // get exchange rate for currency
           /*if($scope.supplierDraft == $scope.purchaseInvoiceData.supplier && $scope.currencyDraft == newValue){
               $scope.purchaseInvoiceData.exchangeRate=$scope.exchangeRateDraft;
               //$scope.purchaseInvoiceData.fromCurrency=$scope.fromCurrencyDraft;
               //$scope.purchaseInvoiceData.toCurrency=$scope.toCurrencyDraft;
               $scope.purchaseInvoiceData.currency=$scope.currencyDraft;
               
               $scope.exchageratehdr(data.exchangeRate);
           }else{*/
               $http.get('app/commonUtility/getExchangeRateWithCurrency?currencyCode='+newValue).success(function(data){
                   if(data.success){
                       
                       $scope.purchaseInvoiceData.fromCurrency=data.fromCurrency;
                       $scope.purchaseInvoiceData.toCurrency=data.toCurrency;  
                        
                       if($scope.supplierDraft == $scope.purchaseInvoiceData.supplier && $scope.currencyDraft == newValue){
                           $scope.purchaseInvoiceData.exchangeRate=$scope.exchangeRateDraft;
                           $scope.exchageratehdr($scope.purchaseInvoiceData.exchangeRate);
                       }else{
                           $scope.purchaseInvoiceData.exchangeRate=data.exchangeRate;
                           $scope.exchageratehdr(data.exchangeRate);
                       }
                       
                       
                   }else{
                       $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].exchangeRate='';
                   }                
               }).error(function(data) {
               });
           /*}*/
           
       }
   });
  
   $scope.exchageratehdr=function(excahgerate){
       debugger;
       if(excahgerate>0){
           if(parseFloat(excahgerate) < $scope.purchaseInvoiceData.fromCurrency || parseFloat(excahgerate) > $scope.purchaseInvoiceData.toCurrency){
               logger.logError("Please Enter Exchange Rate Between "+$scope.purchaseInvoiceData.fromCurrency+" and "+
                       $scope.purchaseInvoiceData.toCurrency);       
               $scope.purchaseInvoiceData.exchangeRate=0;
           }else{
               if(isNaN(parseFloat($scope.purchaseInvoiceData.tcAmount, 10))){                   
                   if(isNaN(parseFloat($scope.purchaseInvoiceData.bcAmount, 10))){
                       var bcAmt = ((isNaN(parseFloat( $scope.purchaseInvoiceData.tcAmount, 10))?0: $scope.purchaseInvoiceData.tcAmount) / parseFloat(excahgerate));
                       var tcAmt = ((isNaN(parseFloat($scope.purchaseInvoiceData.bcAmount, 10))?0:$scope.purchaseInvoiceData.bcAmount) * parseFloat(excahgerate));
                       
                       $scope.purchaseInvoiceData.tcAmount = parseFloat(tcAmt).toFixed(2);
                       $scope.purchaseInvoiceData.bcAmount = parseFloat(bcAmt).toFixed(2);
                   }else{
                       var tcAmt = ((isNaN(parseFloat($scope.purchaseInvoiceData.bcAmount, 10))?0:$scope.purchaseInvoiceData.bcAmount) * parseFloat(excahgerate));
                       $scope.purchaseInvoiceData.tcAmount = parseFloat(tcAmt).toFixed(2);
                   }
               }else {
                   var bcAmt = ((isNaN(parseFloat( $scope.purchaseInvoiceData.tcAmount, 10))?0: $scope.purchaseInvoiceData.tcAmount) / parseFloat(excahgerate));
                   $scope.purchaseInvoiceData.bcAmount = parseFloat(bcAmt).toFixed(2);
               }
           } 
       }else{
           excahgerate=0;
           if(parseFloat(excahgerate) < $scope.purchaseInvoiceData.fromCurrency || parseFloat(excahgerate) > $scope.purchaseInvoiceData.toCurrency){
               logger.logError("Please Enter Exchange Rate Between "+$scope.purchaseInvoiceData.fromCurrency+" and "+
                       $scope.purchaseInvoiceData.toCurrency);       
               excahgerate=0;
           }else{
               $scope.purchaseInvoiceData.bcAmount = parseFloat(0).toFixed(2);
           }             
       }           
    }
   
   $scope.logValidExgRateErrorMessage = "";
   
   $scope.validateExchangeRate = function(purchaseInvoiceData){
       debugger;
       var HdrLogErrMessage="",DtlLogErrMessage = "",loggerMsg="", isFlag=true;
       if(parseFloat(purchaseInvoiceData.exchangeRate) < purchaseInvoiceData.fromCurrency 
               || parseFloat(purchaseInvoiceData.exchangeRate) > purchaseInvoiceData.toCurrency){
           HdrLogErrMessage="Header: Please Enter Exchange Rate Between "+purchaseInvoiceData.fromCurrency+" and "+
                   purchaseInvoiceData.toCurrency+"<br><br>";      
           purchaseInvoiceData.exchangeRate=0;
           isFlag = false;
         
       }
       var pinLength= purchaseInvoiceData.purchaseInvoiceDetail.length;
       if(pinLength>0){
           angular.forEach(purchaseInvoiceData.purchaseInvoiceDetail,function(row,index){
           
               if(parseFloat(row.exchangeRate) < row.fromCurrency 
                       || parseFloat(row.exchangeRate) > row.toCurrency){
                   if(DtlLogErrMessage==""){
                       DtlLogErrMessage = "Row "+row.siNo+" : Please Enter Exchange Rate Between "+row.fromCurrency+" and "+
                       row.toCurrency+"<br>";      
              
                       row.exchangeRate=0;
                       
                   }else{
                       DtlLogErrMessage += "Row "+row.siNo+" : Please Enter Exchange Rate Between "+row.fromCurrency+" and "+
                       row.toCurrency;
                       
                       row.exchangeRate=0;                           
                   }                       
               }
           });   
           loggerMsg = HdrLogErrMessage+DtlLogErrMessage;
           if(loggerMsg !=""){
               isFlag = false;
               $scope.logValidExgRateErrorMessage = loggerMsg;                   
           }                   
       }         
       return isFlag;
   }
   
   $scope.purchaseInvoiceData.isPartial = 'N';
   $scope.setStatus = function(row) {
       if(row.allocType){
           row.status='P';
           $scope.purchaseInvoiceData.isPartial = 'Y';
       }
       if(!row.allocType){
           row.status='A'
           $scope.purchaseInvoiceData.isPartial = 'N';
       }
   }
    
   var disbursementNo=$stateParams.disbursementNo;
   console.log(disbursementNo);
   debugger;
   if(disbursementNo == undefined || disbursementNo == null || disbursementNo ==""){
       logger.logError("Please try again later.");
   }else{
       debugger;
       $http.get('app/disbursementinvoice/getViewPIAData?disbursementNo='+disbursementNo).success(function(data) {
           debugger;
           $scope.purchaseInvoiceData = data;
           $scope.purchaseInvoiceDataDft = data;
           
           $scope.exchangeRateDraft = data.exchangeRate;
           $scope.supplierDraft = data.supplier;
           $scope.currencyDraft = data.currency;
           $scope.fromCurrencyDraft = data.fromCurrency;
           $scope.toCurrencyDraft = data.toCurrency;
           console.log($scope.purchaseInvoiceData);
       }).error(function(data) {
           logger.logError("Please try again later.");
       });
       $scope.cancel = function() {
             $location.path("/controlscreen/voyageProvisonalAllocation");
       };
   }
   
   
   
   $scope.onSubmit = function(purchaseInvoiceForm,purchaseInvoiceData) {
       debugger;
       console.log($scope.purchaseInvoiceData);
       $scope.purchaseInvoiceData.puchaseInvoiceDate = $('#purchase_invoice_date').val();
       $scope.purchaseInvoiceData.partyInvoiceDate = $('#party_invoice_date').val();
       $scope.purchaseInvoiceData.dueDate = $('#due_date').val();
       $scope.isSuccess=true;
       $scope.purchaseInvoiceData.shortProvision=false;
       $scope.purchaseInvoiceData.excessProvision=false;
       $scope.chkEstBcAmt = false;

       if(parseFloat($scope.purchaseInvoiceData.exchangeRate) < $scope.purchaseInvoiceData.fromCurrency || parseFloat($scope.purchaseInvoiceData.exchangeRate) > $scope.purchaseInvoiceData.toCurrency){
           logger.logError("Please Enter Exchange Rate Between "+$scope.purchaseInvoiceData.fromCurrency+" and "+
                   $scope.purchaseInvoiceData.toCurrency);
       }else{
       if (new validationService().checkFormValidity($scope.purchaseInvoiceForm)) {
           /*if((parseFloat($scope.totalBCAmount)==parseFloat($scope.purchaseInvoiceData.bcAmount))){*/
               console.log($scope.purchaseInvoiceData);
               
               $http.post('app/disbursementinvoice/approveProvisionAlloc', $scope.purchaseInvoiceData).success(function(result) {
                   if (result.success) {                       
                           $location.path("/controlscreen/voyageProvisonalAllocation");
                           logger.logSuccess("Saved successfully");
                   } else {
                       logger.logError(" Unable to allocate Exist");
                   }

               }).error(function(data) {
                   console.log(data);
               });
               
               
               
           /*}*/
           /*else{
               logger.logError("Amount Should Be Same");
           }*/
       } else {
           toaster.pop('error', "Please fill the required fields", 
                   logger.getErrorHtmlNew($scope.purchaseInvoiceForm.$validationSummary), 5000, 'trustedHtml');
       }
      }
   };
   
   
   $scope.savedtl = function(purchaseInvoiceForm,purchaseInvoiceData){
       console.log($scope.purchaseInvoiceData);
       $scope.purchaseInvoiceData.puchaseInvoiceDate = $('#purchase_invoice_date').val();
       $scope.purchaseInvoiceData.partyInvoiceDate = $('#party_invoice_date').val();
       $scope.purchaseInvoiceData.dueDate = $('#due_date').val();
       $scope.isSuccess=true;
       $scope.purchaseInvoiceData.shortProvision=false;
       $scope.purchaseInvoiceData.excessProvision=false;
       $scope.chkEstBcAmt = false;
       var isExgRateValid = $scope.validateExchangeRate($scope.purchaseInvoiceData);
       
       if(parseFloat($scope.purchaseInvoiceData.exchangeRate) < $scope.purchaseInvoiceData.fromCurrency || parseFloat($scope.purchaseInvoiceData.exchangeRate) > $scope.purchaseInvoiceData.toCurrency){
           logger.logError("Please Enter Exchange Rate Between "+$scope.purchaseInvoiceData.fromCurrency+" and "+
                   $scope.purchaseInvoiceData.toCurrency);
       }else{
       
       
       var isExgRateValid = $scope.validateExchangeRate($scope.purchaseInvoiceData);
       if(isExgRateValid){
       if(!$scope.edit){
           console.log($scope.purchaseInvoiceData);
           /*if((parseFloat($scope.totalBCAmount)==parseFloat($scope.purchaseInvoiceData.bcAmount))){*/
                  
                $http.post('app/disbursementinvoice/updateProvisionAlloc', $scope.purchaseInvoiceData).success(function(result) {
                   if (result.success) {
                       if(!$scope.purchaseInvoiceData.shortProvision && !$scope.purchaseInvoiceData.excessProvision){
                           if(result.code!=''){
                              /* var url = 'app/disbursementinvoice/print?invoiceNo=' + result.code;
                               var wnd = $window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
                               wnd.print();*/
                           }
                           $location.path("/controlscreen/voyageProvisonalAllocation");
                           logger.logSuccess("Approved successfully");
                       }else{
                          /* $location.path("/controlscreen/voyageProvisonalAllocation");
                           logger.logSuccess("Saved successfully in draft mode");*/
                       }
                       
                   } else {
                       logger.logError(" Unable to allocate Exist");
                   }

               }).

               error(function(data) {
                   console.log(data);
               });
           /*}
           else
               logger.logError("Amount Should Be Same");*/
       }else{
           logger.logError("Unable to save.Please try again");
       }
       }else{
           logger.logError($scope.logValidExgRateErrorMessage);
       }
       }
   }
    
    
    
});




app.controller('tableCtrl', function($scope,$http, $filter,logger){
    
    /*Voyage On Change...............*/
    $scope.$watch('purchaseInvoiceData.purchaseInvoiceDetail[trIndex].voyageCode', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            debugger;
            if($scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode != "" && $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode != undefined){

          //  if($scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode == '50070007'){
                var isSelect=$scope.estimatePartiallAllocation();
                if(!isSelect){
                console.log($scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index]);
                $http.post('app/disbursementinvoice/getEstAmount',$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index]).success(function(data) {
                    console.log(data);
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].estAmount=0; 
                    debugger;
                    if(data.estAmount != 0){
                            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].estAmount=data.estAmount; 
                    }else{
                        if(data.isApproved != 'N'){
                            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].estAmount=data.estAmount; 
                            if(data.actualEstAmt== 0){
                                if($scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode=='20050001'||$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode=='20050002'
                                    ||$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode=='20050003' ||$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode=='20050004'
                                        ||$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode=='20050005'||$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode=='20050017'){
                                    
                                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].estAmount=0; 
                                    logger.logError("Estimation amount not available !.."); 
                                    
                                }                           
                           
                               
                            }else{
                                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].estAmount=0; 
                                logger.logError("Estimation already allocated !..");
                                
                            }
                            /*if(data.actualEstAmt!= 0){
                                if($scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode=='20050001'||$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode=='20050002'
                                    ||$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode=='20050003' ||$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode=='20050004'
                                        ||$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode=='20050005'||$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode=='20050017'){
                                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].estAmount=data.actualEstAmt; 
                                }                           
                            }else{
                                logger.logError("Estimation amount not available !.."); 
                            }*/
                        }else{
                            logger.logError("Estimation not approved for this port !.."); 
                            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].estAmount=0; 
                        }
                        
                        
                       // $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].estAmount=0.0;
                    }
                    
                }).error(function(data) {
                    logger.logError("Please try again later.");
                });
            }  
          //  }else{
                $http.post('app/estimates/port', newValue).success(function(result) {
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portList = result;
                }).error(function(data) {
                    logger.logError("Please try again later.");
                });
         //   }
            }else{
                logger.logError("Please select Account Name.");
            }
            
            
            
        }else{
            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portList =[];
        }
    });
    
    $scope.$watch('purchaseInvoiceData.purchaseInvoiceDetail[trIndex].currency', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            // get exchange rate for currency
            /*$http.get('app/commonUtility/getDefaultExchangeRate?currencyCode='+newValue).success(function(data)*/
            $http.get('app/commonUtility/getExchangeRateWithCurrency?currencyCode='+newValue).success(function(data){
                if(data.success){
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].fromCurrency=data.fromCurrency;
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].toCurrency=data.toCurrency;
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].exchangeRate=data.exchangeRate; 
                    $scope.amountCalculationexchange(data.exchangeRate,[$scope.$index],$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index]);
                }else{
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].exchangeRate='';
                }                
            }).error(function(data) {
            });
        }
    });
    $scope.clearPartiallAllocation= function(indx){
        
        indx++;
     //   alert(indx);
        for(var i=indx;i<$scope.purchaseInvoiceData.purchaseInvoiceDetail.length;i++){
        //    alert(i);
            $scope.purchaseInvoiceData.purchaseInvoiceDetail[i].estAmount=0;
            $scope.purchaseInvoiceData.purchaseInvoiceDetail[i].tcAmount=0;
            $scope.purchaseInvoiceData.purchaseInvoiceDetail[i].bcAmount=0;
            $scope.purchaseInvoiceData.purchaseInvoiceDetail[i].balanceAmount=0;
        }
    }
    
    $scope.estimatePartiallAllocation= function(){
        debugger;
        var isSelect=false,first=true,first1=false;
        var estAmt=$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].estAmount;
       for(var i=0;i<$scope.purchaseInvoiceData.purchaseInvoiceDetail.length;i++){
           
          /* if($scope.$index==i && $scope.purchaseInvoiceData.purchaseInvoiceDetail[i].status=='A' && !first1){
               if($scope.purchaseInvoiceData.purchaseInvoiceDetail[i].balanceAmount!=''){                 
                  
                       estAmt =parseFloat($scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].balanceAmount);
                   
               }
               first1=true;
               $scope.clearPartiallAllocation((i++));
               isSelect=true;
               break;
           } */
            if( $scope.$index!=i && $scope.purchaseInvoiceData.purchaseInvoiceDetail[i].accountHeadCode==$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode  
                && $scope.purchaseInvoiceData.purchaseInvoiceDetail[i].portCode==$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode 
                && $scope.purchaseInvoiceData.purchaseInvoiceDetail[i].voyageCode==$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].voyageCode)
            {
                if($scope.purchaseInvoiceData.purchaseInvoiceDetail[i].status=='P'){
                    if($scope.purchaseInvoiceData.purchaseInvoiceDetail[i].balanceAmount!=''){
                        if(first){
                            estAmt =parseFloat($scope.purchaseInvoiceData.purchaseInvoiceDetail[i].balanceAmount);
                            first=false;
                        }
                        if(estAmt>parseFloat($scope.purchaseInvoiceData.purchaseInvoiceDetail[i].balanceAmount)){
                            estAmt =parseFloat($scope.purchaseInvoiceData.purchaseInvoiceDetail[i].balanceAmount);
                        }
                    }
                    isSelect=true;
                }else{
                    estAmt=0;
                    break;
                }        
            }
        }
       if(isSelect){
           $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].estAmount=estAmt;
       }
       return isSelect;
     }
    /*$scope.$watch('purchaseInvoiceData.purchaseInvoiceDetail[trIndex].status', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            var isSelect=$scope.estimatePartiallAllocation();
        }
    });*/
    
    $scope.$watch('purchaseInvoiceData.purchaseInvoiceDetail[trIndex].portCode', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
           var isSelect=$scope.estimatePartiallAllocation();
            if(!isSelect){
            console.log($scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index]);
            $http.post('app/disbursementinvoice/getEstAmount',$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index]).success(function(data) {
                console.log(data);
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].estAmount=0; 
                debugger;
                if(data.estAmount != 0){
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].estAmount=data.estAmount; 
                }else{
                    if(data.isApproved != 'N'){

                        if(data.actualEstAmt== 0){
                            if($scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode=='20050001'||$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode=='20050002'
                                ||$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode=='20050003' ||$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode=='20050004'
                                    ||$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode=='20050005'||$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode=='20050017'){
                                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].estAmount=0; 
                                logger.logError("Estimation amount not available !.."); 
                            }                           
                       
                           
                        }else{
                            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].estAmount=0; 
                            logger.logError("Estimation already allocated !..");
                        }
                        /*if(data.actualEstAmt!= 0){
                            if($scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode=='20050001'||$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode=='20050002'
                                ||$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode=='20050003' ||$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode=='20050004'
                                    ||$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode=='20050005'||$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode=='20050017'){
                                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].estAmount=data.actualEstAmt; 
                            }                           
                        }else{
                            logger.logError("Estimation amount not available !.."); 
                        }*/
                    }else{
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].estAmount=0; 
                        logger.logError("Estimation not approved for this port !.."); 
                    }
                    
                    
                   // $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].estAmount=0.0;
                }
                
            }).error(function(data) {
                logger.logError("Please try again later.");
            });
        }
        }
    });
    
    $scope.$watch('purchaseInvoiceData.purchaseInvoiceDetail[trIndex].status', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
          
           if(newValue=='A'){
               $("#balanceAmount"+$scope.$index).attr("disabled", "disabled");
               $("#balanceAmount"+$scope.$index).val(0);
              
           }else{
               debugger;
               $("#balanceAmount"+$scope.$index).removeAttr("disabled"); 
               if($("#bcAmount"+$scope.$index).val()!='' && $("#bcAmount"+$scope.$index).val()>0){
                   $("#balanceAmount"+$scope.$index).val($("#estAmount"+$scope.$index).val()- $("#bcAmount"+$scope.$index).val());
               }
               
           }
        }
    });
    
});
