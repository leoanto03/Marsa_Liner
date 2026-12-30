'use strict';
app.factory('SPLITINVOICE',function($http,$q,logger){
    var SPLITINVOICE=new Object();
    SPLITINVOICE.getSplitInvoiceHdrList=function(){
        var headerData=$q.defer();
        $http.post('invoice/splitInvoice/getSplitInvoiceHdrList').success(function(splitInvoiceResultBean){
            if(splitInvoiceResultBean.success=true){
                headerData.resolve(splitInvoiceResultBean);
            }else{
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        return headerData.promise;
    }
    SPLITINVOICE.getSplitInvoiceHdrListOnCustomer=function(obj){
        var headerData=$q.defer();
        $http.post('invoice/splitInvoice/getSplitInvoiceHdrListOnCustomer',obj).success(function(splitInvoiceResultBean){
            if(splitInvoiceResultBean.success=true){
                headerData.resolve(splitInvoiceResultBean);
            }else{
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        return headerData.promise;
    }
    
    SPLITINVOICE.getInvoiceList=function(obj){
        var headerData=$q.defer();
        $http.post('invoice/splitInvoice/getInvoiceList',obj).success(function(splitInvoiceResultBean){
            if(splitInvoiceResultBean.success=true){
                headerData.resolve(splitInvoiceResultBean);
            }else{
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        return headerData.promise;
    }
    return SPLITINVOICE;
});

app.controller('splitInvoiceCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService,SPLITINVOICE,$state,sharedProperties) {
    $scope.voyageList = [];
    $scope.customerList = [];
    $scope.containerList
    $scope.portList = [];
    $scope.invoiceList =[];
    $scope.surchargeList=[];
    $scope.rowCollection = [];
    $scope.splitInvoiceHeader={
            customerId:'',
            invoiceNo:'',
            pod:'',
            surcharge:'',
            container:'',
            splitInvoiceNo:'',
            voyageId:'',
            pol:'',
            groupBy:''
    };
   
    $scope.getSplitInvoiceHdrList=function(){
     $scope.tempList=SPLITINVOICE.getSplitInvoiceHdrList();
     $scope.tempList.then(function(data){
         console.log(data)
         $scope.customerList=data.customerList;
         $scope.portList=data.portList;
     })
    }
    $scope.getSplitInvoiceHdrList();
    
  $scope.$watch('splitInvoiceHeader.customerId',function(newValue,oldValue){
      if($scope.splitInvoiceHeader.customerId != ''){
          $scope.tempList=SPLITINVOICE.getSplitInvoiceHdrListOnCustomer($scope.splitInvoiceHeader);
          $scope.tempList.then(function(data){
              console.log(data)
              $scope.surchargeList=data.surchargeList;
              $scope.voyageList=data.voyageList;
              $scope.containerList=data.containerList;
          })
      }
  })
   $scope.$watch('splitInvoiceHeader.voyageId',function(newValue,oldValue){
       if($scope.splitInvoiceHeader.voyageId != ''){
           $scope.tempList=SPLITINVOICE.getInvoiceList($scope.splitInvoiceHeader);
           $scope.tempList.then(function(data){
               $scope.invoiceList=data.invoiceList;
           })
       }
   });
  
  $scope.reset = function(){
      $scope.splitInvoiceHeader={
              customerId:'',
              invoiceNo:'',
              pod:'',
              surcharge:'',
              container:'',
              splitInvoiceNo:'',
              voyageId:'',
              pol:'',
              groupBy:''
      };
  }
    
    });