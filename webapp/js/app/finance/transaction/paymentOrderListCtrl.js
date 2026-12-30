'use strict';
app.controller('paymentOrderController', function($scope, $rootScope, $http, $location, logger, utilsService, ngDialog, $state,sharedProperties,$window,$timeout) {

    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 20;
    $scope.emptyObject = {};
    
    $scope.getPaymentOrderList = function() {
        var url = 'app/paymentorder/orderList?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.get(url).success(function(data) {
            if (data.success == true && !utilsService.isUndefinedOrNull(data.lPaymentOrderBean)) {
               for(var i =0;i<data.lPaymentOrderBean.length;i++){
                    var dateSplitted = data.lPaymentOrderBean[i].paymentOrderDate.split("-").reverse().join("/");
                    var  ms = Date.parse(dateSplitted);
                    console.log(dateSplitted +" : " +ms)
                    data.lPaymentOrderBean[i].paymentOrderDate1=ms;
                     } 
               // $scope.rowCollection =data.lPaymentOrderBean;
            }
            console.log(data.lPaymentOrderBean);
            angular.forEach(data.lPaymentOrderBean, function(row, index) {
                $scope.rowCollection.push({
                    supplierName :row.supplierName,
                    paymentOrderNo:row.paymentOrderNo,
                    companyCode :row.poCompanyCode,
                    pocurrency:row.pocurrency,
                    poexchangeRate:row.poexchangeRate,
                    accountHeadCode:'',
                    paymentOrderDate:row.paymentOrderDate,
                    supplierCode :row.supplierCode,
                    paymentOrderTCAmount:row.paymentOrderTCAmount,
                    paymentOrderBCAmount:row.paymentOrderBCAmount});
                    });
            console.log( $scope.rowCollection);
            $scope.$watch('rowCollection', function(newValue, oldValue) {
                
                angular.forEach($scope.rowCollection, function(row, index) {
                $timeout(function() {
                    $('#chequeDate'+index).datetimepicker({
                        format : 'DD/MM/YYYY',
                        pickTime: false
                    }) 
                }, 500);
                });
            },true);
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        $scope.offsetCount = $scope.offsetCount + $scope.limitCount;
    };
    
    

    $scope.getPaymentOrderList();
    
    $scope.getDropdownvalue = function() {
          $http.get('app/paymentorder/acctHead').success(function(data) {
              $scope.acctHeadList = data.acctHeadList;
          });
          
          
          $http.get('app/usermaster/getCompanyList?formCode='+$('#form_code_id').val()).success(function(datas) {
              $scope.companyList = datas;
              }).error(function(datas) {
          });
      };
    $scope.getDropdownvalue(); 
    
   /* $scope.selectOne = function(position, displayedCollection) {
        angular.forEach(displayedCollection, function(row, index) {
            if (position != index) {
                row.select = false;
            } else {
                row.select = true;
            }
        });
    }*/
    
    $scope.onAccountHeadChange = function(accountHeadCode,row) {
        
        $http.post('app/paymentorder/CurrList', accountHeadCode).success(function(data) {
            console.log("Currency List :::::::::::::: ");
            debugger;
          
            row.currency=data.currRateList[0].currency;
            row.exchangeRate=data.currRateList[0].exchangeRate;
            if(row.paidAmountTC=='' || row.paidAmountTC==undefined){
            row.paidAmountTC=row.paymentOrderTCAmount.toFixed(2);
            }
            if(row.paidAmountBC=='' || row.paidAmountTC==undefined){
            row.paidAmountBC =(row.paymentOrderTCAmount/ row.exchangeRate).toFixed(2);
            }
            
        });
    };
    
    
    $scope.validateDataforPaymentGeneration=function(selectedrow){
        
        angular.forEach(selectedrow, function(row, index) {
            $scope.isBreak=true;
            if($scope.isBreak){
            if(row.accountHeadCode !="" && row.accountHeadCode !=null && row.currency !="" && row.currency != null &&
                    row.exchangeRate !="" && row.exchangeRate !=0 && row.paidAmountBC !="" &&
                    row.paidAmountBC !=0 && row.paidAmountTC !="" && row.paidAmountTC !=0  ){
                $scope.isValidateSucess =true;
            }else{
                $scope.isValidateSucess =false;
                $scope.isBreak =false;
            }
            }
        });
    }
    
    $scope.generatePayment=function(displayedCollection){
        
        $scope.selectedrow=[];
        var select,exchangeRate,currency,pocurrency,poexchangeRate,paymentOrderBCAmount,paidAmountBC;
        
        angular.forEach(displayedCollection, function(row, index) {
            var check =row.select;
            
            row.chequeDate =$('#chequeDateVal'+index).val();
            if (check ==true) {
                delete row['select'];
                $scope.selectedrow.push(row);
                select=check;
                exchangeRate=row.exchangeRate;
                currency=row.currency;
                pocurrency=row.pocurrency;
                poexchangeRate=row.poexchangeRate;
                paymentOrderBCAmount=row.paymentOrderBCAmount;
                paidAmountBC=row.paidAmountBC;
            }else{
                
            }
        });
        if($scope.selectedrow.length>0){
        if(select&&pocurrency==currency&&poexchangeRate!=exchangeRate)
        {
            
            $timeout(function() {
                exchangeRate='';
                logger.logError("POR of Invoice(s) Currency is\n"+pocurrency+"\nand Exrate is\n" +poexchangeRate+"\n. Please select same Exrate\n");


            }, 1000, false);  
        }
        else if(parseFloat(paymentOrderBCAmount)<parseFloat(paidAmountBC)){
            $timeout(function() {
                logger.logError("The Amount is exceed...");

            }, 1000, false);
        }
        else{
      
        	if ($scope.selectedrow.length === 1) {
        	    var row = $scope.selectedrow[0];

        	    if (Number(row.paymentOrderBCAmount) !== Number(row.paidAmountBC)) {
        	    	logger.logError("Both BC Amounts should be the same if no adjustment has been added. For partial payments, please use Manual Allocation in the Cash Bank Payment module");
        	        return;
        	    }
        	}
        	
           $scope.isValidateSucess =false;
           $scope.validateDataforPaymentGeneration($scope.selectedrow);
           if($scope.isValidateSucess){
               
               $scope.lPaymentOrderBean =$scope.selectedrow;
               $http.post('app/paymentorder/generatePayment', $scope.lPaymentOrderBean).success(function(data) {
                   
                   if (data.success == true) {
                       logger.logSuccess("Payment generated successfully!");
                       $state.reload();
                       $scope.getPaymentOrderList();
                   }else if(data.message!=''){
                      logger.logError(data.message);
                   } else{
                      logger.logError("Payment generated unSuccesfull"); 
                   }
               }).error(function(data) {
                   console.log("data" + data);
               });
           }else{
               logger.logError("Some of the selected row(s) not entered properly...");
           }
      
       
      }
        
        }else{
            logger.logError("Please Select Atleast one row!...");
        }
        
    }
    
  
});

app.controller('tableCtrl', function($scope,$http, $filter,logger,$timeout){
    $scope.disable=false;
    //$scope.original=false;
  //  $scope.displayedCollection[$scope.$index].delobj=true;
    
    
  $scope.acctlist = [];
    
    var acct = {};
    acct.id = '60170001';
    acct.text = '60170001-BANK CHARGES';
    $scope.acctlist.push(acct);

    acct = {};
    acct.id = '80000001';
    acct.text = '80000001-EXCHANGE LOSS';
    $scope.acctlist.push(acct);
    
    acct = {};
    acct.id = '70000002';
    acct.text = '70000002-EXCHANGE GAIN';
    $scope.acctlist.push(acct);
    
    
    $scope.$watch('displayedCollection[trIndex].accountHeadCode', function(newValue, oldValue) {
        
        if (newValue != '' && newValue != undefined) {
            $http.post('app/paymentorder/CurrList', newValue).success(function(data) {
            console.log("Currency List :::::::::::::: ");
            if($scope.displayedCollection[$scope.$index].select==false||$scope.displayedCollection[$scope.$index].select==undefined){
                if($scope.displayedCollection[$scope.$index].pocurrency==data.currRateList[0].currency){
                    $scope.displayedCollection[$scope.$index].currency=data.currRateList[0].currency;
                    $scope.displayedCollection[$scope.$index].exchangeRate=$scope.displayedCollection[$scope.$index].poexchangeRate;
                    $scope.displayedCollection[$scope.$index].paidAmountTC=$scope.displayedCollection[$scope.$index].paymentOrderTCAmount;
                    $scope.displayedCollection[$scope.$index].paidAmountBC=$scope.displayedCollection[$scope.$index].paymentOrderBCAmount;
                   // $scope.disable=true;
                    
                }else{
                    $scope.displayedCollection[$scope.$index].currency=data.currRateList[0].currency;
                 //   $scope.displayedCollection[$scope.$index].exchangeRate=data.currRateList[0].exchangeRate; undefined
                    $http.get('app/commonUtility/getDatebasedExchangeRate?currencyCode='+$scope.displayedCollection[$scope.$index].currency+'&invoicedate='+$scope.displayedCollection[$scope.$index].paymentOrderDate).success(function(data) {
                        
                   	 $scope.displayedCollection[$scope.$index].exchangeRate=data;
                   }).error(function(data) {
                   });
                  
                    //$scope.displayedCollection[$scope.$index].paidAmountBC =($scope.displayedCollection[$scope.$index].paymentOrderBCAmount ).toFixed(2);
                    if($scope.displayedCollection[$scope.$index].paidAmountTC=='' || $scope.displayedCollection[$scope.$index].paidAmountTC==undefined){
                    $scope.displayedCollection[$scope.$index].paidAmountTC=($scope.displayedCollection[$scope.$index].paymentOrderBCAmount*data.currRateList[0].exchangeRate).toFixed(2);
                    }
                    if($scope.displayedCollection[$scope.$index].paidAmountBC=='' || $scope.displayedCollection[$scope.$index].paidAmountBC==undefined){
                    $scope.displayedCollection[$scope.$index].paidAmountBC=($scope.displayedCollection[$scope.$index].paidAmountTC/data.currRateList[0].exchangeRate).toFixed(2); 
                    }
                }
                if($scope.displayedCollection[trIndex+1].delobj){
                $scope.displayedCollection[$scope.$index+1].paymentOrderBCAmount=($scope.displayedCollection[$scope.$index].paidAmountBC-$scope.displayedCollection[$scope.$index].paymentOrderBCAmount).toFixed(2);
                $scope.displayedCollection[$scope.$index+1].paymentOrderTCAmount=($scope.displayedCollection[$scope.$index].exchangeRate*$scope.displayedCollection[$scope.$index+1].paymentOrderBCAmount).toFixed(2);
                }
            } 
            if($scope.displayedCollection[$scope.$index].select!=false||$scope.displayedCollection[$scope.$index].select!=undefined){
            if($scope.displayedCollection[$scope.$index].pocurrency==data.currRateList[0].currency){
                $scope.displayedCollection[$scope.$index].currency=data.currRateList[0].currency;
              //  $scope.displayedCollection[$scope.$index].exchangeRate=$scope.displayedCollection[$scope.$index].poexchangeRate;
                $http.get('app/commonUtility/getDatebasedExchangeRate?currencyCode='+$scope.displayedCollection[$scope.$index].currency+'&invoicedate='+$scope.displayedCollection[$scope.$index].paymentOrderDate).success(function(data) {
                    
                	 $scope.displayedCollection[$scope.$index].exchangeRate=data;
                }).error(function(data) {
                });
              
                if($scope.displayedCollection[$scope.$index].paidAmountTC=='' || $scope.displayedCollection[$scope.$index].paidAmountTC==undefined){
                $scope.displayedCollection[$scope.$index].paidAmountTC=$scope.displayedCollection[$scope.$index].paymentOrderTCAmount;
                }
                if($scope.displayedCollection[$scope.$index].paidAmountBC=='' || $scope.displayedCollection[$scope.$index].paidAmountBC==undefined){
                $scope.displayedCollection[$scope.$index].paidAmountBC=$scope.displayedCollection[$scope.$index].paymentOrderBCAmount;
                }
                //$scope.disable=true;
            }else{
            $scope.displayedCollection[$scope.$index].currency=data.currRateList[0].currency;
          //  $scope.displayedCollection[$scope.$index].exchangeRate=data.currRateList[0].exchangeRate;
            $http.get('app/commonUtility/getDatebasedExchangeRate?currencyCode='+$scope.displayedCollection[$scope.$index].currency+'&invoicedate='+$scope.displayedCollection[$scope.$index].paymentOrderDate).success(function(data) {
                
             	 $scope.displayedCollection[$scope.$index].exchangeRate=data;
             }).error(function(data) {
             });
            //$scope.displayedCollection[$scope.$index].paidAmountBC =($scope.displayedCollection[$scope.$index].paymentOrderBCAmount ).toFixed(2);
            if($scope.displayedCollection[$scope.$index].paidAmountTC=='' || $scope.displayedCollection[$scope.$index].paidAmountTC==undefined){
            $scope.displayedCollection[$scope.$index].paidAmountTC=($scope.displayedCollection[$scope.$index].paymentOrderBCAmount*data.currRateList[0].exchangeRate).toFixed(2);
            }
            if($scope.displayedCollection[$scope.$index].paidAmountBC=='' || $scope.displayedCollection[$scope.$index].paidAmountBC==undefined){
            $scope.displayedCollection[$scope.$index].paidAmountBC=($scope.displayedCollection[$scope.$index].paidAmountTC/data.currRateList[0].exchangeRate).toFixed(2);
            }
            }
            if($scope.displayedCollection[trIndex+1].delobj){
            $scope.displayedCollection[$scope.$index+1].paymentOrderBCAmount=($scope.displayedCollection[$scope.$index].paidAmountBC-$scope.displayedCollection[$scope.$index].paymentOrderBCAmount).toFixed(2);
            $scope.displayedCollection[$scope.$index+1].paymentOrderTCAmount=($scope.displayedCollection[$scope.$index].exchangeRate*$scope.displayedCollection[$scope.$index+1].paymentOrderBCAmount).toFixed(2);
            }
            }
        });
        }
    },true);
    
    
    $scope.$watch('displayedCollection[trIndex].exchangeRate', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.post('app/paymentorder/CurrList', newValue).success(function(data) {
              
                if($scope.displayedCollection[$scope.$index].select==false||$scope.displayedCollection[$scope.$index].select==undefined){
                    if($scope.displayedCollection[$scope.$index].pocurrency==$scope.displayedCollection[$scope.$index].currency)
                    {
                        $timeout(function() {
                           // $scope.displayedCollection[$scope.$index].exchangeRate='';
                            $scope.disable=true;
                          //  logger.logError("POR of Invoice(s) Currency is\n"+$scope.displayedCollection[$scope.$index].pocurrency+"\nand Exrate is\n" +$scope.displayedCollection[$scope.$index].poexchangeRate+"\n. Please select same Exrate\n");


                        }, 1000, false);  
                }
                }
                if($scope.displayedCollection[$scope.$index].select&&$scope.displayedCollection[$scope.$index].pocurrency==$scope.displayedCollection[$scope.$index].currency&&$scope.displayedCollection[$scope.$index].poexchangeRate!=$scope.displayedCollection[$scope.$index].exchangeRate)
            {
                $timeout(function() {
                    $scope.disable=true;
                //    $scope.displayedCollection[$scope.$index].exchangeRate='';
                //    logger.logError("POR of Invoice(s) Currency is\n"+$scope.displayedCollection[$scope.$index].pocurrency+"\nand Exrate is\n" +$scope.displayedCollection[$scope.$index].poexchangeRate+"\n. Please select same Exrate\n");


                }, 1000, false);  
        }
            
                
            

            });
        }
       
    },true);
    
    
    $scope.TCtoBCAmountCalculationForPartyAccountDetTbl= function(tcAmount,trIndex,row){
        debugger;
        if(row.exchangeRate!=0 && row.exchangeRate!=""){
            var bcAmt = Number(parseFloat(tcAmount) / parseFloat(row.exchangeRate));              
            row.paidAmountBC = parseFloat(bcAmt).toFixed(2);
            if($scope.displayedCollection[trIndex+1].delobj){
            $scope.displayedCollection[trIndex+1].paymentOrderBCAmount=($scope.displayedCollection[trIndex].paidAmountBC-$scope.displayedCollection[trIndex].paymentOrderBCAmount).toFixed(2);
            $scope.displayedCollection[trIndex+1].paymentOrderTCAmount=(row.exchangeRate*$scope.displayedCollection[trIndex+1].paymentOrderBCAmount).toFixed(2);
            }
         }
        else{
            row.exgRate=1.0;              
             var bcAmt = Number(parseFloat(tcAmount) / row.exchangeRate);
            row.paidAmountBC = parseFloat(bcAmt).toFixed(2);
            if($scope.displayedCollection[trIndex+1].delobj){
            $scope.displayedCollection[trIndex+1].paymentOrderBCAmount=($scope.displayedCollection[trIndex].paidAmountBC-$scope.displayedCollection[trIndex].paymentOrderBCAmount).toFixed(2);
            $scope.displayedCollection[trIndex+1].paymentOrderTCAmount=(row.exchangeRate*$scope.displayedCollection[trIndex+1].paymentOrderBCAmount).toFixed(2);
            }
         }
    }
    
    
    $scope.checkIsNaN = function(value){
        if(isNaN(value))
            value = 0
            
        return value;
    }
    
    $scope.BCtoTCAmountCalculationForPartyAccountDetTbl = function(bcAmount,trIndex,row){
        var check=false;
       
        if(bcAmount!=undefined && bcAmount!=0 && bcAmount!=''){
            if(row.paidAmountTC!=undefined && row.paidAmountTC!=0 && row.paidAmountTC!=""){
                var tcamount = Number((parseFloat(row.paidAmountTC)/parseFloat(bcAmount)));
                row.exchangeRate = parseFloat($scope.checkIsNaN(tcamount)).toFixed(4); 
             /*  for (var i=trIndex;i<$scope.displayedCollection.length;i++){
                   
                   if($scope.displayedCollection[i].select==undefined){
                       $scope.displayedCollection.push($scope.displayedCollection[i+1]); 
                   }
                   
               }
               $scope.displayedCollection.push($scope.displayedCollection[trIndex+1].select=true);
               $scope.displayedCollection.push($scope.displayedCollection[trIndex].supplierName);
               $scope.displayedCollection.push($scope.displayedCollection[trIndex].paymentOrderNo);
               $scope.displayedCollection.push($scope.displayedCollection[trIndex].companyCode);
               $scope.displayedCollection.push($scope.displayedCollection[trIndex].paymentOrderDate);*/
                if($scope.displayedCollection[trIndex+1].delobj){
                $scope.displayedCollection[trIndex+1].paymentOrderBCAmount=($scope.displayedCollection[trIndex].paidAmountBC-$scope.displayedCollection[trIndex].paymentOrderBCAmount).toFixed(2);
                $scope.displayedCollection[trIndex+1].paymentOrderTCAmount=(row.exchangeRate*$scope.displayedCollection[trIndex+1].paymentOrderBCAmount).toFixed(2);
                }
               $scope.calculationExchangeRateOnDtlTable( row.exchangeRate,trIndex,row);
                
             }
            else if(row.exchangeRate!=undefined && row.exchangeRate!=0 && row.exchangeRate!=""){
                var tcamount = Number((parseFloat(bcAmount) * row.exchangeRate));
                row.paidAmountTC = parseFloat($scope.checkIsNaN(tcamount)).toFixed(2);
                if($scope.displayedCollection[trIndex+1].delobj){
                $scope.displayedCollection[trIndex+1].paymentOrderBCAmount=($scope.displayedCollection[trIndex].paidAmountBC-$scope.displayedCollection[trIndex].paymentOrderBCAmount).toFixed(2);
                $scope.displayedCollection[trIndex+1].paymentOrderTCAmount=(row.exchangeRate*$scope.displayedCollection[trIndex+1].paymentOrderBCAmount).toFixed(2);
                }
             }else{
                var bcAmt = Number((parseFloat(bcAmount) * row.exchangeRate));
                row.paidAmountTC = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
                if($scope.displayedCollection[trIndex+1].delobj){
                $scope.displayedCollection[trIndex+1].paymentOrderBCAmount=($scope.displayedCollection[trIndex].paidAmountBC-$scope.displayedCollection[trIndex].paymentOrderBCAmount).toFixed(2);
                $scope.displayedCollection[trIndex+1].paymentOrderTCAmount=(row.exchangeRate*$scope.displayedCollection[trIndex+1].paymentOrderBCAmount).toFixed(2);
                }
             }
        }
        
        
    }
    
    $scope.loadSubList = function(index,tmpObj){
        var obj = {
                select:true,
                supplierName:angular.copy(tmpObj.supplierName),
                paymentOrderNo:angular.copy(tmpObj.paymentOrderNo),
                paymentOrderDate:angular.copy(tmpObj.paymentOrderDate),
                pocurrency:angular.copy(tmpObj.pocurrency),
                poexchangeRate:angular.copy(tmpObj.poexchangeRate).toFixed(2),
                paymentOrderTCAmount:'',
                paymentOrderBCAmount:($scope.displayedCollection[index].paidAmountBC-angular.copy(tmpObj.paymentOrderBCAmount)).toFixed(2),
                companyCode:angular.copy(tmpObj.companyCode),
                accountHeadCode:'',
                original:true,
                delobj:true
               
        }
       // $scope.original=false;
        $scope.displayedCollection[index].original=true;
        $scope.displayedCollection[index].delobj=false;
        $scope.displayedCollection.splice(index+1,0,obj);
        $scope.displayedCollection[index+1].delobj=true;
        $scope.displayedCollection[index].select=true;
        $scope.displayedCollection[index+1].paymentOrderTCAmount=$scope.displayedCollection[index+1].poexchangeRate*$scope.displayedCollection[index+1].paymentOrderBCAmount;
       // $scope.selectOne(index,$scope.displayedCollection);
    }
    
    $scope.selectOne = function(position, displayedCollection) {
        angular.forEach(displayedCollection, function(row, index) {
            if (position != index) {
                row.select = false;
            } else {
                row.select = true;
            }
        });
    }
    
    $scope.deleteSubList=function(rowIndex,subrowIndex){
        $scope.displayedCollection.splice(subrowIndex,1);
        $scope.displayedCollection[rowIndex-1].original=false
        //$scope.original=false;
    };
    
/*    $scope.calculationExchangeRateOnDtlTable= function(exchagerate,index,row){
        debugger;
        if(exchagerate>0){
            if(parseFloat(exchagerate) < row.fromCurrency || parseFloat(exchagerate) > row.toCurrency){
                logger.logError("Please Enter Exchange Rate Between "+row.fromCurrency+" and "+
                        row.toCurrency);       
                row.exchangeRate=0;
            }else{
                if(isNaN(parseFloat(row.tcamount, 10))){
                    if(isNaN(parseFloat(row.bcamount, 10))){
                        var bcAmt = Math.floor(((isNaN(parseFloat(row.paidAmountTC, 10))?0:row.paidAmountTC) / parseFloat(exchagerate))*100)/100;
                        var tcAmt =  Math.floor(((isNaN(parseFloat(row.paidAmountBC, 10))?0:row.paidAmountBC) * parseFloat(exchagerate))*100)/100;
                        
                        row.paidAmountBC = parseFloat(bcAmt).toFixed(2);
                        row.paidAmountTC = parseFloat(tcAmt).toFixed(2);
                    }else{
                        var tcAmt =  Math.floor(((isNaN(parseFloat(row.paidAmountBC, 10))?0:row.paidAmountBC) * parseFloat(exchagerate))*100)/100;
                        row.paidAmountTC = parseFloat(tcAmt).toFixed(2);
                    }
                }else {
                    var bcAmt = Math.floor(((isNaN(parseFloat(row.paidAmountTC, 10))?0:row.paidAmountTC) / parseFloat(exchagerate))*100)/100;
                    row.paidAmountBC = parseFloat(bcAmt).toFixed(2);
                }
             }
           
        }else{
            row.paidAmountBC = 0;
        }
    }*/
});