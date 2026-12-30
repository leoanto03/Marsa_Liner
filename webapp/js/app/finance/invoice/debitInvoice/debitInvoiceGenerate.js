'use strict';
app.controller('debitInvoiceGenerateCtrl', function($scope, $stateParams, $filter, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window, ngDialog) {
    $scope.correction = [];
    $scope.pageCounters = [ 14, 16, 17, 18, 150, 500, 1000 ];
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;

    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.mloList=[];
    $scope.itemsByPage = 150;
    $scope.hideUploadIcon = true;
    
    $scope.debitInv = {
        validFrom : '',
        validTill : '',
        vessel : '',
        voyage : '',
        mloCode : '',
        quotationNo : '',
    }

    $scope.defaultvesselist = [];
    $scope.defaultvoyageList = [];

    // Get Vessel dropDown
    var formCode = $('#form_code_id').val();
    $http.post('portCosting/vessel', formCode).success(function(data) {
        $scope.defaultvesselist = data.vesselList;
    });
    
    $http.get('app/commonUtility/getCustomerList').success(function(data) {
        $scope.mloList = data;
    });
    
    $http.get('app/DebitQuotation/getdqlist').success(function(data) {
        $scope.quoteList = data.commonUtilityBean;
    });
    
    $scope.getAllPol = function(){
        if($scope.debitInv.vessel==""){
            $http.post('app/loadingSummary/getAllPol', formCode).success(function(response) {
                $scope.polList = response.listPolList;
            });
        }else{
            $scope.polList = [];
        }
    };
    
    $scope.$watch('debitInv.voyage', function(newValue, oldValue) {
        $scope.portList = [];
        if (newValue != '') {
            $scope.FetchPort($scope.debitInv.voyage);
        } else {
            $scope.polList = [];
        }
    });
    
    $scope.$watch('debitInv.vessel', function(newValue, oldValue) {
        $scope.debitInv.voyage = '';
        $scope.voyageList = [];
        if (newValue != '') {
            $scope.onChangeVessel($scope.debitInv.vessel);
            $scope.polList = [];
            $scope.debitInv.pol='';
        } else {
            $scope.getAllPol();
        }
    });

    $scope.onChangeVessel = function(vesselId) {
        $http.get('app/loadingSummary/getVoyageList?vesselId='+vesselId+'&formCode='+formCode).success(function(data) {
            $scope.voyageList = data.voyageList;
        });
    };
    
    $scope.getInvoiceList = function(){
        if ($scope.debitInv.voyage !='' && $scope.debitInv.voyage !='null'){
            $scope.debitInv.validFrom ='';$scope.debitInv.validTill ='';
        } else if ($scope.debitInv.validFrom !='' && $scope.debitInv.validTill !=''){
            $scope.debitInv.voyage =''; 
        } 
        if($scope.debitInv.voyage =='' && ($scope.debitInv.validFrom =='' || $scope.debitInv.validTill =='') ){
            logger.logError("Please select voyage or date!");            
        } else{
            $http.post('app/DebitQuotation/getInvoiceList', $scope.debitInv).success(function(response) {
                $scope.rowCollection = response.invoiceBean;
            });            
        }
    }

    $scope.viewDnList = function(){
        if ($scope.rowCollection == null || $scope.rowCollection.length==0 ) {
            logger.logError("No invoices are available~");
        } else if ($scope.debitInv.quotationNo =='' || $scope.debitInv.quotationNo =='null'){
            logger.logError("Please select Quotation!");
        } else {
            var invoiceNo = [];
            for(var i =0;i<$scope.rowCollection.length;i++){
                if($scope.rowCollection[i].select){
                    invoiceNo.push($scope.rowCollection[i].invoiceNo);
                }
            }
            $scope.debitInv.invoiceNo=invoiceNo;
            window.localStorage.setItem('debInvQt', JSON.stringify($scope.debitInv));
            $state.go('app.finance.invoice.DebitInvoiceGenerate.view', ({
                'dnvobj' : $scope.debitInv,
            }));
//            $location.url('/invoice/DebitInvoiceGenerateview?voyage=' + $scope.debitInv.voyage + '&vfm=' + $scope.debitInv.validFrom + '&vtl=' + $scope.debitInv.validTill );
        }
    }
    
});

app.controller('DebitInvoiceGenerateViewCtrl', function($scope, $stateParams, $filter, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window, ngDialog) {
    
    var stateParams = $stateParams;
//    $scope.debitInv = stateParams.dnvobj;
    $scope.debitInv = JSON.parse(window.localStorage.getItem('debInvQt'));
    $http.post('app/DebitQuotation/getDebitNoteInvoiceList', $scope.debitInv).success(function(response) {
        if(response.success){
            localStorage.removeItem('debInvQt');
            $scope.rowCollection = response.debitList;
            $scope.rsBean=response;            
        }else{
            logger.logError("Failed!");
        }
    });
    
    $scope.cancel = function(){
        $state.go("app.finance.invoice.DebitInvoiceGenerate");
    }
    
    $scope.saveDebit = function(){
        delete $scope.rsBean.errors;
        $http.post('app/DebitQuotation/saveDebit', $scope.rsBean).success(function(response) {
            if(response.success){
                logger.logSuccess("Created Successfully!");
                $scope.cancel();
            }else{
                logger.logError("Failed!");
                logger.logError(response.message);
            }
        })
    }
    
});
