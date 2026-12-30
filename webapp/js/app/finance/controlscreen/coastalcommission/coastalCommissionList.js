'use strict';
app.controller('coastalCommissionListCtrl', function($scope, ngDialog, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window) {

    $scope.emptyobject = {};
    $scope.isAdd = true;
    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.emptyObject = {};
    $scope.chkvoyage = true;

    $scope.add = function() {
        $state.go('app.finance.controlscreen.coastalCommission.add');
    };

    $scope.invoiceView = function(invoiceNo) {
        $location.url('/controlscreen/coastalCommission/View?invoiceNo=' + invoiceNo);
    }

    $scope.getTranslationList = function() {
        var url = 'app/coastalCommission/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.get(url).success(function(data) {
            if (data.success == true && !utilsService.isUndefinedOrNull(data.lCoastalCommissionBean)) {
                $scope.rowCollection = $scope.rowCollection.concat(data.lCoastalCommissionBean);
                sharedProperties.setObject($scope.emptyobject);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        $scope.offsetCount = $scope.offsetCount + $scope.limitCount;
        sharedProperties.setObject($scope.emptyObject);
    };

    $scope.getTranslationList();
    
    $scope.printGeneralInvoiceNo = function(invoiceNo) {
		var url = 'app/generalinvoice/print?invoiceNo=' + invoiceNo + '&chkvoyage=' + $scope.chkvoyage;
		var wnd = $window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
		wnd.print();
	}

});

app.controller('coastalCommissionViewCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, $window, $state, sharedProperties) {

    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.emptyObject = {};

    $scope.coastalCommission = {
        vesselCode : '',
        voyageCodeDtl : '',
        portCodeDtl : '',
        podCodeDtl : '',
        provisionAmountDtl : '',
        actualAmountDtl : '',
        journalNo : '',
        reversedJV : '',
        files : []
    };

    $scope.cancelConfirm = function() {
        $state.go("app.finance.controlscreen.coastalCommission");
    };

    var invoiceNo = $location.search().invoiceNo;

    $scope.getCCRecordDetails = function(invoiceNo) {
        if (invoiceNo != undefined) {
            $http.get('app/coastalCommission/getCoastalCommissionView?invoiceNo=' + invoiceNo).success(function(data) {
                if (data.success == true && !utilsService.isUndefinedOrNull(data.lCoastalCommissionBeanView)) {
                    $scope.rowCollection = $scope.rowCollection.concat(data.lCoastalCommissionBeanView);
                }
            }).error(function(data) {
                logger.logError("Unable to Get Data");
            });
        }
    }

    $scope.getCCRecordDetails(invoiceNo);

});
