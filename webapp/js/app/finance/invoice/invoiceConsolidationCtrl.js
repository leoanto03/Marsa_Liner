
'use strict';
app.factory('INVOICECONSOLIDATION',function($http,$q,logger){
    var INVOICECONSOLIDATION=new Object();
    INVOICECONSOLIDATION.getInvoiceDtlList=function(){
        var invoiceData=$q.defer();
        $http.post('invoice/consolidation/getInvoiceDtlList').success(function(invoiceConsolidationResultBean){
            if(invoiceConsolidationResultBean.success=true){
                invoiceData.resolve(invoiceConsolidationResultBean);
            }else{
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        return invoiceData.promise;
    }
    
    INVOICECONSOLIDATION.getCustomerAndPortList=function(obj){
        var customerAndPort=$q.defer();
        $http.post('invoice/consolidation/getCustomerAndPortList',obj).success(function(invoiceConsolidationResultBean){
            if(invoiceConsolidationResultBean.success=true){
                customerAndPort.resolve(invoiceConsolidationResultBean);
            }else{
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        return customerAndPort.promise;
    }
    
    INVOICECONSOLIDATION.getInvoiceConsList=function(obj){
        var invoiceConsData=$q.defer();
        $http.post('invoice/consolidation/getInvoiceConsList',obj).success(function(invoiceConsolidationResultBean){
            if(invoiceConsolidationResultBean.success=true){
                invoiceConsData.resolve(invoiceConsolidationResultBean);
            }else{
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        return invoiceConsData.promise;
    }
    
    INVOICECONSOLIDATION.getInvoiceContDtl=function(obj){
        var invoiceContData=$q.defer();
        $http.post('invoice/consolidation/getInvoiceContainerDtl',obj).success(function(invoiceConsolidationResultBean){
            if(invoiceConsolidationResultBean.success=true){
                invoiceContData.resolve(invoiceConsolidationResultBean);
            }else{
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        return invoiceContData.promise;
    }
    return INVOICECONSOLIDATION;
    
})
app.controller('invoiceConsolidationCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService,INVOICECONSOLIDATION,$state,sharedProperties) {
    $scope.voyageList = [];
    $scope.customerList = [];
    $scope.portList = [];
    $scope.invoiceNumbers =[];
    $scope.rowCollection = [];
    $scope.invoiceConsHeader={
            voyageId:'',
            customerId:'',
            fromDate:'',
            toDate:'',
            pol:'',
            pod:'',
            month:'',
            invoiceNo:''
    };
    $scope.monthList = [{id:"01",text:"January"},{id:"02",text:"February"},{id:"03",text:"March"},{id:"04",text:"April"},{id:"05",text:"May"}, 
                        {id:"06",text:"June"},{id:"07",text:"July"},{id:"08",text:"August"},{id:"09",text:"September"},{id:"10",text:"October"},{id:"11",text:"November"},{id:"12",text:"December"}
                    ];
    $scope.getInvoiceDtlList=function(){
        debugger;
     $scope.tempList=INVOICECONSOLIDATION.getInvoiceDtlList();
     $scope.tempList.then(function(data){
         console.log(data)
         $scope.invoiceDtlList=data.invoiceDtlList;
         $scope.voyageList=data.voyageList;
         $scope.invoiceNumbers=data.invoiceNumbers;
         $scope.rowCollection = [];
         $scope.rowCollection = $scope.rowCollection.concat($scope.invoiceDtlList);
     })
    }
    $scope.getInvoiceDtlList();
    
    
    $scope.$watch('invoiceConsHeader.voyageId',function(newValue,oldValue){
        $scope.invoiceConsHeader.customerId='';
        $scope.invoiceConsHeader.pol='';
        $scope.invoiceConsHeader.pod='';
            if($scope.invoiceConsHeader.voyageId != ''){
                $scope.getCustomerAndPortList();
            }
    });
    
    $scope.getCustomerAndPortList = function(){
        $scope.tempList = INVOICECONSOLIDATION.getCustomerAndPortList($scope.invoiceConsHeader);
        $scope.tempList.then(function(data){
            console.log(data);
            $scope.customerList = data.customerList;
            $scope.portList=data.portList;
            
        })
    }
    $scope.generateInvoice =function(){
        if($scope.invoiceConsHeader.voyageId != ''){
            var sharedObj=sharedProperties.getObject();
            sharedObj['invoiceConsHeader']=$scope.invoiceConsHeader;
            sharedProperties.setObject(sharedObj);
            $location.url('invoice/invoiceConsolidation/list');
        }else{
            logger.logError('Please select voyage');
        }
       
    }
    /*$scope.add =function(){
        $location.url('/operations/voyage/planVoyage/add');
       
    }
   
   $scope.searchPlanVoyage =function(){
       $scope.getInvoiceDtlList();
   }*/
    });

app.controller('invoiceConsolidationListCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService,INVOICECONSOLIDATION,$state,sharedProperties) {
    $scope.voyageList = [];
    $scope.customerList = [];
    $scope.portList = [];
    $scope.invoiceNumbers =[];
    $scope.rowCollection = [];
    $scope.totalInvoiceConsObj={};
    
    
    
    $scope.invoiceCons={
            checked:'',
            customerName:'',
            invoiceNo:'',
            invoiceDate:'',
            currency:'',
            rate:'',
            amountAED:'',
            month:'',
            amountUSD:''
    };
    var sharedObj=sharedProperties.getObject();
    console.log(sharedObj.invoiceConsHeader);
   
    $scope.getInvoiceConsList=function(){
        debugger;
     $scope.tempList=INVOICECONSOLIDATION.getInvoiceConsList(sharedObj.invoiceConsHeader);
     $scope.tempList.then(function(data){
         console.log(data)
         $scope.invoiceConsList=data.invoiceConsList;
         $scope.totalInvoiceConsObj=data.totalInvoiceConsBean;
         $scope.rowCollection = [];
         $scope.rowCollection = $scope.rowCollection.concat($scope.invoiceConsList);
     })
    }
    $scope.getInvoiceConsList();
    
    $scope.invoiceConsolidate =function(list){
        console.log(list)
        var invoiceNumbers="";
        var voyageId="";
        angular.forEach(list,function(value,key){
            if(value.checked){
                console.log(value.invoiceNo);
                invoiceNumbers+=value.invoiceNo+",";
                voyageId=value.voyageId;
            }
            console.log(invoiceNumbers);
            console.log(voyageId)
        })
        var sharedObj=sharedProperties.getObject();
        sharedObj['invoiceNo']=invoiceNumbers;
        sharedObj['voyageId']=voyageId;
        sharedProperties.setObject(sharedObj);
       // $location.url('invoice/invoiceConsolidation/view');
    }
  
    
    });

app.controller('invoiceConsolidationViewCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService,INVOICECONSOLIDATION,$state,sharedProperties) {
    $scope.voyageList = [];
    $scope.customerList = [];
    $scope.portList = [];
    $scope.invoiceNumbers =[];
    $scope.rowCollection = [];
    $scope.totalInvoiceConsObj={};
    $scope.invoiceCont={
            voyageId:'',
            customer:'',
            fromDate:'',
            toDate:'',
            pol:'',
            pod:'',
            month:'',
            invoice:''
    };
    var sharedObj=sharedProperties.getObject();
    console.log(sharedObj.invoiceNo);
    console.log(sharedObj.voyageId);

   
    $scope.getInvoiceContDtl=function(){
        debugger;
     $scope.tempList=INVOICECONSOLIDATION.getInvoiceContDtl(sharedObj);
     $scope.tempList.then(function(data){
         console.log(data)
         $scope.invoiceContDtl=data.invoiceContDtl;
         $scope.rowCollection = [];
         $scope.rowCollection = $scope.rowCollection.concat($scope.invoiceConsList);
     })
    }
    $scope.getInvoiceContDtl();
    
  
    
    });
