'use strict';
app.controller('invoiceSummaryController', function($scope, $rootScope, $http, $location, logger, utilsService,$state,$window,sharedProperties,$stateParams) {

    $scope.invoiceSummaryData={
       
            summryPol:'',
            summryPod:'',
            summryBlno:'',
            summryQuotationNo:'',
            summryex_rate:'',
            summaryCurrency:'',
            
    };    
    $scope.rowCollection =[];
    $scope.recieveList=[];
    $scope.containersList=[];
    

    $scope.vesselCode=$location.search().vesselCode;
    $scope.voyageId=$location.search().voyageId;  
    $scope.submitShortMlo=$location.search().submitShortMlo;
    $scope.submitShortPayer=$location.search().submitShortPayer;
    $scope.submitFLSRemarks=$location.search().submitFLSRemarks;
    $scope.invoiceSummaryData.summryPol=$location.search().summryPol;
    $scope.invoiceSummaryData.summryPod=$location.search().summryPod;
    $scope.invoiceSummaryData.summryBlno=$location.search().summryBlno;
    $scope.invoiceSummaryData.summryQuotationNo=$location.search().summryQuotationNo;
    $scope.invoiceSummaryData.summryex_rate=$location.search().summryex_rate;
    $scope.invoiceSummaryData.summaryCurrency=$location.search().summaryCurrency;
    
    
    $scope.invoiceSummaryResultData={
            
            summryPol:'',
            summryPod:'',
            summryQuotationNo:'',
            summryex_rate:'',
            summaryValidTill:'',
            summaryCurrency:'',
    };
    
 
    var url='invoiceGenerate/summary';
    var invoiceSummaryData=$scope.invoiceSummaryData;
    $scope.getList=function(){
      $http.post(url,invoiceSummaryData).success(function(data){
          $scope.invoiceSummaryResultData.summryPol = data.summaryPol;
          $scope.invoiceSummaryResultData.summaryPod = data.summaryPod;
          $scope.invoiceSummaryResultData.sumaryQuotationNo = data.sumaryQuotationNo;
          $scope.invoiceSummaryResultData.summryex_rate = data.exchangeRate;
          $scope.invoiceSummaryResultData.summaryValidTill = data.summaryValidTill;
          $scope.invoiceSummaryResultData.summaryCurrency = data.currencyName; 
          $scope.rowCollection = $scope.rowCollection.concat(data.searchContainerValueList);
          $scope.containersList = $scope.rowCollection.concat(data.containerList);
          $scope.containersList.splice(0,2);
          console.log(  $scope.rowCollection);              

      }).error(function(data){
              logger.logError("Please Try Again");
      });  
    };
    
    $scope.getList();
    
    
       
    $scope.goBack=function  () {
        window.history.back();
        scope.$apply();
      }
})