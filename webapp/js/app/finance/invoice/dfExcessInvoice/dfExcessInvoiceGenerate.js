'use strict';

app.controller('dfExcessInvoiceGenerateCtrl', function($scope, $rootScope, $http, $location, logger, utilsService, $state, $window, sharedProperties) {
    $scope.currentURL=$location.protocol() + '://'+ $location.host() +':'+  $location.port()+"/#" +$location.path();

    if(window.localStorage.getItem('ivExcessgenerate')==$scope.currentURL){
        alert('window ' + $scope.currentURL + ' is already opened');
       
        setTimeout(window.close(),1000);
       
    }else{
        window.localStorage.setItem('ivExcessgenerate', $scope.currentURL);
    }
    $(window).unload(function(){
        localStorage.removeItem('ivExcessgenerate');
        });


    $scope.invoiceGenerateData = {
        sectorCode : '',
        sectorName : '',
        vesselCode : '',
        vesselName : '',
        voyageId : '',
        pol : '',
        pod : '',
        slot : '',
        customer : '',
    };
    
    
    $scope.sectorList = [];
    $scope.vesselList = [];
    $scope.voyageList = [];
    $scope.polList = [];
    $scope.podList = [];
    $scope.slotList = [];
    $scope.rowCollection = [];
    $scope.customerList = [];
    $scope.activity;
    $scope.company;
    $scope.service;

    $scope.selectedSlotList = {
        vesselCode : '',
        voyageCode : '',
        pol : '',
        polSeqNumber : '',
        pod : ''

    };


    $scope.offsetCount = 0;
    $scope.limitCount = 100;

    // //////////////view function//////////////////////////////
    $scope.view = function() {
        $http.get('app/dfinvoice/dfExcessInvoiceGeneratelist').success(function(data) {
            if (data.success == true && !utilsService.isUndefinedOrNull(data.invoiceGenerateList)) {
               $scope.rowCollection = $scope.rowCollection.concat(data.invoiceGenerateList);
           } else {
               logger.logError("No Records Found");
           }
       }).error(function(data) {
           logger.logError("Error Please Try Again");
       });
    }
    $scope.view();

    $scope.generateInvoice = function(){
        var invoiceGenrate = true;
        var checkCount=0;
        for (var i = 0; i < $scope.rowCollection.length; i++) {
            if ($scope.rowCollection[i].check == true) {
                checkCount++;
            }
        }
        if(checkCount==0){
            invoiceGenrate=false;
            logger.logError("Please select either one record!");
        }
        for(var i =0;i<$scope.rowCollection.length;i++){
            if(invoiceGenrate){
                for(var j=$scope.rowCollection.length-1;j>=0;j--){
                    if(invoiceGenrate==true && $scope.rowCollection[i].check==true && $scope.rowCollection[j].check==true && $scope.rowCollection[i].quotationNo==$scope.rowCollection[j].quotationNo && i!=j ){
                        invoiceGenrate = false;
                        break;
                    }
                }
            }
        }
        if(invoiceGenrate){
            var url = 'app/dfinvoice/dfExcessInvoiceGenerate';
            var viewData = $scope.rowCollection;
            $http.post(url, viewData).success(function(data) {
                if(data.success==true){
	            if(data.message.includes('Payer has been Inactive for the following quotes')){
		            logger.logError(data.message + ' Hence the Invoice is Not generated for these Quotes');
	            }else{
                    logger.logSuccess("Invoices generated!");
                    $state.reload();
                    }
                }else{
                    logger.logError("Unable to generate invoice!");
                }
            })
        }else{
            if(checkCount!=0){
                logger.logError("Same Quote selected multiple times!");                
            }
        }
    }

    // ///////////Reset function////////////////

    $scope.reset = function() {
        $state.reload();
    }


});

