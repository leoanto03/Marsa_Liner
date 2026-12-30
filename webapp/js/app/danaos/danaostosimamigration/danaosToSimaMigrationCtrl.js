'use strict';
app.controller('danaosToSimaMigrationListCtrl', function($scope, $rootScope, $http, $location, ngDialog,logger, utilsService,$state,sharedProperties,$window) {
    
    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    
    $scope.pageCounters = [14, 16, 17, 18, 150, 500, 1000 ];
    $scope.itemsByPage = 150;
    
    $scope.emptyObject={};    
    $scope.showEmptyLabel = false;   
    
    $scope.hideUploadIcon=true;
    $scope.hideAddIcon=true;
    $scope.hideEditIcon=true;
    
    $scope.danaosToSimaMigration = {
            lpoCode : '',
            lpoDate : '',
            documentNo : '',
            vesselName : '',
            orderPort : '',
            department : '',
            supplier : '',
            currency : '',
            exchangeRate : 0.0,
            lpoCheck : false,
            invoiceCode:'',
            invoiceDate:'',
            invoiceDocumentNo:'',
            invoiceOrderCode:'',
            invoiceVessel:'',
            deliveryPort:'',
            invoiceDepartment:'',
            invoiceSupplier:'',
            invoiceCurrency:'',
            invoiceExchangeRate:0.0,
            invoiceCheck:false
            
    };
 
    
    $scope.danaosToSimaMigrationLpoList = [];
    $scope.danaosToSimaMigrationPinList = [];
    $scope.danaosToSimaMigrationLpoList.push($scope.danaosToSimaMigration);
    $scope.danaosToSimaMigrationPinList.push($scope.danaosToSimaMigration);
    
    $scope.editPIN = function(purchaseInvoiceNo,index) {
        $scope.isAdd  = false;
        $location.path("/danaosToSimaMigration/pinedit/"+purchaseInvoiceNo);
    };
    
    
    //LPO List
    $scope.getDanaosToSimaMigrationLPOListUtil = function(limit, offset) {
        var start = new Date().getTime();
        var url = 'app/danaostosimamigration/lpolist?limit=' + limit + '&offset=' + offset;
        $http.get(url).success(function(data) {
            
            if (data.success == true) {
      //          $scope.pushDanaosToSimaMigrationLPOListUtil(data);
                $scope.danaosToSimaMigrationLpoList = data.lDanaosToSimaMigrationBeanLPO;
                $scope.dataLoopCount++;
            } else {
                if ($scope.dataLoopCount == 0) {
                    $scope.showEmptyLabel = true;
                }
               // logger.logError("Error Please Try Again");
            }
            var end = new Date().getTime();
            var time = end - start;
            console.log('Execution time: ' + time);
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };

   /* $scope.pushDanaosToSimaMigrationLPOListUtil = function(data) {
        if (utilsService.isUndefinedOrNull(data.lDanaosToSimaMigrationBeanLPO)) {
            
            if ($scope.dataLoopCount == 0) {
                $scope.showEmptyLabel = true;
            }
        } else {
            $scope.rowCollection1 = $scope.rowCollection1.concat(data.lDanaosToSimaMigrationBeanLPO);
            $scope.danaosToSimaMigrationLpoList = data.lDanaosToSimaMigrationBeanLPO;
            sharedProperties.setObject($scope.emptyObject);
        }
    };*/

    $scope.getDanaosToSimaMigrationLPOList = function() {
        $scope.dataLoopCount = 0;
        $scope.showEmptyLabel = false;
        $scope.offsetCount = 0;
        $scope.limitCount = 1000;
        $scope.rowCollection1 = [];
        
        $scope.getDanaosToSimaMigrationLPOListUtil($scope.limitCount, $scope.offsetCount);
    };

    $scope.getDanaosToSimaMigrationLPOList();    
    
    //Invoice List    
    $scope.getDanaosToSimaMigrationInvoiceListUtil = function(limit, offset) {
        var start = new Date().getTime();
        var url = 'app/danaostosimamigration/invoicelist?limit=' + limit + '&offset=' + offset;
        $http.get(url).success(function(data) {
            console.log("lpo and invoice list");
            console.log(data);
            if (data.success == true) {
                $scope.danaosToSimaMigrationPinList=  data.lDanaosToSimaMigrationBeanInvoice
              //  $scope.pushDanaosToSimaMigrationInvoiceListUtil(data);
              
            } else {
                if ($scope.dataLoopCount == 0) {
                    $scope.showEmptyLabel = true;
                }
              //  logger.logError("Error Please Try Again");
            }
            var end = new Date().getTime();
            var time = end - start;
            console.log('Execution time: ' + time);
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };
$scope.hideBreadcrumb=true;
  /*  $scope.pushDanaosToSimaMigrationInvoiceListUtil = function(data) {
        if (utilsService.isUndefinedOrNull(data.lDanaosToSimaMigrationBeanInvoice)) {
            
            if ($scope.dataLoopCount == 0) {
                $scope.showEmptyLabel = true;
            }
        } else {
            $scope.rowCollection = $scope.rowCollection.concat(data.lDanaosToSimaMigrationBeanInvoice);
            sharedProperties.setObject($scope.emptyObject);

        }
    };*/

    $scope.pushLpoListToRowCollection= function(){
    // alert($scope.danaosToSimaMigrationLpoList.length);
        $scope.tab='LPO';
    }
    $scope.tab='LPO';
    $scope.pushInvoiceListToRowCollection= function(){
       // $scope.invoiceList = $scope.danaosToSimaMigrationPinList ;
        $scope.tab='invoice';
    }
    $scope.getDanaosToSimaMigrationInvoiceList = function() {
        $scope.dataLoopCount = 0;
        $scope.showEmptyLabel = false;
        $scope.offsetCount = 0;
        $scope.limitCount = 1000;
        $scope.rowCollection = [];
        $scope.getDanaosToSimaMigrationInvoiceListUtil($scope.limitCount, $scope.offsetCount);
    };

    $scope.getDanaosToSimaMigrationInvoiceList();
    
    $scope.checkLpoSupplier = function(lpoCode,lpoCheck,lpoObj){
        console.log(lpoObj);
        debugger;
        if(lpoCheck==true){
            $http.post('app/danaostosimamigration/checkLpoSupplier', lpoObj).success(function(result) {
                console.log(result);
               // alert(result.message);
                if (result.message!=null && result.message!="") {
                    logger.logError("DANAOS "+result.message+" Not Available In Simatech. Please Add "+result.message+" First.!");
                    lpoObj.lpoCheck=false;
                }
                else {
                    if(result.errorMessage!=null && result.errorMessage!=""){
                        logger.logError(result.errorMessage);
                        lpoObj.lpoCheck=false;
                    }else{
                        lpoObj.lpoCheck=true;
                    }
                    
                }
            }).error(function(result) {
                console.log("data" + result);
            });
        }
    }
 
    $scope.checkAllLpoSupplier = function(){
        $http.post('app/danaostosimamigration/checkAllLpoSupplier', $scope.danaosToSimaMigrationLpoList).success(function(data) {
            console.log("check supplier all");
            console.log(data.lDanaosToSimaMigrationBeanLPO);
            if (data.success==true) {
           //     $scope.rowCollection = $scope.rowCollection.concat(data.lDanaosToSimaMigrationBeanLPO);
            //    $scope.danaosToSimaMigrationLpoList = data.lDanaosToSimaMigrationBeanLPO;
            } 
        }).error(function(result) {
            console.log("data" + result);
        });
    }
    $scope.lpochkAll=false;
    $scope.checkLpoAll = function (lpochk) {
        if (lpochk) {
            lpochk = true;
        } else {
            lpochk = false;
        }
        angular.forEach($scope.danaosToSimaMigrationLpoList, function (item) {
            item.lpoCheck = lpochk;
        });
        if (lpochk) {
        $scope.checkAllLpoSupplier();
        }
    };
 
    $scope.pinChkAll=false;
    $scope.checkPinAll = function (pinChk) {
        if (pinChk) {
            pinChk = true;
        } else {
            pinChk = false;
        }
        angular.forEach($scope.danaosToSimaMigrationPinList, function (item) {
            item.invoiceCheck = pinChk;
        });
       
    };
 
    
    $scope.saveDanaosToSimaMigrateLpoList = function(lDanaosToSimaMigrationBeanLPO){
        $http.post('app/danaostosimamigration/saveLPOList', $scope.danaosToSimaMigrationLpoList).success(function(result) {
            console.log(result);
           if (result.message=="success") {
                logger.logSuccess(result.message);
                $state.reload();               
            }else{
                logger.logError(result.message);
                $state.reload();  
            }
        }).error(function(result) {
            console.log("data" + result);
        });
        $state.reload();
    }
    
    
    
    $scope.msg="";
    $scope.saveDanaosToSimaMigrateInvoiceList = function(lDanaosToSimaMigrationBeanLPO){
        $http.post('app/danaostosimamigration/savePINList', $scope.danaosToSimaMigrationPinList).success(function(result) {
            console.log(result);
              if (result.message!="") {
                  logger.logSuccess(result.message); 
                 // $state.reload();        
                  $state.go("app.danaos.danaostosimamigration.list");
                  
            } 
        }).error(function(result) {
            console.log("data" + result);
        });
        $state.reload();
    }
    if($scope.msg!=''){
        logger.logSuccess($scope.msg); 
    }
   
    
   
});


app.controller('danaosToSimaMigrationLPOViewCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, $window,$state,sharedProperties,$stateParams) {

    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    
    $scope.lpoData={
            lpoNo:'',
            lpoDate:'',
            vessel:'',
            department:'',
            delivery:'',
            estdate:'',
            duedate:'',
            deliverydate:'',
            suplier:'',
            payment:'',
            ename:'',
            tnumber:'',
            vendor:'',
            vendorAddress:'',
            reference:'',
            designation:'',
            email:'',
            agent:'',
            agentAddress:'',
            item:'',
            product:'',
            unitPrice:'',
            cost:'',
            totalcost:'',
            netdiscount:'',
            netdiscountToal:'',
            discountPercent:''
    };
    $scope.danaosToSimaMigration = {
            lpoCode : '',
            lpoDate : '',
            documentNo : '',
            vesselName : '',
            orderPort : '',
            department : '',
            supplier : '',
            currency : '',
            exchangeRate : 0.0,
            lpoCheck : false,
            invoiceCode:'',
            invoiceDate:'',
            invoiceDocumentNo:'',
            invoiceOrderCode:'',
            invoiceVessel:'',
            deliveryPort:'',
            invoiceDepartment:'',
            invoiceSupplier:'',
            invoiceCurrency:'',
            invoiceExchangeRate:0.0,
            invoiceCheck:false,
            migratedLpoDate:''
            
    };
    $('#dsm_migratedLpoDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: false
    });
    var lpoNo=$stateParams.lpoNo;
    $scope.cancel = function() {
        $location.path("/danaosToSimaMigration/list");
    };

            $http.post('app/lpo/view',lpoNo).success(function(result) {
                console.log("resultttt");
                console.log(result)
                $scope.lpoData.lpoNo=result.lpoNo;
                $scope.lpoData.vessel=result.vessel;
                $scope.lpoData.delivery=result.delivery;
                $scope.lpoData.estdate=result.estdate;
                $scope.lpoData.ename=result.ename;
                $scope.lpoData.vendor=result.vendor;
                $scope.lpoData.vendorAddress=result.vendorAddress;
                $scope.lpoData.lpoDate=result.lpoDate;
                $scope.lpoData.designation=result.designation;
                $scope.lpoData.reference=result.reference;
                $scope.lpoData.department=result.department;
                $scope.lpoData.duedate=result.duedate;
                $scope.lpoData.discountPercent=result.discountPercent;

                $scope.lpoData.totalcost=result.totalcost;
               // $scope.lpoData.payment=result. $scope.lpoData.
                $scope.lpoData.designation=result.payment;
                $scope.lpoData.email=result.email;
                $scope.lpoData.agent=result.agent;
                $scope.lpoData.agentAddress=result.agentAddress;
                $scope.lpoData.netdiscount=result.netdiscount;
                $scope.lpoData.netdiscountToal=result.netdiscountToal;
                $scope.rowCollection = $scope.rowCollection.concat(result.lDetaillpo);
                
                $scope.danaosToSimaMigration.lpoCode=result.lpoNo;
                $scope.danaosToSimaMigration.lpoDate=result.lpoDate;
                $scope.danaosToSimaMigration.department=result.department;
                $scope.danaosToSimaMigration.supplier=result.vendor;
            })
            $scope.saveDanaosToSimaMigrateLpo = function(){
                debugger;
                
                var migratedLpoDate=$('#migratedLpoDate').val();                
                if(migratedLpoDate==null || migratedLpoDate==''){
                    logger.logError("Please select LPO date");
                }else{
                    $scope.danaosToSimaMigration.migratedLpoDate=migratedLpoDate;
                    $http.post('app/danaostosimamigration/saveLPO', $scope.danaosToSimaMigration).success(function(result) {
                        console.log(result);
                       if (result.message=="success") {
                            logger.logSuccess("LPO migrated successfully!");
                            $location.path("/danaosToSimaMigration/list");             
                        }else{
                            logger.logError(result.message);
                           
                        }
                    }).error(function(result) {
                        console.log("data" + result);
                    });             
                }
            }
})


app.controller('danaosToSimaMigrationPINViewCtrl', function($scope, $rootScope, $stateParams, $http, $location, logger, $log, ngDialog, $modal, utilsService, $window, $state, sharedProperties) {
    var path = $location.path();

    var splitPath = path.split("/");
    var selectedpath = splitPath[splitPath.length - 1];
    // alert("path"+selectedpath);
    $scope.rowCollection = [];
    $scope.displayedCollection = [];

    $scope.purchaseData = {
            inCode : '',
            inDate : '',
            vessel : '',
            department1 : '',
            supplier : '',
            reqCode:'',
            departmentNo1 : '',
            orderCode:'',
            shipReq:'',
            delDate : '',
            delPort:'',
            currency:'',
            exchangeRate:'',
            referenceCode:'',
            item : '',
            product : '',
            deliveryQuantity : '',
            invoiceQuantity : '',
            discount2 : '',
            unitPrice : '',
            total : '',
            totalUsd : '',
            totalDiscount : '',
            netTotal : '',
            purTotal : ''

        }
    $scope.danaosToSimaMigration = {
            lpoCode : '',
            lpoDate : '',
            documentNo : '',
            vesselName : '',
            orderPort : '',
            department : '',
            supplier : '',
            currency : '',
            exchangeRate : 0.0,
            lpoCheck : false,
            invoiceCode:'',
            invoiceDate:'',
            invoiceDocumentNo:'',
            invoiceOrderCode:'',
            invoiceVessel:'',
            deliveryPort:'',
            invoiceDepartment:'',
            invoiceSupplier:'',
            invoiceCurrency:'',
            invoiceExchangeRate:0.0,
            invoiceCheck:false,
            migratedPINDate:'',
            referenceCode:''
            
    };
    $('#dsm_migratedPINDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: false
    });
        var purchaseData = selectedpath;
        var inCode = $stateParams.inCode;
        console.log(inCode);
        $http.post('app/purchase/view', inCode).success(function(result) {
            console.log("resultttt");
            console.log(result);

            $scope.purchaseData.inCode = result.inCode;
            $scope.purchaseData.inDate = result.inDate;
            $scope.purchaseData.vessel = result.vessel;
            $scope.purchaseData.department1 = result.department1;        
            $scope.purchaseData.supplier = result.supplier;
            $scope.purchaseData.reqCode = result.reqCode;
            
            $scope.purchaseData.orderCode = result.orderCode;
            $scope.purchaseData.shipReq = result.shipReq;
            $scope.purchaseData.delPort = result.delPort;
            $scope.purchaseData.delDate = result.delDate;
            $scope.purchaseData.currency = result.currency;
            $scope.purchaseData.exchangeRate = result.exchangeRate;
            $scope.purchaseData.referenceCode = result.referenceCode;     
            $scope.purchaseData.item = result.item;
            $scope.purchaseData.product = result.product;
            $scope.purchaseData.deliveryQuantity = result.deliveryQuantity;
            $scope.purchaseData.invoiceQuantity = result.invoiceQuantity;
            $scope.purchaseData.unitPrice = result.unitPrice;
            $scope.purchaseData.discount2 = result.discount2;
            $scope.purchaseData.purTotal = result.purTotal;
            $scope.purchaseData.totalDiscount = result.totalDiscount;
            $scope.purchaseData.netTotal = result.netTotal;       
            console.log(result.purTotal);
            $scope.rowCollection = $scope.rowCollection.concat(result.myGrid);
            
            $scope.danaosToSimaMigration.invoiceCode=result.inCode;
            $scope.danaosToSimaMigration.invoiceDate=result.inDate;
            $scope.danaosToSimaMigration.invoiceDepartment=result.department1;
            $scope.danaosToSimaMigration.invoiceSupplier=result.supplier;
            $scope.danaosToSimaMigration.referenceCode=result.referenceCode;   
        })
        
        $scope.saveDanaosToSimaMigrateInvoice = function(lDanaosToSimaMigrationBeanLPO){
            debugger;
            $scope.danaosToSimaMigration.referenceCode=$scope.purchaseData.referenceCode;
            var migratedPINDate=$('#migratedPINDate').val();  
            if(migratedPINDate==null || migratedPINDate==''){
                logger.logError("Please select Invoice date");
            }else if($scope.danaosToSimaMigration.referenceCode==null || $scope.danaosToSimaMigration.referenceCode==''){
                logger.logError("Reference field is required!");
            }else{
                $scope.danaosToSimaMigration.migratedPINDate=migratedPINDate;
            $http.post('app/danaostosimamigration/savePIN', $scope.danaosToSimaMigration).success(function(result) {
                console.log(result);
                  if (result.success) {
                      logger.logSuccess(result.message);   
                      //$scope.printPurchaseInvoice(result.code)
                      $location.path("/danaosToSimaMigration/list");   
                     
                  }else{
                      logger.logError(result.message);
                     
                  }
            }).error(function(result) {
                console.log("data" + result);
            });
            }
        }
        $scope.printPurchaseInvoice= function(puchaseInvoiceNo){
            var url = 'app/purchaseinvoice/print?purInvNo=' + puchaseInvoiceNo;
            var wnd = $window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
            wnd.print();   
           
         };
        
    $scope.cancel = function() {
            $location.path("/danaosToSimaMigration/list");
    };
})

